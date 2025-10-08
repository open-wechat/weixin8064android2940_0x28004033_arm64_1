package com.tencent.mm.plugin.finder.preload.tabPreload;

import androidx.lifecycle.k0;
import bv4.n0;
import cj2.a;
import cj2.c;
import cj2.d0;
import cj2.i1;
import cj2.p;
import cj2.q;
import cj2.t;
import cj2.w;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.HomeUITabChangeEvent;
import com.tencent.mm.plugin.finder.extension.reddot.l9;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.wcdb.core.Database;
import d05.o0;
import dz0.w6;
import iw1.e0;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.o;
import nt0.kc;
import nt0.w1;
import oh5.g;
import oh5.h;
import oh5.n;
import oy1.e;
import ph5.c0;
import rg0.j1;
import to2.l0;
import wq4.po2;

/* loaded from: classes2.dex */
public final class FinderStreamTabPreloadCore extends o0 implements k0 {

    /* renamed from: e */
    public final List f115630e;

    /* renamed from: f */
    public final g f115631f;

    /* renamed from: g */
    public final FinderStreamTabPreloadCore$mainUiIndexChangeListener$1 f115632g;

    /* renamed from: h */
    public int f115633h;

    /* JADX WARN: Type inference failed for: r1v1, types: [com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore$mainUiIndexChangeListener$1] */
    public FinderStreamTabPreloadCore() {
        a20 a20Var = a20.f118939a;
        this.f115630e = ((Boolean) ((o32.g) ((n) a20.L).getValue()).p()).booleanValue() ? c0.i(new t(this), new p(this), new q(this), new w(this)) : c0.i(new t(this), new p(this), new q(this));
        this.f115631f = h.a(cj2.h.f24084d);
        final b0 b0Var = b0.f50648d;
        this.f115632g = new IListener<HomeUITabChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore$mainUiIndexChangeListener$1
            {
                this.__eventId = -1095690568;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                HomeUITabChangeEvent event = (HomeUITabChangeEvent) iEvent;
                o.g(event, "event");
                int i16 = event.f51785g.f213766a;
                boolean z16 = false;
                boolean z17 = true;
                FinderStreamTabPreloadCore finderStreamTabPreloadCore = this.f115634d;
                if (i16 != 2) {
                    for (i1 i1Var : finderStreamTabPreloadCore.f115630e) {
                        i1Var.f24101h.set(false);
                        boolean zN = i1Var.n();
                        AtomicBoolean atomicBoolean = i1Var.f24100g;
                        String str = i1Var.f24096c;
                        if (zN) {
                            m2.j(str, "performExitFindMoreFriendTab: foreground prefetch open, runnable triggerSource=" + i1Var.f24108o.f24033f, null);
                            atomicBoolean.set(true);
                            if (i1Var.f24094a == i1Var.f24095b.F3()) {
                                long jF = i1Var.f();
                                boolean z18 = i1Var.f24099f.get();
                                m2.j(str, "performExitFindMoreFriendTab: delay=" + jF + ", isBackground=" + z18, null);
                                if (!z18) {
                                    i1Var.f24098e.a(i1Var.f24108o, jF, "performExitFindMoreFriendTab", a.f24028e);
                                }
                            }
                        } else if (atomicBoolean.compareAndSet(true, false)) {
                            m2.j(str, "performExitFindMoreFriendTab:", null);
                            i1Var.f24098e.c("performExitFindMoreFriendTab");
                            kc.c();
                        }
                    }
                    return false;
                }
                for (i1 i1Var2 : finderStreamTabPreloadCore.f115630e) {
                    boolean zN2 = i1Var2.n();
                    AtomicBoolean atomicBoolean2 = i1Var2.f24100g;
                    String str2 = i1Var2.f24096c;
                    if (zN2) {
                        m2.j(str2, "performEnterFindMoreFriendTab: foreground prefetch open", null);
                        atomicBoolean2.set(z17);
                    }
                    boolean zCompareAndSet = i1Var2.f24101h.compareAndSet(z16, z17);
                    if ((atomicBoolean2.compareAndSet(z16, z17) || zN2) && !i1Var2.f24097d) {
                        int iF3 = i1Var2.f24095b.F3();
                        int i17 = i1Var2.f24094a;
                        if (i17 == iF3) {
                            long jF2 = i1Var2.f();
                            boolean z19 = i1Var2.j().G0(l9.a(i17)) != null ? z17 : z16;
                            if (!zN2) {
                                m2.j(str2, "performEnterFindMoreFriendTab: case2, hasRedDot=" + z19 + ", delay=" + jF2, null);
                                c.b(i1Var2.f24098e, i1Var2.f24108o, jF2, "performEnterFindMoreFriendTab#2", null, 8, null);
                            } else if (zCompareAndSet) {
                                cj2.o0 o0Var = i1Var2.f24108o;
                                long jC = (o0Var.f24032e + o0Var.f24031d) - kc.c();
                                m2.j(str2, "performEnterFindMoreFriendTab: case1, hasRedDot=" + z19 + ", delay=" + jF2 + ", postDelayDelta=" + jC + ", lastTriggerSource=" + o0Var.f24033f, null);
                                if (jC < 0 || jC > jF2) {
                                    c.b(i1Var2.f24098e, i1Var2.f24108o, jF2, "performEnterFindMoreFriendTab#1", null, 8, null);
                                }
                            }
                            i1Var2.s("performEnterFindMoreFriendTab");
                        }
                    }
                    z16 = false;
                    z17 = true;
                }
                return false;
            }
        };
        this.f115633h = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long A3(int r8) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore.A3(int):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long B3(int r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 535
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore.B3(int, boolean):long");
    }

