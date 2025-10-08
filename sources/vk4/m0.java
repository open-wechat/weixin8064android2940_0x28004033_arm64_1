package vk4;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponentActivity;
import wq4.n85;

/* loaded from: classes6.dex */
public final class m0 {

    /* renamed from: a */
    public String f384068a = "";

    /* renamed from: b */
    public int f384069b = 1;

    /* renamed from: c */
    public boolean f384070c;

    /* renamed from: d */
    public long f384071d;

    /* renamed from: e */
    public long f384072e;

    public final void a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (this.f384072e <= this.f384071d) {
            m2.j("MicroMsg.WebViewRecentForwardReporter", "bottomSheetDismissTiming <= zeroMenuAppearTiming", null);
            return;
        }
        if (!(context instanceof UIComponentActivity)) {
            m2.s("MicroMsg.WebViewRecentForwardReporter", "getRecentForwardReportInfo, context: " + context, null);
        }
        n85 n85Var = (n85) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).da(context, 14, n85.class);
        if (n85Var == null) {
            m2.s("MicroMsg.WebViewRecentForwardReporter", "tryReport, recentForwardReportInfo is null", null);
            return;
        }
        n85Var.f405505i = this.f384070c ? 3 : 2;
        n85Var.f405506m = "49";
        n85Var.f405507n = "5";
        n85Var.f405510q = this.f384068a;
        n85Var.f405500d = this.f384069b;
        n85Var.f405508o = (int) (this.f384072e - this.f384071d);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        rp4.a.f347724a.a(context);
        this.f384068a = "";
        this.f384069b = 1;
        this.f384070c = false;
        this.f384071d = 0L;
        this.f384072e = 0L;
    }
}
