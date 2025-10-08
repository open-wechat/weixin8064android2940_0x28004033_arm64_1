package sf2;

import android.content.Context;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.FileUtils;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.a02;
import wq4.al2;
import wq4.cy0;
import wq4.mj;

/* loaded from: classes2.dex */
public final class x1 {

    /* renamed from: a */
    public static final x1 f355650a = new x1();

    public static void c(x1 x1Var, al2 contextObj, String finderUser, int i16, long j16, boolean z16, int i17, a02 a02Var, Integer num, long j17, int i18, Object obj) {
        boolean z17 = (i18 & 16) != 0 ? false : z16;
        int i19 = (i18 & 32) != 0 ? 0 : i17;
        a02 a02Var2 = (i18 & 64) != 0 ? null : a02Var;
        Integer num2 = (i18 & 128) != 0 ? 0 : num;
        long j18 = (i18 & 256) != 0 ? 0L : j17;
        x1Var.getClass();
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        kotlin.jvm.internal.o.g(finderUser, "finderUser");
        StringBuilder sb6 = new StringBuilder("follow event commentScene=");
        sb6.append(contextObj.getInteger(7));
        sb6.append(", user=");
        sb6.append(finderUser);
        sb6.append(", opType=");
        sb6.append(i16);
        sb6.append(", feedId=");
        sb6.append(ah0.v.t(j16));
        sb6.append(", commentId=");
        sb6.append(ah0.v.t(j18));
        sb6.append(" form ");
        boolean z18 = x8.f182599a;
        sb6.append(new com.tencent.mm.sdk.platformtools.c4());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFollowLogic", sb6.toString(), null);
        ql3.f.INSTANCE.idkeyStat(1278L, i16 == 2 ? 5L : 4L, 1L, false);
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).Db(contextObj, contextObj.getLong(6), finderUser, i16 == 2 ? 1 : 2);
        new g32.g0(new jm2.a0(finderUser, i16, j16, contextObj, false, i19, null, a02Var2, num2, null, null, 0, j18, 0, null, 28224, null), z17).j().K(new v1(finderUser, i16, contextObj));
    }

    public static void d(x1 x1Var, al2 contextObj, String finderUser, int i16, long j16, boolean z16, String str, a02 a02Var, Integer num, int i17, com.tencent.mm.protobuf.g gVar, com.tencent.mm.protobuf.g gVar2, int i18, cy0 cy0Var, int i19, Object obj) {
        long j17 = (i19 & 8) != 0 ? 0L : j16;
        boolean z17 = (i19 & 16) != 0 ? false : z16;
        String participantFinderUsername = (i19 & 32) != 0 ? "" : str;
        a02 a02Var2 = (i19 & 64) != 0 ? null : a02Var;
        Integer num2 = (i19 & 128) != 0 ? 0 : num;
        int i26 = (i19 & 256) != 0 ? 0 : i17;
        com.tencent.mm.protobuf.g gVar3 = (i19 & 512) != 0 ? null : gVar;
        com.tencent.mm.protobuf.g gVar4 = (i19 & 1024) != 0 ? null : gVar2;
        int i27 = (i19 & 2048) != 0 ? 0 : i18;
        cy0 newLifeReportInfo = (i19 & 4096) != 0 ? new cy0() : cy0Var;
        x1Var.getClass();
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        kotlin.jvm.internal.o.g(finderUser, "finderUser");
        kotlin.jvm.internal.o.g(participantFinderUsername, "participantFinderUsername");
        kotlin.jvm.internal.o.g(newLifeReportInfo, "newLifeReportInfo");
        StringBuilder sb6 = new StringBuilder("follow event commentScene:");
        sb6.append(contextObj.getInteger(7));
        sb6.append(" user:");
        sb6.append(finderUser);
        sb6.append(" opType: ");
        sb6.append(i16);
        sb6.append(" participantFinderUsername:");
        sb6.append(participantFinderUsername);
        sb6.append(" form ");
        boolean z18 = x8.f182599a;
        sb6.append(new com.tencent.mm.sdk.platformtools.c4());
        sb6.append(" enterType:");
        sb6.append(i26);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFollowLogic", sb6.toString(), null);
        ql3.f.INSTANCE.idkeyStat(1278L, i16 == 2 ? 5L : 4L, 1L, false);
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).Db(contextObj, contextObj.getLong(6), finderUser, i16 == 2 ? 1 : 2);
        jm2.d0.f281076e.a(finderUser, i16, j17, contextObj, z17, i26, participantFinderUsername, a02Var2, num2, gVar3, gVar4, i27, newLifeReportInfo);
        if (i16 == 2) {
            s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
            xb5.e eVar = xb5.e.f422273d;
            com.tencent.mm.feature.finder.live.v4 v4Var = (com.tencent.mm.feature.finder.live.v4) x0Var;
            v4Var.getClass();
            dd2.a aVar = (dd2.a) ((oh5.n) v4Var.f63106x).getValue();
            aVar.getClass();
            String strX0 = aVar.x0(finderUser, eVar);
            synchronized (aVar) {
                z52.a aVar2 = new z52.a();
                aVar2.field_actionTag = strX0;
                aVar2.field_actionTime = System.currentTimeMillis();
                aVar.replace(aVar2);
            }
        }
    }

    public final void a(Context context, al2 contextObj, BaseFinderFeed feed, int i16, boolean z16, int i17) throws JSONException {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        kotlin.jvm.internal.o.g(feed, "feed");
        mj bizInfo = feed.getFeedObject().getBizInfo();
        if (bizInfo != null) {
            fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
            long j16 = contextObj.getLong(6);
            b32.s1 contact = feed.getContact();
            f3Var.Db(contextObj, j16, contact != null ? contact.O0() : "", i16 == 2 ? 1 : 2);
            qo4.a aVar = new qo4.a();
            aVar.f338459g = false;
            String sessionBuffer = feed.getFeedObject().getFeedObject().getSessionBuffer();
            aVar.f338455c = sessionBuffer == null || sessionBuffer.length() == 0 ? ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(feed.getFeedObject().getId(), contextObj.getInteger(5)) : feed.getFeedObject().getFeedObject().getSessionBuffer();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("commentscene", contextObj.getInteger(5));
            jSONObject.put("clicktabcontextid", contextObj.getString(2));
            jSONObject.put("findercontextid", contextObj.getString(1));
            jSONObject.put("feedid", ah0.v.t(feed.getItemId()));
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            aVar.f338456d = wk5.i0.r(string, ",", ";", false);
            aVar.f338460h = false;
            qo4.m1 m1Var = (qo4.m1) bv4.n0.c(qo4.m1.class);
            String string2 = bizInfo.getString(0);
            u1 u1Var = new u1(feed);
            ((xp4.p) m1Var).getClass();
            new xp4.o(context, string2, 212, u1Var, aVar, true).f();
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            b32.s1 contact2 = feed.getContact();
            c(this, contextObj, contact2 != null ? contact2.O0() : "", i16, feed.getItemId(), z16, i17, null, null, 0L, FileUtils.S_IRWXU, null);
        }
    }
}