    public final long C3(int i16, boolean z16, boolean z17) {
        long jG3;
        int integer;
        int iIntValue;
        if (z16) {
            if (i16 == 1) {
                a20 a20Var = a20.f118939a;
                g gVar = a20.M1;
                if (((Number) ((o32.g) ((n) gVar).getValue()).p()).intValue() >= 0) {
                    iIntValue = ((Number) ((o32.g) ((n) gVar).getValue()).p()).intValue();
                    jG3 = iIntValue;
                } else {
                    integer = E3().getInteger(21);
                    jG3 = integer * 1000;
                }
            } else if (i16 == 2) {
                a20 a20Var2 = a20.f118939a;
                g gVar2 = a20.O1;
                if (((Number) ((o32.g) ((n) gVar2).getValue()).p()).intValue() >= 0) {
                    iIntValue = ((Number) ((o32.g) ((n) gVar2).getValue()).p()).intValue();
                    jG3 = iIntValue;
                } else {
                    integer = E3().getInteger(23);
                    jG3 = integer * 1000;
                }
            } else if (i16 == 3) {
                a20 a20Var3 = a20.f118939a;
                g gVar3 = a20.L1;
                if (((Number) ((o32.g) ((n) gVar3).getValue()).p()).intValue() >= 0) {
                    iIntValue = ((Number) ((o32.g) ((n) gVar3).getValue()).p()).intValue();
                    jG3 = iIntValue;
                } else {
                    integer = E3().getInteger(20);
                    jG3 = integer * 1000;
                }
            } else if (i16 != 4) {
                jG3 = 0;
            } else {
                a20 a20Var4 = a20.f118939a;
                g gVar4 = a20.N1;
                if (((Number) ((o32.g) ((n) gVar4).getValue()).p()).intValue() >= 0) {
                    iIntValue = ((Number) ((o32.g) ((n) gVar4).getValue()).p()).intValue();
                    jG3 = iIntValue;
                } else {
                    integer = E3().getInteger(22);
                    jG3 = integer * 1000;
                }
            }
            if (jG3 > 0 && z17) {
                long jA3 = A3(i16);
                m2.j("Finder.StreamTabPreloadCore", "getNewRedDotPreloadInterval: get cache valid time, tabType=" + i16 + " prefetchInterval=" + jG3 + "ms cacheValidTime=" + jA3 + "ms", null);
                if (jA3 > 0 && jA3 > jG3) {
                    jG3 = jA3;
                }
            }
            m2.j("Finder.StreamTabPreloadCore", "getNewRedDotPreloadInterval: tabType=" + i16 + " time=" + jG3 + "ms ", null);
            if (jG3 <= 0) {
                jG3 = Database.DictDefaultMatchValue;
            }
        } else {
            jG3 = G3(i16, z17);
        }
        if (z16 && jG3 == Database.DictDefaultMatchValue) {
            m2.e("Finder.StreamTabPreloadCore", "getOutsideIntervalTime: redDotInterval is 0, tabType=" + i16, null);
            jG3 = G3(i16, z17);
        }
        m2.j("Finder.StreamTabPreloadCore", "getOutsideIntervalTime: tabType=" + i16 + " isRedDotPreload=" + z16 + " hasCache = " + z17 + ", time=" + jG3 + "ms ", null);
        return jG3 <= 0 ? Database.DictDefaultMatchValue : jG3;
    }

