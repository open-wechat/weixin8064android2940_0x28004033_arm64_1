package c24;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d */
    public final /* synthetic */ b0 f19103d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(b0 b0Var) {
        super(4);
        this.f19103d = b0Var;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        int i16;
        int i17;
        e24.j jVarS0;
        long jLongValue = ((Number) obj).longValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        String fromUser = (String) obj3;
        String storyOwner = (String) obj4;
        kotlin.jvm.internal.o.g(fromUser, "fromUser");
        kotlin.jvm.internal.o.g(storyOwner, "storyOwner");
        b0 b0Var = this.f19103d;
        if (zBooleanValue) {
            b0Var.getClass();
        }
        List list = b0Var.f19114n;
        kotlin.jvm.internal.o.f(list, "access$getUserList$p(...)");
        Iterator it = list.iterator();
        int i18 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            if (x8.D0(((m) it.next()).f19191a, storyOwner)) {
                i16 = i18;
                break;
            }
            i18++;
        }
        if (i16 != -1) {
            ArrayList arrayList = ((m) b0Var.f19114n.get(i16)).f19193c;
            Iterator it5 = arrayList.iterator();
            int i19 = 0;
            while (true) {
                if (!it5.hasNext()) {
                    i17 = -1;
                    break;
                }
                if (((z14.f) it5.next()).f441068d == jLongValue) {
                    i17 = i19;
                    break;
                }
                i19++;
            }
            if (i17 != -1 && (jVarS0 = v14.w.f377876t.i().S0(jLongValue)) != null) {
                ah0.v.V(new z(zBooleanValue, this.f19103d, i16, i17, arrayList, new z14.f(jVarS0, jVarS0.G0(), z14.g.f441072d)));
            }
        }
        return oh5.f0.f319900a;
    }
}
