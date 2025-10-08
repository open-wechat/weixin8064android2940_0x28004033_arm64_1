package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.SystemClock;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.component.UIComponent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public final class FinderDescPanelUIC extends UIComponent implements pp2.n5 {

    /* renamed from: d */
    public final Map f125482d;

    /* renamed from: e */
    public final List f125483e;

    /* renamed from: f */
    public BaseFinderFeed f125484f;

    /* renamed from: g */
    public WeakReference f125485g;

    /* renamed from: h */
    public final da f125486h;

    /* renamed from: i */
    public final FinderDescPanelUIC$videoFinishListener$1 f125487i;

    /* renamed from: m */
    public final oh5.g f125488m;

    /* renamed from: n */
    public final oh5.g f125489n;

    /* renamed from: o */
    public final oh5.g f125490o;

    /* renamed from: p */
    public final oh5.g f125491p;

    /* renamed from: q */
    public final oh5.g f125492q;

    /* renamed from: r */
    public final oh5.g f125493r;

    /* renamed from: s */
    public final oh5.g f125494s;

    /* renamed from: t */
    public boolean f125495t;

    /* renamed from: u */
    public final List f125496u;

    /* renamed from: v */
    public final Map f125497v;

    /* renamed from: w */
    public final boolean f125498w;

    /* renamed from: x */
    public final boolean f125499x;

    /* renamed from: y */
    public final boolean f125500y;

    /* renamed from: z */
    public final boolean f125501z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0148  */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.tencent.mm.plugin.finder.viewmodel.component.FinderDescPanelUIC$videoFinishListener$1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public FinderDescPanelUIC(androidx.appcompat.app.AppCompatActivity r7) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.FinderDescPanelUIC.<init>(androidx.appcompat.app.AppCompatActivity):void");
    }

    public final void B3(ha0 ha0Var) {
        if (ha0Var == null) {
            return;
        }
        ((ArrayList) this.f125496u).add(ha0Var.C3());
        this.f125497v.put(ha0Var.C3(), ha0Var);
    }

    public final oh5.l C3(sf2.c cVar) {
        oh5.l lVar;
        switch (cVar.ordinal()) {
            case 0:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                Boolean bool = Boolean.TRUE;
                return new oh5.l(bool, bool);
            case 1:
                lVar = new oh5.l(Boolean.valueOf(this.f125501z), Boolean.valueOf(this.f125500y));
                break;
            case 2:
                lVar = new oh5.l(Boolean.valueOf(this.f125499x), Boolean.valueOf(this.f125498w));
                break;
            default:
                throw new oh5.j();
        }
        return lVar;
    }

    public final void D3() {
        BaseFinderFeed baseFinderFeed = this.f125484f;
        if (baseFinderFeed != null) {
            baseFinderFeed.Q0(sf2.c.f355275d);
        }
        hd hdVar = (hd) ((oh5.n) this.f125491p).getValue();
        if (hdVar != null) {
            BaseFinderFeed baseFinderFeed2 = this.f125484f;
            hdVar.O3(baseFinderFeed2 != null ? baseFinderFeed2.getItemId() : 0L);
        }
    }

    public final void E3() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DescPanelUIC", "Disable carousel timer", null);
        da daVar = this.f125486h;
        daVar.removeCallbacksAndMessages(null);
        daVar.f126082a = false;
    }

    public final ha0 F3(c75.s0 s0Var, sf2.c cVar) {
        List list = this.f125496u;
        int iIndexOf = ((ArrayList) list).indexOf(cVar);
        int size = ((ArrayList) list).size() - 1;
        for (int i16 = 0; i16 < size; i16++) {
            iIndexOf++;
            sf2.c cVar2 = (sf2.c) ((ArrayList) list).get(iIndexOf % ((ArrayList) list).size());
            ha0 ha0Var = (ha0) ((LinkedHashMap) this.f125497v).get(cVar2);
            if (ha0Var == null) {
                return null;
            }
            boolean zI3 = ha0Var.I3(s0Var, this.f125495t);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.DescPanelUIC", "findNextItem findItemType = " + cVar2 + ", isNeedShow = " + zI3, null);
            if (zI3) {
                boolean zBooleanValue = ((Boolean) C3(cVar2).f319908e).booleanValue();
                if (this.f125495t || zBooleanValue) {
                    return ha0Var;
                }
            }
        }
        return null;
    }

    public final boolean G3() {
        BaseFinderFeed baseFinderFeed = this.f125484f;
        if (baseFinderFeed != null) {
            if ((baseFinderFeed != null ? baseFinderFeed.getCurrentCarouselItemType() : null) != sf2.c.f355275d) {
                return true;
            }
        }
        return false;
    }

    public final void I3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        this.f125485g = new WeakReference(holder);
        Object obj = holder.f20435i;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        if (baseFinderFeed == null) {
            return;
        }
        BaseFinderFeed baseFinderFeed2 = this.f125484f;
        this.f125484f = baseFinderFeed;
        boolean z16 = true ^ (baseFinderFeed2 != null && baseFinderFeed2.getItemId() == baseFinderFeed.getItemId());
        long itemId = baseFinderFeed2 != null ? baseFinderFeed2.getItemId() : -1L;
        Iterator it = ((ArrayList) this.f125496u).iterator();
        while (it.hasNext()) {
            ha0 ha0Var = (ha0) ((LinkedHashMap) this.f125497v).get((sf2.c) it.next());
            if (ha0Var != null) {
                ha0Var.J3(holder, z16, itemId, baseFinderFeed.getItemId());
            }
        }
        if (z16) {
            L3();
            O3();
        }
        if (baseFinderFeed2 != null) {
            K3(baseFinderFeed2.getItemId(), getActivity());
        }
        if (!this.f125495t) {
            long itemId2 = baseFinderFeed.getItemId();
            AppCompatActivity activity = getActivity();
            hd hdVar = (hd) ((oh5.n) this.f125491p).getValue();
            if (hdVar != null) {
                ah0.v.x(hdVar.P3(itemId2), activity, new ma(this));
            }
        }
        long itemId3 = baseFinderFeed.getItemId();
        AppCompatActivity activity2 = getActivity();
        androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(pp2.f5.class).a(y42.i0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        y42.i0 i0Var = (y42.i0) c1VarA;
        ah0.v.x(i0Var.G3(itemId3), activity2, new na(this));
        ah0.v.x(i0Var.N3(itemId3), activity2, new oa(this));
        R3();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DescPanelUIC", "jumpInfo observe focus item: " + baseFinderFeed.getItemId(), null);
    }

    public final void J3() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DescPanelUIC", "Pause carousel timer", null);
        da daVar = this.f125486h;
        daVar.removeMessages(1);
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j16 = daVar.f126083b;
        if (j16 > 0) {
            daVar.f126084c = true;
            daVar.f126085d = Math.max(0L, j16 - jUptimeMillis);
        }
    }

    public final void K3(long j16, androidx.lifecycle.y yVar) {
        androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(pp2.f5.class).a(y42.i0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        y42.i0 i0Var = (y42.i0) c1VarA;
        i0Var.G3(j16).removeObservers(yVar);
        i0Var.N3(j16).removeObservers(yVar);
        hd hdVar = (hd) ((oh5.n) this.f125491p).getValue();
        if (hdVar != null) {
            hdVar.P3(j16).removeObservers(yVar);
        }
    }

    public final void L3() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DescPanelUIC", "Reset carousel timer", null);
        E3();
        da daVar = this.f125486h;
        daVar.f126083b = -1L;
        daVar.f126085d = -1L;
        daVar.f126084c = false;
        daVar.f126086e = 0L;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DescPanelUIC", "Enable carousel timer", null);
        daVar.f126082a = true;
    }

    public final void M3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DescPanelUIC", "Resume carousel timer", null);
        da daVar = this.f125486h;
        if (daVar.f126084c) {
            long j16 = daVar.f126085d;
            if (j16 > 0) {
                daVar.f126084c = false;
                daVar.removeMessages(1);
                long jUptimeMillis = SystemClock.uptimeMillis() + j16;
                daVar.sendMessageAtTime(daVar.obtainMessage(1, new WeakReference(holder)), jUptimeMillis);
                daVar.f126083b = jUptimeMillis;
            }
        }
    }

    public final void N3(long j16, int i16) {
        if (this.f125483e.contains(Integer.valueOf(i16))) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.DescPanelUIC", "setLinkShowing linkBit = " + i16 + " hit white list, feedId=" + ah0.v.t(j16), null);
            return;
        }
        Map map = this.f125482d;
        Long lValueOf = Long.valueOf(j16);
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object obj = linkedHashMap.get(lValueOf);
        if (obj == null) {
            obj = 0;
            linkedHashMap.put(lValueOf, obj);
        }
        int iIntValue = ((Number) obj).intValue() | i16;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DescPanelUIC", "setLinkShowing linkBit=" + i16 + ", result=" + iIntValue + ", feedId=" + ah0.v.t(j16), null);
        map.put(Long.valueOf(j16), Integer.valueOf(iIntValue));
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00c8 A[EDGE_INSN: B:174:0x00c8->B:138:0x00c8 BREAK  A[LOOP:0: B:120:0x0087->B:178:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[LOOP:0: B:120:0x0087->B:178:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void O3() {
        /*
            Method dump skipped, instructions count: 430
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.FinderDescPanelUIC.O3():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void P3(c75.s0 r17) {
        /*
            Method dump skipped, instructions count: 536
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.FinderDescPanelUIC.P3(c75.s0):void");
    }

    public final void Q3(ea triggerType, c75.s0 holder, boolean z16) {
        kotlin.jvm.internal.o.g(triggerType, "triggerType");
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f119100kb).getValue()).p()).intValue();
        int i16 = triggerType.f126217d;
        if ((i16 & iIntValue) == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.DescPanelUIC", "Cannot show carousel item for triggerType=" + i16 + ", configTriggerType=" + iIntValue, null);
            return;
        }
        Object obj = holder.f20435i;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        if (baseFinderFeed == null) {
            return;
        }
        if (G3()) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.DescPanelUIC", "Already show carousel item type:" + baseFinderFeed.getCurrentCarouselItemType(), null);
            return;
        }
        ha0 ha0VarF3 = F3(holder, baseFinderFeed.getCurrentCarouselItemType());
        if (ha0VarF3 != null || z16) {
            if (((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f119115lb).getValue()).p()).intValue() != 0) {
                if ((ha0VarF3 != null ? ha0VarF3.C3() : null) != sf2.c.f355277f) {
                    return;
                }
            }
            P3(holder);
            return;
        }
        hd hdVar = (hd) ((oh5.n) this.f125491p).getValue();
        if (hdVar != null) {
            ra raVar = new ra(holder, baseFinderFeed, this, triggerType);
            Object obj2 = holder.f20435i;
            BaseFinderFeed baseFinderFeed2 = obj2 instanceof BaseFinderFeed ? (BaseFinderFeed) obj2 : null;
            if (baseFinderFeed2 == null) {
                return;
            }
            if (!com.tencent.mm.sdk.platformtools.x8.L0((LinkedList) hdVar.P3(baseFinderFeed2.getItemId()).getValue())) {
                raVar.invoke();
                return;
            }
            hdVar.P3(baseFinderFeed2.getItemId()).removeObservers(hdVar.getActivity());
            ah0.v.x(hdVar.P3(baseFinderFeed2.getItemId()), hdVar.getActivity(), new gd(hdVar, baseFinderFeed2, raVar));
            com.tencent.mm.plugin.finder.feed.model.m0 m0Var = hdVar.f126553p;
            if (m0Var != null) {
                m0Var.x0(baseFinderFeed2.getItemId(), baseFinderFeed2.getFeedObject().getObjectNonceId(), m0Var.f102293n, baseFinderFeed2.getFeedObject().isOldVersion(), baseFinderFeed2.getFeedObject().getUserName(), m0Var.f102294o, com.tencent.mm.plugin.finder.feed.model.z.f102623g);
            }
        }
    }

    public final void R3() {
        WeakReference weakReference;
        c75.s0 s0Var;
        BaseFinderFeed baseFinderFeed = this.f125484f;
        if (baseFinderFeed == null || (weakReference = this.f125485g) == null || (s0Var = (c75.s0) weakReference.get()) == null) {
            return;
        }
        Map map = this.f125497v;
        ha0 ha0Var = (ha0) ((LinkedHashMap) map).get(baseFinderFeed.getCurrentCarouselItemType());
        boolean z16 = false;
        if (ha0Var != null && ha0Var.I3(s0Var, this.f125495t)) {
            z16 = true;
        }
        if (!z16) {
            baseFinderFeed.Q0(sf2.c.f355275d);
        }
        for (sf2.c cVar : this.f125496u) {
            ha0 ha0Var2 = (ha0) ((LinkedHashMap) map).get(cVar);
            if (cVar == baseFinderFeed.getCurrentCarouselItemType()) {
                if (ha0Var2 != null) {
                    ha0Var2.N3(s0Var);
                }
            } else if ((ha0Var instanceof ca) && ha0Var2 != null && !((ca) ha0Var).K3(ha0Var2.C3())) {
                com.tencent.mm.sdk.platformtools.m2.s("Finder.DescPanelUIC", "updatePanelItems don't hide " + ha0Var2 + " for " + ha0Var, null);
            } else if (ha0Var2 != null) {
                ha0Var2.G3(s0Var);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        E3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        dead();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        alive();
    }
}
