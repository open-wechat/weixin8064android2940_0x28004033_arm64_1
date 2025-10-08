package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Locale;
import wq4.j37;

/* loaded from: classes7.dex */
public class x0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f193006d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f193007e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f193008f;

    public x0(h1 h1Var, View view, String str) {
        this.f193008f = h1Var;
        this.f193006d = view;
        this.f193007e = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        nt0.n8.e().s(1198, this);
        h1 h1Var = this.f193008f;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = h1Var.f191176u;
        if (r3Var != null) {
            r3Var.dismiss();
            h1Var.f191176u = null;
        }
        View view = this.f193006d;
        if (i16 != 0 || i17 != 0) {
            tw4.u7.makeText(view.getContext(), R.string.hcq, 0).show();
            return;
        }
        com.tencent.mm.modelbase.o oVar = ((vt0.u0) ((vt0.j0) n1Var)).f385995d;
        j37 j37Var = oVar != null ? (j37) oVar.f66621b.f66604a : null;
        if (j37Var == null) {
            tw4.u7.makeText(view.getContext(), R.string.hcq, 0).show();
            return;
        }
        String str2 = j37Var.f402071d;
        String str3 = this.f193007e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppBrandNotifyMsg", "more view clicked, menu item COMPLAIN_APP_BRAND selected, sync attr username %s", str3);
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str2)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppBrandNotifyMsg", "appId(%s) or msgId(%s) is null or nil.", str3, str2);
            tw4.u7.makeText(view.getContext(), R.string.f48467hd0, 0).show();
            return;
        }
        try {
            String str4 = String.format(Locale.US, h1.D, URLEncoder.encode(str3, ProtocolPackage.ServerEncoding), URLEncoder.encode(str2, ProtocolPackage.ServerEncoding), 13);
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str4);
            a0.f(intent, h1Var.f191175t.v());
            oq4.l.j(h1Var.f191175t.g(), "webview", ".ui.tools.WebViewUI", intent, null);
        } catch (UnsupportedEncodingException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppBrandNotifyMsg", "Error occurred when encode url.", null);
            tw4.u7.makeText(view.getContext(), R.string.f48467hd0, 0).show();
        }
    }
}
