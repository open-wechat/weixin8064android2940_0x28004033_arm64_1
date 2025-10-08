package qb2;

import android.content.Context;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.autogen.mmdata.rpt.FinderAudienceActionLogStruct;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.ui.MMActivity;
import java.net.URLEncoder;
import java.util.LinkedList;
import wq4.al2;
import wq4.jp1;
import wq4.le2;
import wq4.se2;
import wq4.v61;
import wq4.zd2;
import x52.nl;

/* loaded from: classes3.dex */
public final class x5 {

    /* renamed from: a, reason: collision with root package name */
    public static final x5 f335102a = new x5();

    /* renamed from: b, reason: collision with root package name */
    public static Runnable f335103b;

    /* renamed from: c, reason: collision with root package name */
    public static final int f335104c;

    /* renamed from: d, reason: collision with root package name */
    public static final com.tencent.mm.sdk.platformtools.e4 f335105d;

    /* renamed from: e, reason: collision with root package name */
    public static final oh5.g f335106e;

    /* renamed from: f, reason: collision with root package name */
    public static long f335107f;

    /* renamed from: g, reason: collision with root package name */
    public static FinderObject f335108g;

    /* renamed from: h, reason: collision with root package name */
    public static v61 f335109h;

    /* renamed from: i, reason: collision with root package name */
    public static byte[] f335110i;

    /* renamed from: j, reason: collision with root package name */
    public static long f335111j;

    static {
        nl nlVar = nl.f420402a;
        f335104c = ((Number) ((o32.g) ((oh5.n) nl.K2).getValue()).p()).intValue();
        f335105d = new com.tencent.mm.sdk.platformtools.e4("FinderLiveFeedFlowReporter::Timer", (com.tencent.mm.sdk.platformtools.d4) new w5(), false);
        f335106e = oh5.h.a(r5.f334859d);
    }

