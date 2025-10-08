package com.tencent.mm.plugin.sns.ui.improve.component.unread;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.y;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import com.tencent.mm.autogen.events.SnsClickUnreadBtnEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC;
import com.tencent.mm.plugin.sns.ui.improve.component.j;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import d05.e;
import d05.z;
import ez3.g;
import ez3.i;
import ez3.l;
import ez3.m;
import ez3.q;
import ez3.r;
import ez3.s;
import ez3.v;
import ez3.x;
import iw1.f0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import jx3.u;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import nz3.p;
import oh5.h;
import oh5.n;
import pw3.x0;
import rg0.j1;
import vs4.c;

/* loaded from: classes4.dex */
public final class ImproveUnreadUIC extends j implements u0 {

    /* renamed from: s */
    public static final g f159108s = new g(null);

    /* renamed from: t */
    public static ImproveUnreadUIC f159109t;

    /* renamed from: d */
    public u f159110d;

    /* renamed from: e */
    public final r4 f159111e;

    /* renamed from: f */
    public final oh5.g f159112f;

    /* renamed from: g */
    public final x f159113g;

    /* renamed from: h */
    public v f159114h;

    /* renamed from: i */
    public final ArrayList f159115i;

    /* renamed from: m */
    public String f159116m;

    /* renamed from: n */
    public final HashSet f159117n;

    /* renamed from: o */
    public long f159118o;

    /* renamed from: p */
    public long f159119p;

    /* renamed from: q */
    public int f159120q;

