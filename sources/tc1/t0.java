package tc1;

import wq4.l37;
import wq4.wi5;

/* loaded from: classes4.dex */
public final class t0 {

    /* renamed from: a, reason: collision with root package name */
    public final l37 f363562a;

    /* renamed from: b, reason: collision with root package name */
    public final l37 f363563b;

    /* renamed from: c, reason: collision with root package name */
    public final wi5 f363564c;

    public t0(l37 hostAppInfo, l37 l37Var, wi5 usageInfo) {
        kotlin.jvm.internal.o.g(hostAppInfo, "hostAppInfo");
        kotlin.jvm.internal.o.g(usageInfo, "usageInfo");
        this.f363562a = hostAppInfo;
        this.f363563b = l37Var;
        this.f363564c = usageInfo;
    }

    public final String a(l37 l37Var) {
        return "WxaUseUserInfoItem(appid=" + l37Var.f403726d + ", nick_name=" + l37Var.f403727e + ", icon_url=" + l37Var.f403728f + ')';
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return kotlin.jvm.internal.o.b(this.f363562a, t0Var.f363562a) && kotlin.jvm.internal.o.b(this.f363563b, t0Var.f363563b) && kotlin.jvm.internal.o.b(this.f363564c, t0Var.f363564c);
    }

    public int hashCode() {
        int iHashCode = this.f363562a.hashCode() * 31;
        l37 l37Var = this.f363563b;
        return ((iHashCode + (l37Var == null ? 0 : l37Var.hashCode())) * 31) + this.f363564c.hashCode();
    }

    public String toString() {
        String strA;
        StringBuilder sb6 = new StringBuilder("UserInfoUsageInfoItem(hostAppInfo=");
        sb6.append(a(this.f363562a));
        sb6.append(", hostPluginInfo=");
        l37 l37Var = this.f363563b;
        if (l37Var == null || (strA = a(l37Var)) == null) {
            strA = "null";
        }
        sb6.append(strA);
        sb6.append(", usageInfo=");
        sb6.append(this.f363564c.toJSON());
        sb6.append(')');
        return sb6.toString();
    }
}
