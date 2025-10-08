package vs0;

import z4.b4;
import z4.c4;
import z4.z3;

/* loaded from: classes6.dex */
public final class i extends b4 {

    /* renamed from: c, reason: collision with root package name */
    public final os0.g f385784c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f385785d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f385786e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f385787f;

    public i(os0.g recommendInfoHolder, boolean z16) {
        kotlin.jvm.internal.o.g(recommendInfoHolder, "recommendInfoHolder");
        this.f385784c = recommendInfoHolder;
        this.f385785d = z16;
    }

    @Override // z4.b4
    public Object a(c4 state) {
        Integer num;
        int iIntValue;
        Integer num2;
        kotlin.jvm.internal.o.g(state, "state");
        Integer num3 = state.f441444b;
        if (num3 != null) {
            z3 z3VarA = state.a(num3.intValue());
            if (z3VarA != null && (num2 = (Integer) z3VarA.f441856b) != null) {
                iIntValue = num2.intValue() + 1;
            } else if (z3VarA != null && (num = (Integer) z3VarA.f441857c) != null) {
                iIntValue = num.intValue() - 1;
            }
            return Integer.valueOf(iIntValue);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // z4.b4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(z4.x3 r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vs0.i.b(z4.x3, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
