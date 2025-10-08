package md2;

import com.tencent.mm.autogen.events.FollowUserEvent;
import dl.yd;

/* loaded from: classes3.dex */
public final class l1 implements xp4.m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f304108a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f304109b;

    public l1(di5.l lVar, String str) {
        this.f304108a = lVar;
        this.f304109b = str;
    }

    @Override // xp4.m3
    public final void a(int i16) {
        di5.l lVar = this.f304108a;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(i16 == 1));
        }
        FollowUserEvent followUserEvent = new FollowUserEvent();
        yd ydVar = followUserEvent.f51691g;
        ydVar.f214635a = this.f304109b;
        ydVar.f214636b = 4;
        ydVar.f214637c = true;
        followUserEvent.e();
    }
}
