package com.tencent.mm.plugin.sns.statistics;

import android.content.Context;
import android.os.Vibrator;
import com.tencent.mm.autogen.events.ExptChangeEvent;
import com.tencent.mm.autogen.events.SnsBehaviorNotifyFinderEvent;
import com.tencent.mm.autogen.mmdata.rpt.FinderShareMomentReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderSnsPostStruct;
import com.tencent.mm.autogen.mmdata.rpt.SecondCutShareSnsStruct;
import com.tencent.mm.autogen.mmdata.rpt.SecondCutSmallTailStruct;
import com.tencent.mm.autogen.mmdata.rpt.SnsAlbumFeedBehaviourStruct;
import com.tencent.mm.autogen.mmdata.rpt.SnsCoverActionStruct;
import com.tencent.mm.autogen.mmdata.rpt.SnsCoverPostStruct;
import com.tencent.mm.autogen.mmdata.rpt.SnsFeedOwnerDeleteCommentReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.SnsLikeCollapseStruct;
import com.tencent.mm.autogen.mmdata.rpt.SnsTimelineWeiShangeFoldBrowseStruct;
import com.tencent.mm.autogen.mmdata.rpt.SnsTimelineWeiShangeFoldExposeStruct;
import com.tencent.mm.autogen.mmdata.rpt.SnsUserBehaviourInfoStruct;
import com.tencent.mm.autogen.mmdata.rpt.TimelineGroupUserBehaviorStruct;
import com.tencent.mm.autogen.mmdata.rpt.TimelineMissReadJumpBtnExposureStruct;
import com.tencent.mm.autogen.mmdata.rpt.TimelineTrashReEditStruct;
import com.tencent.mm.autogen.mmdata.rpt.WCMomentsModifyShareScopeExposureReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.WechatWorkSnsStruct;
import com.tencent.mm.plugin.sns.model.s5;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.n2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.storage.z2;
import com.tencent.mm.vfs.w6;
import dz0.a8;
import fk2.e4;
import fk2.f3;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import nt0.b2;
import nt0.s1;
import nt0.w1;
import pp2.i9;
import pw3.x0;
import rd5.t0;
import rg0.j1;
import wq4.sy5;

/* loaded from: classes4.dex */
public class l0 {

    /* renamed from: k0 */
    public static final Integer f155110k0 = new Integer(1);

    /* renamed from: l0 */
    public static final l0 f155111l0 = new l0();
    public long A;
    public long B;
    public long C;
    public long D;
    public long E;
    public final LinkedList F;
    public final List G;
    public final List H;
    public long I;

    /* renamed from: J */
    public long f155112J;
    public long K;
    public long L;
    public TimelineMissReadJumpBtnExposureStruct M;
    public TimelineTrashReEditStruct N;
    public TimelineTrashReEditStruct O;
    public String P;
    public int Q;
    public long R;
    public int S;
    public FinderShareMomentReportStruct T;
    public int U;
    public SecondCutShareSnsStruct V;
    public SnsCoverPostStruct W;
    public int X;
    public final SnsCoverActionStruct Y;
    public final Map Z;

    /* renamed from: a */
    public final n2 f155113a;

    /* renamed from: a0 */
    public SnsTimelineWeiShangeFoldBrowseStruct f155114a0;

    /* renamed from: b */
    public final HashMap f155115b;

    /* renamed from: b0 */
    public final List f155116b0;

    /* renamed from: c */
    public final HashMap f155117c;

    /* renamed from: c0 */
    public long f155118c0;

    /* renamed from: d */
    public final HashSet f155119d;

    /* renamed from: d0 */
    public String f155120d0;

    /* renamed from: e */
    public LinkedHashMap f155121e;

    /* renamed from: e0 */
    public String f155122e0;

    /* renamed from: f0 */
    public boolean f155124f0;

    /* renamed from: g */
    public fl.e f155125g;

    /* renamed from: g0 */
    public int f155126g0;

    /* renamed from: h0 */
    public int f155128h0;

    /* renamed from: i */
    public int f155129i;

    /* renamed from: i0 */
    public final HashSet f155130i0;

    /* renamed from: j */
    public int f155131j;

    /* renamed from: j0 */
    public final jy1.e f155132j0;

    /* renamed from: k */
    public int f155133k;

    /* renamed from: l */
    public final IListener f155134l;

    /* renamed from: m */
    public TimelineGroupUserBehaviorStruct f155135m;

    /* renamed from: n */
    public final Map f155136n;

    /* renamed from: o */
    public final Map f155137o;

    /* renamed from: p */
    public final Map f155138p;

    /* renamed from: q */
    public final Map f155139q;

    /* renamed from: r */
    public SnsUserBehaviourInfoStruct f155140r;

    /* renamed from: s */
    public final List f155141s;

    /* renamed from: t */
    public final List f155142t;

    /* renamed from: u */
    public final List f155143u;

    /* renamed from: v */
    public final List f155144v;

    /* renamed from: w */
    public final List f155145w;

    /* renamed from: x */
    public final List f155146x;

    /* renamed from: y */
    public final List f155147y;

    /* renamed from: z */
    public long f155148z;

    /* renamed from: f */
    public int f155123f = 0;

    /* renamed from: h */
    public int f155127h = -1;

