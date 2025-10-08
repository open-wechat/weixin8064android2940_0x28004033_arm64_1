package com.tencent.mm.plugin.finder.live.widget;

import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGoToSkinSettingView;
import com.tencent.mm.ui.widget.seekbar.BothSidesSeekBar;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public final class p9 {

    /* renamed from: a, reason: collision with root package name */
    public final RelativeLayout f112791a;

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.plugin.i f112792b;

    /* renamed from: c, reason: collision with root package name */
    public final String f112793c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f112794d;

    /* renamed from: e, reason: collision with root package name */
    public final BothSidesSeekBar f112795e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f112796f;

    /* renamed from: g, reason: collision with root package name */
    public final RecyclerView f112797g;

    /* renamed from: h, reason: collision with root package name */
    public final d9 f112798h;

    /* renamed from: i, reason: collision with root package name */
    public final Object f112799i;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f112800j;

    /* renamed from: k, reason: collision with root package name */
    public vi0.i0 f112801k;

    /* renamed from: l, reason: collision with root package name */
    public e9 f112802l;

    /* renamed from: m, reason: collision with root package name */
    public final di5.l f112803m;

    /* renamed from: n, reason: collision with root package name */
    public int f112804n;

    /* renamed from: o, reason: collision with root package name */
    public di5.a f112805o;

    /* renamed from: p, reason: collision with root package name */
    public final g4.u f112806p;

    /* renamed from: q, reason: collision with root package name */
    public kotlinx.coroutines.q2 f112807q;

    /* renamed from: r, reason: collision with root package name */
    public final float f112808r;

    /* renamed from: s, reason: collision with root package name */
    public final int f112809s;

    /* renamed from: t, reason: collision with root package name */
    public androidx.lifecycle.k0 f112810t;

    public p9(RelativeLayout filterPanelRoot, com.tencent.mm.plugin.finder.live.plugin.i plugin) {
        kotlin.jvm.internal.o.g(filterPanelRoot, "filterPanelRoot");
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f112791a = filterPanelRoot;
        this.f112792b = plugin;
        this.f112793c = "Finder.FinderLiveCameraOptFilterWidget";
        this.f112794d = (TextView) filterPanelRoot.findViewById(R.id.esm);
        BothSidesSeekBar bothSidesSeekBar = (BothSidesSeekBar) filterPanelRoot.findViewById(R.id.esj);
        this.f112795e = bothSidesSeekBar;
        this.f112796f = (ImageView) filterPanelRoot.findViewById(R.id.esk);
        RecyclerView recyclerView = (RecyclerView) filterPanelRoot.findViewById(R.id.esi);
        this.f112797g = recyclerView;
        RelativeLayout relativeLayout = (RelativeLayout) filterPanelRoot.findViewById(R.id.esh);
        this.f112798h = new d9(this);
        this.f112799i = filterPanelRoot.getContext().getSystemService("vibrator");
        this.f112800j = new ArrayList();
        this.f112808r = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.f36528d9);
        this.f112809s = (is4.a.B(com.tencent.mm.sdk.platformtools.a3.f181960a) / 2) - is4.a.h(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36520d1);
        filterPanelRoot.setOnClickListener(s8.f113124d);
        filterPanelRoot.setTranslationY(com.tencent.mm.ui.nk.b(filterPanelRoot.getContext()).y);
        relativeLayout.setOnClickListener(new t8(this));
        bothSidesSeekBar.setOnSeekBarChangeListener(new u8(this));
        recyclerView.setLayoutManager(new LinearLayoutManager(filterPanelRoot.getContext(), 0, false));
        this.f112803m = new v8(this);
        d();
        this.f112806p = new g4.u(filterPanelRoot.getContext(), new z8(this));
        filterPanelRoot.setLongClickable(true);
        filterPanelRoot.setOnTouchListener(new a9(this));
    }

    public static final sh0.t a(p9 p9Var) {
        p9Var.getClass();
        ei0.v0 v0Var = qb2.nc.f334685c;
        sh0.f fVar = v0Var != null ? v0Var.f221503t : null;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.live.core.core.LiveCameraOptManager");
        return (sh0.t) fVar;
    }

    public static final void b(p9 p9Var) {
        n82.b bVar;
        p9Var.getClass();
        tb2.e eVar = qb2.nc.E;
        kotlinx.coroutines.q2 q2VarD = null;
        if (eVar != null && (bVar = eVar.f363005i) != null) {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            q2VarD = kotlinx.coroutines.l.d(bVar, kotlinx.coroutines.internal.b0.f293133a, null, new i9(p9Var, null), 2, null);
        }
        p9Var.f112807q = q2VarD;
    }

    public static final void c(p9 p9Var, int i16) {
        String str;
        BothSidesSeekBar bothSidesSeekBar = p9Var.f112795e;
        TextView textView = p9Var.f112794d;
        float f16 = p9Var.f112808r;
        float max = (((i16 / bothSidesSeekBar.getMax()) * ((bothSidesSeekBar.getMeasuredWidth() - bothSidesSeekBar.getPaddingStart()) - bothSidesSeekBar.getPaddingEnd())) - (textView.getMeasuredWidth() / 2)) + f16 + (Math.abs(textView.getMeasuredWidth() - bothSidesSeekBar.getThumb().getIntrinsicWidth()) / 2);
        if (i16 <= 0) {
            str = "0";
        } else {
            str = "+" + i16;
        }
        textView.setText(str);
        if (max >= f16) {
            f16 = max;
        }
        textView.setTranslationX(f16);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d() {
        /*
            r6 = this;
            vi0.i0 r0 = r6.f112801k
            r1 = 0
            android.widget.ImageView r2 = r6.f112796f
            com.tencent.mm.ui.widget.seekbar.BothSidesSeekBar r3 = r6.f112795e
            r4 = 4
            if (r0 == 0) goto L40
            if (r0 == 0) goto Lf
            java.lang.String r0 = r0.f382021a
            goto L10
        Lf:
            r0 = r1
        L10:
            java.lang.String r5 = "origin"
            boolean r0 = kotlin.jvm.internal.o.b(r0, r5)
            if (r0 == 0) goto L1a
            goto L40
        L1a:
            r0 = 0
            r3.setVisibility(r0)
            qb2.nc r5 = qb2.nc.f334681a
            ri0.b r5 = qb2.nc.f334711w
            if (r5 == 0) goto L27
            int r5 = r5.f346118c
            goto L28
        L27:
            r5 = r0
        L28:
            r3.setProgress(r5)
            vi0.i0 r3 = r6.f112801k
            if (r3 == 0) goto L32
            int r3 = r3.f382028h
            goto L33
        L32:
            r3 = r0
        L33:
            if (r3 <= 0) goto L3c
            r2.setVisibility(r0)
            r6.f()
            goto L4b
        L3c:
            r2.setVisibility(r4)
            goto L4b
        L40:
            r3.setVisibility(r4)
            r2.setVisibility(r4)
            android.widget.TextView r0 = r6.f112794d
            r0.setVisibility(r4)
        L4b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "checkSeekBar curSelectedBeauty:"
            r0.<init>(r2)
            vi0.i0 r2 = r6.f112801k
            if (r2 == 0) goto L59
            java.lang.String r2 = r2.f382021a
            goto L5a
        L59:
            r2 = r1
        L5a:
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = r6.f112793c
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.p9.d():void");
    }

    public final void e() {
        vi0.i0 i0Var;
        androidx.lifecycle.j0 j0VarK4;
        zd2.v0 v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class);
        boolean zB = (v0Var == null || (j0VarK4 = v0Var.K4()) == null) ? false : kotlin.jvm.internal.o.b(j0VarK4.getValue(), Boolean.TRUE);
        ArrayList arrayList = this.f112800j;
        Object obj = null;
        if (zB) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (kotlin.jvm.internal.o.b(((vi0.i0) next).f382021a, oa.b.ORIGIN)) {
                    obj = next;
                    break;
                }
            }
            i0Var = (vi0.i0) obj;
        } else {
            Iterator it5 = arrayList.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                Object next2 = it5.next();
                String str = ((vi0.i0) next2).f382021a;
                qb2.nc ncVar = qb2.nc.f334681a;
                ri0.b bVar = qb2.nc.f334711w;
                if (kotlin.jvm.internal.o.b(str, bVar != null ? bVar.f346116a : null)) {
                    obj = next2;
                    break;
                }
            }
            i0Var = (vi0.i0) obj;
        }
        this.f112801k = i0Var;
        this.f112798h.notifyDataSetChanged();
    }

    public final void f() {
        vi0.i0 i0Var = this.f112801k;
        int i16 = i0Var != null ? i0Var.f382028h : 40;
        BothSidesSeekBar bothSidesSeekBar = this.f112795e;
        float max = (i16 / bothSidesSeekBar.getMax()) * ((bothSidesSeekBar.getMeasuredWidth() - bothSidesSeekBar.getPaddingStart()) - bothSidesSeekBar.getPaddingEnd());
        com.tencent.mm.sdk.platformtools.m2.j(this.f112793c, "moveProgressIndicator progress:" + i16 + " translationX:" + max, null);
        float f16 = (float) this.f112804n;
        if (max > f16) {
            max = f16;
        }
        this.f112796f.setTranslationX(max);
    }

    public final void g() {
        androidx.lifecycle.j0 j0VarK4;
        androidx.lifecycle.j0 j0VarL4;
        ArrayList arrayList = this.f112800j;
        if (!(!arrayList.isEmpty())) {
            qb2.nc ncVar = qb2.nc.f334681a;
            HashMap map = qb2.nc.f334712x;
            if (map.isEmpty()) {
                ncVar.m0();
            }
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(((Map.Entry) it.next()).getValue());
            }
            if (arrayList.size() > 1) {
                ph5.g0.t(arrayList, new j9());
            }
        }
        e();
        d();
        RelativeLayout relativeLayout = this.f112791a;
        boolean zB = false;
        relativeLayout.setVisibility(0);
        FinderLiveGoToSkinSettingView finderLiveGoToSkinSettingView = (FinderLiveGoToSkinSettingView) relativeLayout.findViewById(R.id.p1i);
        if (finderLiveGoToSkinSettingView != null) {
            zd2.v0 v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class);
            if (v0Var != null && (j0VarL4 = v0Var.L4()) != null) {
                zB = kotlin.jvm.internal.o.b(j0VarL4.getValue(), Boolean.TRUE);
            }
            if (!zB) {
                finderLiveGoToSkinSettingView = null;
            }
            if (finderLiveGoToSkinSettingView != null) {
                finderLiveGoToSkinSettingView.a(this.f112792b, new k9(this));
                s65.a1.h(finderLiveGoToSkinSettingView, new l9(this));
            }
        }
        ah0.v.V(new n9(this));
        o9 o9Var = new o9(this);
        zd2.v0 v0Var2 = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class);
        if (v0Var2 != null && (j0VarK4 = v0Var2.K4()) != null) {
            j0VarK4.observeForever(o9Var);
        }
        this.f112810t = o9Var;
    }

    public final void h() {
        zd2.v0 v0Var;
        androidx.lifecycle.j0 j0VarK4;
        androidx.lifecycle.k0 k0Var = this.f112810t;
        if (k0Var != null && (v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class)) != null && (j0VarK4 = v0Var.K4()) != null) {
            j0VarK4.removeObserver(k0Var);
        }
        this.f112810t = null;
    }
}
