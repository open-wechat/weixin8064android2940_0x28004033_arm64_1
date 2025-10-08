package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class kj implements com.tencent.mm.plugin.appbrand.service.y4 {

    /* renamed from: a */
    public final /* synthetic */ String f191669a;

    /* renamed from: b */
    public final /* synthetic */ lj f191670b;

    public kj(lj ljVar, String str) {
        this.f191670b = ljVar;
        this.f191669a = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.y4
    public void a(h21.b5 b5Var) {
        View view;
        lj ljVar = this.f191670b;
        if (b5Var == null) {
            tw4.u7.makeText(ljVar.f191724d.getContext(), R.string.hd0, 0).show();
            return;
        }
        String str = b5Var.field_appId;
        boolean zIsEmpty = TextUtils.isEmpty(str);
        String str2 = this.f191669a;
        if (zIsEmpty || TextUtils.isEmpty(str2)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "appId(%s) or msgId(%s) is null or nil.", str, str2);
            tw4.u7.makeText(ljVar.f191724d.getContext(), R.string.hd0, 0).show();
            return;
        }
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) ljVar.f191726f.get(".msg.appmsg.mmreader.template_detail.template_ext.we_app_state"), -1);
        int iO2 = com.tencent.mm.sdk.platformtools.x8.O((String) ljVar.f191726f.get(".msg.appmsg.mmreader.template_detail.template_ext.we_app_version"), -1);
        rt rtVar = (rt) ljVar.f191727g.get();
        if (rtVar == null || (view = rtVar.f192319a) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemDyeingTemplate", "viewHolder is null.", null);
            view = null;
        }
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = ljVar.f191728h;
        String str3 = ChattingItemDyeingTemplate.f190406r1;
        chattingItemDyeingTemplate.getClass();
        h21.f5 f5Var = new h21.f5();
        f5Var.f258179a = str;
        f5Var.f258188j = 1;
        f5Var.f258186h = iO;
        f5Var.f258185g = iO2;
        f5Var.f258194p = str2;
        f5Var.f258197s = chattingItemDyeingTemplate.H;
        if (view != null) {
            f5Var.f258191m = chattingItemDyeingTemplate.S0(view);
        }
        String strA = com.tencent.mm.plugin.appbrand.l9.a(f5Var.a());
        if (com.tencent.mm.sdk.platformtools.x8.K0(strA)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemDyeingTemplate", "Error occurred when encode url.", null);
            tw4.u7.makeText(ljVar.f191724d.getContext(), R.string.hd0, 0).show();
        } else {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", strA);
            a0.f(intent, ljVar.f191728h.f190419s.v());
            oq4.l.j(ljVar.f191728h.f190419s.g(), "webview", ".ui.tools.WebViewUI", intent, null);
        }
    }
}
