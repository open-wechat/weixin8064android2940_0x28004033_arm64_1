package rf4;

import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class z1 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f345209a;

    /* renamed from: b, reason: collision with root package name */
    public final Bankcard f345210b;

    /* renamed from: c, reason: collision with root package name */
    public final Bankcard f345211c;

    /* renamed from: d, reason: collision with root package name */
    public final v1 f345212d;

    /* renamed from: e, reason: collision with root package name */
    public final jf4.e0 f345213e;

    /* renamed from: f, reason: collision with root package name */
    public final a2 f345214f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f345215g;

    public z1(ArrayList bankcardList, Bankcard bankcard, Bankcard bankcard2, v1 userInfo, jf4.e0 e0Var, a2 resultType, boolean z16) {
        kotlin.jvm.internal.o.g(bankcardList, "bankcardList");
        kotlin.jvm.internal.o.g(userInfo, "userInfo");
        kotlin.jvm.internal.o.g(resultType, "resultType");
        this.f345209a = bankcardList;
        this.f345210b = bankcard;
        this.f345211c = bankcard2;
        this.f345212d = userInfo;
        this.f345213e = e0Var;
        this.f345214f = resultType;
        this.f345215g = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z1)) {
            return false;
        }
        z1 z1Var = (z1) obj;
        return kotlin.jvm.internal.o.b(this.f345209a, z1Var.f345209a) && kotlin.jvm.internal.o.b(this.f345210b, z1Var.f345210b) && kotlin.jvm.internal.o.b(this.f345211c, z1Var.f345211c) && kotlin.jvm.internal.o.b(this.f345212d, z1Var.f345212d) && kotlin.jvm.internal.o.b(this.f345213e, z1Var.f345213e) && this.f345214f == z1Var.f345214f && this.f345215g == z1Var.f345215g;
    }

    public int hashCode() {
        int iHashCode = this.f345209a.hashCode() * 31;
        Bankcard bankcard = this.f345210b;
        int iHashCode2 = (iHashCode + (bankcard == null ? 0 : bankcard.hashCode())) * 31;
        Bankcard bankcard2 = this.f345211c;
        int iHashCode3 = (((iHashCode2 + (bankcard2 == null ? 0 : bankcard2.hashCode())) * 31) + this.f345212d.hashCode()) * 31;
        jf4.e0 e0Var = this.f345213e;
        return ((((iHashCode3 + (e0Var != null ? e0Var.hashCode() : 0)) * 31) + this.f345214f.hashCode()) * 31) + Boolean.hashCode(this.f345215g);
    }

    public String toString() {
        return "Result(bankcardList=" + this.f345209a + ", balance=" + this.f345210b + ", lqtInfo=" + this.f345211c + ", userInfo=" + this.f345212d + ", netScene=" + this.f345213e + ", resultType=" + this.f345214f + ", isOk=" + this.f345215g + ')';
    }
}
