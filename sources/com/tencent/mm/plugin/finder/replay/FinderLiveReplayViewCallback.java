package com.tencent.mm.plugin.finder.replay;

import ak2.b;
import android.content.Intent;
import android.view.View;
import androidx.lifecycle.y;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveLayoutManager;
import com.tencent.mm.plugin.finder.live.view.FinderLiveRecyclerView;
import com.tencent.mm.plugin.finder.ui.i6;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import d05.z;
import dk2.j;
import g70.f;
import ji1.h0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.l;
import kotlinx.coroutines.p1;
import oh5.g;
import oh5.h;
import org.json.JSONException;
import pp2.k9;
import t52.c;
import wh1.t;
import xj2.a1;
import xj2.k1;
import xj2.p;
import xj2.q;
import xj2.u0;
import xj2.u1;
import xj2.v1;
import zd2.v0;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0007\u0010\b\u00a8\u0006\t"}, d2 = {"Lcom/tencent/mm/plugin/finder/replay/FinderLiveReplayViewCallback;", "Lxj2/q;", "Lt52/c;", "Lcom/tencent/mm/ui/MMActivity;", EnvConsts.ACTIVITY_MANAGER_SRVNAME, "Lxj2/p;", "presenter", "<init>", "(Lcom/tencent/mm/ui/MMActivity;Lxj2/p;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveReplayViewCallback implements q, c {

    /* renamed from: d, reason: collision with root package name */
    public final MMActivity f117983d;

    /* renamed from: e, reason: collision with root package name */
    public final p f117984e;

    /* renamed from: f, reason: collision with root package name */
    public final i6 f117985f;

    /* renamed from: g, reason: collision with root package name */
    public final RefreshLoadMoreLayout f117986g;

    /* renamed from: h, reason: collision with root package name */
    public final FinderLiveRecyclerView f117987h;

    /* renamed from: i, reason: collision with root package name */
    public FinderLiveLayoutManager f117988i;

    /* renamed from: m, reason: collision with root package name */
    public final g f117989m;

    /* renamed from: n, reason: collision with root package name */
    public final v1 f117990n;

    /* renamed from: o, reason: collision with root package name */
    public b f117991o;

    public FinderLiveReplayViewCallback(MMActivity activity, p presenter) {
        o.g(activity, "activity");
        o.g(presenter, "presenter");
        this.f117983d = activity;
        this.f117984e = presenter;
        this.f117985f = new i6();
        View viewFindViewById = activity.findViewById(R.id.fka);
        o.f(viewFindViewById, "findViewById(...)");
        this.f117986g = (RefreshLoadMoreLayout) viewFindViewById;
        View viewFindViewById2 = activity.findViewById(R.id.fk_);
        o.f(viewFindViewById2, "findViewById(...)");
        FinderLiveRecyclerView finderLiveRecyclerView = (FinderLiveRecyclerView) viewFindViewById2;
        this.f117987h = finderLiveRecyclerView;
        this.f117989m = h.a(new u1(this));
        this.f117990n = new v1(finderLiveRecyclerView, ((jz) ((k9) z.f207384a.a(activity).c(k9.class))).J3());
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f117983d;
    }

    @Override // t52.c
    public void onCreate(y var1) {
        o.g(var1, "var1");
        m2.j("FinderLiveReplayViewCallback", "[LiveLifecycle]onCreate " + this, null);
        b bVar = new b(new t(this.f117983d));
        this.f117991o = bVar;
        bVar.x(34, "LiveReplayFloatBall");
    }

    @Override // t52.c
    public void onDestroy(y var1) throws JSONException {
        o.g(var1, "var1");
        u0 u0Var = k1.f424159r;
        j jVar = (j) u0Var.a().e(j.class);
        Boolean boolValueOf = jVar != null ? Boolean.valueOf(jVar.f212133v) : null;
        m2.j("FinderLiveReplayViewCallback", "[LiveLifecycle]onDestroy " + this + ",manualClose:" + boolValueOf + '!', null);
        if (o.b(boolValueOf, Boolean.TRUE)) {
            k1 k1VarA = u0Var.a();
            j jVar2 = (j) u0Var.a().e(j.class);
            k1VarA.l(7, jVar2 != null ? jVar2.B3() : 0L, true);
        }
        FinderLiveReplayPluginLayout finderLiveReplayPluginLayout = this.f117990n.f424242a;
        if (finderLiveReplayPluginLayout != null) {
            finderLiveReplayPluginLayout.unMount();
        }
        b bVar = this.f117991o;
        if (bVar != null) {
            bVar.r2();
        }
    }

    @Override // t52.c
    public void onPause(y var1) {
        o.g(var1, "var1");
        m2.j("FinderLiveReplayViewCallback", "[LiveLifecycle]onPause " + this, null);
        FinderLiveReplayPluginLayout finderLiveReplayPluginLayout = this.f117990n.f424242a;
        if (finderLiveReplayPluginLayout != null) {
            finderLiveReplayPluginLayout.pause();
        }
    }

    @Override // t52.c
    public void onResume(y var1) {
        o.g(var1, "var1");
        m2.j("FinderLiveReplayViewCallback", "[LiveLifecycle]onResume " + this, null);
        FinderLiveReplayPluginLayout finderLiveReplayPluginLayout = this.f117990n.f424242a;
        if (finderLiveReplayPluginLayout != null) {
            finderLiveReplayPluginLayout.resume();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00f8  */
    @Override // t52.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onStart(androidx.lifecycle.y r11) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.replay.FinderLiveReplayViewCallback.onStart(androidx.lifecycle.y):void");
    }

    @Override // t52.c
    public void onStop(y var1) {
        o.g(var1, "var1");
        u0 u0Var = k1.f424159r;
        v0 v0Var = (v0) u0Var.a().e(v0.class);
        Boolean boolValueOf = v0Var != null ? Boolean.valueOf(v0Var.E1) : null;
        j jVar = (j) u0Var.a().e(j.class);
        Boolean boolValueOf2 = jVar != null ? Boolean.valueOf(jVar.f212133v) : null;
        j jVar2 = (j) u0Var.a().e(j.class);
        Boolean boolValueOf3 = jVar2 != null ? Boolean.valueOf(jVar2.f212134w) : null;
        m2.j("FinderLiveReplayViewCallback", "[LiveLifecycle]onStop " + this + ", needMiniView:" + boolValueOf + ", manualClose:" + boolValueOf2 + ",manualMinumum:" + boolValueOf3 + ",lifecycleOwner:" + var1, null);
        Boolean bool = Boolean.TRUE;
        if (o.b(boolValueOf3, bool) || o.b(boolValueOf2, bool) || o.b(boolValueOf, bool)) {
            b bVar = this.f117991o;
            if (bVar != null) {
                bVar.w2(false);
            }
        } else {
            b bVar2 = this.f117991o;
            if (bVar2 != null) {
                bVar2.w2(true);
            }
        }
        Boolean bool2 = Boolean.FALSE;
        if (o.b(boolValueOf2, bool2) && !o.b(boolValueOf, bool2)) {
            k1 k1VarA = u0Var.a();
            Intent intent = new Intent();
            intent.putExtra("PARAM_LIVE_MINI_WINDOW_GENERATE_TYPE", 3);
            MMActivity context = this.f117983d;
            o.g(context, "context");
            boolean zYa = ((f) ((h70.j) n0.c(h70.j.class))).ya(context);
            m2.j("FinderLiveReplayService", "tryToStartReplayMiniUI isFloatWindowOpAllowed:" + zYa, null);
            if (zYa) {
                k1VarA.r(intent);
            } else {
                l.d(h2.f293122d, p1.f293215b, null, new a1(context, k1VarA, intent, null), 2, null);
            }
        }
        h0.b();
        FinderLiveReplayPluginLayout finderLiveReplayPluginLayout = this.f117990n.f424242a;
        if (finderLiveReplayPluginLayout != null) {
            finderLiveReplayPluginLayout.stop();
        }
    }
}