    public final boolean a(Context context) {
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        boolean z16 = true;
        if (mMActivity != null && !mMActivity.isStopped() && !mMActivity.isFinishing()) {
            z16 = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFeedFlowReporter", "[checkIfBackground] isBackGround = " + z16, null);
        return z16;
    }

    public final void b(Context context, FinderObject finderObject, v61 v61Var, al2 al2Var, long j16, boolean z16, byte[] bArr) {
        byte[] bArrG;
        if (a(context) && !z16) {
            e(context, finderObject, al2Var, true);
            return;
        }
        if (bArr == null) {
            com.tencent.mm.protobuf.g byteString = v61Var.getByteString(1);
            bArrG = byteString != null ? byteString.g() : null;
        } else {
            bArrG = bArr;
        }
        StringBuilder sb6 = new StringBuilder("[getLiveMsg]\uff0c liveid = ");
        jp1 jp1Var = (jp1) v61Var.getCustom(3);
        sb6.append(jp1Var != null ? jp1Var.getLong(0) : -1L);
        sb6.append(", offLine = ");
        sb6.append(z16);
        sb6.append(", delay = ");
        sb6.append(j16);
        sb6.append(", usingCookie = ");
        byte[] bArr2 = bArrG == null ? new byte[0] : bArrG;
        sb6.append(new com.tencent.mm.protobuf.g(bArr2, 0, bArr2.length).i());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFeedFlowReporter", sb6.toString(), null);
        if (ah0.v.y(v61Var.getInteger(47), 32)) {
            ((com.tencent.mm.sdk.platformtools.q3) ((oh5.n) f335106e).getValue()).postDelayed(new p5(context, z16, finderObject, al2Var, v61Var, bArrG), j16);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFeedFlowReporter", "svr said not need getMsg", null);
        }
    }

    public final void c(Context context, FinderObject finderObject, al2 al2Var) {
        String str;
        k4 k4Var;
        jp1 liveInfo = finderObject.getLiveInfo();
        if (liveInfo == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFeedFlowReporter", "[jonLiveInternal]\uff0c liveid = " + liveInfo.getLong(0), null);
        long j16 = liveInfo.getLong(0);
        String strE = np2.c.e(context);
        long id6 = finderObject.getId();
        String objectNonceId = finderObject.getObjectNonceId();
        String sessionBuffer = finderObject.getSessionBuffer();
        nc ncVar = nc.f334681a;
        ei0.v0 v0Var = nc.f334685c;
        String str2 = v0Var != null ? v0Var.Y : null;
        xd2.n nVar = nc.D;
        if (nVar == null || (k4Var = nVar.f422710f) == null || (str = k4Var.f334558x) == null) {
            str = "";
        }
        new rb2.w(j16, null, strE, id6, 2, objectNonceId, sessionBuffer, null, 0, al2Var, 3, null, str2, str, 0, null, null, 0L, 0, null, null, null, false, 8374656, null).j().K(new s5(liveInfo, finderObject, context, al2Var));
    }

    public final void d(v61 v61Var, FinderObject finderObject) {
        String description;
        jp1 jp1Var;
        le2 le2Var;
        se2 se2Var;
        jp1 jp1Var2;
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        long jCurrentTimeMillis = System.currentTimeMillis();
        FinderAudienceActionLogStruct finderAudienceActionLogStruct = new FinderAudienceActionLogStruct();
        nz.r rVar = (nz.r) bv4.n0.c(nz.r.class);
        int integer = 0;
        long j16 = (v61Var == null || (jp1Var2 = (jp1) v61Var.getCustom(3)) == null) ? 0L : jp1Var2.getLong(0);
        ((mz.m) rVar).getClass();
        finderAudienceActionLogStruct.f53643d = finderAudienceActionLogStruct.b("LiveID", fx1.b.s(j16), true);
        nz.r rVar2 = (nz.r) bv4.n0.c(nz.r.class);
        long id6 = finderObject.getId();
        ((mz.m) rVar2).getClass();
        finderAudienceActionLogStruct.f53644e = finderAudienceActionLogStruct.b("FeedID", fx1.b.s(id6), true);
        finderAudienceActionLogStruct.f53645f = finderAudienceActionLogStruct.b("UserName", finderObject.getUsername(), true);
        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
        if (objectDesc == null || (description = objectDesc.getDescription()) == null) {
            description = "";
        }
        finderAudienceActionLogStruct.f53646g = finderAudienceActionLogStruct.b("Topic", URLEncoder.encode(description, rv.f32703b), true);
        finderAudienceActionLogStruct.f53647h = finderAudienceActionLogStruct.b("CommentScene", "", true);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        finderAudienceActionLogStruct.f53649j = finderAudienceActionLogStruct.b("ContextId", strC, true);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strD = fx1.b.d();
        if (strD == null) {
            strD = "";
        }
        finderAudienceActionLogStruct.f53650k = finderAudienceActionLogStruct.b("ClickTabContextId", strD, true);
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        finderAudienceActionLogStruct.f53651l = finderAudienceActionLogStruct.b("SessionID", strYa, true);
        lf0.g gVar = new lf0.g();
        LinkedList<FinderCommentInfo> likeList = finderObject.getLikeList();
        if (!(!(likeList == null || likeList.isEmpty()))) {
            likeList = null;
        }
        if (likeList == null) {
            zd2 object_extend = finderObject.getObject_extend();
            likeList = (object_extend == null || (le2Var = (le2) object_extend.getCustom(12)) == null || (se2Var = (se2) le2Var.getCustom(10)) == null) ? null : se2Var.getList(3);
        }
        if (likeList != null) {
            LinkedList<FinderCommentInfo> linkedList = likeList.isEmpty() ^ true ? likeList : null;
            if (linkedList != null) {
                gVar.h("friend_wx_username", ph5.n0.e0(linkedList, "#", null, null, 0, null, t5.f334943d, 30, null));
            }
        }
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        finderAudienceActionLogStruct.D = finderAudienceActionLogStruct.b("chnl_extra", wk5.i0.r(string, ",", ";", false), true);
        finderAudienceActionLogStruct.f53652m = finderAudienceActionLogStruct.b("SessionBuffer", finderObject.getSessionBuffer(), true);
        finderAudienceActionLogStruct.f53654o = jCurrentTimeMillis;
        if (v61Var != null && (jp1Var = (jp1) v61Var.getCustom(3)) != null) {
            integer = jp1Var.getInteger(4);
        }
        long j17 = jCurrentTimeMillis - integer;
        if (j17 <= 0) {
            j17 = 0;
        }
        finderAudienceActionLogStruct.f53655p = j17;
        yc2.s1 s1Var = yc2.s1.f434493e;
        finderAudienceActionLogStruct.f53658s = 1L;
        finderAudienceActionLogStruct.f53659t = jCurrentTimeMillis;
        yc2.q3 q3Var = yc2.q3.f434349e;
        finderAudienceActionLogStruct.f53660u = y61.f.CTRL_INDEX;
        finderAudienceActionLogStruct.f53662w = 0L;
        yc2.k3 k3Var = yc2.k3.f434063e;
        finderAudienceActionLogStruct.f53663x = 1;
        finderAudienceActionLogStruct.G = finderAudienceActionLogStruct.b("CouponId", "", true);
        finderAudienceActionLogStruct.H = finderAudienceActionLogStruct.b("switch_extra", ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Md(), true);
        finderAudienceActionLogStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFeedFlowReporter", "reportJoinLive, liveId=" + finderAudienceActionLogStruct.f53643d + ", feedId=" + finderAudienceActionLogStruct.f53644e + ", username=" + finderAudienceActionLogStruct.f53645f + ", topic=" + finderAudienceActionLogStruct.f53646g + ", commentScene=" + finderAudienceActionLogStruct.f53647h + ", isPrivate=" + finderAudienceActionLogStruct.f53648i + ", contextId=" + finderAudienceActionLogStruct.f53649j + ", clickTabContextId=" + finderAudienceActionLogStruct.f53650k + ", sessionId=" + finderAudienceActionLogStruct.f53651l + ", sessionBuffer=" + finderAudienceActionLogStruct.f53652m + ", shopPermit=" + finderAudienceActionLogStruct.f53653n + ", enterSessionId=" + finderAudienceActionLogStruct.f53654o + ", liveTime=" + finderAudienceActionLogStruct.f53655p + ", floatDuration=" + finderAudienceActionLogStruct.f53657r + ", fullDuration=" + finderAudienceActionLogStruct.f53656q + ", enterStatus=" + finderAudienceActionLogStruct.f53658s + ", actionTS=" + finderAudienceActionLogStruct.f53659t + ", action=" + finderAudienceActionLogStruct.f53660u + ", enterIconType=" + finderAudienceActionLogStruct.f53662w + ", pageType=" + finderAudienceActionLogStruct.f53663x + ", adData=" + finderAudienceActionLogStruct.f53664y + ", scenenote=" + finderAudienceActionLogStruct.f53665z + ", identityType=" + finderAudienceActionLogStruct.A + ", request_id=" + finderAudienceActionLogStruct.B + ", actionStyle=" + finderAudienceActionLogStruct.F + ", actionResult=" + finderAudienceActionLogStruct.f53661v + ", couponId=" + finderAudienceActionLogStruct.G + ", chnlExtra=" + finderAudienceActionLogStruct.D, null);
    }

    public final void e(Context context, FinderObject finderObject, al2 al2Var, boolean z16) {
        oh5.f0 f0Var;
        oh5.f0 f0Var2;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFeedFlowReporter", "stopPlayLiveOnFeedFlow, needOffLineMsg = " + z16, null);
        f335103b = null;
        f335105d.d();
        ((com.tencent.mm.sdk.platformtools.q3) ((oh5.n) f335106e).getValue()).removeCallbacksAndMessages(null);
        if (z16) {
            v61 v61Var = f335109h;
            if (v61Var != null) {
                FinderObject finderObject2 = finderObject == null ? f335108g : finderObject;
                f0Var = oh5.f0.f319900a;
                if (finderObject2 != null) {
                    byte[] bArr = f335110i;
                    x5 x5Var = f335102a;
                    f335108g = null;
                    f335109h = null;
                    f335107f = 0L;
                    f335111j = 0L;
                    f335110i = null;
                    x5Var.b(context, finderObject2, v61Var, al2Var, 0L, true, bArr);
                    f0Var2 = f0Var;
                } else {
                    f0Var2 = null;
                }
                if (f0Var2 == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFeedFlowReporter", "[stopPlayLiveOnFeedFlow] no finderObject, return", null);
                }
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFeedFlowReporter", "[stopPlayLiveOnFeedFlow] no joinlive resp, no need offline", null);
            }
        }
        f335108g = null;
        f335109h = null;
        f335107f = 0L;
        f335111j = 0L;
        f335110i = null;
    }
}
