package j72;

import com.tencent.mm.autogen.events.FollowUserEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.yd;
import dz0.pa;

/* loaded from: classes3.dex */
public final class z extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f278420d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f278421e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ us4.n f278422f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b32.s1 f278423g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(String str, v0 v0Var, us4.n nVar, b32.s1 s1Var) {
        super(1);
        this.f278420d = str;
        this.f278421e = v0Var;
        this.f278422f = nVar;
        this.f278423g = s1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        dz0.d2 d2Var = (dz0.d2) ((pa) bv4.n0.c(pa.class));
        String str = this.f278420d;
        boolean zLb = d2Var.lb(str);
        m2.j(this.f278421e.f278368c, "follow finder " + str + " cgi success = " + zBooleanValue + ", isFollow = " + zLb, null);
        us4.n nVar = this.f278422f;
        if (zBooleanValue && zLb) {
            FollowUserEvent followUserEvent = new FollowUserEvent();
            String strO0 = this.f278423g.O0();
            yd ydVar = followUserEvent.f51691g;
            ydVar.f214635a = strO0;
            ydVar.f214636b = 4;
            ydVar.f214637c = true;
            followUserEvent.e();
            nVar.a(Boolean.TRUE);
        } else {
            nVar.a(Boolean.FALSE);
        }
        return oh5.f0.f319900a;
    }
}
