package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGiftTextView;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import wq4.jo1;
import wq4.rk1;
import wq4.uo1;
import wq4.wc1;

/* loaded from: classes3.dex */
public final class kn extends i implements ld2.f1 {
    public static final int N;
    public static final float P;
    public static final float Q;
    public static final float R;
    public static final int S;
    public static final int T;
    public static final int U;
    public static final boolean V;
    public final Map A;
    public final Map B;
    public final Map C;
    public final Map D;
    public final LinkedList E;
    public final ConcurrentHashMap F;
    public final ConcurrentHashMap G;
    public final com.tencent.mm.sdk.platformtools.e4 H;
    public final com.tencent.mm.sdk.platformtools.q3 I;

    /* renamed from: J */
    public volatile boolean f107197J;
    public be2.a K;
    public int L;
    public int M;

    /* renamed from: p */
    public final aj0.c f107198p;

    /* renamed from: q */
    public final ld2.j1 f107199q;

    /* renamed from: r */
    public final ViewGroup f107200r;

    /* renamed from: s */
    public final boolean f107201s;

    /* renamed from: t */
    public final int f107202t;

    /* renamed from: u */
    public final int f107203u;

    /* renamed from: v */
    public final RelativeLayout f107204v;

    /* renamed from: w */
    public final RelativeLayout f107205w;

    /* renamed from: x */
    public final RelativeLayout f107206x;

    /* renamed from: y */
    public final RelativeLayout f107207y;

    /* renamed from: z */
    public final int f107208z;

