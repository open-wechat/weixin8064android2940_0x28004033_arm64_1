package ef4;

import android.content.Context;
import android.content.Intent;
import android.widget.TextView;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import pp2.f5;

/* loaded from: classes.dex */
public final class c2 implements com.tencent.mm.pluginsdk.ui.span.u {

    /* renamed from: a */
    public final /* synthetic */ int f220926a;

    /* renamed from: b */
    public final /* synthetic */ String f220927b;

    /* renamed from: c */
    public final /* synthetic */ TextView f220928c;

    /* renamed from: d */
    public final /* synthetic */ String f220929d;

    /* renamed from: e */
    public final /* synthetic */ FinderJumpInfo f220930e;

    public c2(int i16, String str, TextView textView, String str2, FinderJumpInfo finderJumpInfo) {
        this.f220926a = i16;
        this.f220927b = str;
        this.f220928c = textView;
        this.f220929d = str2;
        this.f220930e = finderJumpInfo;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.u
    public final void a(String str) {
        String str2 = this.f220927b;
        TextView textView = this.f220928c;
        int i16 = this.f220926a;
        if (i16 == 0) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str2);
            oq4.l.j(textView.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
            return;
        }
        if (i16 == 1) {
            j11.w0 w0Var = new j11.w0();
            w0Var.f275952b = this.f220929d;
            w0Var.f275960f = str2;
            w0Var.f275967k = 1205;
            ((oc) ((b5) bv4.n0.c(b5.class))).Ia(textView.getContext(), w0Var);
            return;
        }
        if (i16 != 2) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WeCoinIncomeDetailView", "invalid actionType:" + i16, null);
            return;
        }
        FinderJumpInfo info = this.f220930e;
        if (info == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WeCoinIncomeDetailView", "invalid jumpInfo is null", null);
            return;
        }
        ((f5) bv4.n0.c(f5.class)).getClass();
        Context context = textView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        kotlin.jvm.internal.o.g(info, "info");
        y42.t2 t2Var = y42.t2.f429717a;
        y42.l0 l0Var = new y42.l0(info);
        l0Var.f429624n = 0;
        y42.t2.g(t2Var, context, l0Var, 0, null, 8, null);
    }
}
