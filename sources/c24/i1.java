package c24;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d */
    public final /* synthetic */ j1 f19167d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(j1 j1Var) {
        super(4);
        this.f19167d = j1Var;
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
        e24.j jVarS0 = v14.w.f377876t.i().S0(jLongValue);
        if (jVarS0 != null) {
            j1 j1Var = this.f19167d;
            Iterator it = j1Var.f19184u.iterator();
            int i17 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i17 = -1;
                    break;
                }
                if (x8.D0((String) it.next(), u14.b.f368961a.a(Integer.valueOf(jVarS0.field_createTime)))) {
                    break;
                }
                i17++;
            }
            if (i17 != -1) {
                Object obj5 = j1Var.f19175i.get(i17);
                kotlin.jvm.internal.o.f(obj5, "get(...)");
                ArrayList arrayList = (ArrayList) obj5;
                Iterator it5 = arrayList.iterator();
                int i18 = 0;
                while (true) {
                    if (!it5.hasNext()) {
                        i16 = -1;
                        break;
                    }
                    if (((z14.f) it5.next()).f441068d == jLongValue) {
                        i16 = i18;
                        break;
                    }
                    i18++;
                }
                if (i16 != -1) {
                    ah0.v.V(new h1(zBooleanValue, j1Var, i17, i16, arrayList, new z14.f(jVarS0, jVarS0.G0(), z14.g.f441072d)));
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