    public final i1 D3(int i16) {
        Object next;
        Iterator it = this.f115630e.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((i1) next).f24094a == i16) {
                break;
            }
        }
        return (i1) next;
    }

    public final po2 E3() {
        po2 po2Var = new po2();
        try {
            Object objM = j1.u().d().m(y2.USERINFO_FINDER_TIMELINE_PRELOAD_REFRESH_CONFIG_STRING_SYNC, "");
            o.e(objM, "null cannot be cast to non-null type kotlin.String");
            po2Var.parseFrom(x8.h((String) objM));
            a20 a20Var = a20.f118939a;
            if (((Number) ((o32.g) ((n) a20.V7).getValue()).p()).intValue() > 0) {
                po2Var.set(32, Boolean.TRUE);
                po2Var.set(33, 30);
            }
        } catch (Exception e16) {
            m2.n("Finder.StreamTabPreloadCore", e16, "", new Object[0]);
        }
        return po2Var;
    }

    public final int F3() {
        return ((l0) ((n) this.f115631f).getValue()).E3();
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long G3(int r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore.G3(int, boolean):long");
    }

    public final boolean I3(d0 source) {
        o.g(source, "source");
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((o32.g) ((n) a20.f119071ic).getValue()).p()).booleanValue()) {
            m2.s("Finder.StreamTabPreloadCore", "isEnable return for FINDER_FIND_PAGE_PRELOAD_ONE", null);
            return false;
        }
        if (!((w6) n0.c(w6.class)).xg()) {
            m2.j("Finder.StreamTabPreloadCore", "finder entry close then return", null);
            return false;
        }
        if (source == d0.f24051n) {
            return ((Number) ((o32.g) ((n) a20.f119257v3).getValue()).p()).intValue() == 1;
        }
        if ((w1.k() & 34359738368L) != 0) {
            m2.j("Finder.StreamTabPreloadCore", "finder find more ui entry close then return", null);
            return false;
        }
        boolean z16 = ((e) ((e0) n0.c(e0.class))).sa(iw1.d0.clicfg_finder_preload_tab_refresh_enable, 1) == 1;
        m2.j("FinderConfig", "[GET] isEnablePreloadStreamRefresh=" + z16, null);
        if (z16) {
            return true;
        }
        m2.j("Finder.StreamTabPreloadCore", "isEnablePreloadStreamRefresh false then return", null);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void J3(com.tencent.mm.plugin.finder.extension.reddot.ra r17, boolean r18) throws java.lang.Throwable {
        /*
            r16 = this;
            r0 = r17
            java.lang.String r1 = "ctrInfo"
            kotlin.jvm.internal.o.g(r0, r1)
            wq4.lk2 r0 = r0.field_ctrInfo
            int r0 = r0.f404135e
            r1 = 7
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L2c
            r1 = 8
            if (r0 == r1) goto L28
            r1 = 17
            if (r0 == r1) goto L2c
            r1 = 1003(0x3eb, float:1.406E-42)
            if (r0 == r1) goto L26
            r1 = 1004(0x3ec, float:1.407E-42)
            if (r0 == r1) goto L24
            r1 = r16
            r0 = r2
            goto L2f
        L24:
            r0 = 4
            goto L29
        L26:
            r0 = 2
            goto L29
        L28:
            r0 = 3
        L29:
            r1 = r16
            goto L2f
        L2c:
            r1 = r16
            r0 = r3
        L2f:
            cj2.i1 r4 = r1.D3(r0)
            r5 = 0
            if (r4 == 0) goto L4c
            if (r18 == 0) goto L3f
            boolean r6 = r4.f24097d
            if (r6 == 0) goto L3d
            goto L3f
        L3d:
            r6 = r2
            goto L40
        L3f:
            r6 = r3
        L40:
            if (r6 == 0) goto L43
            goto L44
        L43:
            r4 = r5
        L44:
            if (r4 == 0) goto L4c
            java.lang.String r2 = "RedDotRevoke"
            boolean r2 = r4.e(r3, r2)
        L4c:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "[onRedDotRevoke] tabType="
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            java.lang.String r3 = "Finder.StreamTabPreloadCore"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r5)
            if (r2 == 0) goto L70
            cj2.g r6 = cj2.g.f24080a
            r7 = 0
            r8 = 0
            r9 = 3
            r10 = 3
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 115(0x73, float:1.61E-43)
            r15 = 0
            cj2.g.a(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
        L70:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore.J3(com.tencent.mm.plugin.finder.extension.reddot.ra, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01a4  */
    @Override // androidx.lifecycle.k0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onChanged(java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore.onChanged(java.lang.Object):void");
    }
}
