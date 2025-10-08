package f74;

import com.tencent.pigeon.ting.TingUserContactInfo;

/* loaded from: classes9.dex */
public final class o1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f226881d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f226881d = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        TingUserContactInfo tingUserContactInfo;
        gf5.h0 h0Var = (gf5.h0) obj;
        if (h0Var != null) {
            boolean[] zArr = h0Var.f240488h;
            tingUserContactInfo = new TingUserContactInfo(zArr[1] ? h0Var.f240484d : "", zArr[2] ? h0Var.f240485e : "", zArr[3] ? h0Var.f240486f : "", null, 8, null);
        } else {
            tingUserContactInfo = null;
        }
        this.f226881d.f292782d = tingUserContactInfo;
        return oh5.f0.f319900a;
    }
}
