package qb2;

import android.content.Context;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.al2;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class u5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f334981d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f334982e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderObject f334983f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ al2 f334984g;

    public u5(int i16, Context context, FinderObject finderObject, al2 al2Var) {
        this.f334981d = i16;
        this.f334982e = context;
        this.f334983f = finderObject;
        this.f334984g = al2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Ce() || ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Xd()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFeedFlowReporter", "startPlayLiveOnFeedFlow: isVisitorLiving or isAnchorLiving, next loop", null);
            x5.f335105d.c(this.f334981d * 1000, 0L);
            return;
        }
        x5 x5Var = x5.f335102a;
        FinderObject finderObject = this.f334983f;
        jp1 liveInfo = finderObject.getLiveInfo();
        if (liveInfo == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFeedFlowReporter", "[reportJoinLiveOnFeedFlow]\uff0c liveid = " + liveInfo.getLong(0), null);
        x5Var.c(this.f334982e, finderObject, this.f334984g);
    }
}
