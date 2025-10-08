package jm2;

import com.tencent.mm.autogen.events.FollowUserEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dl.yd;
import tw4.u7;
import wq4.al2;

/* loaded from: classes2.dex */
public final class z implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ a0 f281240a;

    /* renamed from: b */
    public final /* synthetic */ n1 f281241b;

    public z(a0 a0Var, n1 n1Var) {
        this.f281240a = a0Var;
        this.f281241b = n1Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("Finder.FollowActionTask", "FollowAction callback " + fVar.f66520a + ' ' + fVar.f66521b + ' ' + fVar.f66522c, null);
        int i16 = fVar.f66520a;
        n1 n1Var = this.f281241b;
        a0 a0Var = this.f281240a;
        if (i16 == 0 && fVar.f66521b == 0) {
            d0.f281076e.e(a0Var);
            FollowUserEvent followUserEvent = new FollowUserEvent();
            yd ydVar = followUserEvent.f51691g;
            ydVar.f214635a = a0Var.f281042d;
            ydVar.f214636b = a0Var.f281043e;
            al2 al2Var = a0Var.f281045g;
            ydVar.f214638d = al2Var != null ? al2Var.getInteger(7) : 0;
            ydVar.f214639e = al2Var != null ? al2Var.getInteger(5) : 0;
            ydVar.f214637c = true;
            followUserEvent.e();
            n1Var.a(pj0.u.f327774f, false);
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (i16 == 4) {
                d0.f281076e.e(a0Var);
                FollowUserEvent followUserEvent2 = new FollowUserEvent();
                yd ydVar2 = followUserEvent2.f51691g;
                ydVar2.f214635a = a0Var.f281042d;
                ydVar2.f214636b = a0Var.f281043e;
                al2 al2Var2 = a0Var.f281045g;
                ydVar2.f214638d = al2Var2 != null ? al2Var2.getInteger(7) : 0;
                ydVar2.f214639e = al2Var2 != null ? al2Var2.getInteger(5) : 0;
                ydVar2.f214637c = false;
                followUserEvent2.e();
                if (fVar.f66521b == -4010) {
                    ah0.v.V(y.f281237d);
                }
                n1Var.a(pj0.u.f327775g, false);
            } else {
                n1Var.a(pj0.u.f327775g, true);
            }
            if (fVar.f66521b == -4048) {
                u7.g(a3.f181960a, fVar.f66522c);
            }
        }
        return oh5.f0.f319900a;
    }
}
