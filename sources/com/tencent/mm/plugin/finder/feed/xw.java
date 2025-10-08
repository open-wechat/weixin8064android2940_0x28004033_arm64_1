package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.FinderTimelineFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import wq4.vo2;

/* loaded from: classes2.dex */
public final class xw extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f105240d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h42.a f105241e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xw(yx yxVar, h42.a aVar) {
        super(0);
        this.f105240d = yxVar;
        this.f105241e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        h42.a aVar;
        Object next;
        BaseFinderFeed baseFinderFeedA3;
        Object[] objArr;
        String strH;
        yx yxVar = this.f105240d;
        ArrayList dataListJustForAdapter = yxVar.C.getDataListJustForAdapter();
        ArrayList arrayList = new ArrayList();
        Iterator it = dataListJustForAdapter.iterator();
        while (it.hasNext()) {
            Object next2 = it.next();
            if (next2 instanceof BaseFinderFeed) {
                arrayList.add(next2);
            }
        }
        Iterator it5 = arrayList.iterator();
        while (true) {
            boolean zHasNext = it5.hasNext();
            aVar = this.f105241e;
            if (!zHasNext) {
                next = null;
                break;
            }
            next = it5.next();
            if (((BaseFinderFeed) next).getItemId() == ((h42.s) aVar).f258972k) {
                break;
            }
        }
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) next;
        d05.u uVar = d05.u.f207372a;
        if (baseFinderFeed != null) {
            String strT = ah0.v.t(baseFinderFeed.getFeedObject().getId());
            to2.r0 r0Var = (to2.r0) uVar.e(dz0.w6.class).a(to2.r0.class);
            String[] strArr = {strT};
            r0Var.getClass();
            try {
                eo5.p.f222559a.e().deleteObjects(ad0.d.f2477d.in((String[]) Arrays.copyOf(strArr, 1)));
                ((rj.l) ((oh5.n) eo5.p.f222567i).getValue()).remove(strArr[0]);
                StringBuilder sb6 = new StringBuilder();
                sb6.append("removeLocalBackupFeedWithTidArray success, tidArray = ");
                String string = Arrays.toString(strArr);
                kotlin.jvm.internal.o.f(string, "toString(...)");
                sb6.append(string);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.WCFinderWCDB", sb6.toString(), null);
            } catch (Exception unused) {
                String string2 = Arrays.toString(strArr);
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                com.tencent.mm.sdk.platformtools.m2.e("Finder.WCFinderWCDB", "removeLocalBackupFeedWithTidArray fail, tidArray = ".concat(string2), null);
            }
            r0Var.C3();
        }
        h42.s sVar = (h42.s) aVar;
        String str = yxVar.T;
        int i16 = yxVar.f105321p;
        if (i16 != 4 || j42.e.a()) {
            FinderTimelineFeedLoader finderTimelineFeedLoader = yxVar.C;
            FinderTimelineFeedLoader finderTimelineFeedLoader2 = finderTimelineFeedLoader instanceof FinderTimelineFeedLoader ? finderTimelineFeedLoader : null;
            if (finderTimelineFeedLoader2 == null || finderTimelineFeedLoader2.f101787q < a20.f118939a.X().f119941c) {
                long j16 = sVar.f258972k;
                int i17 = sVar.f258967f;
                c75.n0 n0VarC0 = yxVar.C0();
                int itemCount = n0VarC0 != null ? n0VarC0.getItemCount() - n0VarC0.X() : 0;
                boolean z16 = itemCount > 0 && i17 + 1 == itemCount;
                Iterator it6 = finderTimelineFeedLoader.getDataListJustForAdapter().iterator();
                int i18 = 0;
                while (true) {
                    if (!it6.hasNext()) {
                        i18 = -1;
                        break;
                    }
                    if (((sf2.j5) it6.next()).getItemId() == j16) {
                        break;
                    }
                    i18++;
                }
                int i19 = i18;
                if (!z16 || i19 < 0) {
                    baseFinderFeedA3 = null;
                } else {
                    to2.i iVar = (to2.i) uVar.e(dz0.w6.class).a(to2.i.class);
                    RandomAccess sourceList = finderTimelineFeedLoader.getDataListJustForAdapter();
                    iVar.getClass();
                    kotlin.jvm.internal.o.g(sourceList, "sourceList");
                    baseFinderFeedA3 = ((to2.r0) uVar.e(dz0.w6.class).a(to2.r0.class)).A3(2, j42.y.b(i16));
                    if (baseFinderFeedA3 != null) {
                        baseFinderFeedA3.x1(4);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("FinderBackupFeedListVM", "getBackupFeed tabType:" + i16 + " feed:" + j42.w.h(baseFinderFeedA3, false, 1, null) + " list:" + j42.w.h(baseFinderFeedA3, false, 1, null) + '}', null);
                    if (baseFinderFeedA3 != null) {
                        baseFinderFeedA3.M0(true);
                        baseFinderFeedA3.s1(9);
                        finderTimelineFeedLoader.getDataListJustForAdapter().add(baseFinderFeedA3);
                        ((qu) yxVar.G).onItemRangeInserted(i19 + 1, 1);
                        finderTimelineFeedLoader.f101787q++;
                    }
                }
                StringBuilder sb7 = new StringBuilder("checkAutoInsertBackupFeed ");
                sb7.append(j42.w.b(sVar.f258975n, i19));
                sb7.append(" isAutoInsert:");
                sb7.append(z16);
                sb7.append(" index:");
                sb7.append(i19);
                sb7.append(" firstVisible:");
                sb7.append(i17);
                sb7.append(" itemCount:");
                sb7.append(itemCount);
                sb7.append(" isAutoLoadingMore:");
                sb7.append(yxVar.f105331t1);
                sb7.append(" backupFeed:");
                if (baseFinderFeedA3 != null) {
                    objArr = null;
                    strH = j42.w.h(baseFinderFeedA3, false, 1, null);
                } else {
                    objArr = null;
                    strH = null;
                }
                sb7.append(strH);
                com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), objArr);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(str, "skip checkAutoInsertBackupFeed", null);
        }
        if (sVar.f258965d == 5) {
            List list = yxVar.B1;
            vo2 vo2Var = yxVar.C1;
            if (list != null && vo2Var != null) {
                yxVar.P0(list, vo2Var, false);
            }
        }
        return oh5.f0.f319900a;
    }
}
