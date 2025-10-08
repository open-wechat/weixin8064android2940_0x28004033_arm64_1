package l52;

import com.tencent.mm.plugin.finder.storage.FeedData;
import java.util.Map;

/* loaded from: classes2.dex */
public final class u1 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FeedData f295994a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f295995b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f295996c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f295997d;

    public u1(FeedData feedData, int i16, long j16, int i17) {
        this.f295994a = feedData;
        this.f295995b = i16;
        this.f295996c = j16;
        this.f295997d = i17;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[5];
        FeedData feedData = this.f295994a;
        lVarArr[0] = new oh5.l("feedid", ah0.v.t(feedData.getId()));
        lVarArr[1] = new oh5.l("screen_type", Integer.valueOf(this.f295995b));
        lVarArr[2] = new oh5.l("last_completed_feedid", ah0.v.t(this.f295996c));
        String sessionBuffer = feedData.getSessionBuffer();
        if (sessionBuffer == null) {
            sessionBuffer = "";
        }
        lVarArr[3] = new oh5.l("session_buffer", sessionBuffer);
        lVarArr[4] = new oh5.l("continue_play_type", Integer.valueOf(this.f295997d));
        return ph5.c1.j(lVarArr);
    }
}
