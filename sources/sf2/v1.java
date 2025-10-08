package sf2;

import com.tencent.mm.autogen.events.FollowUserEvent;
import dl.yd;
import wq4.al2;

/* loaded from: classes2.dex */
public final class v1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f355629a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f355630b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ al2 f355631c;

    public v1(String str, int i16, al2 al2Var) {
        this.f355629a = str;
        this.f355630b = i16;
        this.f355631c = al2Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        al2 al2Var = this.f355631c;
        int i17 = this.f355630b;
        String str = this.f355629a;
        if (i16 == 0 && fVar.f66521b == 0) {
            FollowUserEvent followUserEvent = new FollowUserEvent();
            yd ydVar = followUserEvent.f51691g;
            ydVar.f214635a = str;
            ydVar.f214636b = i17;
            ydVar.f214638d = al2Var.getInteger(7);
            ydVar.f214639e = al2Var.getInteger(5);
            ydVar.f214637c = true;
            followUserEvent.e();
        } else if (i16 == 4) {
            FollowUserEvent followUserEvent2 = new FollowUserEvent();
            yd ydVar2 = followUserEvent2.f51691g;
            ydVar2.f214635a = str;
            ydVar2.f214636b = i17;
            ydVar2.f214638d = al2Var.getInteger(7);
            ydVar2.f214639e = al2Var.getInteger(5);
            ydVar2.f214637c = false;
            followUserEvent2.e();
        }
        return oh5.f0.f319900a;
    }
}
