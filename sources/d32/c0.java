package d32;

import bv4.n0;
import dz0.qa;
import f12.a1;

/* loaded from: classes2.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f207749d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(e0 e0Var) {
        super(2);
        this.f207749d = e0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        return ((a1) ((qa) n0.c(qa.class))).Ca(this.f207749d.f101244s, iIntValue, iIntValue2);
    }
}
