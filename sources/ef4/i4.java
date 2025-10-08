package ef4;

import wq4.gy6;

/* loaded from: classes5.dex */
public final class i4 {

    /* renamed from: a, reason: collision with root package name */
    public final gy6 f221007a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.l f221008b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.l f221009c;

    public i4(gy6 halfPageData, di5.l clickConfirmCallback, di5.l clickCancelCallback) {
        kotlin.jvm.internal.o.g(halfPageData, "halfPageData");
        kotlin.jvm.internal.o.g(clickConfirmCallback, "clickConfirmCallback");
        kotlin.jvm.internal.o.g(clickCancelCallback, "clickCancelCallback");
        this.f221007a = halfPageData;
        this.f221008b = clickConfirmCallback;
        this.f221009c = clickCancelCallback;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i4)) {
            return false;
        }
        i4 i4Var = (i4) obj;
        return kotlin.jvm.internal.o.b(this.f221007a, i4Var.f221007a) && kotlin.jvm.internal.o.b(this.f221008b, i4Var.f221008b) && kotlin.jvm.internal.o.b(this.f221009c, i4Var.f221009c);
    }

    public int hashCode() {
        return (((this.f221007a.hashCode() * 31) + this.f221008b.hashCode()) * 31) + this.f221009c.hashCode();
    }

    public String toString() {
        return "WeCoinSubscriptionAgreementViewParameter(halfPageData=" + this.f221007a + ", clickConfirmCallback=" + this.f221008b + ", clickCancelCallback=" + this.f221009c + ')';
    }
}
