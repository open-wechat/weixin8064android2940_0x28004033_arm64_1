package hi2;

import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.a21;
import wq4.ay1;
import wq4.jp1;
import wq4.q04;

/* loaded from: classes2.dex */
public final class f implements s00.u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FeedUpdateEvent f261796a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ sf2.f1 f261797b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f261798c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f261799d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f261800e;

    public f(FeedUpdateEvent feedUpdateEvent, sf2.f1 f1Var, o oVar, int i16, kotlin.jvm.internal.c0 c0Var) {
        this.f261796a = feedUpdateEvent;
        this.f261797b = f1Var;
        this.f261798c = oVar;
        this.f261799d = i16;
        this.f261800e = c0Var;
    }

    @Override // s00.u0
    public void onLiveStatusCallback(long j16, int i16, Object obj) {
        ay1 ay1Var;
        FeedUpdateEvent feedUpdateEvent = this.f261796a;
        if (j16 == feedUpdateEvent.f51600g.f213389a && (obj instanceof a21)) {
            StringBuilder sb6 = new StringBuilder("TYPE_LIVE_REFRESH id:");
            sb6.append(feedUpdateEvent.f51600g.f213389a);
            sb6.append(",username:");
            sb6.append(feedUpdateEvent.f51600g.f213395g);
            sb6.append(",liveStaus:");
            sb6.append(feedUpdateEvent.f51600g.f213396h);
            sb6.append(',');
            a21 a21Var = (a21) obj;
            jp1 jp1Var = (jp1) a21Var.getCustom(1);
            sb6.append((jp1Var == null || (ay1Var = (ay1) jp1Var.getCustom(28)) == null) ? null : qd2.a.f335566a.l(ay1Var));
            sb6.append(", ori streamUrl:");
            sf2.f1 f1Var = this.f261797b;
            jp1 liveInfo = f1Var.getFeedObject().getLiveInfo();
            sb6.append(liveInfo != null ? liveInfo.getString(3) : null);
            sb6.append(" ,new streamUrl:");
            jp1 jp1Var2 = (jp1) a21Var.getCustom(1);
            sb6.append(jp1Var2 != null ? jp1Var2.getString(3) : null);
            m2.j("Finder.DefaultLoaderActions", sb6.toString(), null);
            f1Var.getFeedObject().setLiveInfo((jp1) a21Var.getCustom(1));
            q04 liveFinderMedia = f1Var.getFeedObject().getLiveFinderMedia();
            if (liveFinderMedia != null) {
                jp1 liveInfo2 = f1Var.getFeedObject().getLiveInfo();
                liveFinderMedia.set(0, liveInfo2 != null ? liveInfo2.getString(3) : null);
            }
            o.g(this.f261798c, this.f261799d, 1, null, null, 12, null);
            o.c(this.f261798c, f1Var);
            this.f261800e.f292771d = true;
        }
    }
}
