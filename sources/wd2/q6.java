package wd2;

import com.tencent.mm.autogen.events.FinderNearbyRefreshEvent;
import com.tencent.mm.autogen.events.FinderNewEntranceNotifyInsertEvent;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import wq4.i52;

/* loaded from: classes9.dex */
public final class q6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r6 f391049d;

    public q6(r6 r6Var) {
        this.f391049d = r6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16;
        String str;
        long j16;
        long j17;
        IResponse iResponse;
        IResponse iResponse2;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveWatchCountDownUIC", "notify nearby requestRefresh : " + r6.f391061m, null);
        if (r6.f391061m != 0) {
            fc5.f fVar = (fc5.f) bv4.n0.c(fc5.f.class);
            long j18 = r6.f391061m;
            boolean z17 = this.f391049d.f391066f;
            rh2.g gVar = (rh2.g) fVar;
            gVar.getClass();
            ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
            String str2 = ex1.a.f224471n;
            com.tencent.mm.sdk.platformtools.m2.j("NearbyRefreshServiceImp", "requestRefresh " + j18 + " isFromRed: " + z17 + " isEventRegist: " + gVar.f345970f + " scene: " + str2, null);
            gVar.f345969e = j18;
            gVar.f345971g = z17;
            if (gVar.f345970f) {
                z16 = z17;
                str = str2;
                FinderNearbyRefreshEvent finderNearbyRefreshEvent = new FinderNearbyRefreshEvent();
                j16 = j18;
                finderNearbyRefreshEvent.f51656g.f213828a = j16;
                finderNearbyRefreshEvent.e();
            } else {
                mh2.d dVar = mh2.d.f304978a;
                i52 i52Var = new i52();
                i52Var.set(0, 88890);
                oh2.e eVarC = dVar.c(i52Var);
                if (eVarC == null) {
                    z16 = z17;
                    str = str2;
                    j17 = j18;
                    j16 = j17;
                } else {
                    if (eVarC.f319598n != oh2.a.f319587h) {
                        qp2.x xVar = eVarC.f319594g;
                        if (!(xVar != null && xVar.f338774a == 0 && xVar.f338775b == 0)) {
                            com.tencent.mm.sdk.platformtools.m2.j(eVarC.f319591d, "fetchRelatedRecommendList getLoadingState: " + eVarC.f319598n, null);
                            z16 = z17;
                            str = str2;
                            j17 = j18;
                            j16 = j17;
                        }
                    }
                    int integer = eVarC.f319602p.getInteger(0) + 1005000 + eVarC.f319601o;
                    int integer2 = eVarC.f319602p.getInteger(0) + 1001;
                    String str3 = eVarC.f319591d;
                    StringBuilder sb6 = new StringBuilder("fetchRelatedRecommendList relatedObjectId: ");
                    sb6.append(j18);
                    sb6.append(" lastBuffer = ");
                    qp2.x xVar2 = eVarC.f319594g;
                    sb6.append((xVar2 == null || (iResponse2 = (IResponse) xVar2.f338777d) == null) ? null : iResponse2.getLastBuffer());
                    com.tencent.mm.sdk.platformtools.m2.j(str3, sb6.toString(), null);
                    i52 i52Var2 = eVarC.f319602p;
                    qp2.x xVar3 = eVarC.f319594g;
                    z16 = z17;
                    str = str2;
                    j17 = j18;
                    eVarC.j(new bg2.l(16, i52Var2, (xVar3 == null || (iResponse = (IResponse) xVar3.f338777d) == null) ? null : iResponse.getLastBuffer(), integer, integer2, eVarC.f319601o, null, 0, j18, null, 0, 1728, null), null);
                    j16 = j17;
                }
            }
            if (kotlin.jvm.internal.o.b(str, "135") || z16) {
                FinderNewEntranceNotifyInsertEvent finderNewEntranceNotifyInsertEvent = new FinderNewEntranceNotifyInsertEvent();
                finderNewEntranceNotifyInsertEvent.f51657g.f213910a = j16;
                finderNewEntranceNotifyInsertEvent.e();
            }
        }
    }
}
