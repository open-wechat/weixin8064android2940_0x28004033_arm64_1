package com.tencent.mm.plugin.sns.ui.improve.component.data;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.SnsCommentUpdateEvent;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.sns.model.d6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.a2;
import com.tencent.mm.plugin.sns.ui.e8;
import com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC;
import com.tencent.mm.plugin.sns.ui.improve.component.j;
import com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC;
import com.tencent.mm.plugin.sns.ui.improve.repository.SnsInfoImproveOnlineRepository;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import mt3.u1;
import nz3.p;
import oh5.f0;
import oh5.g;
import oh5.h;
import oh5.n;
import pz3.f;
import rd5.t0;
import rg0.j1;
import ug0.i;
import ug0.k;
import zy3.a;
import zy3.c;
import zy3.c0;
import zy3.d;
import zy3.s;
import zy3.t;
import zy3.u;
import zy3.y;
import zy3.z;

/* loaded from: classes4.dex */
public final class ImproveDataUIC extends j {

    /* renamed from: r */
    public static final d f158985r = new d(null);

    /* renamed from: s */
    public static final ArrayList f158986s = new ArrayList();

    /* renamed from: t */
    public static final ArrayList f158987t = new ArrayList();

    /* renamed from: u */
    public static final ArrayList f158988u = new ArrayList();

    /* renamed from: v */
    public static boolean f158989v;

    /* renamed from: d */
    public final g f158990d;

    /* renamed from: e */
    public final c0 f158991e;

    /* renamed from: f */
    public final a f158992f;

    /* renamed from: g */
    public final SnsInfoImproveOnlineRepository f158993g;

    /* renamed from: h */
    public final g f158994h;

    /* renamed from: i */
    public final g f158995i;

    /* renamed from: m */
    public long f158996m;

    /* renamed from: n */
    public q2 f158997n;

    /* renamed from: o */
    public q2 f158998o;

    /* renamed from: p */
    public q2 f158999p;

    /* renamed from: q */
    public final ImproveDataUIC$commentUpdateListener$1 f159000q;

