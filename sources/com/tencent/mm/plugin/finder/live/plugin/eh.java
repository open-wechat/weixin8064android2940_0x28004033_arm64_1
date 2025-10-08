package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.view.MMPAGView;
import wq4.tx3;

/* loaded from: classes3.dex */
public final class eh extends i {

    /* renamed from: p, reason: collision with root package name */
    public final MMPAGView f106519p;

    /* renamed from: q, reason: collision with root package name */
    public final bh f106520q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eh(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        View viewFindViewById = root.findViewById(R.id.ewu);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f106519p = (MMPAGView) viewFindViewById;
        this.f106520q = new bh(root, this);
    }

    public static final void s1(eh ehVar, tx3 tx3Var) {
        ViewGroup viewGroup = ehVar.f3734d;
        bh bhVar = ehVar.f106520q;
        viewGroup.removeCallbacks(bhVar);
        vo2.d dVar = (vo2.d) ehVar.P0(vo2.d.class);
        boolean z16 = true;
        String string = tx3Var != null ? tx3Var.getString(1) : null;
        if (string != null && string.length() != 0) {
            z16 = false;
        }
        if (z16 || ehVar.v0()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveDecorationPlugin", "updateBgDecoration url is null or empty.", null);
            dVar.f385276g = tx3Var;
            MMPAGView mMPAGView = ehVar.f106519p;
            mMPAGView.n();
            mMPAGView.setVisibility(8);
            ehVar.K0(8);
            return;
        }
        if (!com.tencent.mm.vfs.w6.k(dVar.A3(tx3Var))) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveDecorationPlugin", "updateBgDecoration download decorations.", null);
            dVar.B3(tx3Var, new dh(tx3Var, dVar, ehVar));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveDecorationPlugin", "updateBgDecoration local decorations exist.", null);
            dVar.f385276g = tx3Var;
            ehVar.t1();
            viewGroup.postDelayed(bhVar, ((Number) x52.nl.f420402a.g().p()).longValue() * 1000);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c2  */
    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M0(aj0.b r13, android.os.Bundle r14) {
        /*
            r12 = this;
            java.lang.String r0 = "status"
            kotlin.jvm.internal.o.g(r13, r0)
            int[] r0 = com.tencent.mm.plugin.finder.live.plugin.zg.f109281a
            int r13 = r13.ordinal()
            r13 = r0[r13]
            r0 = 1
            if (r13 != r0) goto Lca
            if (r14 == 0) goto L19
            java.lang.String r13 = "PARAM_FINDER_LIVE_START_BY_MINI_WINDOW"
            boolean r13 = r14.getBoolean(r13)
            goto L1a
        L19:
            r13 = 0
        L1a:
            if (r13 == 0) goto Lca
            java.lang.Class<vo2.d> r13 = vo2.d.class
            androidx.lifecycle.c1 r13 = r12.P0(r13)
            vo2.d r13 = (vo2.d) r13
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r13.f385277h
            r4 = 0
            int r14 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r6 = 1000(0x3e8, double:4.94E-321)
            if (r14 != 0) goto L44
            x52.nl r14 = x52.nl.f420402a
            o32.g r14 = r14.g()
            java.lang.Object r14 = r14.p()
            java.lang.Number r14 = (java.lang.Number) r14
            long r2 = r14.longValue()
        L42:
            long r2 = r2 * r6
            goto L81
        L44:
            long r2 = r0 - r2
            int r14 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r14 > 0) goto L5b
            x52.nl r14 = x52.nl.f420402a
            o32.g r14 = r14.g()
            java.lang.Object r14 = r14.p()
            java.lang.Number r14 = (java.lang.Number) r14
            long r2 = r14.longValue()
            goto L42
        L5b:
            x52.nl r14 = x52.nl.f420402a
            o32.g r2 = r14.g()
            java.lang.Object r2 = r2.p()
            java.lang.Number r2 = (java.lang.Number) r2
            long r2 = r2.longValue()
            long r2 = r2 * r6
            long r8 = r13.f385277h
            long r8 = r0 - r8
            o32.g r14 = r14.g()
            java.lang.Object r14 = r14.p()
            java.lang.Number r14 = (java.lang.Number) r14
            long r10 = r14.longValue()
            long r10 = r10 * r6
            long r8 = r8 % r10
            long r2 = r2 - r8
        L81:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r8 = "fromMiniWin will running delayTask. lastBgDecorShowTimestamp:"
            r14.<init>(r8)
            long r8 = r13.f385277h
            r14.append(r8)
            java.lang.String r13 = " now:"
            r14.append(r13)
            r14.append(r0)
            java.lang.String r13 = " delay:"
            r14.append(r13)
            r14.append(r2)
            java.lang.String r13 = r14.toString()
            r14 = 0
            java.lang.String r0 = "Finder.FinderLiveDecorationPlugin"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r13, r14)
            int r13 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r13 >= 0) goto Lac
            goto Lad
        Lac:
            r4 = r2
        Lad:
            x52.nl r13 = x52.nl.f420402a
            o32.g r13 = r13.g()
            java.lang.Object r13 = r13.p()
            java.lang.Number r13 = (java.lang.Number) r13
            long r13 = r13.longValue()
            long r13 = r13 * r6
            int r0 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r0 <= 0) goto Lc3
            r4 = r13
        Lc3:
            android.view.ViewGroup r13 = r12.f3734d
            com.tencent.mm.plugin.finder.live.plugin.bh r14 = r12.f106520q
            r13.postDelayed(r14, r4)
        Lca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.eh.M0(aj0.b, android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        this.f3734d.removeCallbacks(this.f106520q);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final void t1() {
        vo2.d dVar = (vo2.d) P0(vo2.d.class);
        dVar.f385277h = System.currentTimeMillis();
        MMPAGView mMPAGView = this.f106519p;
        mMPAGView.setVisibility(0);
        K0(0);
        s65.k2 k2Var = s65.k2.f352543a;
        s65.i2[] i2VarArr = s65.i2.f352507d;
        mMPAGView.o(x52.nl.f420402a.a(s65.x5.F));
        mMPAGView.setProgress(0.0d);
        mMPAGView.setComposition(dVar.A3(dVar.f385276g));
        mMPAGView.n();
        mMPAGView.g();
        mMPAGView.d();
    }
}