    static {
        x52.nl nlVar = x52.nl.f420402a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) x52.nl.f420524p1).getValue()).p()).intValue() * 1000;
        N = iIntValue;
        int i16 = 500 / (iIntValue + 500);
        P = com.tencent.mm.sdk.platformtools.a3.f181964e.getDimension(R.dimen.cn);
        Q = com.tencent.mm.sdk.platformtools.a3.f181964e.getDimension(R.dimen.bl);
        R = com.tencent.mm.sdk.platformtools.a3.f181964e.getDimension(R.dimen.db);
        com.tencent.mm.sdk.platformtools.a3.f181964e.getDimension(R.dimen.db);
        S = com.tencent.mm.sdk.platformtools.a3.f181964e.getDimensionPixelOffset(R.dimen.c9);
        T = s65.x.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 3.0f);
        U = (int) com.tencent.mm.sdk.platformtools.a3.f181964e.getDimension(R.dimen.cf);
        V = ((Number) ((o32.g) ((oh5.n) x52.nl.f420595y0).getValue()).p()).intValue() == 0 && qb2.nc.f334681a.e() != null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kn(ViewGroup root, aj0.c statusMonitor, ld2.j1 iGiftQueue, ViewGroup outerSpaceParent, boolean z16) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(iGiftQueue, "iGiftQueue");
        kotlin.jvm.internal.o.g(outerSpaceParent, "outerSpaceParent");
        this.f107198p = statusMonitor;
        this.f107199q = iGiftQueue;
        this.f107200r = outerSpaceParent;
        this.f107201s = z16;
        x52.nl nlVar = x52.nl.f420402a;
        this.f107202t = ((Number) ((o32.g) ((oh5.n) x52.nl.f420540r1).getValue()).p()).intValue();
        this.f107203u = ((Number) ((o32.g) ((oh5.n) x52.nl.f420548s1).getValue()).p()).intValue();
        this.E = new LinkedList();
        this.F = new ConcurrentHashMap();
        this.G = new ConcurrentHashMap();
        this.H = new com.tencent.mm.sdk.platformtools.e4("FinderLiveGiftQueuePlugin::Timer", (com.tencent.mm.sdk.platformtools.d4) new en(this), false);
        View viewFindViewById = root.findViewById(R.id.f35);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById;
        this.f107204v = relativeLayout;
        View viewFindViewById2 = root.findViewById(R.id.f37);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        RelativeLayout relativeLayout2 = (RelativeLayout) viewFindViewById2;
        this.f107205w = relativeLayout2;
        View viewFindViewById3 = root.findViewById(R.id.f36);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        RelativeLayout relativeLayout3 = (RelativeLayout) viewFindViewById3;
        this.f107206x = relativeLayout3;
        View viewInflate = LayoutInflater.from(root.getContext()).inflate(R.layout.arg, root, false);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.widget.RelativeLayout");
        RelativeLayout relativeLayout4 = (RelativeLayout) viewInflate;
        this.f107207y = relativeLayout4;
        Map mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap(3));
        kotlin.jvm.internal.o.f(mapSynchronizedMap, "synchronizedMap(...)");
        this.A = mapSynchronizedMap;
        mapSynchronizedMap.put(relativeLayout, new dm(this, relativeLayout, 0, z16, false, false, false, 0, 120, null));
        mapSynchronizedMap.put(relativeLayout2, new dm(this, relativeLayout2, 1, z16, false, false, false, 0, 120, null));
        mapSynchronizedMap.put(relativeLayout3, new dm(this, relativeLayout3, 2, z16, true, false, false, 0, 112, null));
        dm dmVar = new dm(this, relativeLayout4, 1000, z16, false, false, false, 0, 120, null);
        dmVar.f106421w = true;
        dmVar.f106404f.getAndSet(true);
        dmVar.f106419u = "";
        mapSynchronizedMap.put(relativeLayout4, dmVar);
        this.f107208z = mapSynchronizedMap.size();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(3);
        this.B = concurrentHashMap;
        concurrentHashMap.put(relativeLayout, y1(this, relativeLayout, false, null, 6, null));
        concurrentHashMap.put(relativeLayout2, y1(this, relativeLayout2, false, null, 6, null));
        concurrentHashMap.put(relativeLayout3, y1(this, relativeLayout3, false, null, 6, null));
        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap(3);
        this.C = concurrentHashMap2;
        concurrentHashMap2.put(relativeLayout, z1(relativeLayout, false));
        concurrentHashMap2.put(relativeLayout2, z1(relativeLayout2, false));
        concurrentHashMap2.put(relativeLayout3, z1(relativeLayout3, false));
        Map mapSynchronizedMap2 = Collections.synchronizedMap(new LinkedHashMap());
        kotlin.jvm.internal.o.f(mapSynchronizedMap2, "synchronizedMap(...)");
        this.D = mapSynchronizedMap2;
        Iterator it = mapSynchronizedMap.values().iterator();
        while (it.hasNext()) {
            FinderLiveGiftTextView finderLiveGiftTextView = ((dm) it.next()).f106412n.f106545g;
            if (finderLiveGiftTextView != null) {
                md2.k4.f304092a.a3(finderLiveGiftTextView);
            }
        }
        com.tencent.mm.sdk.platformtools.q3 q3Var = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper(), new vl(this));
        this.I = q3Var;
        q3Var.setLogging(false);
        boolean z17 = V;
        if (z17) {
            RelativeLayout relativeLayout5 = this.f107204v;
            if (relativeLayout5 != null) {
                relativeLayout5.setVisibility(8);
            }
            RelativeLayout relativeLayout6 = this.f107205w;
            if (relativeLayout6 != null) {
                relativeLayout6.setVisibility(8);
            }
            RelativeLayout relativeLayout7 = this.f107206x;
            if (relativeLayout7 != null) {
                relativeLayout7.setVisibility(8);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "ENABLE_TEST:" + z17, null);
        this.K = be2.a.f14702f;
        this.M = 8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1001:0x097e  */
    /* JADX WARN: Removed duplicated region for block: B:1003:0x0984  */
    /* JADX WARN: Removed duplicated region for block: B:644:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:655:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:658:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:712:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:741:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:742:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:752:0x0591  */
    /* JADX WARN: Removed duplicated region for block: B:755:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:827:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:845:0x06de  */
    /* JADX WARN: Removed duplicated region for block: B:918:0x082c  */
    /* JADX WARN: Removed duplicated region for block: B:977:0x0911  */
    /* JADX WARN: Removed duplicated region for block: B:980:0x091b  */
    /* JADX WARN: Removed duplicated region for block: B:983:0x0924  */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v27, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v131 */
    /* JADX WARN: Type inference failed for: r3v14, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARN: Type inference failed for: r5v100 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22, types: [android.view.ViewGroup$MarginLayoutParams] */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32, types: [android.view.ViewGroup$MarginLayoutParams] */
    /* JADX WARN: Type inference failed for: r5v99 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21, types: [android.view.ViewGroup$MarginLayoutParams] */
    /* JADX WARN: Type inference failed for: r8v86 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void S1(com.tencent.mm.plugin.finder.live.plugin.kn r37, com.tencent.mm.plugin.finder.live.plugin.dm r38, ld2.g1 r39, boolean r40, int r41, java.lang.Object r42) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2541
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.kn.S1(com.tencent.mm.plugin.finder.live.plugin.kn, com.tencent.mm.plugin.finder.live.plugin.dm, ld2.g1, boolean, int, java.lang.Object):void");
    }

    public static /* synthetic */ ValueAnimator y1(kn knVar, ViewGroup viewGroup, boolean z16, ValueAnimator valueAnimator, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        if ((i16 & 4) != 0) {
            valueAnimator = null;
        }
        return knVar.x1(viewGroup, z16, valueAnimator);
    }

    public final void A1(ViewGroup viewGroup) {
        dm dmVar = (dm) this.A.get(viewGroup);
        if (dmVar != null) {
            dmVar.a();
            dmVar.f106420v.getAndSet(false);
        }
        viewGroup.setVisibility(8);
    }

    public final void B1(ViewGroup viewGroup) {
        dm dmVar = (dm) this.A.get(viewGroup);
        if (dmVar != null) {
            dmVar.f106420v.getAndSet(true);
        }
    }

    public final Map.Entry C1() {
        List listV = vk5.d0.v(vk5.d0.h(ph5.e1.s(this.A), mm.f107463d));
        if (!listV.isEmpty()) {
            return (Map.Entry) listV.get(0);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:189:0x0102  */
    @Override // aj0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void D0(java.util.LinkedHashMap r21) {
        /*
            Method dump skipped, instructions count: 621
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.kn.D0(java.util.LinkedHashMap):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String D1(java.lang.String r6, be2.a r7) {
        /*
            r5 = this;
            java.lang.Class<zd2.d4> r0 = zd2.d4.class
            androidx.lifecycle.c1 r0 = r5.P0(r0)
            zd2.d4 r0 = (zd2.d4) r0
            com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData r0 = r0.B
            java.lang.Object r0 = r0.getValue()
            l92.c r0 = (l92.c) r0
            r1 = 0
            if (r0 == 0) goto L3b
            java.util.LinkedList r0 = r0.f296817a
            if (r0 == 0) goto L3b
            java.util.Iterator r0 = r0.iterator()
        L1b:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L33
            java.lang.Object r2 = r0.next()
            r3 = r2
            l92.a r3 = (l92.a) r3
            java.lang.String r3 = r3.b()
            boolean r3 = kotlin.jvm.internal.o.b(r3, r6)
            if (r3 == 0) goto L1b
            goto L34
        L33:
            r2 = r1
        L34:
            l92.a r2 = (l92.a) r2
            if (r2 == 0) goto L3b
            l92.h r0 = r2.f296807b
            goto L3c
        L3b:
            r0 = r1
        L3c:
            if (r0 == 0) goto L41
            int r2 = r0.f296835e
            goto L42
        L41:
            r2 = 1
        L42:
            if (r0 == 0) goto L47
            int r3 = r0.f296839i
            goto L48
        L47:
            r3 = 0
        L48:
            r4 = 2
            boolean r3 = ah0.v.y(r3, r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r6)
            r6 = 64
            r4.append(r6)
            int r7 = r7.ordinal()
            r4.append(r7)
            r4.append(r6)
            r4.append(r2)
            r4.append(r6)
            r4.append(r3)
            r4.append(r6)
            if (r0 == 0) goto L78
            int r6 = r0.f296837g
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
        L78:
            r4.append(r1)
            java.lang.String r6 = r4.toString()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.kn.D1(java.lang.String, be2.a):java.lang.String");
    }

    public final CharSequence E1(FinderContact finderContact, TextView textView, boolean z16, boolean z17) {
        String nickname;
        md2.k4 k4Var = md2.k4.f304092a;
        String strG0 = md2.k4.G0(k4Var, finderContact != null ? finderContact.getUsername() : null, finderContact != null ? finderContact.getNickname() : null, false, 4, null);
        if (((zd2.v0) P0(zd2.v0.class)).O3 && finderContact != null && (nickname = finderContact.getNickname()) != null) {
            strG0 = nickname;
        }
        if (((zd2.v0) P0(zd2.v0.class)).E3()) {
            strG0 = com.tencent.mm.plugin.finder.assist.w2.s(finderContact != null ? finderContact.getUsername() : null, strG0);
            kotlin.jvm.internal.o.f(strG0, "makeAnonymousNameIfIsMySelf(...)");
        }
        String str = strG0;
        if (z17) {
            return str;
        }
        if (z16) {
            return k4Var.g1(str, 4, true);
        }
        int i16 = this.f107202t;
        if (i16 > 0) {
            return k4Var.g1(str, i16, true);
        }
        if (textView == null) {
            return str;
        }
        bv4.m mVarC = bv4.n0.c(dz0.pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        Context context = textView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        TextPaint paint = textView.getPaint();
        kotlin.jvm.internal.o.f(paint, "getPaint(...)");
        return dz0.pa.Ub((dz0.pa) mVarC, context, paint, str, 0, 8, null);
    }

    public final void F1(ViewGroup viewGroup, ld2.g1 g1Var) {
        AtomicBoolean atomicBoolean;
        AtomicBoolean atomicBoolean2;
        AtomicBoolean atomicBoolean3;
        if (viewGroup == null || g1Var == null) {
            return;
        }
        dm dmVar = (dm) this.A.get(viewGroup);
        if ((dmVar == null || (atomicBoolean3 = dmVar.f106402d) == null || true != atomicBoolean3.get()) ? false : true) {
            ah0.v.V(new xm(this, viewGroup, g1Var));
            return;
        }
        dm dmVar2 = (dm) this.A.get(viewGroup);
        if (dmVar2 != null && (atomicBoolean2 = dmVar2.f106402d) != null) {
            atomicBoolean2.getAndSet(true);
        }
        dm dmVar3 = (dm) this.A.get(viewGroup);
        if (dmVar3 != null && (atomicBoolean = dmVar3.f106404f) != null) {
            atomicBoolean.getAndSet(kotlin.jvm.internal.o.b(g1Var.f297636n, "PRECIOUS_GIFT_SCHEDULE_NORMAL") || kotlin.jvm.internal.o.b(g1Var.f297636n, "PRECIOUS_GIFT_SCHEDULE_AS_ATTACH_GIFT"));
        }
        dm dmVar4 = (dm) this.A.get(viewGroup);
        if (dmVar4 != null) {
            String str = g1Var.f297633h;
            if (str == null) {
                str = "";
            }
            dmVar4.f106406h = str;
        }
        y62.cw cwVar = (y62.cw) T0(y62.cw.class);
        if (cwVar != null) {
            cwVar.U3(g1Var);
        }
        l72.k kVar = (l72.k) T0(l72.k.class);
        if (kVar != null) {
            kVar.O3(g1Var);
        }
        ah0.v.V(new nm(viewGroup, this, g1Var));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r9v5 */
    public final void G1(be2.a aVar, LinkedHashMap linkedHashMap, List list) {
        ?? r96;
        Object next;
        boolean z16;
        ViewGroup viewGroup;
        boolean z17;
        String str;
        boolean z18;
        Object obj;
        boolean z19;
        xd2.p next2;
        Object next3;
        w1();
        boolean z26 = false;
        L1(0);
        Iterator it = this.F.entrySet().iterator();
        while (true) {
            r96 = 0;
            Object obj2 = null;
            if (!it.hasNext()) {
                break;
            }
            ViewGroup viewGroup2 = (ViewGroup) ((Map.Entry) it.next()).getValue();
            dm dmVar = (dm) this.A.get(viewGroup2);
            List list2 = ((zd2.d4) P0(zd2.d4.class)).f443706s;
            kotlin.jvm.internal.o.f(list2, "<get-anchorPkMicUserList>(...)");
            synchronized (list2) {
                Iterator it5 = list2.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it5.next();
                    if (kotlin.jvm.internal.o.b(dmVar != null ? dmVar.f106419u : null, ((xd2.p) next3).f422721c)) {
                        break;
                    }
                }
            }
            if (next3 == null) {
                if (TextUtils.equals(((zd2.v0) P0(zd2.v0.class)).f444185n, dmVar != null ? dmVar.f106419u : null)) {
                    continue;
                } else {
                    synchronized (list) {
                        Iterator it6 = list.iterator();
                        while (true) {
                            if (!it6.hasNext()) {
                                break;
                            }
                            Object next4 = it6.next();
                            if (TextUtils.equals(((xd2.p) next4).f422721c, dmVar != null ? dmVar.f106419u : null)) {
                                obj2 = next4;
                                break;
                            }
                        }
                    }
                    if (obj2 == null) {
                        R1(viewGroup2);
                        it.remove();
                    }
                }
            }
        }
        boolean zP3 = ((zd2.p2) P0(zd2.p2.class)).P3();
        boolean z27 = false;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            CharSequence charSequence = (CharSequence) entry.getKey();
            if ((charSequence == null || charSequence.length() == 0) ? true : z26) {
                obj = r96;
            } else {
                List list3 = ((zd2.d4) P0(zd2.d4.class)).f443706s;
                kotlin.jvm.internal.o.f(list3, "<get-anchorPkMicUserList>(...)");
                synchronized (list3) {
                    Iterator it7 = list3.iterator();
                    while (true) {
                        if (it7.hasNext()) {
                            next = it7.next();
                            if (kotlin.jvm.internal.o.b(entry.getKey(), ((xd2.p) next).f422719a)) {
                                break;
                            }
                        } else {
                            next = r96;
                            break;
                        }
                    }
                }
                xd2.p pVar = (xd2.p) next;
                if (pVar == null) {
                    synchronized (list) {
                        Iterator it8 = list.iterator();
                        while (true) {
                            if (it8.hasNext()) {
                                next2 = it8.next();
                                if (((String) entry.getKey()).equals(((xd2.p) next2).f422719a)) {
                                    break;
                                }
                            } else {
                                next2 = r96;
                                break;
                            }
                        }
                    }
                    pVar = next2;
                }
                String strD1 = D1((String) entry.getKey(), aVar);
                ka2.w wVar = (ka2.w) W0(ka2.w.class);
                cb2.m mVarY1 = wVar != null ? wVar.y1((String) entry.getKey()) : r96;
                if (mVarY1 != null) {
                    ViewGroup giftRootView = mVarY1.getGiftRootView();
                    if (giftRootView != null) {
                        z19 = zP3;
                    } else {
                        giftRootView = this.f107204v;
                        z27 = true;
                        z19 = z26;
                    }
                    z16 = z27;
                    viewGroup = giftRootView;
                    z17 = z19;
                } else {
                    z16 = z27;
                    viewGroup = r96;
                    z17 = zP3;
                }
                if (this.F.containsKey(strD1) && kotlin.jvm.internal.o.b(this.F.get(strD1), viewGroup)) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "onNormalMicUserChange: adjustContainerLocation, sdkUserId = " + ((String) entry.getKey()) + " isUseCustomMode: " + zP3, r96);
                } else {
                    if (pVar == null || (str = pVar.f422721c) == null) {
                        str = ((zd2.v0) P0(zd2.v0.class)).f444185n;
                    }
                    String str2 = str;
                    if (mVarY1 != null && viewGroup != null) {
                        Object obj3 = this.F.get(strD1);
                        ViewGroup viewGroup3 = obj3 instanceof ViewGroup ? (ViewGroup) obj3 : r96;
                        if (viewGroup3 != null) {
                            R1(viewGroup3);
                        }
                        ViewGroup viewGroup4 = viewGroup;
                        z18 = z16;
                        I1(viewGroup, str2, z17, z17, ((Rect) entry.getValue()).width(), mVarY1.getGiftInAnimator());
                        this.F.put(strD1, viewGroup4);
                        this.G.put(viewGroup4, mVarY1);
                        obj = null;
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "onNormalMicUserChange: outerSpaceMap add new entry, key = " + ((String) entry.getKey()) + ", value = " + viewGroup4 + ", outSpaceWidth:" + ((Rect) entry.getValue()).width() + " isNeedUserDefaultContainer: " + z18, null);
                    }
                    z27 = z18;
                }
                obj = r96;
                z18 = z16;
                z27 = z18;
            }
            r96 = obj;
            z26 = false;
        }
        if (z27) {
            B1(this.f107204v);
            this.f107204v.setAlpha(1.0f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:289:0x0047 A[Catch: all -> 0x0392, TryCatch #1 {, blocks: (B:269:0x0001, B:271:0x0016, B:273:0x0022, B:275:0x0026, B:280:0x0031, B:281:0x0038, B:283:0x0041, B:287:0x0045, B:288:0x0046, B:289:0x0047, B:295:0x0054, B:298:0x005f, B:301:0x006a, B:304:0x0073, B:305:0x007f, B:307:0x0088, B:308:0x0089, B:310:0x008e, B:311:0x008f, B:312:0x0090, B:314:0x009e, B:316:0x00aa, B:318:0x00b6, B:323:0x00c3, B:325:0x00c8, B:327:0x00d2, B:332:0x00dd, B:334:0x00e9, B:335:0x00ec, B:336:0x00ee, B:344:0x0122, B:345:0x0123, B:346:0x012b, B:348:0x0131, B:349:0x0163, B:351:0x016a, B:352:0x016b, B:353:0x017b, B:356:0x0183, B:358:0x0186, B:362:0x0192, B:366:0x019b, B:369:0x01bf, B:372:0x01c7, B:373:0x01c9, B:386:0x020a, B:387:0x020b, B:388:0x0213, B:390:0x0219, B:392:0x0231, B:394:0x0239, B:395:0x0242, B:399:0x0254, B:401:0x0275, B:403:0x0283, B:405:0x0288, B:407:0x028c, B:409:0x0294, B:411:0x029c, B:413:0x02a6, B:415:0x02be, B:420:0x02d0, B:422:0x02da, B:432:0x0318, B:435:0x033a, B:437:0x0344, B:444:0x0356, B:446:0x0360, B:447:0x0363, B:448:0x0375, B:450:0x037b, B:453:0x037f, B:454:0x0380, B:424:0x02e4, B:426:0x02ee, B:431:0x02f9, B:404:0x0286, B:400:0x0265, B:456:0x0382, B:457:0x0383, B:459:0x0385, B:460:0x0386, B:462:0x0388, B:463:0x0389, B:464:0x038a, B:468:0x0390, B:469:0x0391, B:374:0x01ca, B:375:0x01d7, B:377:0x01dd, B:379:0x01f1, B:384:0x01fe, B:354:0x017c, B:282:0x0039, B:350:0x0164, B:306:0x0080, B:449:0x0376, B:337:0x00ef, B:338:0x00fc, B:340:0x0102, B:342:0x0116), top: B:475:0x0001, inners: #0, #2, #3, #4, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:314:0x009e A[Catch: all -> 0x0392, TryCatch #1 {, blocks: (B:269:0x0001, B:271:0x0016, B:273:0x0022, B:275:0x0026, B:280:0x0031, B:281:0x0038, B:283:0x0041, B:287:0x0045, B:288:0x0046, B:289:0x0047, B:295:0x0054, B:298:0x005f, B:301:0x006a, B:304:0x0073, B:305:0x007f, B:307:0x0088, B:308:0x0089, B:310:0x008e, B:311:0x008f, B:312:0x0090, B:314:0x009e, B:316:0x00aa, B:318:0x00b6, B:323:0x00c3, B:325:0x00c8, B:327:0x00d2, B:332:0x00dd, B:334:0x00e9, B:335:0x00ec, B:336:0x00ee, B:344:0x0122, B:345:0x0123, B:346:0x012b, B:348:0x0131, B:349:0x0163, B:351:0x016a, B:352:0x016b, B:353:0x017b, B:356:0x0183, B:358:0x0186, B:362:0x0192, B:366:0x019b, B:369:0x01bf, B:372:0x01c7, B:373:0x01c9, B:386:0x020a, B:387:0x020b, B:388:0x0213, B:390:0x0219, B:392:0x0231, B:394:0x0239, B:395:0x0242, B:399:0x0254, B:401:0x0275, B:403:0x0283, B:405:0x0288, B:407:0x028c, B:409:0x0294, B:411:0x029c, B:413:0x02a6, B:415:0x02be, B:420:0x02d0, B:422:0x02da, B:432:0x0318, B:435:0x033a, B:437:0x0344, B:444:0x0356, B:446:0x0360, B:447:0x0363, B:448:0x0375, B:450:0x037b, B:453:0x037f, B:454:0x0380, B:424:0x02e4, B:426:0x02ee, B:431:0x02f9, B:404:0x0286, B:400:0x0265, B:456:0x0382, B:457:0x0383, B:459:0x0385, B:460:0x0386, B:462:0x0388, B:463:0x0389, B:464:0x038a, B:468:0x0390, B:469:0x0391, B:374:0x01ca, B:375:0x01d7, B:377:0x01dd, B:379:0x01f1, B:384:0x01fe, B:354:0x017c, B:282:0x0039, B:350:0x0164, B:306:0x0080, B:449:0x0376, B:337:0x00ef, B:338:0x00fc, B:340:0x0102, B:342:0x0116), top: B:475:0x0001, inners: #0, #2, #3, #4, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x00c8 A[Catch: all -> 0x0392, TryCatch #1 {, blocks: (B:269:0x0001, B:271:0x0016, B:273:0x0022, B:275:0x0026, B:280:0x0031, B:281:0x0038, B:283:0x0041, B:287:0x0045, B:288:0x0046, B:289:0x0047, B:295:0x0054, B:298:0x005f, B:301:0x006a, B:304:0x0073, B:305:0x007f, B:307:0x0088, B:308:0x0089, B:310:0x008e, B:311:0x008f, B:312:0x0090, B:314:0x009e, B:316:0x00aa, B:318:0x00b6, B:323:0x00c3, B:325:0x00c8, B:327:0x00d2, B:332:0x00dd, B:334:0x00e9, B:335:0x00ec, B:336:0x00ee, B:344:0x0122, B:345:0x0123, B:346:0x012b, B:348:0x0131, B:349:0x0163, B:351:0x016a, B:352:0x016b, B:353:0x017b, B:356:0x0183, B:358:0x0186, B:362:0x0192, B:366:0x019b, B:369:0x01bf, B:372:0x01c7, B:373:0x01c9, B:386:0x020a, B:387:0x020b, B:388:0x0213, B:390:0x0219, B:392:0x0231, B:394:0x0239, B:395:0x0242, B:399:0x0254, B:401:0x0275, B:403:0x0283, B:405:0x0288, B:407:0x028c, B:409:0x0294, B:411:0x029c, B:413:0x02a6, B:415:0x02be, B:420:0x02d0, B:422:0x02da, B:432:0x0318, B:435:0x033a, B:437:0x0344, B:444:0x0356, B:446:0x0360, B:447:0x0363, B:448:0x0375, B:450:0x037b, B:453:0x037f, B:454:0x0380, B:424:0x02e4, B:426:0x02ee, B:431:0x02f9, B:404:0x0286, B:400:0x0265, B:456:0x0382, B:457:0x0383, B:459:0x0385, B:460:0x0386, B:462:0x0388, B:463:0x0389, B:464:0x038a, B:468:0x0390, B:469:0x0391, B:374:0x01ca, B:375:0x01d7, B:377:0x01dd, B:379:0x01f1, B:384:0x01fe, B:354:0x017c, B:282:0x0039, B:350:0x0164, B:306:0x0080, B:449:0x0376, B:337:0x00ef, B:338:0x00fc, B:340:0x0102, B:342:0x0116), top: B:475:0x0001, inners: #0, #2, #3, #4, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:486:0x00ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void H1() {
        /*
            Method dump skipped, instructions count: 917
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.kn.H1():void");
    }

    public final void I1(ViewGroup viewGroup, String str, boolean z16, boolean z17, int i16, ValueAnimator valueAnimator) {
        FinderLiveGiftTextView finderLiveGiftTextView;
        if (this.A.size() == this.f107208z) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "registerOuterSpace: disable origin three container", null);
            Map.Entry entryC1 = C1();
            t1(entryC1 != null ? (dm) entryC1.getValue() : null);
            A1(this.f107204v);
            A1(this.f107205w);
            A1(this.f107206x);
        }
        Map map = this.A;
        dm dmVar = new dm(this, viewGroup, map.size(), this.f107201s, false, z16, z17, i16, 8, null);
        dmVar.f106422x.addListener(new xl(dmVar));
        map.put(viewGroup, dmVar);
        dm dmVar2 = (dm) this.A.get(viewGroup);
        if (dmVar2 != null) {
            kotlin.jvm.internal.o.g(str, "<set-?>");
            dmVar2.f106419u = str;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "registerOuterSpace isCustomMode: " + z17 + " : info:" + this.A.get(viewGroup), null);
        Map map2 = this.B;
        ValueAnimator valueAnimatorX1 = x1(viewGroup, z16, valueAnimator);
        valueAnimatorX1.addListener(new um(this, viewGroup, valueAnimatorX1, z16));
        ((ConcurrentHashMap) map2).put(viewGroup, valueAnimatorX1);
        Map map3 = this.C;
        ValueAnimator valueAnimatorZ1 = z1(viewGroup, z16);
        valueAnimatorZ1.addListener(new wm(this, viewGroup));
        ((ConcurrentHashMap) map3).put(viewGroup, valueAnimatorZ1);
        dm dmVar3 = (dm) this.A.get(viewGroup);
        if (dmVar3 == null || (finderLiveGiftTextView = dmVar3.f106412n.f106545g) == null) {
            return;
        }
        md2.k4.f304092a.a3(finderLiveGiftTextView);
    }

    public final void J1(ViewGroup viewGroup, ld2.g1 g1Var) {
        AtomicBoolean atomicBoolean;
        AtomicBoolean atomicBoolean2;
        LinkedHashMap linkedHashMap;
        if (viewGroup == null || g1Var == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "replaceBullet, originSpace BulletShowingInfo=" + this.A.get(viewGroup) + ", giftShowInfo=" + g1Var, null);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = viewGroup;
        String str = g1Var.f297641s;
        dm dmVar = (dm) this.A.get(viewGroup);
        if (!str.equals(dmVar != null ? dmVar.f106419u : null)) {
            Map map = this.A;
            synchronized (map) {
                linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (((dm) entry.getValue()).f106419u.equals(g1Var.f297641s)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            ArrayList arrayList = new ArrayList(linkedHashMap.size());
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add((ViewGroup) ((Map.Entry) it.next()).getKey());
            }
            if (arrayList.isEmpty()) {
                return;
            } else {
                h0Var.f292782d = arrayList.get(0);
            }
        }
        if (!kotlin.jvm.internal.o.b(h0Var.f292782d, viewGroup)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "replaceBullet, targetSpace BulletShowingInfo=" + this.A.get(h0Var.f292782d), null);
            dm dmVar2 = (dm) this.A.get(viewGroup);
            if (dmVar2 != null) {
                dmVar2.a();
            }
        }
        dm dmVar3 = (dm) this.A.get(h0Var.f292782d);
        if (dmVar3 != null) {
            dmVar3.a();
        }
        dm dmVar4 = (dm) this.A.get(h0Var.f292782d);
        if (dmVar4 != null && (atomicBoolean2 = dmVar4.f106402d) != null) {
            atomicBoolean2.getAndSet(true);
        }
        dm dmVar5 = (dm) this.A.get(h0Var.f292782d);
        if (dmVar5 != null && (atomicBoolean = dmVar5.f106404f) != null) {
            atomicBoolean.getAndSet(kotlin.jvm.internal.o.b(g1Var.f297636n, "PRECIOUS_GIFT_SCHEDULE_NORMAL") || kotlin.jvm.internal.o.b(g1Var.f297636n, "PRECIOUS_GIFT_SCHEDULE_AS_ATTACH_GIFT"));
        }
        dm dmVar6 = (dm) this.A.get(h0Var.f292782d);
        if (dmVar6 != null) {
            String str2 = g1Var.f297633h;
            if (str2 == null) {
                str2 = "";
            }
            dmVar6.f106406h = str2;
        }
        y62.cw cwVar = (y62.cw) T0(y62.cw.class);
        if (cwVar != null) {
            cwVar.U3(g1Var);
        }
        l72.k kVar = (l72.k) T0(l72.k.class);
        if (kVar != null) {
            kVar.O3(g1Var);
        }
        ah0.v.V(new ym(this, h0Var, viewGroup, g1Var));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        if (((zd2.e0) P0(zd2.e0.class)).D3()) {
            super.K0(8);
            return;
        }
        if (((zd2.b2) P0(zd2.b2.class)).D3(v0())) {
            super.K0(8);
            this.f106922i = i16;
            return;
        }
        x52.nl nlVar = x52.nl.f420402a;
        if (((Boolean) ((q32.a) ((oh5.n) x52.nl.Q4).getValue()).p()).booleanValue()) {
            i16 = 8;
        }
        super.K0(i16);
        Context context = this.f3734d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (((bd2.v) zVar.a((AppCompatActivity) context).a(bd2.v.class)).f14521e) {
            this.f107200r.setVisibility(8);
        } else {
            L1(this.M);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long K1(java.lang.String r14, boolean r15) {
        /*
            r13 = this;
            qb2.w6 r0 = qb2.w6.f335063a
            z52.h r0 = r0.e(r14)
            r1 = 0
            if (r0 == 0) goto L11
            boolean r0 = r0.Z0()
            r2 = 1
            if (r0 != r2) goto L11
            r1 = r2
        L11:
            if (r1 == 0) goto L16
            r14 = 300(0x12c, double:1.48E-321)
            return r14
        L16:
            x52.nl r0 = x52.nl.f420402a
            o32.g r0 = r0.i()
            java.lang.Object r0 = r0.p()
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            java.util.Map r2 = qb2.w6.f335071i
            java.lang.Object r2 = r2.get(r14)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            java.lang.String r3 = ", value = "
            java.lang.String r4 = "safeGetDuration: id:"
            r5 = 1000(0x3e8, double:4.94E-321)
            r7 = 0
            java.lang.String r8 = "Finder.FinderLiveGiftQueuePlugin"
            if (r15 == 0) goto L7f
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            boolean r9 = kotlin.jvm.internal.o.b(r2, r9)
            if (r9 == 0) goto L7f
            java.util.HashMap r9 = qb2.w6.f335077o
            java.lang.Object r9 = r9.get(r14)
            java.lang.Float r9 = (java.lang.Float) r9
            java.util.HashMap r10 = qb2.w6.f335076n
            java.lang.Object r10 = r10.get(r14)
            java.lang.Long r10 = (java.lang.Long) r10
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>(r4)
            r11.append(r14)
            java.lang.String r12 = ",custom value = "
            r11.append(r12)
            r11.append(r9)
            r11.append(r3)
            r11.append(r10)
            java.lang.String r11 = r11.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r8, r11, r7)
            if (r9 == 0) goto L76
            float r5 = r9.floatValue()
            long r5 = (long) r5
            goto L91
        L76:
            if (r10 == 0) goto L90
            long r9 = r10.longValue()
            long r5 = r9 / r5
            goto L91
        L7f:
            java.util.HashMap r9 = qb2.w6.f335076n
            java.lang.Object r9 = r9.get(r14)
            java.lang.Long r9 = (java.lang.Long) r9
            if (r9 == 0) goto L90
            long r9 = r9.longValue()
            long r5 = r9 / r5
            goto L91
        L90:
            r5 = r0
        L91:
            r9 = 0
            int r9 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            java.lang.String r10 = ", customGiftReady:"
            java.lang.String r11 = ", isCustomGift:"
            if (r9 != 0) goto Lc5
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "safeGetDuration: giftFullPagDurationMap id:"
            r4.<init>(r5)
            r4.append(r14)
            r4.append(r11)
            r4.append(r15)
            r4.append(r10)
            r4.append(r2)
            r4.append(r3)
            java.util.HashMap r15 = qb2.w6.f335076n
            java.lang.Object r14 = r15.get(r14)
            r4.append(r14)
            java.lang.String r14 = r4.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r8, r14, r7)
            goto Le1
        Lc5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r4)
            r0.append(r14)
            r0.append(r11)
            r0.append(r15)
            r0.append(r10)
            r0.append(r2)
            java.lang.String r14 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r8, r14, r7)
            r0 = r5
        Le1:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.kn.K1(java.lang.String, boolean):long");
    }

    public final void L1(int i16) {
        this.M = i16;
        Context context = this.f3734d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (((bd2.v) zVar.a((AppCompatActivity) context).a(bd2.v.class)).f14521e) {
            i16 = 8;
        }
        this.f107200r.setVisibility(i16);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        super.M0(status, bundle);
        if (hm.f106900a[status.ordinal()] == 1) {
            if (bundle != null && bundle.getBoolean("isShow")) {
                K0(8);
            } else {
                K0(0);
            }
        }
    }

    public final boolean M1(dm dmVar, j82.f fVar) {
        boolean z16 = true;
        dm dmVar2 = dmVar.f106402d.get() ^ true ? dmVar : null;
        if (dmVar2 == null) {
            return false;
        }
        dmVar.f106402d.getAndSet(true);
        if (fVar instanceof j82.c) {
            ah0.v.V(new jn(dmVar, (j82.c) fVar, this));
        } else {
            z16 = false;
        }
        if (z16) {
            ah0.v.V(new zm(this, dmVar));
            dmVar2.f106416r = nt0.kc.c();
        }
        ((ld2.e1) this.f107199q).m(fVar);
        return z16;
    }

    public final void N1(j82.f fVar) {
        boolean z16 = fVar instanceof j82.a;
        ld2.j1 j1Var = this.f107199q;
        aj0.c cVar = this.f107198p;
        if (z16) {
            Bundle bundle = new Bundle();
            j82.a aVar = (j82.a) fVar;
            bundle.putByteArray("PARAM_LIVE_GIFT_FUNDING_SUC_MSG", aVar.f278516a.toByteArray());
            Long l16 = aVar.f278517b;
            if (l16 != null) {
                bundle.putLong("PARAM_LIVE_GIFT_FUNDING_ANIM_DURATION", l16.longValue());
            }
            cVar.statusChange(aj0.b.P1, bundle);
            ((ld2.e1) j1Var).m(fVar);
            return;
        }
        if (fVar instanceof j82.g) {
            Bundle bundle2 = new Bundle();
            j82.g gVar = (j82.g) fVar;
            bundle2.putByteArray("PARAM_LIVE_GIFT_FUNDING_SUC_MSG", gVar.f278531a.toByteArray());
            Long l17 = gVar.f278532b;
            if (l17 != null) {
                bundle2.putLong("PARAM_LIVE_GIFT_FUNDING_ANIM_DURATION", l17.longValue());
            }
            cVar.statusChange(aj0.b.P1, bundle2);
            ((ld2.e1) j1Var).m(fVar);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "unMount", null);
        super.O0();
        this.H.d();
        ah0.v.V(new fn(this));
        ((ld2.e1) this.f107199q).n(this);
        for (dm dmVar : this.A.values()) {
            dmVar.f106422x.removeAllListeners();
            dmVar.a();
        }
        Iterator it = ((ConcurrentHashMap) this.B).entrySet().iterator();
        while (it.hasNext()) {
            ((ValueAnimator) ((Map.Entry) it.next()).getValue()).removeAllListeners();
        }
        Iterator it5 = ((ConcurrentHashMap) this.C).entrySet().iterator();
        while (it5.hasNext()) {
            ((ValueAnimator) ((Map.Entry) it5.next()).getValue()).removeAllListeners();
        }
        this.f107197J = false;
        this.I.removeCallbacksAndMessages(null);
    }

    public final void O1(ld2.g1 g1Var, boolean z16) {
        ArrayList arrayList;
        Object next;
        String str;
        wc1 wc1Var;
        jo1 jo1Var;
        LinkedList list;
        wc1 wc1Var2;
        rk1 rk1Var;
        LinkedList list2;
        wc1 wc1Var3;
        boolean z17 = false;
        Object obj = null;
        String string = (g1Var == null || (wc1Var3 = g1Var.f297632g) == null) ? null : wc1Var3.getString(0);
        uo1 uo1Var = g1Var != null ? g1Var.f297643u : null;
        if (kotlin.jvm.internal.o.b(g1Var != null ? g1Var.f297636n : null, "PRECIOUS_GIFT_SCHEDULE_AS_ATTACH_GIFT")) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "showFullScreenPreciousGift giftId:" + string + " PRECIOUS_GIFT_SCHEDULE_AS_ATTACH_GIFT mode. ignore", null);
            return;
        }
        List list3 = ((zd2.d4) P0(zd2.d4.class)).f443714w;
        kotlin.jvm.internal.o.f(list3, "<get-audienceLinkMicUserList>(...)");
        synchronized (list3) {
            arrayList = new ArrayList();
            for (Object obj2 : list3) {
                if (kotlin.jvm.internal.o.b(((xd2.p) obj2).f422738t, Boolean.TRUE)) {
                    arrayList.add(obj2);
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (com.tencent.mm.sdk.platformtools.x8.D0(((xd2.p) next).f422721c, g1Var != null ? g1Var.f297641s : null)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        boolean z18 = next != null;
        StringBuilder sb6 = new StringBuilder("showFullScreenPreciousGift giftId:");
        sb6.append(string);
        sb6.append(" targetUsername:");
        sb6.append(g1Var != null ? g1Var.f297641s : null);
        sb6.append(" curPkUser:");
        xd2.p pVarV3 = ((zd2.d4) P0(zd2.d4.class)).V3();
        sb6.append(pVarV3 != null ? pVarV3.f422721c : null);
        sb6.append(" randomItem:");
        sb6.append((uo1Var == null || (list2 = uo1Var.getList(1)) == null) ? null : Integer.valueOf(list2.size()));
        sb6.append(" isOtherRoom:");
        sb6.append(z18);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", sb6.toString(), null);
        List list4 = ((zd2.d4) P0(zd2.d4.class)).f443706s;
        kotlin.jvm.internal.o.f(list4, "<get-anchorPkMicUserList>(...)");
        synchronized (list4) {
            Iterator it5 = list4.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                Object next2 = it5.next();
                if (com.tencent.mm.sdk.platformtools.x8.D0(g1Var != null ? g1Var.f297641s : null, ((xd2.p) next2).f422721c)) {
                    obj = next2;
                    break;
                }
            }
        }
        if (obj != null || z18) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("PARAM_LIVE_GIFT_INFO_Id", string);
        if (g1Var == null || (str = g1Var.f297633h) == null) {
            str = "";
        }
        bundle.putString("PARAM_LIVE_GIFT_COMBO_ID", str);
        bundle.putInt("PARAM_LIVE_GIFT_GESTURE_ID", (g1Var == null || (wc1Var2 = g1Var.f297632g) == null || (rk1Var = (rk1) wc1Var2.getCustom(7)) == null) ? 0 : rk1Var.getInteger(0));
        bundle.putBoolean("PARAM_LIVE_GIFT_IS_FORCE_REPLACE", z16);
        bundle.putBoolean("PARAM_LIVE_GIFT_IS_FROM_SELF", g1Var != null ? g1Var.f297639q : false);
        if (uo1Var != null && (list = uo1Var.getList(1)) != null && (!list.isEmpty())) {
            z17 = true;
        }
        if (z17) {
            bundle.putByteArray("PARAM_LIVE_GIFT_RANDOM_ITEM", uo1Var.toByteArray());
        }
        if (g1Var != null && (wc1Var = g1Var.f297632g) != null && (jo1Var = (jo1) wc1Var.getCustom(3)) != null) {
            bundle.putByteArray("PARAM_LIVE_GIFT_INFO", jo1Var.toByteArray());
        }
        this.f107198p.statusChange(aj0.b.O1, bundle);
    }

    public final void P1(boolean z16) {
        oh5.f0 f0Var;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "stopCurrentPreciousGift", null);
        Map.Entry entryC1 = C1();
        if (entryC1 != null) {
            dm dmVar = (dm) entryC1.getValue();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "stopCurrentPreciousGift isFromBatchSend:" + dmVar.f106408j + ", comboSumCount:" + dmVar.f106407i + ",comboId:" + dmVar.f106406h, null);
            ld2.j1 j1Var = this.f107199q;
            String str = dmVar.f106406h;
            ld2.e1 e1Var = (ld2.e1) j1Var;
            if (str == null) {
                e1Var.getClass();
            } else {
                com.tencent.mm.sdk.platformtools.m2.j(e1Var.f297605k, "addSkipComboId:".concat(str), null);
                e1Var.f297602h.add(str);
                com.tencent.mm.sdk.platformtools.m2.j(e1Var.f297605k, "remove comboId:".concat(str), null);
                synchronized (e1Var.f297596b) {
                    ah0.v.c0(e1Var.f297595a, new ld2.d1(str));
                }
            }
            Q1(entryC1);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "[stopCurrentPreciousGift] findCurrentShowingPreciousGift = null, forceHideGift = " + z16, null);
            if (z16) {
                aj0.c.e(this.f107198p, aj0.b.R1, null, 2, null);
            }
        }
    }

    public final void Q1(Map.Entry entry) {
        Map.Entry entryC1 = entry == null ? C1() : entry;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "stopPreciousGift entry:" + entry + ", realEntry:" + entryC1, null);
        if (entryC1 != null) {
            aj0.c.e(this.f107198p, aj0.b.R1, null, 2, null);
            ((dm) entryC1.getValue()).f106415q = 0L;
            ((dm) entryC1.getValue()).f106416r = 0L;
            if (((dm) entryC1.getValue()).f106421w) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "checkIfPreciousGiftTimeOver: fake container", null);
                ((dm) entryC1.getValue()).f106402d.getAndSet(false);
                H1();
            } else {
                if (this.f107197J) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "checkIfPreciousGiftTimeOver: preciousGiftBulletOutHandlerProcessing is true, skip", null);
                    return;
                }
                this.f107197J = true;
                Message messageObtainMessage = this.I.obtainMessage();
                messageObtainMessage.obj = entryC1.getKey();
                this.I.sendMessageDelayed(messageObtainMessage, 2000L);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "checkIfPreciousGiftTimeOver: handler msg.obj = " + messageObtainMessage.obj, null);
            }
        }
    }

    public final void R1(ViewGroup viewGroup) {
        Map map = this.A;
        if (map.containsKey(viewGroup)) {
            dm dmVar = (dm) map.get(viewGroup);
            t1(dmVar);
            if (dmVar != null) {
                dmVar.f106422x.removeAllListeners();
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "unregisterOuterSpace: info:" + dmVar, null);
            map.remove(viewGroup);
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.B;
            ValueAnimator valueAnimator = (ValueAnimator) concurrentHashMap.get(viewGroup);
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
            }
            concurrentHashMap.remove(viewGroup);
            ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) this.C;
            ValueAnimator valueAnimator2 = (ValueAnimator) concurrentHashMap2.get(viewGroup);
            if (valueAnimator2 != null) {
                valueAnimator2.removeAllListeners();
            }
            concurrentHashMap2.remove(viewGroup);
            this.f107200r.removeView(viewGroup);
            if (map.size() == this.f107208z) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "unregisterOuterSpace: enable origin three container", null);
                B1(this.f107204v);
                B1(this.f107205w);
                B1(this.f107206x);
                L1(8);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void T1(java.lang.String r16, com.tencent.mm.plugin.finder.live.plugin.dm r17, int r18, ld2.g1 r19) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.kn.T1(java.lang.String, com.tencent.mm.plugin.finder.live.plugin.dm, int, ld2.g1):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    @Override // ld2.f1
    public void q(ld2.h1 giftType, List appendList) {
        kotlin.jvm.internal.o.g(giftType, "giftType");
        kotlin.jvm.internal.o.g(appendList, "appendList");
        ah0.v.V(new rm(this));
        H1();
    }

    public final void s1() {
        Map.Entry entry;
        ld2.g1 g1Var;
        ld2.e1 e1Var = (ld2.e1) this.f107199q;
        ld2.h1 h1VarD = e1Var.d();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "[checkIfGiftForceReplace] nextType:" + h1VarD, null);
        if (h1VarD == null || h1VarD.compareTo(ld2.h1.f297666g) > 0 || (entry = (Map.Entry) vk5.d0.k(vk5.d0.u(vk5.d0.h(ph5.e1.s(this.A), im.f107019d), jm.f107097d))) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "[checkIfGiftForceReplace] entry:" + entry.getValue(), null);
        ViewGroup viewGroup = (ViewGroup) entry.getKey();
        synchronized (e1Var.f297596b) {
            g1Var = (ld2.g1) e1Var.f297595a.pollFirst();
        }
        J1(viewGroup, g1Var);
    }

    public final void t1(dm dmVar) {
        if (dmVar != null && dmVar.f106402d.get() && dmVar.f106404f.get() && !dmVar.f106421w && dmVar.f106404f.get()) {
            Object obj = null;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "cloneToFakeContainer: origin info = " + dmVar, null);
            dm dmVar2 = (dm) this.A.get(this.f107207y);
            if (dmVar2 != null) {
                dmVar2.f106415q = dmVar.f106415q;
                dmVar2.f106416r = dmVar.f106416r;
                dmVar2.f106402d.getAndSet(true);
                if (this.H.e()) {
                    Iterator it = ((ph5.k0) ph5.n0.H(this.A.entrySet())).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (kotlin.jvm.internal.o.b(((Map.Entry) next).getKey(), this.f107207y)) {
                            obj = next;
                            break;
                        }
                    }
                    v1((Map.Entry) obj);
                }
            }
        }
    }

    public final boolean u1(Map.Entry entry) {
        if (entry == null || !((dm) entry.getValue()).f106402d.get() || ((dm) entry.getValue()).f106405g || ((dm) entry.getValue()).f106404f.get()) {
            StringBuilder sb6 = new StringBuilder("checkIfOuterSpacePreciousGiftForceReplace: entry fail, ");
            sb6.append(entry != null ? (dm) entry.getValue() : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", sb6.toString(), null);
            return false;
        }
        ld2.g1 g1VarI = ((ld2.e1) this.f107199q).i(((dm) entry.getValue()).f106419u);
        if (g1VarI == null || kotlin.jvm.internal.o.b(g1VarI.f297636n, "PRECIOUS_GIFT_SCHEDULE_NONE")) {
            return false;
        }
        J1((ViewGroup) entry.getKey(), g1VarI);
        ld2.e1 e1Var = (ld2.e1) this.f107199q;
        e1Var.getClass();
        synchronized (e1Var.f297596b) {
            e1Var.f297595a.remove(g1VarI);
        }
        return true;
    }

    public final boolean v1(Map.Entry entry) {
        if (entry == null) {
            entry = C1();
        }
        if (entry == null) {
            return false;
        }
        long jC = ((dm) entry.getValue()).f106415q - (nt0.kc.c() - ((dm) entry.getValue()).f106416r);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "checkIfPreciousGiftTimeOver: remainingTime=" + jC + ", entry=" + entry, null);
        if (jC > 100) {
            this.H.c(jC, jC);
            return true;
        }
        Q1(entry);
        return false;
    }

    @Override // ld2.f1
    public void w() {
        ah0.v.V(new rm(this));
        H1();
    }

    public final void w1() {
        Map map = this.A;
        RelativeLayout relativeLayout = this.f107204v;
        if (map.get(relativeLayout) == null) {
            RelativeLayout relativeLayout2 = this.f107204v;
            map.put(relativeLayout2, new dm(this, relativeLayout2, 0, this.f107201s, false, false, false, 0, 120, null));
            Map map2 = this.B;
            RelativeLayout relativeLayout3 = this.f107204v;
            ValueAnimator valueAnimatorY1 = y1(this, relativeLayout3, false, null, 6, null);
            valueAnimatorY1.addListener(new um(this, relativeLayout, valueAnimatorY1, false));
            ((ConcurrentHashMap) map2).put(relativeLayout3, valueAnimatorY1);
            Map map3 = this.C;
            ValueAnimator valueAnimatorZ1 = z1(relativeLayout, false);
            valueAnimatorZ1.addListener(new wm(this, relativeLayout));
            ((ConcurrentHashMap) map3).put(relativeLayout, valueAnimatorZ1);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "checkRecoverContainerOne restart register containerOne", null);
        }
    }

    public final ValueAnimator x1(ViewGroup viewGroup, boolean z16, ValueAnimator valueAnimator) {
        if (valueAnimator == null) {
            valueAnimator = z16 ? ObjectAnimator.ofFloat(viewGroup, "alpha", 0.0f, 1.0f) : ObjectAnimator.ofFloat(viewGroup, "translationX", -500.0f, 0.0f);
            kotlin.jvm.internal.o.f(valueAnimator, "run(...)");
        }
        int i16 = N;
        valueAnimator.setDuration(i16 + 500);
        if (z16) {
            valueAnimator.setInterpolator(new DecelerateInterpolator());
            valueAnimator.setEvaluator(new wl(500, i16, new km(this, viewGroup)));
        } else {
            valueAnimator.setInterpolator(new DecelerateInterpolator());
            valueAnimator.setEvaluator(new he2.m(500, i16, new lm(this, viewGroup)));
        }
        return valueAnimator;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "mount", null);
        super.y0();
        ((ld2.e1) this.f107199q).l(this);
        Map map = this.A;
        for (dm dmVar : map.values()) {
            dmVar.getClass();
            dmVar.f106422x.addListener(new xl(dmVar));
        }
        for (Map.Entry entry : ((ConcurrentHashMap) this.B).entrySet()) {
            ValueAnimator valueAnimator = (ValueAnimator) entry.getValue();
            ViewGroup viewGroup = (ViewGroup) entry.getKey();
            dm dmVar2 = (dm) map.get(entry.getKey());
            boolean z16 = dmVar2 != null ? dmVar2.f106401c : false;
            if (valueAnimator != null) {
                valueAnimator.addListener(new um(this, viewGroup, valueAnimator, z16));
            }
        }
        for (Map.Entry entry2 : ((ConcurrentHashMap) this.C).entrySet()) {
            ValueAnimator valueAnimator2 = (ValueAnimator) entry2.getValue();
            ViewGroup viewGroup2 = (ViewGroup) entry2.getKey();
            if (valueAnimator2 != null) {
                valueAnimator2.addListener(new wm(this, viewGroup2));
            }
        }
        ah0.v.v(new pm(this));
        ((h62.t) P0(h62.t.class)).f259302g.observe(this, new qm(this));
    }

    public final ValueAnimator z1(ViewGroup viewGroup, boolean z16) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(500L);
        return objectAnimatorOfFloat;
    }

    public /* synthetic */ kn(ViewGroup viewGroup, aj0.c cVar, ld2.j1 j1Var, ViewGroup viewGroup2, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        this(viewGroup, cVar, j1Var, viewGroup2, (i16 & 16) != 0 ? false : z16);
    }
}
