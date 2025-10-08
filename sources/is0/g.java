package is0;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import z4.b4;
import z4.c4;
import z4.z3;

/* loaded from: classes6.dex */
public final class g extends b4 {

    /* renamed from: c, reason: collision with root package name */
    public final String f272292c;

    /* renamed from: d, reason: collision with root package name */
    public final List f272293d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f272294e;

    public g(String keyword) {
        o.g(keyword, "keyword");
        this.f272292c = keyword;
        this.f272293d = new ArrayList();
    }

    @Override // z4.b4
    public Object a(c4 state) {
        Integer num;
        int iIntValue;
        Integer num2;
        o.g(state, "state");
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
    public java.lang.Object b(z4.x3 r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: is0.g.b(z4.x3, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