    static {
        String str = j1.u().h() + "SnsMicroMsg.db";
        m2.j("MicroMsg.Improve.DataUIC", "origin path:" + str + " size:" + w6.l(str), null);
        a2 a2VarIc = l4.ic();
        a2VarIc.getClass();
        SnsMethodCalculate.markStartTimeMs("getDb", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        SnsMethodCalculate.markEndTimeMs("getDb", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        i iVar = k.f372754h;
        ((pz3.g) iVar.a(pz3.g.class)).f372758g = a2VarIc.f156212d;
        m2.j("MicroMsg.Improve.DataUIC", "init db finish result:" + f0.f319900a, null);
        ((f) ((pz3.g) iVar.a(pz3.g.class)).C3(f.class)).D3(b0.f50648d, c.f448240d);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$commentUpdateListener$1] */
    public ImproveDataUIC(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f158990d = h.a(new zy3.k(this, activity));
        this.f158991e = new c0(F3());
        this.f158992f = new a();
        this.f158993g = new SnsInfoImproveOnlineRepository(activity);
        this.f158994h = h.a(y.f448288d);
        this.f158995i = h.a(new s(this));
        this.f158996m = System.currentTimeMillis();
        final b0 b0Var = b0.f50648d;
        this.f159000q = new IListener<SnsCommentUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$commentUpdateListener$1
            {
                this.__eventId = -1499688230;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                boolean z16;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$commentUpdateListener$1");
                SnsCommentUpdateEvent event = (SnsCommentUpdateEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$commentUpdateListener$1");
                o.g(event, "event");
                String str = event.f52144g.f213448a;
                if (str == null) {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$commentUpdateListener$1");
                    z16 = true;
                } else {
                    m2.j("MicroMsg.Improve.DataUIC", "onSnsCommentUpdateEvent, snsId=".concat(str), null);
                    ImproveDataUIC improveDataUIC = this.f159001d;
                    l.d(improveDataUIC.getMainScope(), null, null, new zy3.i(str, improveDataUIC, null), 3, null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$commentUpdateListener$1");
                    z16 = false;
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$commentUpdateListener$1");
                return z16;
            }
        };
    }

    public static final /* synthetic */ ArrayList B3() {
        SnsMethodCalculate.markStartTimeMs("access$getCacheList$cp", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        ArrayList arrayList = f158987t;
        SnsMethodCalculate.markEndTimeMs("access$getCacheList$cp", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        return arrayList;
    }

    public static final /* synthetic */ ImproveMainUIC C3(ImproveDataUIC improveDataUIC) {
        SnsMethodCalculate.markStartTimeMs("access$getMainUIC", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        ImproveMainUIC improveMainUICG3 = improveDataUIC.G3();
        SnsMethodCalculate.markEndTimeMs("access$getMainUIC", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        return improveMainUICG3;
    }

    public static final /* synthetic */ ArrayList D3() {
        SnsMethodCalculate.markStartTimeMs("access$getResumeData$cp", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        ArrayList arrayList = f158986s;
        SnsMethodCalculate.markEndTimeMs("access$getResumeData$cp", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        return arrayList;
    }

    public final boolean E3() {
        SnsMethodCalculate.markStartTimeMs("checkListHasFault", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        boolean z16 = !f158987t.isEmpty();
        SnsMethodCalculate.markEndTimeMs("checkListHasFault", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        return z16;
    }

    public final MvvmList F3() {
        SnsMethodCalculate.markStartTimeMs("getLiveList", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        MvvmList mvvmList = (MvvmList) this.f158990d.getValue();
        SnsMethodCalculate.markEndTimeMs("getLiveList", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        return mvvmList;
    }

    public final ImproveMainUIC G3() {
        SnsMethodCalculate.markStartTimeMs("getMainUIC", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        ImproveMainUIC improveMainUIC = (ImproveMainUIC) ((n) this.f158995i).getValue();
        SnsMethodCalculate.markEndTimeMs("getMainUIC", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        return improveMainUIC;
    }

    /* JADX WARN: Removed duplicated region for block: B:182:0x0211  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void I3(kt4.c r25) {
        /*
            Method dump skipped, instructions count: 681
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC.I3(kt4.c):void");
    }

    public final boolean J3() {
        SnsMethodCalculate.markStartTimeMs("hasMoreData", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        SnsInfoImproveOnlineRepository snsInfoImproveOnlineRepository = this.f158993g;
        snsInfoImproveOnlineRepository.getClass();
        SnsMethodCalculate.markStartTimeMs("hasMoreData", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsInfoImproveOnlineRepository");
        boolean z16 = snsInfoImproveOnlineRepository.f159204i;
        SnsMethodCalculate.markEndTimeMs("hasMoreData", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsInfoImproveOnlineRepository");
        SnsMethodCalculate.markEndTimeMs("hasMoreData", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        return z16;
    }

    public final boolean K3(p pVar) {
        SnsMethodCalculate.markStartTimeMs("isSelfPrivateFeed", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        String userName = pVar.getUserName();
        SnsMethodCalculate.markStartTimeMs("getSelfName", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        Object value = ((n) this.f158994h).getValue();
        o.f(value, "getValue(...)");
        SnsMethodCalculate.markEndTimeMs("getSelfName", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        if (o.b(userName, (String) value) && pVar.getPravited() == 1) {
            SnsMethodCalculate.markEndTimeMs("isSelfPrivateFeed", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("isSelfPrivateFeed", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object L3(kotlin.coroutines.Continuation r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            java.lang.String r2 = "loadMore"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            boolean r4 = r1 instanceof zy3.p
            if (r4 == 0) goto L1f
            r4 = r1
            zy3.p r4 = (zy3.p) r4
            int r5 = r4.f448266g
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1f
            int r5 = r5 - r6
            r4.f448266g = r5
            goto L24
        L1f:
            zy3.p r4 = new zy3.p
            r4.<init>(r0, r1)
        L24:
            java.lang.Object r1 = r4.f448264e
            uh5.a r5 = uh5.a.f373049d
            int r6 = r4.f448266g
            oh5.f0 r7 = oh5.f0.f319900a
            r8 = 2
            r9 = 1
            if (r6 == 0) goto L4c
            if (r6 == r9) goto L44
            if (r6 != r8) goto L39
            kotlin.ResultKt.throwOnFailure(r1)
            goto Laa
        L39:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r4)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            throw r1
        L44:
            java.lang.Object r6 = r4.f448263d
            com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC r6 = (com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC) r6
            kotlin.ResultKt.throwOnFailure(r1)
            goto L62
        L4c:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.q2 r1 = r0.f158997n
            if (r1 == 0) goto L61
            r4.f448263d = r0
            r4.f448266g = r9
            java.lang.Object r1 = kotlinx.coroutines.u2.d(r1, r4)
            if (r1 != r5) goto L61
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            return r5
        L61:
            r6 = r0
        L62:
            long r10 = r6.f158996m
            kotlinx.coroutines.q2 r1 = r6.f158998o
            r15 = 0
            if (r1 == 0) goto L82
            r12 = 0
            if (r1 == 0) goto L75
            kotlinx.coroutines.b3 r1 = (kotlinx.coroutines.b3) r1
            boolean r1 = r1.Q()
            if (r1 != r9) goto L75
            goto L76
        L75:
            r9 = r12
        L76:
            if (r9 == 0) goto L79
            goto L82
        L79:
            java.lang.String r1 = "MicroMsg.Improve.DataUIC"
            java.lang.String r9 = "currentJob is running,jump loadMore"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r9, r15)
            r1 = r15
            goto L96
        L82:
            kotlinx.coroutines.o0 r1 = kotlinx.coroutines.p1.f293214a
            r12 = 0
            zy3.r r13 = new zy3.r
            r13.<init>(r6, r10, r15)
            r14 = 2
            r9 = 0
            r10 = r6
            r11 = r1
            r1 = r15
            r15 = r9
            kotlinx.coroutines.q2 r9 = d05.e.launch$default(r10, r11, r12, r13, r14, r15)
            r6.f158998o = r9
        L96:
            kotlinx.coroutines.q2 r6 = r6.f158998o
            if (r6 == 0) goto Lae
            r4.f448263d = r1
            r4.f448266g = r8
            kotlinx.coroutines.b3 r6 = (kotlinx.coroutines.b3) r6
            java.lang.Object r1 = r6.S(r4)
            if (r1 != r5) goto Laa
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            return r5
        Laa:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            return r7
        Lae:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC.L3(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        c1 c1VarA;
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        m2.j("MicroMsg.Improve.DataUIC", "onCreate", null);
        SnsMethodCalculate.markStartTimeMs("setupLiveList", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        F3().f143245u.observe(getActivity(), new z(this));
        ((t0) t0.f344539d).A("cache_delete_tag");
        SnsMethodCalculate.markEndTimeMs("setupLiveList", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        SnsMethodCalculate.markStartTimeMs("observeDBChangeEvent", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        synchronized (k.f372755i) {
            j1.b().c();
            if (!k.class.isAssignableFrom(pz3.g.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(pz3.g.class);
        }
        ((f) ((pz3.g) c1VarA).C3(f.class)).D3(getActivity(), new t(this));
        SnsMethodCalculate.markEndTimeMs("observeDBChangeEvent", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        f158989v = false;
        getOverScrollView().setRefreshCallback(new u(this));
        if (!resumePage()) {
            getOverScrollView().a(1);
        }
        c0 c0Var = this.f158991e;
        c0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveUnreadLoader");
        m2.j("MicroMsg.Improve.UnreadLoader", "PRELOAD_MAX_COUNT:" + c0Var.f448242e, null);
        j1.n().f345592b.a(211, c0Var);
        ez3.g gVar = ImproveUnreadUIC.f159108s;
        if (gVar.a()) {
            c0Var.c(gVar.b().a());
        }
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveUnreadLoader");
        alive();
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        Object objPrevious;
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        q2 q2Var = this.f158997n;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        q2 q2Var2 = this.f158998o;
        if (q2Var2 != null) {
            o2.a(q2Var2, null, 1, null);
        }
        q2 q2Var3 = this.f158999p;
        if (q2Var3 != null) {
            o2.a(q2Var3, null, 1, null);
        }
        ArrayList arrayList = F3().f143239o;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            } else {
                objPrevious = listIterator.previous();
                if (!((pz3.a) objPrevious).k().isAd()) {
                    break;
                }
            }
        }
        pz3.a aVar = (pz3.a) objPrevious;
        p pVarK = aVar != null ? aVar.k() : null;
        ArrayList arrayList2 = f158986s;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        u1.a(207, arrayList.size());
        f158989v = true;
        c0 c0Var = this.f158991e;
        c0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveUnreadLoader");
        c0Var.f448244g = -1L;
        j1.n().f345592b.s(211, c0Var);
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveUnreadLoader");
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            if (((pz3.a) next).k().isAd()) {
                u1.a(29, i16);
            }
            i16 = i17;
        }
        e8 e8VarCb = l4.cb();
        String stringSeq = pVarK != null ? pVarK.getStringSeq() : null;
        e8VarCb.getClass();
        SnsMethodCalculate.markStartTimeMs("saveUpLimitSeq", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
        e8VarCb.f158461f = stringSeq;
        SnsMethodCalculate.markEndTimeMs("saveUpLimitSeq", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
        e8 e8VarCb2 = l4.cb();
        e8VarCb2.getClass();
        SnsMethodCalculate.markStartTimeMs("pauseServerInfo", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
        d6 d6VarJc = l4.Jc();
        d6VarJc.getClass();
        SnsMethodCalculate.markStartTimeMs("getTimeFirstId", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        long j16 = d6VarJc.f154370m;
        SnsMethodCalculate.markEndTimeMs("getTimeFirstId", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        e8VarCb2.f158465j = j16;
        d6 d6VarJc2 = l4.Jc();
        d6VarJc2.getClass();
        SnsMethodCalculate.markStartTimeMs("getTimeLastId", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        long j17 = d6VarJc2.f154369i;
        SnsMethodCalculate.markEndTimeMs("getTimeLastId", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        e8VarCb2.f158464i = j17;
        SnsMethodCalculate.markEndTimeMs("pauseServerInfo", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
        dead();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
    }
}
