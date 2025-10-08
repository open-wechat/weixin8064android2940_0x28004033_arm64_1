package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.AssetManager;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.view.MMPAGView;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public final class c8 extends i {

    /* renamed from: p */
    public final String f106195p;

    /* renamed from: q */
    public final ViewGroup f106196q;

    /* renamed from: r */
    public final ViewGroup f106197r;

    /* renamed from: s */
    public final ViewGroup f106198s;

    /* renamed from: t */
    public final MMPAGView f106199t;

    /* renamed from: u */
    public final View f106200u;

    /* renamed from: v */
    public final TextView f106201v;

    /* renamed from: w */
    public final TextView f106202w;

    /* renamed from: x */
    public int f106203x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c8(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f106195p = "Finder.FinderLiveAnchorLiveStatePlugin";
        View viewFindViewById = root.findViewById(R.id.enp);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f106196q = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.evf);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f106197r = (ViewGroup) viewFindViewById2;
        View viewFindViewById3 = root.findViewById(R.id.qrq);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f106198s = (ViewGroup) viewFindViewById3;
        View viewFindViewById4 = root.findViewById(R.id.evd);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        MMPAGView mMPAGView = (MMPAGView) viewFindViewById4;
        this.f106199t = mMPAGView;
        View viewFindViewById5 = root.findViewById(R.id.fag);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f106200u = viewFindViewById5;
        View viewFindViewById6 = root.findViewById(R.id.nhb);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f106201v = (TextView) viewFindViewById6;
        View viewFindViewById7 = root.findViewById(R.id.nha);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f106202w = (TextView) viewFindViewById7;
        s65.k2 k2Var = s65.k2.f352543a;
        s65.i2[] i2VarArr = s65.i2.f352507d;
        mMPAGView.o(x52.nl.f420402a.a(s65.x5.f352709y));
        AssetManager assets = root.getContext().getAssets();
        kotlin.jvm.internal.o.f(assets, "getAssets(...)");
        mMPAGView.k(assets, "finder_live_link_mic_wave.pag");
        mMPAGView.setRepeatCount(-1);
        md2.k4.c(md2.k4.f304092a, root, this, false, false, 12, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0061  */
    @Override // aj0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void D0(java.util.LinkedHashMap r6) {
        /*
            r5 = this;
            java.lang.String r0 = "micUserMap"
            kotlin.jvm.internal.o.g(r6, r0)
            java.lang.Class<zd2.d4> r0 = zd2.d4.class
            androidx.lifecycle.c1 r1 = r5.P0(r0)
            zd2.d4 r1 = (zd2.d4) r1
            xd2.p r1 = r1.V3()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "onMicUserChanged: curLinkMicUser:"
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = ", micUserMap:"
            r2.append(r1)
            r2.append(r6)
            java.lang.String r1 = r2.toString()
            java.lang.String r2 = r5.f106195p
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r3)
            r5.w1()
            java.lang.Class<zd2.p2> r1 = zd2.p2.class
            androidx.lifecycle.c1 r1 = r5.P0(r1)
            zd2.p2 r1 = (zd2.p2) r1
            be2.a r1 = r1.f443983m
            be2.a r2 = be2.a.f14702f
            android.view.ViewGroup r4 = r5.f106197r
            if (r1 != r2) goto L5b
            int r6 = r6.size()
            r1 = 1
            if (r6 != r1) goto L48
            goto L49
        L48:
            r1 = 0
        L49:
            if (r1 != 0) goto L61
            androidx.lifecycle.c1 r6 = r5.P0(r0)
            zd2.d4 r6 = (zd2.d4) r6
            java.util.List r6 = r6.L3()
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L61
        L5b:
            boolean r6 = r5.v1()
            if (r6 == 0) goto L8a
        L61:
            if (r4 == 0) goto Ld6
            android.view.ViewParent r6 = r4.getParent()
            android.view.ViewGroup r0 = r5.f106196q
            boolean r6 = kotlin.jvm.internal.o.b(r6, r0)
            if (r6 != 0) goto Ld6
            android.view.ViewParent r6 = r4.getParent()
            boolean r1 = r6 instanceof android.view.ViewGroup
            if (r1 == 0) goto L7a
            r3 = r6
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
        L7a:
            if (r3 == 0) goto L7f
            r3.removeView(r4)
        L7f:
            if (r0 == 0) goto L84
            r0.removeAllViews()
        L84:
            if (r0 == 0) goto Ld6
            r0.addView(r4)
            goto Ld6
        L8a:
            java.lang.Class<ka2.w> r6 = ka2.w.class
            com.tencent.mm.plugin.finder.live.plugin.i r6 = r5.W0(r6)
            ka2.w r6 = (ka2.w) r6
            if (r6 == 0) goto Ld6
            android.view.ViewGroup r6 = r6.u1()
            if (r6 == 0) goto Ld6
            if (r4 == 0) goto Ld6
            android.view.ViewParent r0 = r4.getParent()
            boolean r0 = kotlin.jvm.internal.o.b(r0, r6)
            if (r0 != 0) goto Ld6
            boolean r0 = r6 instanceof android.widget.FrameLayout
            if (r0 == 0) goto Ld6
            android.view.ViewParent r0 = r4.getParent()
            boolean r1 = r0 instanceof android.view.ViewGroup
            if (r1 == 0) goto Lb5
            r3 = r0
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
        Lb5:
            if (r3 == 0) goto Lba
            r3.removeView(r4)
        Lba:
            r6.removeAllViews()
            android.widget.FrameLayout$LayoutParams r0 = new android.widget.FrameLayout$LayoutParams
            android.view.ViewGroup r1 = r5.f3734d
            android.content.Context r1 = r1.getContext()
            r2 = 20
            int r1 = is4.a.b(r1, r2)
            r2 = -2
            r0.<init>(r2, r1)
            r1 = 16
            r0.gravity = r1
            r6.addView(r4, r0)
        Ld6:
            r5.s1()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.c8.D0(java.util.LinkedHashMap):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        int i16;
        int i17;
        int i18;
        kotlin.jvm.internal.o.g(status, "status");
        super.M0(status, bundle);
        int iOrdinal = status.ordinal();
        if (iOrdinal == 7) {
            if (md2.k4.f304092a.B1()) {
                if (((zd2.v0) P0(zd2.v0.class)).G4) {
                    int i19 = this.f106203x;
                    Pattern pattern = ah0.v.f3296a;
                    i16 = i19 | 4;
                } else {
                    int i26 = this.f106203x;
                    Pattern pattern2 = ah0.v.f3296a;
                    i16 = i26 & (-5);
                }
                this.f106203x = i16;
                w1();
                return;
            }
            return;
        }
        if (iOrdinal == 27) {
            K0(8);
            return;
        }
        if (iOrdinal == 183) {
            if (bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_AUDIO_MODE", false) : false) {
                int i27 = this.f106203x;
                Pattern pattern3 = ah0.v.f3296a;
                i17 = i27 | 1;
            } else {
                int i28 = this.f106203x;
                Pattern pattern4 = ah0.v.f3296a;
                i17 = i28 & (-2);
            }
            this.f106203x = i17;
            w1();
            return;
        }
        if (iOrdinal == 190 && md2.k4.f304092a.B1()) {
            boolean z16 = bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_IS_MUTE_MIC", false) : false;
            ((zd2.v0) P0(zd2.v0.class)).p6(z16);
            if (z16) {
                int i29 = this.f106203x;
                Pattern pattern5 = ah0.v.f3296a;
                i18 = i29 | 4;
            } else {
                int i36 = this.f106203x;
                Pattern pattern6 = ah0.v.f3296a;
                i18 = i36 & (-5);
            }
            this.f106203x = i18;
            w1();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.g0) P0(zd2.g0.class)).I3();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final void s1() {
        ViewGroup viewGroupU1;
        StringBuilder sb6 = new StringBuilder("checkIsNeedShowAudioModeGroup audioModeGroup: ");
        ViewGroup viewGroup = this.f106198s;
        sb6.append(viewGroup.getVisibility());
        sb6.append(" audioModeMuteGroup: ");
        View view = this.f106200u;
        sb6.append(view.getVisibility());
        sb6.append(" audioModeWaveIcon: ");
        MMPAGView mMPAGView = this.f106199t;
        sb6.append(mMPAGView.getVisibility());
        sb6.append(" anchorNameText: ");
        TextView textView = this.f106201v;
        sb6.append(textView.getVisibility());
        sb6.append(" anchorMicHeartText: ");
        TextView textView2 = this.f106202w;
        sb6.append(textView2.getVisibility());
        sb6.append(' ');
        com.tencent.mm.sdk.platformtools.m2.j(this.f106195p, sb6.toString(), null);
        int visibility = viewGroup.getVisibility();
        ViewGroup viewGroup2 = this.f106196q;
        if (visibility == 0 || view.getVisibility() == 0 || mMPAGView.getVisibility() == 0 || textView.getVisibility() == 0 || textView2.getVisibility() == 0) {
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
            }
            ka2.w wVar = (ka2.w) W0(ka2.w.class);
            viewGroupU1 = wVar != null ? wVar.u1() : null;
            if (viewGroupU1 == null) {
                return;
            }
            viewGroupU1.setVisibility(0);
            return;
        }
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        ka2.w wVar2 = (ka2.w) W0(ka2.w.class);
        viewGroupU1 = wVar2 != null ? wVar2.u1() : null;
        if (viewGroupU1 == null) {
            return;
        }
        viewGroupU1.setVisibility(8);
    }

    public final wa2.k0 t1() {
        ka2.w wVar = (ka2.w) W0(ka2.w.class);
        if (wVar != null) {
            return wVar.v1();
        }
        return null;
    }

    public final boolean u1(xd2.p pVar) {
        wa2.k0 k0VarT1 = t1();
        if (!kotlin.jvm.internal.o.b(k0VarT1 != null ? ((ka2.y) k0VarT1).o() : null, pVar.f422719a)) {
            return false;
        }
        wa2.k0 k0VarT12 = t1();
        return k0VarT12 != null && ((ka2.y) k0VarT12).E();
    }

    public final boolean v1() {
        l92.c cVar;
        LinkedList linkedList;
        Object next;
        l92.h hVar;
        LiveMutableData liveMutableData = ((zd2.d4) P0(zd2.d4.class)).B;
        if (liveMutableData == null || (cVar = (l92.c) liveMutableData.getValue()) == null || (linkedList = cVar.f296817a) == null) {
            return false;
        }
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((l92.a) next).b(), ((zd2.x0) P0(zd2.x0.class)).f444316p.f411178n)) {
                break;
            }
        }
        l92.a aVar = (l92.a) next;
        return (aVar == null || (hVar = aVar.f296807b) == null || hVar.f296837g != 1) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w1() {
        /*
            Method dump skipped, instructions count: 512
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.c8.w1():void");
    }
}
