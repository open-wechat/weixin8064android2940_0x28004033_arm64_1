package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.py1;

/* loaded from: classes.dex */
public final class o8 extends i implements View.OnClickListener {

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f107696p;

    /* renamed from: q, reason: collision with root package name */
    public int f107697q;

    /* renamed from: r, reason: collision with root package name */
    public di5.a f107698r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o8(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f107696p = statusMonitor;
        new LinkedHashMap();
        root.setTranslationY(com.tencent.mm.ui.nk.b(root.getContext()).y);
        RelativeLayout relativeLayout = (RelativeLayout) root.findViewById(R.id.fda);
        ((RelativeLayout) root.findViewById(R.id.fdd)).setOnClickListener(this);
        relativeLayout.setOnClickListener(this);
        if (v0()) {
            ViewGroup.LayoutParams layoutParams = root.findViewById(R.id.fd_).getLayoutParams();
            Context context = root.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            layoutParams.width = com.tencent.mm.plugin.finder.view.q7.b(context);
        }
        root.setOnClickListener(this);
        s65.a1.h(root, new k8(this));
    }

    @Override // aj0.a
    public boolean B0() {
        if (this.f3734d.getVisibility() != 0) {
            return false;
        }
        int i16 = this.f107697q;
        if (i16 == 0) {
            ah0.v.V(new m8(this));
        } else if (i16 == 1) {
            this.f107697q = 0;
            aj0.c.e(this.f107696p, aj0.b.f3767i2, null, 2, null);
        } else {
            if (i16 != 2) {
                return false;
            }
            this.f107697q = 0;
            k72.f fVar = (k72.f) T0(k72.f.class);
            if (fVar != null) {
                fVar.N3();
            }
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) throws JSONException {
        kotlin.jvm.internal.o.g(status, "status");
        super.M0(status, bundle);
        int iOrdinal = status.ordinal();
        if (iOrdinal == 95) {
            if (s1()) {
                u1(null);
                return;
            } else {
                u1(null);
                return;
            }
        }
        if (iOrdinal != 96) {
            return;
        }
        int i16 = this.f107697q;
        if (i16 == 1) {
            aj0.c.e(this.f107696p, aj0.b.f3767i2, null, 2, null);
            this.f107697q = 0;
        } else if (i16 == 2) {
            this.f107697q = 0;
            k72.f fVar = (k72.f) T0(k72.f.class);
            if (fVar != null) {
                fVar.N3();
            }
        }
        ah0.v.V(new m8(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorMusicSelectPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.fdd) {
            this.f107697q = 2;
            if (s1()) {
                bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                pp2.qa qaVar = (pp2.qa) mVarC;
                yc2.i4 i4Var = yc2.i4.f434015q1;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", "4");
                pp2.qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
            } else {
                bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                pp2.qa qaVar2 = (pp2.qa) mVarC2;
                yc2.a1 a1Var = yc2.a1.f433727e;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("type", "2");
                pp2.qa.wf(qaVar2, 34L, jSONObject2.toString(), null, 4, null);
            }
            k72.f fVar = (k72.f) T0(k72.f.class);
            if (fVar != null) {
                fVar.T3();
            }
            if (s1()) {
                xc2.e.b(xc2.e.f422337a, "anchorlive.bottom.music.song", false, false, 6, null);
            } else {
                xc2.e.b(xc2.e.f422337a, "startlive.bottom.music.song", false, false, 6, null);
            }
        } else if (numValueOf != null && numValueOf.intValue() == R.id.fda) {
            this.f107697q = 1;
            aj0.c.e(this.f107696p, aj0.b.f3759g2, null, 2, null);
            ah0.v.V(new m8(this));
            if (s1()) {
                xc2.e.b(xc2.e.f422337a, "anchorlive.bottom.music.bgmusic", false, false, 6, null);
            } else {
                xc2.e.b(xc2.e.f422337a, "startlive.bottom.music.bgmusic", false, false, 6, null);
            }
            y62.ta taVar = (y62.ta) T0(y62.ta.class);
            if (taVar != null && taVar.R3(py1.FINDER_LIVE_QUEST_COMM_TARGET_TYPE_SET_MUSIC_COUNT)) {
                y62.da daVar = y62.ta.f431769x;
                tb2.e eVarS0 = S0();
                y62.ta taVar2 = (y62.ta) T0(y62.ta.class);
                daVar.a(eVarS0, 2, 7, taVar2 != null ? taVar2.f431776s : null, 14);
            }
        } else {
            ah0.v.V(new m8(this));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorMusicSelectPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public final boolean s1() {
        return ((zd2.v0) P0(zd2.v0.class)).W4();
    }

    public final void t1(boolean z16) {
        if (s1()) {
            zd2.v0 v0Var = (zd2.v0) P0(zd2.v0.class);
            v0Var.D1 = z16;
            Bundle bundle = new Bundle();
            bundle.putBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR", v0Var.D1);
            this.f107696p.statusChange(aj0.b.S2, bundle);
        }
    }

    public final void u1(di5.a aVar) throws JSONException {
        int i16;
        this.f107697q = 0;
        this.f107698r = aVar;
        t1(true);
        ah0.v.V(new n8(this));
        ViewGroup viewGroup = this.f3734d;
        View viewFindViewById = viewGroup.findViewById(R.id.ags);
        View viewFindViewById2 = viewGroup.findViewById(R.id.ndm);
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        if (s1()) {
            xc2.e eVar = xc2.e.f422337a;
            xc2.e.l(eVar, appCompatActivity, "anchorlive.bottom.music.bgmusic", viewFindViewById, null, null, 24, null);
            xc2.e.l(eVar, appCompatActivity, "anchorlive.bottom.music.song", viewFindViewById2, null, null, 24, null);
            eVar.j("anchorlive.bottom.music.bgmusic", false);
            eVar.j("anchorlive.bottom.music.song", false);
        } else {
            xc2.e eVar2 = xc2.e.f422337a;
            xc2.e.l(eVar2, appCompatActivity, "startlive.bottom.music.bgmusic", viewFindViewById, null, null, 24, null);
            xc2.e.l(eVar2, appCompatActivity, "startlive.bottom.music.song", viewFindViewById2, null, null, 24, null);
            eVar2.j("startlive.bottom.music.bgmusic", false);
            eVar2.j("startlive.bottom.music.song", false);
        }
        View viewFindViewById3 = viewGroup.findViewById(R.id.rmh);
        y62.ta taVar = (y62.ta) T0(y62.ta.class);
        if (taVar != null && taVar.R3(py1.FINDER_LIVE_QUEST_COMM_TARGET_TYPE_SET_MUSIC_COUNT)) {
            y62.da daVar = y62.ta.f431769x;
            tb2.e eVarS0 = S0();
            y62.ta taVar2 = (y62.ta) T0(y62.ta.class);
            daVar.a(eVarS0, 1, 7, taVar2 != null ? taVar2.f431776s : null, 14);
            i16 = 0;
        } else {
            i16 = 8;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorMusicSelectPlugin", "showMusicPanel", "(Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorMusicSelectPlugin", "showMusicPanel", "(Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
    }
}