    public l0() {
        this.f155129i = 100;
        this.f155131j = 14400;
        this.f155133k = 1;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f155134l = new IListener<ExptChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.statistics.SnsReportHelper$2
            {
                this.__eventId = -31521245;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper$2");
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper$2");
                Integer num = l0.f155110k0;
                SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                this.f155074d.W();
                SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper$2");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper$2");
                return false;
            }
        };
        this.f155135m = new TimelineGroupUserBehaviorStruct();
        this.f155136n = new HashMap();
        this.f155137o = new HashMap();
        this.f155138p = new HashMap();
        this.f155139q = new HashMap();
        this.f155140r = new SnsUserBehaviourInfoStruct();
        this.f155141s = new ArrayList();
        this.f155142t = new ArrayList();
        this.f155143u = new ArrayList();
        this.f155144v = new ArrayList();
        this.f155145w = new ArrayList();
        this.f155146x = new ArrayList();
        this.f155147y = new ArrayList();
        this.f155148z = 0L;
        this.A = 0L;
        this.B = 0L;
        this.C = 0L;
        this.D = 0L;
        this.E = 0L;
        this.F = new LinkedList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = 0L;
        this.f155112J = 0L;
        this.K = 0L;
        this.L = 0L;
        this.M = new TimelineMissReadJumpBtnExposureStruct();
        this.N = new TimelineTrashReEditStruct();
        this.O = new TimelineTrashReEditStruct();
        this.P = "";
        this.Q = 0;
        this.R = 0L;
        this.S = 0;
        this.T = new FinderShareMomentReportStruct();
        this.U = 0;
        this.V = new SecondCutShareSnsStruct();
        this.W = new SnsCoverPostStruct();
        this.X = 0;
        this.Y = new SnsCoverActionStruct();
        this.Z = new ConcurrentHashMap();
        this.f155114a0 = new SnsTimelineWeiShangeFoldBrowseStruct();
        this.f155116b0 = new ArrayList();
        this.f155118c0 = 0L;
        this.f155120d0 = "";
        this.f155122e0 = "";
        this.f155124f0 = false;
        this.f155126g0 = 0;
        this.f155128h0 = 0;
        this.f155130i0 = new HashSet();
        this.f155132j0 = new g0(this);
        SnsMethodCalculate.markStartTimeMs("initAbtestArg", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        this.f155129i = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_feed_exposure_maxcachefeedcount, 100);
        this.f155131j = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_feed_exposure_maxcacheseconds, 14400);
        this.f155133k = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_feed_exposure_needuploaddata, 1);
        m2.j("MicroMsg.SnsReportHelper", "initAbtestArg maxCacheFeedCount:%d, maxCacheSeconds:%d, needUploadData:%d", Integer.valueOf(this.f155129i), Integer.valueOf(this.f155131j), Integer.valueOf(this.f155133k));
        SnsMethodCalculate.markEndTimeMs("initAbtestArg", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        W();
        try {
            this.f155113a = new n2(z2.f184811a + "snsreport.cfg");
        } catch (OutOfMemoryError e16) {
            m2.n("MicroMsg.SnsReportHelper", e16, "", new Object[0]);
            StringBuilder sb6 = new StringBuilder();
            String str = z2.f184811a;
            sb6.append(str);
            sb6.append("snsreport.cfg");
            w6.h(sb6.toString());
            this.f155113a = new n2(str + "snsreport.cfg");
        }
        Object objB = this.f155113a.b(3, new HashMap());
        Object objB2 = this.f155113a.b(4, new HashMap());
        Object objB3 = this.f155113a.b(5, new HashSet());
        Object objB4 = this.f155113a.b(6, new LinkedHashMap());
        if ((objB instanceof HashMap) && (objB2 instanceof HashMap) && (objB3 instanceof HashSet) && (objB4 instanceof LinkedHashMap)) {
            this.f155115b = (HashMap) objB;
            this.f155117c = (HashMap) objB2;
            this.f155119d = (HashSet) objB3;
            this.f155121e = (LinkedHashMap) objB4;
        } else {
            w6.h(z2.f184811a + "snsreport.cfg");
            n2 n2Var = this.f155113a;
            synchronized (n2Var) {
                m2.j("MicroMsg.ConfigFileStorage", "ConfigFileStorage reset ", null);
                File file = new File(n2Var.f183635a);
                if (file.exists()) {
                    file.delete();
                }
                n2Var.f183636b = new HashMap();
                if (n2Var.i()) {
                    r4 r4Var = n2Var.f183643i.f183697d;
                    if (r4Var != null) {
                        r4Var.d();
                    }
                    n2Var.f183643i.h(36);
                    n2Var.f183643i.j(36, null);
                }
            }
            this.f155115b = new HashMap();
            this.f155117c = new HashMap();
            this.f155119d = new HashSet();
            this.f155121e = new LinkedHashMap();
        }
        this.f155115b.size();
        this.f155117c.size();
        this.f155119d.size();
        this.f155121e.size();
        this.f155134l.alive();
    }

    public SecondCutShareSnsStruct A() {
        SnsMethodCalculate.markStartTimeMs("getSecondCutShareSnsStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        SecondCutShareSnsStruct secondCutShareSnsStruct = this.V;
        SnsMethodCalculate.markEndTimeMs("getSecondCutShareSnsStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        return secondCutShareSnsStruct;
    }

    public SnsUserBehaviourInfoStruct B() {
        SnsMethodCalculate.markStartTimeMs("getSnsAlbumBehaviourInfo", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        SnsUserBehaviourInfoStruct snsUserBehaviourInfoStruct = this.f155140r;
        SnsMethodCalculate.markEndTimeMs("getSnsAlbumBehaviourInfo", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        return snsUserBehaviourInfoStruct;
    }

    public SnsCoverActionStruct C() {
        SnsMethodCalculate.markStartTimeMs("getSnsCoverActionStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        SnsMethodCalculate.markEndTimeMs("getSnsCoverActionStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        return this.Y;
    }

    public SnsCoverPostStruct D() {
        SnsMethodCalculate.markStartTimeMs("getSnsCoverPostStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        SnsCoverPostStruct snsCoverPostStruct = this.W;
        SnsMethodCalculate.markEndTimeMs("getSnsCoverPostStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        return snsCoverPostStruct;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TimelineGroupUserBehaviorStruct E() {
        SnsMethodCalculate.markStartTimeMs("getTimelineGroupUserBehavior", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        SnsMethodCalculate.markStartTimeMs("enableNewLabelRangeControl", "com.tencent.mm.plugin.sns.ui.config.SnsLabelRangeConfig");
        int i16 = 0;
        int iR = j1.u().d().r(y2.USERINFO_SNS_GROUP_INT_SYNC, 0);
        if (iR == 0) {
            boolean z16 = qy3.a.f340925a;
            SnsMethodCalculate.markEndTimeMs("enableNewLabelRangeControl", "com.tencent.mm.plugin.sns.ui.config.SnsLabelRangeConfig");
            i16 = z16;
        } else if (iR != 2) {
            if (qy3.a.f340925a) {
                m2.j("MicroMsg.SnsLabelRangeConfig", "enableNewLabelRangeControl false", null);
                qy3.a.f340925a = false;
            }
            SnsMethodCalculate.markEndTimeMs("enableNewLabelRangeControl", "com.tencent.mm.plugin.sns.ui.config.SnsLabelRangeConfig");
        } else {
            i16 = 1;
            if (!qy3.a.f340925a) {
                m2.j("MicroMsg.SnsLabelRangeConfig", "enableNewLabelRangeControl true", null);
                qy3.a.f340925a = true;
            }
            SnsMethodCalculate.markEndTimeMs("enableNewLabelRangeControl", "com.tencent.mm.plugin.sns.ui.config.SnsLabelRangeConfig");
        }
        TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStruct = this.f155135m;
        timelineGroupUserBehaviorStruct.B = i16;
        SnsMethodCalculate.markEndTimeMs("getTimelineGroupUserBehavior", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        return timelineGroupUserBehaviorStruct;
    }

    public TimelineMissReadJumpBtnExposureStruct F() {
        SnsMethodCalculate.markStartTimeMs("getTimelineMissReadExposureStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        TimelineMissReadJumpBtnExposureStruct timelineMissReadJumpBtnExposureStruct = this.M;
        SnsMethodCalculate.markEndTimeMs("getTimelineMissReadExposureStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        return timelineMissReadJumpBtnExposureStruct;
    }

    public TimelineTrashReEditStruct G() {
        SnsMethodCalculate.markStartTimeMs("getTimelineReEditStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        TimelineTrashReEditStruct timelineTrashReEditStruct = this.N;
        SnsMethodCalculate.markEndTimeMs("getTimelineReEditStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        return timelineTrashReEditStruct;
    }

    public void H(String str) {
        SnsMethodCalculate.markStartTimeMs("increaseChatroomMemberClickSet", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        Map map = this.f155136n;
        Integer num = (Integer) ((HashMap) map).get(str);
        if (num == null) {
            ((HashMap) map).put(str, 1);
        } else {
            ((HashMap) map).put(str, Integer.valueOf(num.intValue() + 1));
        }
        SnsMethodCalculate.markEndTimeMs("increaseChatroomMemberClickSet", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public final String I(List list, String str) {
        SnsMethodCalculate.markStartTimeMs("listToString", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        StringBuilder sb6 = new StringBuilder();
        if (list != null && !list.isEmpty()) {
            for (int i16 = 0; i16 < list.size(); i16++) {
                Object obj = list.get(i16);
                if (obj != null) {
                    sb6.append(obj.toString());
                    sb6.append(str);
                }
            }
        }
        String string = sb6.toString();
        SnsMethodCalculate.markEndTimeMs("listToString", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        return string;
    }

    public final void J(int i16) {
        SnsMethodCalculate.markStartTimeMs("pureSnsUserBehaviorEvent", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        m2.j("MicroMsg.SnsReportHelper", "pureSnsUserBehaviorEvent action [%d]", Integer.valueOf(i16));
        SnsBehaviorNotifyFinderEvent snsBehaviorNotifyFinderEvent = new SnsBehaviorNotifyFinderEvent();
        snsBehaviorNotifyFinderEvent.f52142g.f213193a = i16;
        snsBehaviorNotifyFinderEvent.e();
        SnsMethodCalculate.markEndTimeMs("pureSnsUserBehaviorEvent", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public SnsAlbumFeedBehaviourStruct K(int i16, String str) {
        SnsMethodCalculate.markStartTimeMs("pushNewAlbumFeedStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        V();
        SnsAlbumFeedBehaviourStruct snsAlbumFeedBehaviourStruct = new SnsAlbumFeedBehaviourStruct();
        snsAlbumFeedBehaviourStruct.f57542t = i16;
        snsAlbumFeedBehaviourStruct.f57543u = snsAlbumFeedBehaviourStruct.b("albumSessionid", str, true);
        this.F.push(snsAlbumFeedBehaviourStruct);
        SnsMethodCalculate.markEndTimeMs("pushNewAlbumFeedStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        return snsAlbumFeedBehaviourStruct;
    }

    public void L(int i16, boolean z16, String str) {
        SnsMethodCalculate.markStartTimeMs("report26579ModifyShareScopeExpose", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        WCMomentsModifyShareScopeExposureReportStruct wCMomentsModifyShareScopeExposureReportStruct = new WCMomentsModifyShareScopeExposureReportStruct();
        wCMomentsModifyShareScopeExposureReportStruct.f59147d = i16;
        wCMomentsModifyShareScopeExposureReportStruct.f59149f = wCMomentsModifyShareScopeExposureReportStruct.b("feedid", str, true);
        wCMomentsModifyShareScopeExposureReportStruct.f59148e = z16 ? 1L : 0L;
        wCMomentsModifyShareScopeExposureReportStruct.k();
        SnsMethodCalculate.markEndTimeMs("report26579ModifyShareScopeExpose", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void M() {
        SnsMethodCalculate.markStartTimeMs("reportClickReEditStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        TimelineTrashReEditStruct timelineTrashReEditStruct = this.O;
        timelineTrashReEditStruct.f58371d = 2L;
        timelineTrashReEditStruct.k();
        this.O = new TimelineTrashReEditStruct();
        SnsMethodCalculate.markEndTimeMs("reportClickReEditStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void N(SnsInfo snsInfo, int i16, String str, int i17) {
        int i18;
        int i19;
        SnsMethodCalculate.markStartTimeMs("reportCommentDelete", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        if (snsInfo != null) {
            int i26 = x8.D0(snsInfo.getUserName(), w1.s()) ? x8.D0(str, w1.s()) ? 2 : 3 : 1;
            SnsObject snsObjectE = s5.e(snsInfo);
            if (snsObjectE != null) {
                i18 = snsObjectE.CommentCount;
                i19 = snsObjectE.LikeCount;
            } else {
                i18 = 0;
                i19 = 0;
            }
            SnsFeedOwnerDeleteCommentReportStruct snsFeedOwnerDeleteCommentReportStruct = new SnsFeedOwnerDeleteCommentReportStruct();
            snsFeedOwnerDeleteCommentReportStruct.f57648d = snsFeedOwnerDeleteCommentReportStruct.b("PublishId", x0.s0(snsInfo.field_snsId), true);
            snsFeedOwnerDeleteCommentReportStruct.f57650f = snsFeedOwnerDeleteCommentReportStruct.b("CommentId", String.valueOf(i16), true);
            snsFeedOwnerDeleteCommentReportStruct.f57651g = i26;
            snsFeedOwnerDeleteCommentReportStruct.f57649e = snsFeedOwnerDeleteCommentReportStruct.b("FriendUsername", str, true);
            snsFeedOwnerDeleteCommentReportStruct.f57654j = i17;
            snsFeedOwnerDeleteCommentReportStruct.f57652h = i19;
            snsFeedOwnerDeleteCommentReportStruct.f57653i = i18;
            snsFeedOwnerDeleteCommentReportStruct.k();
        }
        SnsMethodCalculate.markEndTimeMs("reportCommentDelete", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void O(int i16, String str, int i17, int i18, long j16, int i19) {
        SnsMethodCalculate.markStartTimeMs("reportSnsFinderEntrance", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        P(i16, str, i17, i18, j16, 0L, 0L, i19);
        SnsMethodCalculate.markEndTimeMs("reportSnsFinderEntrance", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void P(int i16, String str, int i17, int i18, long j16, long j17, long j18, int i19) {
        int iIntValue;
        String wording;
        SnsMethodCalculate.markStartTimeMs("reportSnsFinderEntrance", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        int i26 = 0;
        if (i19 == 2) {
            iIntValue = ((Integer) j1.u().d().m(y2.USERINFO_SNS_JUMP_FINDER_POST_EXPOSE_COUNT_INT_SYNC, 0)).intValue();
            wording = "";
        } else {
            iIntValue = ((Integer) j1.u().d().m(y2.USERINFO_SNS_FINDER_EXPOSE_COUNT_INT_SYNC, 0)).intValue();
            wording = str;
            i26 = i18;
        }
        i9 i9Var = (i9) bv4.n0.c(i9.class);
        String sessionID = f155111l0.P;
        ((a8) i9Var).getClass();
        kotlin.jvm.internal.o.g(sessionID, "sessionID");
        kotlin.jvm.internal.o.g(wording, "wording");
        if (i16 == 2) {
            e4.f230298b = sessionID;
        }
        FinderSnsPostStruct finderSnsPostStruct = new FinderSnsPostStruct();
        finderSnsPostStruct.f54998d = finderSnsPostStruct.b("SessinId", sessionID, true);
        finderSnsPostStruct.f54999e = i16;
        finderSnsPostStruct.f55000f = j16;
        finderSnsPostStruct.f55001g = i17;
        finderSnsPostStruct.f55003i = finderSnsPostStruct.b("FinderFeedId", ((f3) bv4.n0.c(f3.class)).sa(j18), true);
        finderSnsPostStruct.f55002h = finderSnsPostStruct.b("SnsFeedId", ((f3) bv4.n0.c(f3.class)).sa(j17), true);
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String strE = np2.c.e(context);
        finderSnsPostStruct.f55007m = i26;
        finderSnsPostStruct.f55008n = iIntValue;
        long j19 = 0;
        long j26 = x8.K0(strE) ? 0L : 1L;
        finderSnsPostStruct.f55004j = j26;
        if (j26 == 1 && (!cl2.e0.f24667a.j(strE, 1).isEmpty())) {
            j19 = 1;
        }
        finderSnsPostStruct.f55005k = j19;
        finderSnsPostStruct.f55006l = finderSnsPostStruct.b("Wording", wording, true);
        finderSnsPostStruct.f55009o = i19;
        finderSnsPostStruct.k();
        ((f3) bv4.n0.c(f3.class)).Dg(finderSnsPostStruct);
        SnsMethodCalculate.markEndTimeMs("reportSnsFinderEntrance", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void Q() {
        SnsMethodCalculate.markStartTimeMs("reportTimelineGroupUserBehavior", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStruct = this.f155135m;
        if (timelineGroupUserBehaviorStruct != null && timelineGroupUserBehaviorStruct.f58324n != -1) {
            Vibrator vibrator = x0.f331597a;
            SnsMethodCalculate.markStartTimeMs("getMediaEditPublishIds", "com.tencent.mm.plugin.sns.data.SnsUtil");
            String str = x0.f331601e;
            x0.f331601e = "";
            SnsMethodCalculate.markEndTimeMs("getMediaEditPublishIds", "com.tencent.mm.plugin.sns.data.SnsUtil");
            timelineGroupUserBehaviorStruct.A = timelineGroupUserBehaviorStruct.b("MediaEditedPublishIds", str, true);
            StringBuilder sb6 = new StringBuilder();
            StringBuilder sb7 = new StringBuilder();
            HashMap map = (HashMap) this.f155136n;
            for (Map.Entry entry : map.entrySet()) {
                sb6.append((String) entry.getKey());
                sb6.append("|");
                sb7.append(entry.getValue());
                sb7.append("|");
            }
            int iLastIndexOf = sb6.lastIndexOf("|");
            int iLastIndexOf2 = sb7.lastIndexOf("|");
            if (iLastIndexOf != -1) {
                TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStruct2 = this.f155135m;
                timelineGroupUserBehaviorStruct2.f58326p = timelineGroupUserBehaviorStruct2.b("ChatroomMemClickList", sb6.substring(0, iLastIndexOf), true);
            }
            if (iLastIndexOf2 != -1) {
                TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStruct3 = this.f155135m;
                timelineGroupUserBehaviorStruct3.f58336z = timelineGroupUserBehaviorStruct3.b("ChatroomMemClickNumList", sb7.substring(0, iLastIndexOf2), true);
            }
            this.f155135m.k();
            this.f155135m = new TimelineGroupUserBehaviorStruct();
            map.clear();
            ((HashMap) this.f155137o).clear();
        }
        SnsMethodCalculate.markEndTimeMs("reportTimelineGroupUserBehavior", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void R(String str, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("reportWechatWorkBlackPermiss", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        WechatWorkSnsStruct wechatWorkSnsStruct = new WechatWorkSnsStruct();
        wechatWorkSnsStruct.f60075f = wechatWorkSnsStruct.b("OpenimUsername", str, true);
        wechatWorkSnsStruct.f60073d = i16;
        wechatWorkSnsStruct.f60074e = i17;
        wechatWorkSnsStruct.k();
        SnsMethodCalculate.markEndTimeMs("reportWechatWorkBlackPermiss", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void S() {
        SnsMethodCalculate.markStartTimeMs("reportWsFoldDetail", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        StringBuilder sb6 = new StringBuilder();
        List list = this.f155116b0;
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            sb6.append(x0.s0(((Long) it.next()).longValue()));
            sb6.append("#");
        }
        SnsTimelineWeiShangeFoldBrowseStruct snsTimelineWeiShangeFoldBrowseStruct = this.f155114a0;
        snsTimelineWeiShangeFoldBrowseStruct.f57813j = snsTimelineWeiShangeFoldBrowseStruct.b("BrowseFeedList", sb6.toString(), true);
        this.f155114a0.f57811h = ((ArrayList) list).size();
        SnsTimelineWeiShangeFoldBrowseStruct snsTimelineWeiShangeFoldBrowseStruct2 = this.f155114a0;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        snsTimelineWeiShangeFoldBrowseStruct2.f57807d = snsTimelineWeiShangeFoldBrowseStruct2.b("SessionId", ay1.c.g().d(), true);
        this.f155114a0.f57814k = System.currentTimeMillis() - this.f155118c0;
        this.f155114a0.f57817n = fz3.d.f234378a.v() ? 2L : 1L;
        m2.j("MicroMsg.SnsReportHelper", "setBrowseFeedList:%s FeedList:%s", sb6, this.f155114a0.f57812i);
        this.f155114a0.k();
        this.f155114a0 = new SnsTimelineWeiShangeFoldBrowseStruct();
        ((ArrayList) list).clear();
        this.f155118c0 = 0L;
        SnsMethodCalculate.markEndTimeMs("reportWsFoldDetail", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void T(int i16) {
        SnsMethodCalculate.markStartTimeMs("reportWsFoldExpose", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        Map map = this.Z;
        for (SnsTimelineWeiShangeFoldExposeStruct snsTimelineWeiShangeFoldExposeStruct : ((ConcurrentHashMap) map).values()) {
            if (snsTimelineWeiShangeFoldExposeStruct != null) {
                snsTimelineWeiShangeFoldExposeStruct.f57824j = i16;
                snsTimelineWeiShangeFoldExposeStruct.k();
            }
        }
        ((ConcurrentHashMap) map).clear();
        SnsMethodCalculate.markEndTimeMs("reportWsFoldExpose", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void U() {
        SnsMethodCalculate.markStartTimeMs("resetAlbumBehaviourRpt", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        ((ArrayList) this.f155141s).clear();
        ((ArrayList) this.f155142t).clear();
        ((ArrayList) this.f155143u).clear();
        ((ArrayList) this.f155144v).clear();
        ((ArrayList) this.f155145w).clear();
        ((ArrayList) this.f155146x).clear();
        ((ArrayList) this.f155147y).clear();
        this.f155148z = 0L;
        this.A = 0L;
        this.B = 0L;
        this.C = 0L;
        this.D = 0L;
        this.E = 0L;
        SnsMethodCalculate.markEndTimeMs("resetAlbumBehaviourRpt", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void V() {
        SnsMethodCalculate.markStartTimeMs("resetFeedBehaviourRpt", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        ((ArrayList) this.G).clear();
        ((ArrayList) this.H).clear();
        this.I = 0L;
        this.K = 0L;
        this.f155112J = 0L;
        this.L = 0L;
        SnsMethodCalculate.markEndTimeMs("resetFeedBehaviourRpt", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public final void W() {
        SnsMethodCalculate.markStartTimeMs("resetXExptControl", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        this.f155123f = 100;
        m2.j("MicroMsg.SnsReportHelper", "resetXExptControl maxFeedIdForCgiRecord[%d]", 100);
        SnsMethodCalculate.markEndTimeMs("resetXExptControl", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public SnsAlbumFeedBehaviourStruct X() {
        SnsMethodCalculate.markStartTimeMs("safeGetLastSnsAlbumFeedBehaviourStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        SnsAlbumFeedBehaviourStruct snsAlbumFeedBehaviourStruct = (SnsAlbumFeedBehaviourStruct) this.F.peekLast();
        if (snsAlbumFeedBehaviourStruct == null) {
            snsAlbumFeedBehaviourStruct = new SnsAlbumFeedBehaviourStruct();
        }
        SnsMethodCalculate.markEndTimeMs("safeGetLastSnsAlbumFeedBehaviourStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        return snsAlbumFeedBehaviourStruct;
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x00cd A[LOOP:1: B:99:0x00cd->B:109:0x00f8, LOOP_START, PHI: r10
  0x00cd: PHI (r10v1 int) = (r10v0 int), (r10v2 int) binds: [B:98:0x00cb, B:109:0x00f8] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Y(android.view.View r14, com.tencent.mm.plugin.sns.ui.vs r15, java.lang.String r16, java.lang.String r17, int r18, int r19, boolean r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.statistics.l0.Y(android.view.View, com.tencent.mm.plugin.sns.ui.vs, java.lang.String, java.lang.String, int, int, boolean, int, int):void");
    }

    public void Z(List list) {
        SnsMethodCalculate.markStartTimeMs("updateLastVisibleReport", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        if (list != null && !list.isEmpty() && this.f155135m != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jx3.w wVar = (jx3.w) it.next();
                int i16 = wVar.f284576e;
                if (i16 == 0) {
                    arrayList2.add(wVar.f284575d);
                } else if (i16 == 1) {
                    arrayList3.add(wVar.f284575d);
                } else if (i16 == 2) {
                    arrayList.add(wVar.f284575d);
                }
            }
            if (arrayList3.size() > 0) {
                StringBuilder sb6 = new StringBuilder();
                Iterator it5 = arrayList3.iterator();
                while (it5.hasNext()) {
                    String str = (String) it5.next();
                    String strE = ((kz2.b) lz2.a.a()).e(str);
                    if (x8.K0(strE)) {
                        strE = str;
                    }
                    List listJ = ((kz2.b) lz2.a.a()).j(strE);
                    if (listJ == null || listJ.size() == 0) {
                        m2.e("MicroMsg.SnsReportHelper", "[updateLastVisibleReport] label empty, id:%s, name:%s", strE, str);
                    } else {
                        sb6.append(str);
                        sb6.append("|");
                        sb6.append(listJ.size());
                        sb6.append(";");
                    }
                }
                this.f155135m.f58322l = arrayList3.size();
                TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStruct = this.f155135m;
                timelineGroupUserBehaviorStruct.f58323m = timelineGroupUserBehaviorStruct.b("LatestTimelinePsotSettingLabelList", sb6.toString(), true);
            }
            if (arrayList.size() > 0) {
                StringBuilder sb7 = new StringBuilder();
                Iterator it6 = arrayList.iterator();
                while (it6.hasNext()) {
                    String str2 = (String) it6.next();
                    ArrayList arrayList4 = new ArrayList();
                    ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).getClass();
                    List<String> listN = s1.n(str2);
                    if (listN != null) {
                        for (String str3 : listN) {
                            if (b2.H(str3)) {
                                arrayList4.add(str3);
                            }
                        }
                        sb7.append(str2);
                        sb7.append("|");
                        sb7.append(arrayList4.size());
                        sb7.append(";");
                    }
                }
                this.f155135m.f58318h = arrayList.size();
                TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStruct2 = this.f155135m;
                timelineGroupUserBehaviorStruct2.f58319i = timelineGroupUserBehaviorStruct2.b("LatestTimelinePsotSettingGroupList", sb7.toString(), true);
            }
            this.f155135m.f58320j = arrayList2.size();
            TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStruct3 = this.f155135m;
            timelineGroupUserBehaviorStruct3.f58321k = timelineGroupUserBehaviorStruct3.b("LatestTimelinePsotSettingUinList", x8.c1(arrayList2, "|"), true);
        }
        SnsMethodCalculate.markEndTimeMs("updateLastVisibleReport", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void a(com.tencent.mm.plugin.sns.storage.n2 n2Var, sy5 sy5Var, String str) {
        SnsMethodCalculate.markStartTimeMs("addWsFoldExposeStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        if (n2Var != null && sy5Var != null) {
            SnsTimelineWeiShangeFoldExposeStruct snsTimelineWeiShangeFoldExposeStruct = new SnsTimelineWeiShangeFoldExposeStruct();
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            snsTimelineWeiShangeFoldExposeStruct.f57818d = snsTimelineWeiShangeFoldExposeStruct.b("SessionId", ay1.c.g().d(), true);
            snsTimelineWeiShangeFoldExposeStruct.f57819e = snsTimelineWeiShangeFoldExposeStruct.b("FoldedBlockId", x0.s0(n2Var.field_groupId), true);
            snsTimelineWeiShangeFoldExposeStruct.f57822h = 2;
            snsTimelineWeiShangeFoldExposeStruct.f57823i = 2;
            snsTimelineWeiShangeFoldExposeStruct.f57820f = snsTimelineWeiShangeFoldExposeStruct.b("UserName", str, true);
            snsTimelineWeiShangeFoldExposeStruct.f57826l = fz3.d.f234378a.v() ? 2L : 1L;
            if (sy5Var.f410291d != null) {
                snsTimelineWeiShangeFoldExposeStruct.f57821g = r8.size();
            }
            ((ConcurrentHashMap) this.Z).put(Long.valueOf(n2Var.field_groupId), snsTimelineWeiShangeFoldExposeStruct);
        }
        SnsMethodCalculate.markEndTimeMs("addWsFoldExposeStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void a0(List list) {
        TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStruct;
        SnsMethodCalculate.markStartTimeMs("updateSelectedContactReport", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        if (list != null && !list.isEmpty() && (timelineGroupUserBehaviorStruct = this.f155135m) != null) {
            timelineGroupUserBehaviorStruct.f58330t = list.size();
            TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStruct2 = this.f155135m;
            timelineGroupUserBehaviorStruct2.f58331u = timelineGroupUserBehaviorStruct2.b("SelectedUINList", x8.c1(list, "|"), true);
        }
        SnsMethodCalculate.markEndTimeMs("updateSelectedContactReport", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void b(SnsInfo snsInfo, int i16) {
        SnsMethodCalculate.markStartTimeMs("browseDetailMedia", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        if (snsInfo != null) {
            String str = x0.s0(snsInfo.field_snsId) + "_" + i16;
            List list = this.f155147y;
            if (!((ArrayList) list).contains(str)) {
                ((ArrayList) list).add(str);
            }
        }
        SnsMethodCalculate.markEndTimeMs("browseDetailMedia", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void b0(int i16) {
        SnsMethodCalculate.markStartTimeMs("updateTimelinePostPrivaceSetting", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStruct = this.f155135m;
        if (timelineGroupUserBehaviorStruct != null) {
            if (i16 == 0) {
                timelineGroupUserBehaviorStruct.f58324n = 1;
            } else if (i16 == 1) {
                timelineGroupUserBehaviorStruct.f58324n = 2;
            } else if (i16 == 2) {
                timelineGroupUserBehaviorStruct.f58324n = 3;
            } else if (i16 == 3) {
                timelineGroupUserBehaviorStruct.f58324n = 4;
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateTimelinePostPrivaceSetting", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void c(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("clickFeed", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        if (snsInfo != null) {
            String strS0 = x0.s0(snsInfo.field_snsId);
            List list = this.f155143u;
            if (!((ArrayList) list).contains(strS0)) {
                ((ArrayList) list).add(strS0);
            }
        }
        SnsMethodCalculate.markEndTimeMs("clickFeed", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void c0(long j16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("updateWsFoldClick", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        SnsTimelineWeiShangeFoldExposeStruct snsTimelineWeiShangeFoldExposeStruct = (SnsTimelineWeiShangeFoldExposeStruct) ((ConcurrentHashMap) this.Z).get(Long.valueOf(j16));
        if (snsTimelineWeiShangeFoldExposeStruct != null) {
            if (z16) {
                snsTimelineWeiShangeFoldExposeStruct.f57823i = 1;
            } else {
                snsTimelineWeiShangeFoldExposeStruct.f57823i = 2;
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateWsFoldClick", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void d() {
        SnsMethodCalculate.markStartTimeMs("doReportFinderShareMoment", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        this.T.k();
        this.T = new FinderShareMomentReportStruct();
        SnsMethodCalculate.markEndTimeMs("doReportFinderShareMoment", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void d0(long j16, boolean z16, int i16) {
        SnsMethodCalculate.markStartTimeMs("updateWsFoldExpose", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        SnsTimelineWeiShangeFoldExposeStruct snsTimelineWeiShangeFoldExposeStruct = (SnsTimelineWeiShangeFoldExposeStruct) ((ConcurrentHashMap) this.Z).get(Long.valueOf(j16));
        if (snsTimelineWeiShangeFoldExposeStruct != null) {
            if (z16) {
                snsTimelineWeiShangeFoldExposeStruct.f57822h = 1;
                snsTimelineWeiShangeFoldExposeStruct.f57825k = i16 + 1;
            } else {
                snsTimelineWeiShangeFoldExposeStruct.f57822h = 2;
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateWsFoldExpose", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void e(String str, int i16, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("doReportMaasTemplate", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        SecondCutSmallTailStruct secondCutSmallTailStruct = new SecondCutSmallTailStruct();
        secondCutSmallTailStruct.f57256d = secondCutSmallTailStruct.b("Publishid", str, true);
        secondCutSmallTailStruct.f57257e = i16;
        secondCutSmallTailStruct.f57259g = 1;
        secondCutSmallTailStruct.f57260h = secondCutSmallTailStruct.b("EgID", str2, true);
        secondCutSmallTailStruct.f57261i = secondCutSmallTailStruct.b("MusicID", str3, true);
        secondCutSmallTailStruct.f57258f = kk3.c.f290903a.b(a3.f181960a, "com.tencent.phoenix", "A24DC0755072F64C480DC06DCD3412BF") ? 1 : 2;
        secondCutSmallTailStruct.k();
        SnsMethodCalculate.markEndTimeMs("doReportMaasTemplate", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void e0(long j16) {
        SnsMethodCalculate.markStartTimeMs("wsFoldExposeItem", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        List list = this.f155116b0;
        if (!((ArrayList) list).contains(Long.valueOf(j16))) {
            ((ArrayList) list).add(Long.valueOf(j16));
        }
        SnsMethodCalculate.markEndTimeMs("wsFoldExposeItem", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void f() {
        SnsMethodCalculate.markStartTimeMs("doReportSecondCutShareMoment", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        this.V.k();
        this.V = new SecondCutShareSnsStruct();
        SnsMethodCalculate.markEndTimeMs("doReportSecondCutShareMoment", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void g(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("doReportSecondCutSmallTail", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        SecondCutSmallTailStruct secondCutSmallTailStruct = new SecondCutSmallTailStruct();
        secondCutSmallTailStruct.f57256d = secondCutSmallTailStruct.b("Publishid", str, true);
        secondCutSmallTailStruct.f57257e = i16;
        secondCutSmallTailStruct.f57259g = 2;
        secondCutSmallTailStruct.f57258f = kk3.c.f290903a.b(a3.f181960a, "com.tencent.phoenix", "A24DC0755072F64C480DC06DCD3412BF") ? 1 : 2;
        secondCutSmallTailStruct.k();
        SnsMethodCalculate.markEndTimeMs("doReportSecondCutSmallTail", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void h(int i16) {
        SnsMethodCalculate.markStartTimeMs("doReportSnsCoverActionStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        if (!jw3.a.f284448a.b()) {
            SnsMethodCalculate.markEndTimeMs("doReportSnsCoverActionStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            return;
        }
        SnsCoverActionStruct snsCoverActionStruct = this.Y;
        int i17 = snsCoverActionStruct.f57591e;
        if (i17 == 1 || i17 == 2) {
            snsCoverActionStruct.f57594h = snsCoverActionStruct.b("FinderFeedID", "", true);
        }
        snsCoverActionStruct.f57593g = i16;
        snsCoverActionStruct.k();
        SnsMethodCalculate.markEndTimeMs("doReportSnsCoverActionStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void i() {
        SnsMethodCalculate.markStartTimeMs("doReportSnsCoverPostStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        if (!jw3.a.f284448a.b()) {
            SnsMethodCalculate.markEndTimeMs("doReportSnsCoverPostStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            return;
        }
        SnsCoverPostStruct snsCoverPostStruct = this.W;
        int i16 = snsCoverPostStruct.f57595d;
        if (i16 == 0) {
            m2.e("MicroMsg.SnsReportHelper", "error source", null);
            this.W = new SnsCoverPostStruct();
            SnsMethodCalculate.markEndTimeMs("doReportSnsCoverPostStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            return;
        }
        if (i16 == 1 || i16 == 2 || i16 == 8) {
            snsCoverPostStruct.f57598g = snsCoverPostStruct.b("FinderFeedID", "", true);
        }
        this.W.k();
        this.W = new SnsCoverPostStruct();
        SnsMethodCalculate.markEndTimeMs("doReportSnsCoverPostStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void j() {
        SnsMethodCalculate.markStartTimeMs("doSnsAlbumFeedBehaviourReport", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        SnsAlbumFeedBehaviourStruct snsAlbumFeedBehaviourStructX = X();
        snsAlbumFeedBehaviourStructX.f57534l = ((ArrayList) this.G).size();
        snsAlbumFeedBehaviourStructX.f57535m = ((ArrayList) this.H).size();
        snsAlbumFeedBehaviourStructX.f57536n = this.L;
        snsAlbumFeedBehaviourStructX.f57537o = this.f155112J;
        snsAlbumFeedBehaviourStructX.n();
        snsAlbumFeedBehaviourStructX.k();
        try {
            this.F.removeLast();
        } catch (Exception e16) {
            m2.s("MicroMsg.SnsReportHelper", "doSnsAlbumFeedBehaviourReport remove err: %s", e16.getMessage());
        }
        V();
        SnsMethodCalculate.markEndTimeMs("doSnsAlbumFeedBehaviourReport", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void k() {
        SnsMethodCalculate.markStartTimeMs("enterTimeLine", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        if (this.f155133k == 0) {
            SnsMethodCalculate.markEndTimeMs("enterTimeLine", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            return;
        }
        if (this.f155115b.isEmpty()) {
            this.f155113a.h(2, x8.i1());
            this.f155117c.clear();
        }
        m2.j("MicroMsg.SnsReportHelper", "enterTimeLine exposureFeedSize %d", Integer.valueOf(this.f155115b.size()));
        SnsMethodCalculate.markStartTimeMs("pushEnterSnsTimeLineEvent", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        vz.e eVar = (vz.e) bv4.n0.c(vz.e.class);
        jy1.e eVar2 = this.f155132j0;
        ((uz.e) eVar).getClass();
        jy1.n nVar = jy1.n.f284653a;
        if (eVar2 != null) {
            ArrayList arrayList = jy1.n.f284654b;
            if (!arrayList.contains(eVar2)) {
                arrayList.add(eVar2);
            }
        }
        J(1);
        ((t0) t0.f344539d).q(new h0(this), "sns_feed_expose_tag");
        SnsMethodCalculate.markEndTimeMs("pushEnterSnsTimeLineEvent", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        SnsMethodCalculate.markEndTimeMs("enterTimeLine", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void l(List list, long j16, String str) {
        SnsMethodCalculate.markStartTimeMs("enterWsFoldDetail", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        this.f155118c0 = System.currentTimeMillis();
        StringBuilder sb6 = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sb6.append(x0.s0(((Long) it.next()).longValue()));
            sb6.append("#");
        }
        SnsTimelineWeiShangeFoldBrowseStruct snsTimelineWeiShangeFoldBrowseStruct = this.f155114a0;
        snsTimelineWeiShangeFoldBrowseStruct.f57812i = snsTimelineWeiShangeFoldBrowseStruct.b("FeedList", sb6.toString(), true);
        this.f155114a0.f57810g = list.size();
        SnsTimelineWeiShangeFoldBrowseStruct snsTimelineWeiShangeFoldBrowseStruct2 = this.f155114a0;
        snsTimelineWeiShangeFoldBrowseStruct2.f57808e = snsTimelineWeiShangeFoldBrowseStruct2.b("FoldedBlockId", x0.s0(j16), true);
        SnsTimelineWeiShangeFoldBrowseStruct snsTimelineWeiShangeFoldBrowseStruct3 = this.f155114a0;
        snsTimelineWeiShangeFoldBrowseStruct3.f57808e = snsTimelineWeiShangeFoldBrowseStruct3.b("FoldedBlockId", x0.s0(j16), true);
        SnsTimelineWeiShangeFoldBrowseStruct snsTimelineWeiShangeFoldBrowseStruct4 = this.f155114a0;
        snsTimelineWeiShangeFoldBrowseStruct4.f57809f = snsTimelineWeiShangeFoldBrowseStruct4.b("UserName", str, true);
        SnsMethodCalculate.markEndTimeMs("enterWsFoldDetail", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void m() {
        SnsMethodCalculate.markStartTimeMs("exitTimeline", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        if (this.f155133k == 0) {
            SnsMethodCalculate.markEndTimeMs("exitTimeline", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            return;
        }
        try {
            int i16 = 0;
            int i17 = 1;
            m2.j("MicroMsg.SnsReportHelper", "exitTimeline exposureFeedSize %d, exposureAppIdSize %d", Integer.valueOf(this.f155115b.size()), Integer.valueOf(this.f155117c.size()));
            long jD = this.f155113a.d(2, 0L);
            if (this.f155115b.isEmpty() || (this.f155115b.size() <= this.f155129i && x8.H1(jD) <= this.f155131j)) {
                this.f155113a.f(3, this.f155115b);
                this.f155113a.f(4, this.f155117c);
                this.f155113a.f(5, this.f155119d);
            } else {
                StringBuffer stringBuffer = new StringBuffer();
                int i18 = 0;
                int i19 = 0;
                for (String str : this.f155115b.keySet()) {
                    String str2 = (String) this.f155117c.get(str);
                    if (x8.K0(str2)) {
                        str2 = "";
                    } else {
                        i18 = i17;
                    }
                    stringBuffer.append(str + "#" + this.f155115b.get(str) + "#" + str2 + "#" + (this.f155119d.contains(str) ? i17 : i16) + "|");
                    i19++;
                    i16 = 0;
                    i17 = 1;
                }
                stringBuffer.append("," + jD + "," + x8.i1() + ",1," + i18 + "," + i19 + ",1");
                com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(13226, stringBuffer.toString());
                this.f155113a.f(3, null);
                this.f155113a.f(4, null);
                this.f155113a.f(5, null);
                this.f155115b.clear();
                this.f155117c.clear();
                this.f155119d.clear();
                this.f155113a.h(2, x8.i1());
            }
        } catch (ClassCastException e16) {
            m2.e("MicroMsg.SnsReportHelper", "exitTimeline ClassCastException e : [%s]", e16);
        } catch (Exception e17) {
            m2.e("MicroMsg.SnsReportHelper", "exitTimeline Exception e : [%s]", e17);
        }
        synchronized (this) {
            SnsMethodCalculate.markStartTimeMs("saveExposureFeedIdForCgi", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            if (this.f155123f <= 0) {
                SnsMethodCalculate.markEndTimeMs("saveExposureFeedIdForCgi", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            } else {
                ot4.d.b(new e0(this, (LinkedHashMap) this.f155121e.clone()), "save_exposure_feed");
                SnsMethodCalculate.markEndTimeMs("saveExposureFeedIdForCgi", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            }
        }
        SnsMethodCalculate.markStartTimeMs("pushExitSnsTimeLineEvent", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        vz.e eVar = (vz.e) bv4.n0.c(vz.e.class);
        jy1.e eVar2 = this.f155132j0;
        ((uz.e) eVar).getClass();
        jy1.n.f284656d = -1;
        jy1.n.f284657e = -1;
        jy1.n.f284655c.clear();
        if (eVar2 != null) {
            jy1.n.f284654b.remove(eVar2);
        }
        J(2);
        ((t0) t0.f344539d).q(new i0(this), "sns_feed_expose_tag");
        SnsMethodCalculate.markEndTimeMs("pushExitSnsTimeLineEvent", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        SnsMethodCalculate.markEndTimeMs("exitTimeline", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void n(String str) {
        k0 k0Var;
        SnsLikeCollapseStruct snsLikeCollapseStruct;
        SnsMethodCalculate.markStartTimeMs("exposeSnsLikeClickComment", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        if (str != null && (k0Var = (k0) ((HashMap) this.f155138p).get(str)) != null && (snsLikeCollapseStruct = k0Var.f155109b) != null) {
            snsLikeCollapseStruct.f57683n = 1L;
        }
        SnsMethodCalculate.markEndTimeMs("exposeSnsLikeClickComment", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void o(String str, boolean z16) {
        k0 k0Var;
        SnsLikeCollapseStruct snsLikeCollapseStruct;
        SnsMethodCalculate.markStartTimeMs("exposeSnsLikeClickLike", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        if (str != null && (k0Var = (k0) ((HashMap) this.f155138p).get(str)) != null && (snsLikeCollapseStruct = k0Var.f155109b) != null) {
            if (z16) {
                snsLikeCollapseStruct.f57682m = 1L;
            } else {
                snsLikeCollapseStruct.f57682m = 3L;
            }
        }
        SnsMethodCalculate.markEndTimeMs("exposeSnsLikeClickLike", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void p(String str, boolean z16) {
        k0 k0Var;
        SnsLikeCollapseStruct snsLikeCollapseStruct;
        SnsMethodCalculate.markStartTimeMs("exposeSnsLikeClickOpt", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        if (str != null && (k0Var = (k0) ((HashMap) this.f155138p).get(str)) != null && (snsLikeCollapseStruct = k0Var.f155109b) != null) {
            if (z16) {
                snsLikeCollapseStruct.f57685p = 1L;
            } else {
                snsLikeCollapseStruct.f57693x = 1L;
            }
        }
        SnsMethodCalculate.markEndTimeMs("exposeSnsLikeClickOpt", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void q(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("exposure", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        if (this.f155133k == 0) {
            SnsMethodCalculate.markEndTimeMs("exposure", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            return;
        }
        HashMap map = this.f155115b;
        map.put(str, Integer.valueOf(map.containsKey(str) ? 1 + ((Integer) map.get(str)).intValue() : 1));
        if (z16) {
            this.f155119d.add(str);
        }
        SnsMethodCalculate.markEndTimeMs("exposure", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void r(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("exposureAppId", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        if (this.f155133k == 0 || x8.K0(str) || x8.K0(str2)) {
            SnsMethodCalculate.markEndTimeMs("exposureAppId", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        } else {
            this.f155117c.put(str, str2);
            SnsMethodCalculate.markEndTimeMs("exposureAppId", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        }
    }

    public synchronized void s(long j16) {
        SnsMethodCalculate.markStartTimeMs("exposureFeedId", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        if (this.f155123f > 0) {
            this.f155121e.put(Long.valueOf(j16), f155110k0);
        }
        SnsMethodCalculate.markEndTimeMs("exposureFeedId", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void t(SnsInfo snsInfo, int i16) {
        SnsMethodCalculate.markStartTimeMs("feedBrowseDetailMedia", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        if (snsInfo != null) {
            String str = x0.s0(snsInfo.field_snsId) + "_" + i16;
            List list = this.G;
            if (!((ArrayList) list).contains(str)) {
                ((ArrayList) list).add(str);
            }
        }
        SnsMethodCalculate.markEndTimeMs("feedBrowseDetailMedia", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void u() {
        SnsMethodCalculate.markStartTimeMs("feedGalleryPageStart", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        this.I = System.currentTimeMillis();
        SnsMethodCalculate.markEndTimeMs("feedGalleryPageStart", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public void v() {
        SnsMethodCalculate.markStartTimeMs("feedGalleryPageStop", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        if (this.I != 0) {
            this.f155112J += System.currentTimeMillis() - this.I;
            this.I = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("feedGalleryPageStop", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
    }

    public TimelineTrashReEditStruct w() {
        SnsMethodCalculate.markStartTimeMs("getClickTimelineReEditStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        TimelineTrashReEditStruct timelineTrashReEditStruct = this.O;
        SnsMethodCalculate.markEndTimeMs("getClickTimelineReEditStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        return timelineTrashReEditStruct;
    }

    public FinderShareMomentReportStruct x() {
        SnsMethodCalculate.markStartTimeMs("getFinderShareMomentReportStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        FinderShareMomentReportStruct finderShareMomentReportStruct = this.T;
        SnsMethodCalculate.markEndTimeMs("getFinderShareMomentReportStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        return finderShareMomentReportStruct;
    }

    public synchronized LinkedList y() {
        SnsMethodCalculate.markStartTimeMs("getRealExposureForCgi", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f155121e.clone();
        if (linkedHashMap.size() > 0 && this.f155123f > 0) {
            LinkedList linkedList = new LinkedList();
            Iterator it = linkedHashMap.keySet().iterator();
            int i16 = 0;
            while (it.hasNext()) {
                linkedList.addFirst((Long) it.next());
                i16++;
                if (i16 > this.f155123f) {
                    linkedList.removeLast();
                }
            }
            SnsMethodCalculate.markEndTimeMs("getRealExposureForCgi", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            return linkedList;
        }
        SnsMethodCalculate.markEndTimeMs("getRealExposureForCgi", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        return null;
    }

    public Set z(int i16) {
        SnsMethodCalculate.markStartTimeMs("getSearchLabelCntOfDynaLabelByVisibleState", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        Map map = this.f155137o;
        if (((HashMap) map).get(Integer.valueOf(i16)) == null) {
            ((HashMap) map).put(Integer.valueOf(i16), new HashSet());
        }
        Set set = (Set) ((HashMap) map).get(Integer.valueOf(i16));
        SnsMethodCalculate.markEndTimeMs("getSearchLabelCntOfDynaLabelByVisibleState", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        return set;
    }
}
