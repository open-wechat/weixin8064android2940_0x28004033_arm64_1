package com.tencent.mm.plugin.sns.ui.wsfold;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import rg0.j1;
import wq4.sy5;

/* loaded from: classes4.dex */
public final class v extends a {

    /* renamed from: d */
    public final ArrayList f161582d;

    /* renamed from: e */
    public long f161583e;

    /* renamed from: f */
    public volatile sy5 f161584f;

    /* renamed from: g */
    public final oh5.g f161585g;

    /* renamed from: h */
    public q2 f161586h;

    /* renamed from: i */
    public q2 f161587i;

    /* renamed from: m */
    public q2 f161588m;

    /* renamed from: n */
    public int f161589n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f161582d = new ArrayList();
        this.f161585g = oh5.h.a(new j(this, activity));
    }

    public static final f1 C3(v vVar) {
        SnsMethodCalculate.markStartTimeMs("access$buildCurrentRequestKey", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
        vVar.getClass();
        SnsMethodCalculate.markStartTimeMs("buildCurrentRequestKey", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = vVar.f161582d;
        int iIndexOf = arrayList2.indexOf(Long.valueOf(vVar.f161583e)) + 1;
        List listSubList = arrayList2.subList(iIndexOf, Math.min(iIndexOf + 10, arrayList2.size()));
        kotlin.jvm.internal.o.f(listSubList, "subList(...)");
        List listQ0 = ph5.n0.Q0(listSubList);
        arrayList.addAll(listQ0);
        m2.j("MicroMsg.SnsWsFoldDataUIC", "request list:".concat(ph5.n0.e0(listQ0, ";", null, null, 0, null, c.f161485d, 30, null)), null);
        vVar.f161583e = ((Number) ph5.n0.g0(arrayList)).longValue();
        boolean zJ3 = vVar.J3();
        int i16 = vVar.f161589n;
        vVar.f161589n = i16 + 1;
        f1 f1Var = new f1(zJ3, arrayList, i16);
        SnsMethodCalculate.markEndTimeMs("buildCurrentRequestKey", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
        SnsMethodCalculate.markEndTimeMs("access$buildCurrentRequestKey", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
        return f1Var;
    }

    public static final /* synthetic */ ArrayList D3(v vVar) {
        SnsMethodCalculate.markStartTimeMs("access$getTotalFeedList$p", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
        ArrayList arrayList = vVar.f161582d;
        SnsMethodCalculate.markEndTimeMs("access$getTotalFeedList$p", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x00a2, code lost:
    
        if (kotlinx.coroutines.l.g(r8, r11, r6) == r7) goto L79;
     */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00c0 A[Catch: Exception -> 0x00d1, TRY_LEAVE, TryCatch #0 {Exception -> 0x00d1, blocks: (B:82:0x00b0, B:84:0x00c0), top: B:96:0x00b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object E3(com.tencent.mm.plugin.sns.ui.wsfold.v r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.wsfold.v.E3(com.tencent.mm.plugin.sns.ui.wsfold.v, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object F3(v vVar, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("access$syncGetSnapshotList", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
        vVar.getClass();
        SnsMethodCalculate.markStartTimeMs("syncGetSnapshotList", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        vVar.G3().d(new t(rVar));
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        SnsMethodCalculate.markEndTimeMs("syncGetSnapshotList", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
        SnsMethodCalculate.markEndTimeMs("access$syncGetSnapshotList", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
        return objI;
    }

    public final MvvmList G3() {
        SnsMethodCalculate.markStartTimeMs("getLiveList", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
        MvvmList mvvmList = (MvvmList) ((oh5.n) this.f161585g).getValue();
        SnsMethodCalculate.markEndTimeMs("getLiveList", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
        return mvvmList;
    }

    public final void I3(kt4.c cVar) {
        HashMap map;
        SnsMethodCalculate.markStartTimeMs("handleDBEvent", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
        StringBuilder sb6 = new StringBuilder("db id:");
        sb6.append(cVar.f294025a);
        sb6.append(" info:");
        sb6.append(cVar.f294028d);
        sb6.append(" size:");
        HashMap map2 = cVar.f294029e;
        sb6.append(map2 != null ? Integer.valueOf(map2.size()) : null);
        m2.j("MicroMsg.SnsWsFoldDataUIC", sb6.toString(), null);
        kt4.b bVar = kt4.b.f294019b;
        kt4.b bVar2 = kt4.b.f294021d;
        kt4.b bVar3 = cVar.f294025a;
        if (kotlin.jvm.internal.o.b(bVar3, bVar2)) {
            nz3.p pVar = (nz3.p) cVar.f294028d;
            if (pVar != null) {
                m2.j("MicroMsg.SnsWsFoldDataUIC", "handleDBEvent update id:" + bVar3 + " info:" + pVar.c1(), null);
                nz3.p pVar2 = new nz3.p();
                pVar2.convertFrom(pVar.y0(), false);
                MvvmList.z(G3(), new pz3.a(pVar2, false), false, 2, null);
            }
        } else if (kotlin.jvm.internal.o.b(bVar3, kt4.b.f294023f) && (map = cVar.f294029e) != null) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                I3((kt4.c) ((Map.Entry) it.next()).getValue());
            }
        }
        SnsMethodCalculate.markEndTimeMs("handleDBEvent", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
    }

    public final boolean J3() {
        SnsMethodCalculate.markStartTimeMs("hasMoreData", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
        ArrayList arrayList = this.f161582d;
        if (arrayList.isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("hasMoreData", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
            return false;
        }
        boolean z16 = ((Number) ph5.n0.g0(arrayList)).longValue() != this.f161583e;
        SnsMethodCalculate.markEndTimeMs("hasMoreData", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
        return z16;
    }

    public final q2 K3(di5.l lVar) {
        SnsMethodCalculate.markStartTimeMs("launchAfterJobFinish", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        q2 q2VarD = kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), p1.f293216c, null, new i(this, h0Var, lVar, null), 2, null);
        h0Var.f292782d = q2VarD;
        q2 q2Var = q2VarD;
        SnsMethodCalculate.markEndTimeMs("launchAfterJobFinish", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
        return q2Var;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        androidx.lifecycle.c1 c1VarA;
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
        long longExtra = getIntent().getLongExtra("key_ws_feed_id", 0L);
        m2.j("MicroMsg.SnsWsFoldDataUIC", "onCreate feed id:" + pw3.x0.t0(longExtra), null);
        if (longExtra == 0) {
            getActivity().finish();
            SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("observeDBChangeEvent", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
        synchronized (ug0.k.f372755i) {
            j1.b().c();
            if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(pz3.g.class);
        }
        ((pz3.f) ((pz3.g) c1VarA).C3(pz3.f.class)).D3(getActivity(), new l(this));
        SnsMethodCalculate.markEndTimeMs("observeDBChangeEvent", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
        SnsMethodCalculate.markStartTimeMs("observerLiveListEvent", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new r(this, null), 3, null);
        SnsMethodCalculate.markEndTimeMs("observerLiveListEvent", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
        q2 q2Var = this.f161586h;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f161586h = null;
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
    }
}
