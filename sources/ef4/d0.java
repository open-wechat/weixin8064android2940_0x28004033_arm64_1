package ef4;

import wq4.si3;

/* loaded from: classes3.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public final ge4.l f220943a;

    /* renamed from: b, reason: collision with root package name */
    public final long f220944b;

    /* renamed from: c, reason: collision with root package name */
    public final si3 f220945c;

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f220946d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.l f220947e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.l f220948f;

    /* renamed from: g, reason: collision with root package name */
    public final di5.l f220949g;

    public d0(ge4.l consumeParameter, long j16, si3 priceListResp, di5.l clickBalanceButtonCallback, di5.l clickCloseButtonCallback, di5.l clickConsumeButton, di5.l clickConsumeTips) {
        kotlin.jvm.internal.o.g(consumeParameter, "consumeParameter");
        kotlin.jvm.internal.o.g(priceListResp, "priceListResp");
        kotlin.jvm.internal.o.g(clickBalanceButtonCallback, "clickBalanceButtonCallback");
        kotlin.jvm.internal.o.g(clickCloseButtonCallback, "clickCloseButtonCallback");
        kotlin.jvm.internal.o.g(clickConsumeButton, "clickConsumeButton");
        kotlin.jvm.internal.o.g(clickConsumeTips, "clickConsumeTips");
        this.f220943a = consumeParameter;
        this.f220944b = j16;
        this.f220945c = priceListResp;
        this.f220946d = clickBalanceButtonCallback;
        this.f220947e = clickCloseButtonCallback;
        this.f220948f = clickConsumeButton;
        this.f220949g = clickConsumeTips;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return kotlin.jvm.internal.o.b(this.f220943a, d0Var.f220943a) && this.f220944b == d0Var.f220944b && kotlin.jvm.internal.o.b(this.f220945c, d0Var.f220945c) && kotlin.jvm.internal.o.b(this.f220946d, d0Var.f220946d) && kotlin.jvm.internal.o.b(this.f220947e, d0Var.f220947e) && kotlin.jvm.internal.o.b(this.f220948f, d0Var.f220948f) && kotlin.jvm.internal.o.b(this.f220949g, d0Var.f220949g);
    }

    public int hashCode() {
        return (((((((((((this.f220943a.hashCode() * 31) + Long.hashCode(this.f220944b)) * 31) + this.f220945c.hashCode()) * 31) + this.f220946d.hashCode()) * 31) + this.f220947e.hashCode()) * 31) + this.f220948f.hashCode()) * 31) + this.f220949g.hashCode();
    }

    public String toString() {
        return "WeCoinConsumePanelParameter(consumeParameter=" + this.f220943a + ", wecoinBalance=" + this.f220944b + ", priceListResp=" + this.f220945c + ", clickBalanceButtonCallback=" + this.f220946d + ", clickCloseButtonCallback=" + this.f220947e + ", clickConsumeButton=" + this.f220948f + ", clickConsumeTips=" + this.f220949g + ')';
    }
}
