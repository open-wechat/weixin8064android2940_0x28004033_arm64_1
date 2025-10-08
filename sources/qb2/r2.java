package qb2;

import com.tencent.mm.R;
import wq4.cz1;

/* loaded from: classes3.dex */
public final class r2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e4 f334852d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f334853e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(e4 e4Var, di5.p pVar) {
        super(2);
        this.f334852d = e4Var;
        this.f334853e = pVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        cz1 cz1Var = (cz1) obj2;
        if (zBooleanValue) {
            e4 e4Var = this.f334852d;
            tw4.u7.h(e4Var.J(), is4.a.r(e4Var.J(), R.string.edk));
        }
        di5.p pVar = this.f334853e;
        if (pVar != null) {
            pVar.invoke(Boolean.valueOf(zBooleanValue), cz1Var);
        }
        return oh5.f0.f319900a;
    }
}
