package qh2;

import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.FinderLivePlayFeedEntranceLogStruct;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.f0;
import nt0.kc;
import wq4.jp1;

/* loaded from: classes9.dex */
public final class p {

    /* renamed from: a */
    public static final p f337070a = new p();

    /* renamed from: b */
    public static String f337071b = "94";

    public final void a(BaseFinderFeed baseFinderFeed, long j16, long j17) {
        String string;
        String userName = baseFinderFeed.getFeedObject().getUserName();
        jp1 liveInfo = baseFinderFeed.getFeedObject().getLiveInfo();
        boolean z16 = false;
        if (liveInfo == null || (string = Long.valueOf(liveInfo.getLong(0)).toString()) == null) {
            string = "";
        }
        nz.r rVar = (nz.r) n0.c(nz.r.class);
        long id6 = baseFinderFeed.getFeedObject().getFeedObject().getId();
        ((mz.m) rVar).getClass();
        String strS = fx1.b.s(id6);
        String str = f337071b;
        String sessionBuffer = baseFinderFeed.getFeedObject().getFeedObject().getSessionBuffer();
        if (sessionBuffer == null) {
            sessionBuffer = "";
        }
        long integer = baseFinderFeed.getFeedObject().getLiveInfo() != null ? r7.getInteger(10) : 0L;
        jp1 liveInfo2 = baseFinderFeed.getFeedObject().getLiveInfo();
        if (liveInfo2 != null && liveInfo2.getInteger(2) == 1) {
            z16 = true;
        }
        long j18 = z16 ? 1L : 2L;
        kotlin.jvm.internal.o.d(strS);
        FinderLivePlayFeedEntranceLogStruct finderLivePlayFeedEntranceLogStruct = new FinderLivePlayFeedEntranceLogStruct();
        finderLivePlayFeedEntranceLogStruct.f54451d = finderLivePlayFeedEntranceLogStruct.b("UserName", userName, true);
        finderLivePlayFeedEntranceLogStruct.f54452e = finderLivePlayFeedEntranceLogStruct.b("LiveID", string, true);
        finderLivePlayFeedEntranceLogStruct.f54453f = finderLivePlayFeedEntranceLogStruct.b("FeedID", strS, true);
        String strYa = ((by1.g) ((f0) n0.c(f0.class))).ya();
        finderLivePlayFeedEntranceLogStruct.f54454g = finderLivePlayFeedEntranceLogStruct.b("sessionid", strYa != null ? strYa : "", true);
        finderLivePlayFeedEntranceLogStruct.f54455h = kc.c();
        finderLivePlayFeedEntranceLogStruct.f54456i = j17;
        finderLivePlayFeedEntranceLogStruct.f54457j = finderLivePlayFeedEntranceLogStruct.b("CommentScene", str, true);
        finderLivePlayFeedEntranceLogStruct.f54458k = j16;
        finderLivePlayFeedEntranceLogStruct.f54459l = j18;
        finderLivePlayFeedEntranceLogStruct.f54460m = finderLivePlayFeedEntranceLogStruct.b("ContextId", x.f337127b, true);
        finderLivePlayFeedEntranceLogStruct.f54461n = finderLivePlayFeedEntranceLogStruct.b("ClickTabContextId", "1001-" + kc.c(), true);
        finderLivePlayFeedEntranceLogStruct.f54462o = finderLivePlayFeedEntranceLogStruct.b("SessionBuffer", sessionBuffer, true);
        finderLivePlayFeedEntranceLogStruct.f54463p = integer;
        finderLivePlayFeedEntranceLogStruct.k();
        m2.j("FinderLivePlayFeedEntranceLogReporter", finderLivePlayFeedEntranceLogStruct.n(), null);
    }
}
