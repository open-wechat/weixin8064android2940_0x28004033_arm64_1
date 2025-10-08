package v52;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.tencent.mm.live.api.LiveConfig;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.a04;
import wq4.ix3;
import wq4.jp1;
import wq4.jx3;
import wq4.mx3;
import wq4.xz3;
import wq4.zg0;
import wq4.zx3;

@cv4.b
/* loaded from: classes9.dex */
public final class f1 extends bv4.w implements zb5.e0 {

    /* renamed from: d */
    public final String f378465d = "Finder.FinderEnterLiveFeatureService";

    public boolean aa(Context context, boolean z16) {
        boolean z17 = !((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        if (!z17 && z16 && context != null) {
            ((l44.a0) bv4.n0.c(l44.a0.class)).b8(context);
        }
        return z17;
    }

    public oh5.l da(ArrayList data, sf2.j5 clickFeed) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(clickFeed, "clickFeed");
        return md2.g.f304041a.c(data, clickFeed, false);
    }

    public void fa(Context context, Intent intent, String anchorUserName, c65.b bVar, Object finderLiveBundle, zb5.d0 d0Var) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(anchorUserName, "anchorUserName");
        kotlin.jvm.internal.o.g(finderLiveBundle, "finderLiveBundle");
        if ((anchorUserName.length() == 0) || !(finderLiveBundle instanceof qb2.k4)) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f378465d, "enterLiveC2 anchorUserName is empty", null);
            return;
        }
        qb2.k4 k4Var = (qb2.k4) finderLiveBundle;
        a04 a04Var = k4Var.f334560z;
        if (a04Var == null) {
            a04Var = new a04();
        }
        k4Var.f334560z = a04Var;
        LinkedList list = a04Var.getList(20);
        if (list != null) {
            xz3 xz3Var = new xz3();
            xz3Var.set(0, "EnterLive");
            xz3Var.set(1, Long.valueOf(SystemClock.elapsedRealtime()));
            list.add(xz3Var);
        }
        Intent intent2 = intent == null ? new Intent() : intent;
        ma5.g gVarJ = new rb2.q0(anchorUserName, null, 2, null).j();
        gVarJ.m(bVar);
        if (bVar != null) {
            gVarJ.m(bVar);
        }
        gVarJ.K(new b1(d0Var, context, this, intent2, finderLiveBundle));
    }

    public void ga(Context context, Intent intent, String anchorUserName, c65.b bVar, zg0 enterLiveParams, zb5.d0 d0Var) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(anchorUserName, "anchorUserName");
        kotlin.jvm.internal.o.g(enterLiveParams, "enterLiveParams");
        if (anchorUserName.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f378465d, "enterLiveC1 anchorUserName is empty", null);
            return;
        }
        md2.g gVar = md2.g.f304041a;
        gVar.d(enterLiveParams);
        gVar.e(enterLiveParams, "enterLiveC1");
        Intent intent2 = intent == null ? new Intent() : intent;
        ma5.g gVarJ = new rb2.q0(anchorUserName, null, 2, null).j();
        if (bVar != null) {
            gVarJ.m(bVar);
        }
        gVarJ.K(new z0(d0Var, context, this, intent2, enterLiveParams, intent));
    }

    public void ma(Context context, Intent intent, List feedList, int i16, zg0 enterLiveParams, zb5.d0 d0Var) {
        jp1 liveInfo;
        String string;
        int i17 = i16;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feedList, "feedList");
        kotlin.jvm.internal.o.g(enterLiveParams, "enterLiveParams");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(feedList);
        FinderObject finderObject = (FinderObject) ph5.n0.Y(arrayList, i17);
        boolean zIsEmpty = arrayList.isEmpty();
        String str = this.f378465d;
        if (zIsEmpty || arrayList.size() < i17 || finderObject == null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "feeds size:" + arrayList.size() + ", curPos:" + i17, null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("enterLiveA feeds size:");
        sb6.append(arrayList.size());
        sb6.append(", curPos:");
        sb6.append(i17);
        sb6.append(", feedId:");
        sb6.append(ah0.v.t(finderObject.getId()));
        sb6.append(", liveId:");
        jp1 liveInfo2 = finderObject.getLiveInfo();
        int i18 = 0;
        sb6.append(ah0.v.t(liveInfo2 != null ? liveInfo2.getLong(0) : 0L));
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            arrayList.clear();
            arrayList.add(finderObject);
            if (ed2.h.f220512a.c(context, finderObject)) {
                return;
            } else {
                i17 = 0;
            }
        }
        md2.g gVar = md2.g.f304041a;
        gVar.d(enterLiveParams);
        gVar.e(enterLiveParams, "enterLiveA");
        Intent intent2 = intent == null ? new Intent() : intent;
        String username = finderObject.getUsername();
        int i19 = 8;
        if (!(username == null || username.length() == 0) && kotlin.jvm.internal.o.b(finderObject.getUsername(), np2.c.e(context))) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "enterLiveA anchor", null);
            jp1 liveInfo3 = finderObject.getLiveInfo();
            if (liveInfo3 != null) {
                intent2.putExtra("KEY_PARAMS_SOURCE_TYPE", liveInfo3.getInteger(12));
            }
            s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
            long id6 = finderObject.getId();
            jp1 liveInfo4 = finderObject.getLiveInfo();
            Long lValueOf = Long.valueOf(liveInfo4 != null ? liveInfo4.getLong(0) : 0L);
            String objectNonceId = finderObject.getObjectNonceId();
            String str2 = objectNonceId == null ? "" : objectNonceId;
            String string2 = enterLiveParams.getString(0);
            String str3 = string2 == null ? "" : string2;
            String sessionBuffer = finderObject.getSessionBuffer();
            mx3 mx3Var = (mx3) enterLiveParams.getCustom(6);
            ((com.tencent.mm.feature.finder.live.v4) x0Var).Ta(intent2, context, id6, lValueOf, str2, "", str3, sessionBuffer, (mx3Var == null || (string = mx3Var.getString(8)) == null) ? "" : string);
            return;
        }
        fk2.e5 e5Var = new fk2.e5();
        e5Var.f230299a = System.currentTimeMillis();
        e5Var.f230304f = false;
        fk2.f5.f230326b = e5Var;
        fk2.k1.f230397d = null;
        fk2.k1.f230395b = 0L;
        fk2.k1.f230396c = 0L;
        fk2.k1.f230398e = false;
        fk2.k1.f230400g = true;
        fk2.j1 j1Var = new fk2.j1();
        j1Var.f230373a = SystemClock.elapsedRealtime();
        fk2.k1.f230397d = j1Var;
        fk2.k1.f230395b = 1L;
        fk2.k1.f230396c = 1L;
        j1Var.f230374b = 0L;
        j1Var.f230375c = 0L;
        j1Var.f230376d = 0L;
        j1Var.f230377e = 0L;
        j1Var.f230378f = 0L;
        s00.x0 x0Var2 = (s00.x0) bv4.n0.c(s00.x0.class);
        FinderObject finderObject2 = (FinderObject) ph5.n0.Y(arrayList, i17);
        if (finderObject2 != null && (liveInfo = finderObject2.getLiveInfo()) != null) {
            j = liveInfo.getLong(0);
        }
        ((com.tencent.mm.feature.finder.live.v4) x0Var2).Te(j);
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        for (Object obj : arrayList) {
            int i26 = i18 + 1;
            if (i18 < 0) {
                ph5.c0.p();
                throw null;
            }
            int i27 = i19;
            LiveConfig liveConfigB = md2.g.b(gVar, (FinderObject) obj, 0, false, 6, null);
            if (i18 == i17) {
                if (liveConfigB.V == null) {
                    liveConfigB.V = new jx3();
                }
                jx3 jx3Var = liveConfigB.V;
                if (jx3Var != null) {
                    jx3Var.set(2, (ix3) enterLiveParams.getCustom(i27));
                }
            }
            arrayList2.add(liveConfigB);
            i19 = i27;
            i18 = i26;
        }
        ya(i17, arrayList2, enterLiveParams, intent2, finderObject, d0Var, context);
    }

    public void sa(Context context, Intent intent, zx3 feedInfo, boolean z16, zg0 enterLiveParams, zb5.d0 d0Var) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feedInfo, "feedInfo");
        kotlin.jvm.internal.o.g(enterLiveParams, "enterLiveParams");
        if (feedInfo.getLong(0) == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f378465d, "enterLiveB params invalid, feedInfo.objectId:" + feedInfo.getLong(0) + ", feedInfo.liveId:" + feedInfo.getLong(1), null);
            return;
        }
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveDataTransferUtil", "LiveFeedInfo.logInfo enterLiveB, objectId: " + ah0.v.t(feedInfo.getLong(0)) + ", liveId: " + ah0.v.t(feedInfo.getLong(1)) + ", nonceId: " + feedInfo.getString(2) + ", anchorUsername: " + feedInfo.getString(3) + ", desc: " + feedInfo.getString(5) + ", sessionBuffer: " + feedInfo.getString(4) + ", ", null);
        StringBuilder sb6 = new StringBuilder("LiveFeedInfo.logInfo enterLiveB, backupLiveInfo : ");
        jp1 jp1Var = (jp1) feedInfo.getCustom(6);
        sb6.append(jp1Var != null ? jp1Var.hashCode() : 0);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveDataTransferUtil", sb6.toString(), null);
        md2.g gVar = md2.g.f304041a;
        gVar.d(enterLiveParams);
        gVar.e(enterLiveParams, "enterLiveB");
        kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, null, kotlinx.coroutines.z0.UNDISPATCHED, new x0(intent, feedInfo, zIsTeenMode, context, this, d0Var, enterLiveParams, null), 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ya(int r17, java.util.List r18, wq4.zg0 r19, android.content.Intent r20, com.tencent.mm.protocal.protobuf.FinderObject r21, zb5.d0 r22, android.content.Context r23) {
        /*
            Method dump skipped, instructions count: 536
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v52.f1.ya(int, java.util.List, wq4.zg0, android.content.Intent, com.tencent.mm.protocal.protobuf.FinderObject, zb5.d0, android.content.Context):void");
    }
}
