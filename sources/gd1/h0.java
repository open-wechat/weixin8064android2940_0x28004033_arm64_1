package gd1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes5.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ i0 f237551d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(i0 i0Var) {
        super(1);
        this.f237551d = i0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m2.j(this.f237551d.f237557g, "startCallback, startRet: " + zBooleanValue, null);
        this.f237551d.f237561n = Boolean.valueOf(zBooleanValue);
        return oh5.f0.f319900a;
    }
}
