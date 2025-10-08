package to2;

import android.os.Looper;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.wcdb.base.Value;
import com.tencent.wcdb.winq.Column;
import com.tencent.wcdb.winq.Expression;
import com.tencent.wcdb.winq.Order;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import nt0.kc;
import wq4.ji2;

/* loaded from: classes2.dex */
public final class r0 extends d05.o0 {

    /* renamed from: f, reason: collision with root package name */
    public static final Set f366345f = ph5.z.y0(new Integer[]{-561, -562, -563, -564, -1203, -1204, -1205, -1208, -2026, -3001, 30001});

    /* renamed from: e, reason: collision with root package name */
    public boolean f366346e;

    public r0() {
        new q3(Looper.getMainLooper()).postDelayed(new m0(this), 10000L);
    }

    public final BaseFinderFeed A3(int i16, int i17) {
        BaseFinderFeed[] baseFinderFeedArrB3 = B3(i16, i17, 1);
        if (baseFinderFeedArrB3 != null) {
            return (BaseFinderFeed) ph5.z.L(baseFinderFeedArrB3);
        }
        return null;
    }

    public final BaseFinderFeed[] B3(int i16, int i17, int i18) {
        eo5.p pVar = eo5.p.f222559a;
        Expression expressionAnd = ad0.d.f2478e.eq(i17).and(ad0.d.f2480g.gt(kc.e()));
        kotlin.jvm.internal.o.f(expressionAnd, "and(...)");
        if (i16 == 0 || i16 == 1) {
            expressionAnd = expressionAnd.and(ad0.d.f2482i.bitAnd(128));
            kotlin.jvm.internal.o.f(expressionAnd, "and(...)");
        }
        try {
            List<T> allObjects = pVar.e().getAllObjects(expressionAnd, ad0.d.f2476c.order(Order.Desc), i18);
            kotlin.jvm.internal.o.f(allObjects, "getAllObjects(...)");
            ArrayList arrayList = new ArrayList(ph5.d0.q(allObjects, 10));
            Iterator it = allObjects.iterator();
            while (it.hasNext()) {
                arrayList.add(((ad0.i) it.next()).f2500b);
            }
            ArrayList arrayListB = pVar.b(arrayList, (rj.l) ((oh5.n) eo5.p.f222567i).getValue(), new eo5.m(allObjects));
            StringBuilder sb6 = new StringBuilder();
            sb6.append("getLocalFeeds sucess, pullType:");
            sb6.append(i16);
            sb6.append(", scene:");
            sb6.append(i17);
            sb6.append(" count:");
            sb6.append(arrayListB.size());
            sb6.append(" tidArray:");
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayListB, 10));
            Iterator it5 = arrayListB.iterator();
            while (it5.hasNext()) {
                arrayList2.add(ah0.v.t(((BaseFinderFeed) it5.next()).getFeedObject().getFeedObject().getId()));
            }
            sb6.append(arrayList2);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.WCFinderWCDB", sb6.toString(), null);
            return (BaseFinderFeed[]) arrayListB.toArray(new BaseFinderFeed[0]);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.WCFinderWCDB", "getLocalFeeds fail, pullType:" + i16 + ", scene:" + i17 + "}, e:" + e16.getMessage(), null);
            return null;
        }
    }

    public final void C3() {
        a20 a20Var = a20.f118939a;
        if (a20Var.X().f119940b > 0 || a20Var.X().f119941c > 0) {
            ji2 ji2VarD3 = D3();
            int iE = kc.e();
            boolean z16 = false;
            if (iE < ji2VarD3.getInteger(0) + ji2VarD3.getInteger(1)) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLocalFeedProvider", "currentTimestamp:" + iE + " < lastRequestTimestamp:" + ji2VarD3 + ".last_request_timestamp requestInterval:" + ji2VarD3.getInteger(1) + ' ', null);
                return;
            }
            int iMax = Math.max(1, a20Var.X().f119942d);
            int iB = j42.y.b(4);
            eo5.p pVar = eo5.p.f222559a;
            Expression expressionAnd = ad0.d.f2478e.eq(iB).and(ad0.d.f2480g.gt(kc.e()));
            kotlin.jvm.internal.o.f(expressionAnd, "and(...)");
            Expression expressionAnd2 = expressionAnd.and(ad0.d.f2482i.bitAnd(128));
            kotlin.jvm.internal.o.f(expressionAnd2, "and(...)");
            try {
                Value value = pVar.e().getValue(Column.all().count(), expressionAnd2);
                Integer numValueOf = value != null ? Integer.valueOf(value.getInt()) : null;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.WCFinderWCDB", "hasEnoughValidLocalFeeds sucess, pullType=0, scene=" + iB + ", required_count=" + iMax + ", localCount=" + numValueOf, null);
                if ((numValueOf != null ? numValueOf.intValue() : 0) > iMax) {
                    z16 = true;
                }
            } catch (Exception unused) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.WCFinderWCDB", "hasEnoughValidLocalFeeds fail, pullType=0, scene=" + iB + ", required_count=" + iMax, null);
            }
            if (z16 || this.f366346e) {
                return;
            }
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c), null, null, new q0(this, 4, 0, ji2VarD3, null), 3, null);
        }
    }

    public final ji2 D3() {
        ji2 ji2Var = new ji2();
        String strV = rg0.j1.u().d().v(y2.USERINFO_FINDER_LOCALBACKUP_PREFETCH_DISASTER_INFO_STRING, "");
        kotlin.jvm.internal.o.d(strV);
        if (strV.length() > 0) {
            ji2Var.parseFrom(x8.h(strV));
        }
        return ji2Var;
    }

    public final void E3(List feedList, int i16, int i17) {
        kotlin.jvm.internal.o.g(feedList, "feedList");
        if (feedList.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = feedList.iterator();
        while (true) {
            boolean z16 = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) next;
            if (!j42.i0.A(baseFinderFeed.getFeedObject().getFeedObject()) && !j42.i0.z(baseFinderFeed.getFeedObject().getFeedObject(), false, 1, null)) {
                z16 = true;
            }
            if (z16) {
                arrayList.add(next);
            }
        }
        eo5.p pVar = eo5.p.f222559a;
        pVar.e().deleteObjects(ad0.d.f2478e.eq(i16).and(ad0.d.f2481h.eq(i17)));
        if (arrayList.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.WCFinderWCDB", "delete local backup cache with scene:" + i16 + ", source:" + i17, null);
            return;
        }
        if (arrayList.size() > 100) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.WCFinderWCDB", "insert backup feeds count = " + arrayList.size(), null);
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            BaseFinderFeed baseFinderFeed2 = (BaseFinderFeed) it5.next();
            ad0.h hVar = new ad0.h();
            hVar.f2496a = ah0.v.t(baseFinderFeed2.getFeedObject().getFeedObject().getId());
            hVar.f2497b = baseFinderFeed2.getFeedObject().getFeedObject().toByteArray();
            hVar.f2498c = kc.e();
            arrayList2.add(hVar);
        }
        pVar.f(arrayList2);
        int iE = kc.e() + eo5.p.f222560b;
        long jC = ((i17 * 10000000000L) + (kc.c() % 10000000000L)) * 100;
        ji5.k kVarG = ph5.c0.g(arrayList);
        ji5.i iVar = new ji5.i(kVarG.f280343e, 0, -kVarG.f280344f);
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(iVar, 10));
        ph5.x0 it6 = iVar.iterator();
        while (((ji5.j) it6).f280347f) {
            BaseFinderFeed baseFinderFeed3 = (BaseFinderFeed) arrayList.get(it6.b());
            ad0.i iVar2 = new ad0.i();
            long j16 = 1 + jC;
            iVar2.f2499a = jC;
            iVar2.f2500b = ah0.v.t(baseFinderFeed3.getFeedObject().getFeedObject().getId());
            iVar2.f2501c = i16;
            iVar2.f2502d = baseFinderFeed3.getFeedObject().getFromType();
            iVar2.f2504f = i17;
            iVar2.f2505g = baseFinderFeed3.getFeedObject().getFeedObject().getFunc_flag();
            iVar2.f2503e = baseFinderFeed3.getFeedObject().getUnreadExpiredTime() != 0 ? baseFinderFeed3.getFeedObject().getUnreadExpiredTime() : iE;
            arrayList3.add(iVar2);
            jC = j16;
        }
        try {
            pVar.e().insertOrReplaceObjects(arrayList3);
            Iterator it7 = arrayList.iterator();
            while (it7.hasNext()) {
                BaseFinderFeed baseFinderFeed4 = (BaseFinderFeed) it7.next();
                eo5.p pVar2 = eo5.p.f222559a;
                ((rj.l) ((oh5.n) eo5.p.f222567i).getValue()).put(ah0.v.t(baseFinderFeed4.getFeedObject().getFeedObject().getId()), baseFinderFeed4);
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.WCFinderWCDB", "update local backup cache success, scene:" + i16 + ", source:" + i17 + ", array:" + arrayList3, null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.WCFinderWCDB", "update local backup cache fail, scene:" + i16 + ", source:" + i17 + ", array:" + arrayList3 + ", e:" + e16.getMessage(), null);
        }
    }
}
