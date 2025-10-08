package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.Map;
import wq4.j37;

/* loaded from: classes7.dex */
public class lj implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f191724d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191725e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f191726f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WeakReference f191727g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f191728h;

    public lj(ChattingItemDyeingTemplate chattingItemDyeingTemplate, View view, com.tencent.mm.storage.i8 i8Var, Map map, WeakReference weakReference) {
        this.f191728h = chattingItemDyeingTemplate;
        this.f191724d = view;
        this.f191725e = i8Var;
        this.f191726f = map;
        this.f191727g = weakReference;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        nt0.n8.e().s(1198, this);
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f191728h;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = chattingItemDyeingTemplate.f190420t;
        if (r3Var != null) {
            r3Var.dismiss();
            chattingItemDyeingTemplate.f190420t = null;
        }
        View view = this.f191724d;
        if (i16 != 0 || i17 != 0) {
            tw4.u7.makeText(view.getContext(), R.string.hcq, 0).show();
            return;
        }
        Object tag = view.getTag();
        com.tencent.mm.storage.i8 i8Var = this.f191725e;
        if (i8Var != tag && i8Var != view.getTag(R.id.k8v)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemDyeingTemplate", "item msg(%s) has changed.", Long.valueOf(i8Var.getMsgId()));
            return;
        }
        com.tencent.mm.modelbase.o oVar = ((vt0.u0) ((vt0.j0) n1Var)).f385995d;
        j37 j37Var = oVar != null ? (j37) oVar.f66621b.f66604a : null;
        if (j37Var == null) {
            tw4.u7.makeText(view.getContext(), R.string.hcq, 0).show();
            return;
        }
        String str2 = j37Var.f402071d;
        String str3 = (String) this.f191726f.get(".msg.fromusername");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str3 == null) {
            str3 = "";
        }
        if (((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).fa(str3)) {
            ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).fa(str3, new kj(this, str2));
            return;
        }
        WeakReference weakReference = this.f191727g;
        try {
            String str4 = String.format(ChattingItemDyeingTemplate.f190406r1, str3, URLEncoder.encode(chattingItemDyeingTemplate.H, ProtocolPackage.ServerEncoding), URLEncoder.encode(str2, ProtocolPackage.ServerEncoding), URLEncoder.encode(weakReference.get() != null ? chattingItemDyeingTemplate.S0(((rt) weakReference.get()).f192319a) : "", ProtocolPackage.ServerEncoding));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "go to complain page(%s, %s), url:%s", str2, chattingItemDyeingTemplate.H, str4);
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str4);
            a0.f(intent, chattingItemDyeingTemplate.f190419s.v());
            oq4.l.j(chattingItemDyeingTemplate.f190419s.g(), "webview", ".ui.tools.WebViewUI", intent, null);
        } catch (UnsupportedEncodingException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemDyeingTemplate", "Error occurred when encode url.", null);
            tw4.u7.makeText(view.getContext(), R.string.f48467hd0, 0).show();
        }
    }
}
