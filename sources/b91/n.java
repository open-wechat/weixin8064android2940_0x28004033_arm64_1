package b91;

import com.tencent.mm.plugin.appbrand.launching.yb;

/* loaded from: classes5.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final yb f13208a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13209b;

    /* renamed from: c, reason: collision with root package name */
    public final String f13210c;

    public n(yb code, int i16, String str) {
        kotlin.jvm.internal.o.g(code, "code");
        this.f13208a = code;
        this.f13209b = i16;
        this.f13210c = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f13208a == nVar.f13208a && this.f13209b == nVar.f13209b && kotlin.jvm.internal.o.b(this.f13210c, nVar.f13210c);
    }

    public int hashCode() {
        int iHashCode = ((this.f13208a.hashCode() * 31) + Integer.hashCode(this.f13209b)) * 31;
        String str = this.f13210c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("WALaunchCheckDemoInfoResult(code=");
        sb6.append(this.f13208a);
        sb6.append(", responseErrCode=");
        sb6.append(this.f13209b);
        sb6.append(", responseApplyExprPageUrl=");
        String str = this.f13210c;
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        sb6.append(')');
        return sb6.toString();
    }

    public /* synthetic */ n(yb ybVar, int i16, String str, int i17, kotlin.jvm.internal.i iVar) {
        this(ybVar, (i17 & 2) != 0 ? 0 : i16, (i17 & 4) != 0 ? null : str);
    }
}
