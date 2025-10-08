package c24;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d */
    public final /* synthetic */ q0 f19211d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(q0 q0Var) {
        super(4);
        this.f19211d = q0Var;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        int i16;
        long jLongValue = ((Number) obj).longValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        String fromUser = (String) obj3;
        String storyOwner = (String) obj4;
        kotlin.jvm.internal.o.g(fromUser, "fromUser");
        kotlin.jvm.internal.o.g(storyOwner, "storyOwner");
        q0 q0Var = this.f19211d;
        Iterator it = q0Var.f19218i.iterator();
        boolean z16 = false;
        int i17 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            if (((z14.f) it.next()).f441070f.f441056b == jLongValue) {
                i16 = i17;
                break;
            }
            i17++;
        }
        ArrayList arrayList = q0Var.f19218i;
        if (i16 >= 0 && i16 < arrayList.size()) {
            z16 = true;
        }
        if (z16) {
            v14.v vVar = v14.w.f377876t;
            if (x8.D0(storyOwner, vVar.e())) {
                Object obj5 = arrayList.get(i16);
                kotlin.jvm.internal.o.f(obj5, "get(...)");
                e24.j jVarS0 = vVar.i().S0(jLongValue);
                if (jVarS0 != null) {
                    ah0.v.V(new o0(zBooleanValue, jVarS0, this.f19211d, i16, new z14.f(jVarS0, jVarS0.G0(), z14.g.f441072d)));
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
