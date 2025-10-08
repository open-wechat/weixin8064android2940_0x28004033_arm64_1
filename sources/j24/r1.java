package j24;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class r1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f276407d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(String str) {
        super(0);
        this.f276407d = str;
    }

    @Override // di5.a
    public Object invoke() {
        Object next;
        Long l16;
        u1 u1Var = u1.f276415a;
        String str = this.f276407d;
        Iterator it = u1.f276423i.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(str, ((q1) next).f276405c)) {
                break;
            }
        }
        q1 q1Var = (q1) next;
        if (q1Var != null) {
            u1.f276423i.remove(q1Var);
        }
        boolean z16 = true;
        if (u1.f276417c == 1) {
            m2.j("MicroMsg.StoryVideoPreloadMgr", "upgrades mediaId " + str + " runningMediaId " + u1.f276427m + " selectMediaId " + u1.f276428n, null);
            Long l17 = u1.f276427m;
            long j16 = u1.f276428n;
            if (l17 == null || l17.longValue() != j16 || ((l16 = u1.f276427m) != null && l16.longValue() == 0)) {
                z16 = false;
            }
            u1Var.m(z16);
        }
        u1.f276416b.getClass();
        return oh5.f0.f319900a;
    }
}