    /* renamed from: r */
    public final IListener f159121r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImproveUnreadUIC(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f159111e = r4.G();
        this.f159112f = h.a(i.f224703d);
        this.f159113g = new x(500);
        this.f159115i = new ArrayList();
        this.f159116m = "";
        this.f159117n = new HashSet();
        final y lifecycleOwner = getLifecycleOwner();
        this.f159121r = new IListener<SnsClickUnreadBtnEvent>(lifecycleOwner) { // from class: com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$clickUnreadBtnListener$1
            {
                this.__eventId = -1369756755;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$clickUnreadBtnListener$1");
                SnsClickUnreadBtnEvent event = (SnsClickUnreadBtnEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$clickUnreadBtnListener$1");
                o.g(event, "event");
                ImproveUnreadUIC improveUnreadUIC = this.f159122d;
                e.launch$default(improveUnreadUIC, null, null, new ez3.h(improveUnreadUIC, null), 3, null);
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$clickUnreadBtnListener$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$clickUnreadBtnListener$1");
                return true;
            }
        };
    }

    public static final /* synthetic */ x B3(ImproveUnreadUIC improveUnreadUIC) {
        SnsMethodCalculate.markStartTimeMs("access$getFeedMap$p", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        x xVar = improveUnreadUIC.f159113g;
        SnsMethodCalculate.markEndTimeMs("access$getFeedMap$p", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        return xVar;
    }

    public static final String C3(ImproveUnreadUIC improveUnreadUIC, ArrayList arrayList, String str) {
        SnsMethodCalculate.markStartTimeMs("access$listToString", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        improveUnreadUIC.getClass();
        SnsMethodCalculate.markStartTimeMs("listToString", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        StringBuilder sb6 = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb6.append((String) it.next());
            sb6.append(str);
        }
        String string = sb6.toString();
        o.f(string, "toString(...)");
        SnsMethodCalculate.markEndTimeMs("listToString", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        SnsMethodCalculate.markEndTimeMs("access$listToString", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        return string;
    }

    public final boolean D3() {
        SnsMethodCalculate.markStartTimeMs("exposeIntervalEnable", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - this.f159111e.p("Key-Unread-Expose", 0L);
        r rVarE3 = E3();
        rVarE3.getClass();
        SnsMethodCalculate.markStartTimeMs("getJumpIndicatorExposeInterval", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
        SnsMethodCalculate.markEndTimeMs("getJumpIndicatorExposeInterval", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
        boolean z16 = jCurrentTimeMillis >= rVarE3.f224724h;
        SnsMethodCalculate.markEndTimeMs("exposeIntervalEnable", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        return z16;
    }

    public final r E3() {
        SnsMethodCalculate.markStartTimeMs("getConfig", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        r rVar = (r) ((n) this.f159112f).getValue();
        SnsMethodCalculate.markEndTimeMs("getConfig", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        return rVar;
    }

    public final v F3() {
        SnsMethodCalculate.markStartTimeMs("getTier", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        v vVar = this.f159114h;
        SnsMethodCalculate.markEndTimeMs("getTier", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        return vVar;
    }

    public final void G3() {
        SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        if (this.f159110d == null) {
            SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
            return;
        }
        x xVar = this.f159113g;
        if (xVar.isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        } else if (((String) xVar.firstKey()).compareTo(this.f159116m) < 0) {
            SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        } else {
            e.launch$default(this, getDispatcher(), null, new ez3.n(this, null), 2, null);
            SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        }
    }

    public final boolean I3(p pVar) {
        SnsMethodCalculate.markStartTimeMs("timeCheck", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        if (pVar == null) {
            SnsMethodCalculate.markEndTimeMs("timeCheck", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
            return false;
        }
        r rVarE3 = E3();
        rVarE3.getClass();
        SnsMethodCalculate.markStartTimeMs("getJumpMinInterval", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
        SnsMethodCalculate.markEndTimeMs("getJumpMinInterval", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
        if (rVarE3.f224717a <= x8.H1(pVar.getCreateTime())) {
            r rVarE32 = E3();
            rVarE32.getClass();
            SnsMethodCalculate.markStartTimeMs("getJumpMaxInterval", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
            SnsMethodCalculate.markEndTimeMs("getJumpMaxInterval", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
            if (rVarE32.f224718b >= x8.H1(pVar.getCreateTime())) {
                SnsMethodCalculate.markEndTimeMs("timeCheck", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
                return true;
            }
        }
        m2.e("MicroMsg.Improve.UnreadUIC", "tier not match for time error", null);
        SnsMethodCalculate.markEndTimeMs("timeCheck", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        return false;
    }

    public final boolean J3(int i16) {
        SnsMethodCalculate.markStartTimeMs("unreadCountCheck", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        long j16 = i16;
        r rVarE3 = E3();
        rVarE3.getClass();
        SnsMethodCalculate.markStartTimeMs("getJumpMinFeedsCount", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
        SnsMethodCalculate.markEndTimeMs("getJumpMinFeedsCount", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
        if (j16 >= rVarE3.f224719c) {
            SnsMethodCalculate.markEndTimeMs("unreadCountCheck", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
            return true;
        }
        StringBuilder sb6 = new StringBuilder("tier not match for size limit:");
        r rVarE32 = E3();
        rVarE32.getClass();
        SnsMethodCalculate.markStartTimeMs("getJumpMinFeedsCount", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
        SnsMethodCalculate.markEndTimeMs("getJumpMinFeedsCount", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
        sb6.append(rVarE32.f224719c);
        sb6.append(" count:");
        sb6.append(i16);
        m2.e("MicroMsg.Improve.UnreadUIC", sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs("unreadCountCheck", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        return false;
    }

    public final boolean K3(p pVar) {
        SnsMethodCalculate.markStartTimeMs("unreadGapCountCheck", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        if (pVar == null) {
            SnsMethodCalculate.markEndTimeMs("unreadGapCountCheck", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
            return false;
        }
        String strF1 = pVar.f1();
        SnsMethodCalculate.markStartTimeMs("calculateFeedsGapCount", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        int iJ2 = l4.ic().J2(x0.s0(l4.Nc().f154317y), strF1);
        SnsMethodCalculate.markEndTimeMs("calculateFeedsGapCount", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        long j16 = iJ2;
        r rVarE3 = E3();
        rVarE3.getClass();
        SnsMethodCalculate.markStartTimeMs("getJumpMinFeedsGapCount", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
        SnsMethodCalculate.markEndTimeMs("getJumpMinFeedsGapCount", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
        if (j16 >= rVarE3.f224720d) {
            SnsMethodCalculate.markEndTimeMs("unreadGapCountCheck", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
            return true;
        }
        StringBuilder sb6 = new StringBuilder("tier not match for gap count:");
        r rVarE32 = E3();
        rVarE32.getClass();
        SnsMethodCalculate.markStartTimeMs("getJumpMinFeedsGapCount", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
        SnsMethodCalculate.markEndTimeMs("getJumpMinFeedsGapCount", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
        sb6.append(rVarE32.f224720d);
        m2.e("MicroMsg.Improve.UnreadUIC", sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs("unreadGapCountCheck", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        return false;
    }

    public final void L3(LinkedList linkedList) {
        SnsMethodCalculate.markStartTimeMs("updateFinderTier", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        if (this.f159114h != null) {
            hz3.e eVar = hz3.e.f265863a;
            eVar.g("1:\u4f18\u5148\u7ea7\u4f4e\u4e8e\u672a\u8bfb\u8df3\u8f6c\u66dd\u5149");
            eVar.a(1);
        } else {
            long j16 = l4.Nc().f154317y;
            hz3.e eVar2 = hz3.e.f265863a;
            if (linkedList == null) {
                linkedList = new LinkedList();
            }
            eVar2.j(linkedList, j16);
        }
        SnsMethodCalculate.markEndTimeMs("updateFinderTier", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
    }

    public final void M3() {
        SnsMethodCalculate.markStartTimeMs("updateReadFeedImpl", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        Map mapDa = ((by1.g) ((f0) n0.c(f0.class))).da();
        if (mapDa != null) {
            for (Map.Entry entry : mapDa.entrySet()) {
                String str = (String) entry.getKey();
                StringBuilder sb6 = new StringBuilder("updateReadFeedImpl snsId:");
                sb6.append(str);
                sb6.append("  expose:");
                Object key = entry.getKey();
                x xVar = this.f159113g;
                s sVar = (s) xVar.get(key);
                sb6.append(sVar != null ? Boolean.valueOf(sVar.a()) : null);
                m2.j("MicroMsg.Improve.UnreadUIC", sb6.toString(), null);
                if (!xVar.containsKey(str)) {
                    o.d(str);
                    xVar.put(str, new s(false, false, null, 6, null));
                }
                s sVar2 = (s) xVar.get(entry.getKey());
                if ((sVar2 == null || sVar2.a()) ? false : true) {
                    this.f159117n.add(entry.getKey());
                }
                s sVar3 = (s) xVar.get(entry.getKey());
                if (sVar3 != null) {
                    SnsMethodCalculate.markStartTimeMs("setExpose", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadPair");
                    sVar3.f224725a = true;
                    SnsMethodCalculate.markEndTimeMs("setExpose", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadPair");
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateReadFeedImpl", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
    }

    public final void N3(v vVar) {
        SnsMethodCalculate.markStartTimeMs("updateTier", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        this.f159114h = vVar;
        if (vVar != null) {
            AppCompatActivity activity = getActivity();
            o.g(activity, "activity");
            ImproveDataUIC improveDataUIC = (ImproveDataUIC) z.f207384a.a(activity).a(ImproveDataUIC.class);
            ArrayList feedList = vVar.a();
            improveDataUIC.getClass();
            SnsMethodCalculate.markStartTimeMs("preloadUnreadData", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
            o.g(feedList, "feedList");
            improveDataUIC.f158991e.c(feedList);
            SnsMethodCalculate.markEndTimeMs("preloadUnreadData", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        }
        m2.j("MicroMsg.Improve.UnreadUIC", "updateTier:" + vVar, null);
        o0 o0Var = p1.f293214a;
        e.launch$default(this, b0.f293133a, null, new q(this, vVar, null), 2, null);
        SnsMethodCalculate.markEndTimeMs("updateTier", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
    }

    public final boolean O3(ArrayList arrayList) {
        p pVarC;
        SnsMethodCalculate.markStartTimeMs("wsPercentCheck", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            s sVar = (s) this.f159113g.get((String) it.next());
            if (sVar != null && (pVarC = sVar.c()) != null && pVarC.isWsFold()) {
                i16++;
            }
        }
        long size = (i16 * 100) / arrayList.size();
        r rVarE3 = E3();
        rVarE3.getClass();
        SnsMethodCalculate.markStartTimeMs("getJumpNotWsPercent", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
        SnsMethodCalculate.markEndTimeMs("getJumpNotWsPercent", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
        boolean z16 = size <= rVarE3.f224721e;
        SnsMethodCalculate.markEndTimeMs("wsPercentCheck", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        return z16;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        m2.j("MicroMsg.Improve.UnreadUIC", "unread config:" + E3(), null);
        f159109t = this;
        this.f159121r.alive();
        SnsMethodCalculate.markStartTimeMs("setDebugPrintInfo", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (c.a()) {
            AppCompatActivity activity = getActivity();
            o.g(activity, "activity");
            ((ImproveHeaderUIC) z.f207384a.a(activity).a(ImproveHeaderUIC.class)).setAvatarLongClickListener(new ez3.p(this));
        }
        SnsMethodCalculate.markEndTimeMs("setDebugPrintInfo", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        SnsMethodCalculate.markStartTimeMs("restoreData", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        e.launch$default(this, getDispatcher(), null, new ez3.o(this, null), 2, null);
        SnsMethodCalculate.markEndTimeMs("restoreData", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        j1.n().f345592b.a(211, this);
        j1.n().f345592b.a(5987, this);
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        G3();
        f159109t = null;
        this.f159121r.dead();
        j1.n().f345592b.s(211, this);
        j1.n().f345592b.s(5987, this);
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        e.launch$default(this, getDispatcher(), null, new ez3.j(n1Var, this, null), 2, null);
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x001b  */
    @Override // com.tencent.mm.plugin.sns.ui.improve.component.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object onScrollStateChanged(androidx.recyclerview.widget.RecyclerView r7, com.tencent.mm.plugin.sns.ui.improve.component.o1 r8, int r9, kotlin.coroutines.Continuation r10) {
        /*
            r6 = this;
            java.lang.String r0 = "onScrollStateChanged"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            boolean r2 = r10 instanceof ez3.k
            if (r2 == 0) goto L1b
            r2 = r10
            ez3.k r2 = (ez3.k) r2
            int r3 = r2.f224709g
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1b
            int r3 = r3 - r4
            r2.f224709g = r3
            goto L20
        L1b:
            ez3.k r2 = new ez3.k
            r2.<init>(r6, r10)
        L20:
            java.lang.Object r10 = r2.f224707e
            uh5.a r3 = uh5.a.f373049d
            int r4 = r2.f224709g
            r5 = 1
            if (r4 == 0) goto L3e
            if (r4 != r5) goto L33
            java.lang.Object r7 = r2.f224706d
            com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC r7 = (com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC) r7
            kotlin.ResultKt.throwOnFailure(r10)
            goto L50
        L33:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            throw r7
        L3e:
            kotlin.ResultKt.throwOnFailure(r10)
            r2.f224706d = r6
            r2.f224709g = r5
            java.lang.Object r7 = super.onScrollStateChanged(r7, r8, r9, r2)
            if (r7 != r3) goto L4f
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        L4f:
            r7 = r6
        L50:
            r7.M3()
            oh5.f0 r7 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC.onScrollStateChanged(androidx.recyclerview.widget.RecyclerView, com.tencent.mm.plugin.sns.ui.improve.component.o1, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.tencent.mm.plugin.sns.ui.improve.component.j
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onScrolled", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        o.g(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i16, i17);
        e.launch$default(this, getDispatcher(), null, new l(this, null), 2, null);
        SnsMethodCalculate.markEndTimeMs("onScrolled", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        SnsMethodCalculate.markStartTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        super.onStop();
        e.launch$default(this, getDispatcher(), null, new m(this, null), 2, null);
        SnsMethodCalculate.markEndTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
    }
}
