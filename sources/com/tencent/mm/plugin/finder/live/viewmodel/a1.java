package com.tencent.mm.plugin.finder.live.viewmodel;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderGamePostEvent;
import com.tencent.mm.plugin.finder.assist.FinderGameEventListener;
import com.tencent.mm.plugin.finder.feed.ui.FinderGameLiveBaseUI;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.viewmodel.data.business.LiveAnchorSlice;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveTaskBannerView;
import com.tencent.mm.plugin.finder.live.widget.vi;
import com.tencent.mm.plugin.finder.live.widget.yi;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.MMEditText;
import dl.jb;
import dz0.na;
import dz0.pa;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.kc;
import org.json.JSONException;
import qb2.be;
import qb2.nc;
import wq4.dv6;
import wq4.ex0;
import wq4.fv0;
import wq4.ji1;
import wq4.m86;
import wq4.ny2;
import wq4.qs3;
import wq4.sf1;
import wq4.tx2;
import wq4.zw2;
import x52.nl;

/* loaded from: classes3.dex */
public final class a1 extends UIComponent {
    public boolean A;
    public MMEditText B;
    public boolean C;
    public com.tencent.mm.plugin.finder.assist.i9 D;
    public ei0.v0 E;
    public boolean F;
    public boolean G;

    /* renamed from: d, reason: collision with root package name */
    public final String f110460d;

    /* renamed from: e, reason: collision with root package name */
    public View f110461e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f110462f;

    /* renamed from: g, reason: collision with root package name */
    public FinderLiveTaskBannerView f110463g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f110464h;

    /* renamed from: i, reason: collision with root package name */
    public View f110465i;

    /* renamed from: m, reason: collision with root package name */
    public View f110466m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.live.widget.i1 f110467n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.live.widget.q1 f110468o;

    /* renamed from: p, reason: collision with root package name */
    public yi f110469p;

    /* renamed from: q, reason: collision with root package name */
    public vi f110470q;

    /* renamed from: r, reason: collision with root package name */
    public String f110471r;

    /* renamed from: s, reason: collision with root package name */
    public String f110472s;

    /* renamed from: t, reason: collision with root package name */
    public String f110473t;

    /* renamed from: u, reason: collision with root package name */
    public int f110474u;

    /* renamed from: v, reason: collision with root package name */
    public ny2 f110475v;

    /* renamed from: w, reason: collision with root package name */
    public zw2 f110476w;

    /* renamed from: x, reason: collision with root package name */
    public m86 f110477x;

    /* renamed from: y, reason: collision with root package name */
    public int f110478y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f110479z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f110460d = "Finder.FinderGameLivePostUIC";
        this.f110471r = "";
        this.f110472s = "";
        this.f110473t = "";
    }

    public final void B3(FinderMedia finderMedia, boolean z16) {
        if (!K3()) {
            if (this.E == null) {
                nc ncVar = nc.f334681a;
                tb2.e eVar = nc.E;
                if (eVar == null) {
                    AppCompatActivity activity = getActivity();
                    kotlin.jvm.internal.o.g(activity, "activity");
                    eVar = ((u) d05.z.f207384a.a(activity).a(u.class)).f110966e;
                }
                tb2.e eVar2 = eVar;
                LiveRoomControllerStore liveRoomControllerStore = nc.F;
                if (liveRoomControllerStore == null) {
                    AppCompatActivity activity2 = getActivity();
                    kotlin.jvm.internal.o.g(activity2, "activity");
                    liveRoomControllerStore = ((u) d05.z.f207384a.a(activity2).a(u.class)).f110967f;
                }
                LiveRoomControllerStore liveRoomControllerStore2 = liveRoomControllerStore;
                com.tencent.mm.plugin.finder.live.view.k0 k0VarC3 = nc.f334687d;
                if (k0VarC3 == null) {
                    AppCompatActivity activity3 = getActivity();
                    kotlin.jvm.internal.o.g(activity3, "activity");
                    k0VarC3 = ((u) d05.z.f207384a.a(activity3).a(u.class)).C3();
                }
                nc.h(ncVar, eVar2, liveRoomControllerStore2, k0VarC3, 0, null, 16, null);
                return;
            }
            return;
        }
        nc ncVar2 = nc.f334681a;
        tb2.e eVar3 = nc.E;
        if (eVar3 == null) {
            AppCompatActivity activity4 = getActivity();
            kotlin.jvm.internal.o.g(activity4, "activity");
            eVar3 = ((u) d05.z.f207384a.a(activity4).a(u.class)).f110966e;
        }
        tb2.e eVar4 = eVar3;
        N3((LiveAnchorSlice) eVar4.a(LiveAnchorSlice.class));
        if (z16) {
            FinderObjectDesc finderObjectDesc = new FinderObjectDesc();
            String stringExtra = getIntent().getStringExtra("DESC");
            if (stringExtra == null) {
                stringExtra = "";
            }
            finderObjectDesc.setDescription(stringExtra);
            finderObjectDesc.setMediaType(9);
            finderObjectDesc.setExtReading(new ex0());
            ji1 ji1Var = new ji1();
            String coverUrl = finderMedia != null ? finderMedia.getCoverUrl() : null;
            if (coverUrl == null) {
                coverUrl = "";
            }
            String cover_url_token = finderMedia != null ? finderMedia.getCover_url_token() : null;
            ji1Var.set(0, coverUrl.concat(cover_url_token != null ? cover_url_token : ""));
            finderObjectDesc.setLiveDesc(ji1Var);
            finderObjectDesc.getMedia().add(finderMedia);
            ((zd2.v0) eVar4.a(zd2.v0.class)).O4 = true;
            ((zd2.v0) eVar4.a(zd2.v0.class)).Q4 = this.f110473t;
            ((zd2.v0) eVar4.a(zd2.v0.class)).R4 = this.f110478y;
            ((zd2.v0) eVar4.a(zd2.v0.class)).L1 = finderObjectDesc.getDescription();
            ((zd2.x0) eVar4.a(zd2.x0.class)).f444320t = finderObjectDesc;
        }
        LiveRoomControllerStore liveRoomControllerStore3 = nc.F;
        if (liveRoomControllerStore3 == null) {
            AppCompatActivity activity5 = getActivity();
            kotlin.jvm.internal.o.g(activity5, "activity");
            liveRoomControllerStore3 = ((u) d05.z.f207384a.a(activity5).a(u.class)).f110967f;
        }
        nc.h(ncVar2, eVar4, liveRoomControllerStore3, null, 1, null, 20, null);
    }

    public final void C3() {
        androidx.lifecycle.j0 j0Var;
        LinkedList list;
        Object next;
        zw2 zw2Var = this.f110476w;
        String string = null;
        tx2 tx2Var = zw2Var != null ? (tx2) zw2Var.getCustom(11) : null;
        zd2.v0 v0Var = (zd2.v0) nc.f334681a.i(zd2.v0.class);
        if (v0Var == null || (j0Var = v0Var.W5) == null) {
            return;
        }
        if (tx2Var != null && (list = tx2Var.getList(0)) != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                boolean z16 = true;
                int integer = ((qs3) next).getInteger(1);
                zw2 zw2Var2 = this.f110476w;
                if (integer != (zw2Var2 != null ? zw2Var2.getInteger(12) : 0)) {
                    z16 = false;
                }
                if (z16) {
                    break;
                }
            }
            qs3 qs3Var = (qs3) next;
            if (qs3Var != null) {
                string = qs3Var.getString(0);
            }
        }
        j0Var.postValue(string);
    }

    public final void D3() {
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(this.f110471r);
        String str = this.f110460d;
        if (zK0) {
            zw2 zw2Var = this.f110476w;
            String string = zw2Var != null ? zw2Var.getString(9) : null;
            if (string == null) {
                string = "";
            }
            this.f110471r = string;
            com.tencent.mm.sdk.platformtools.m2.j(str, "configCoverUrlAndAppInfo, coverUrl is empty, default:" + this.f110471r, null);
        }
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str2 = this.f110473t;
        zw2 zw2Var2 = this.f110476w;
        ((cs.c) i0Var).sa(str2, zw2Var2 != null ? zw2Var2.getString(4) : null, null);
        StringBuilder sb6 = new StringBuilder("configCoverUrlAndAppInfo game:");
        sb6.append(this.f110473t);
        sb6.append(", ");
        zw2 zw2Var3 = this.f110476w;
        sb6.append(zw2Var3 != null ? zw2Var3.getString(1) : null);
        sb6.append(", ");
        sb6.append(this.f110474u);
        sb6.append(", ");
        sb6.append(this.f110472s);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
    }

    public final void E3(FinderMedia finderMedia) {
        I3().setEnabled(false);
        if (com.tencent.mm.plugin.finder.assist.x2.f97170b == 18) {
            com.tencent.mm.plugin.finder.assist.x2 x2Var = com.tencent.mm.plugin.finder.assist.x2.f97169a;
            lf0.g gVar = new lf0.g();
            gVar.o("type", 4);
            String string = gVar.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            x2Var.e(string);
        }
        String str = this.f110460d;
        if (finderMedia == null) {
            tw4.u7.makeText(getContext(), R.string.dgn, 0).show();
            com.tencent.mm.sdk.platformtools.m2.j(str, "continuePost: media is null!", null);
            I3().setEnabled(true);
            return;
        }
        yi yiVarG3 = G3();
        nl.f420402a.r(yiVarG3.f113701d);
        if (yiVarG3.f113705h) {
            if (yiVarG3.f113701d == 1) {
                yi.f113697j.add(yiVarG3.f113706i);
            }
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        tb2.e eVar = ((u) zVar.a(activity).a(u.class)).f110966e;
        ((zd2.v0) eVar.a(zd2.v0.class)).Y6(((zd2.v0) eVar.a(zd2.v0.class)).f444195p);
        if (!K3()) {
            Activity context = getContext();
            kotlin.jvm.internal.o.g(context, "context");
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            kotlinx.coroutines.l.d(((u) zVar.a((AppCompatActivity) context).a(u.class)).C3().checkActiveAndGet(), null, null, new d0(eVar, this, finderMedia, null), 3, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "startMiniGameLive: appid = " + this.f110473t + ", version_type = " + this.f110478y, null);
        if (this.D == null) {
            this.D = com.tencent.mm.plugin.finder.assist.f9.a(com.tencent.mm.plugin.finder.assist.i9.f96777f, getActivity(), getActivity().getResources().getString(R.string.f9y), 0L, new r0(this), 4, null);
        }
        com.tencent.mm.plugin.finder.assist.i9 i9Var = this.D;
        if (i9Var != null) {
            i9Var.a();
        }
        com.tencent.mm.plugin.finder.assist.u8 u8Var = com.tencent.mm.plugin.finder.assist.u8.f97112a;
        com.tencent.mm.plugin.finder.assist.u8.c(u8Var, com.tencent.mm.plugin.finder.assist.y8.f97227s.f97187b, null, true, false, 10, null);
        com.tencent.mm.plugin.finder.assist.u8.c(u8Var, com.tencent.mm.plugin.finder.assist.y8.f97228t.f97187b, null, false, false, 14, null);
        com.tencent.mm.plugin.finder.assist.z8.f97263b = kc.a();
        B3(finderMedia, true);
        AppCompatActivity activity2 = getActivity();
        FinderGameLiveBaseUI finderGameLiveBaseUI = activity2 instanceof FinderGameLiveBaseUI ? (FinderGameLiveBaseUI) activity2 : null;
        if (finderGameLiveBaseUI != null) {
            FinderGameEventListener finderGameEventListener = finderGameLiveBaseUI.f103468s;
            if (finderGameEventListener == null) {
                kotlin.jvm.internal.o.o("gameEventListener");
                throw null;
            }
            finderGameEventListener.dead();
        }
        FinderGamePostEvent finderGamePostEvent = new FinderGamePostEvent();
        jb jbVar = finderGamePostEvent.f51625g;
        jbVar.f213266a = true;
        jbVar.f213267b = true;
        finderGamePostEvent.e();
        AppCompatActivity activity3 = getActivity();
        FinderGameLiveBaseUI finderGameLiveBaseUI2 = activity3 instanceof FinderGameLiveBaseUI ? (FinderGameLiveBaseUI) activity3 : null;
        if (finderGameLiveBaseUI2 != null) {
            FinderGameEventListener finderGameEventListener2 = finderGameLiveBaseUI2.f103468s;
            if (finderGameEventListener2 == null) {
                kotlin.jvm.internal.o.o("gameEventListener");
                throw null;
            }
            finderGameEventListener2.alive();
        }
        nc ncVar = nc.f334681a;
        tb2.e eVar2 = nc.E;
        if (eVar2 != null) {
            ncVar.l0(eVar2, true, aj0.b.D1, null, ((zd2.x0) eVar2.a(zd2.x0.class)).f444317q.getLong(0));
        }
        Activity context2 = getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        kotlinx.coroutines.l.d(((u) zVar.a((AppCompatActivity) context2).a(u.class)).C3().checkActiveAndGet(), null, null, new t0(this, null), 3, null);
    }

    public final com.tencent.mm.plugin.finder.live.widget.i1 F3() {
        com.tencent.mm.plugin.finder.live.widget.i1 i1Var = this.f110467n;
        if (i1Var != null) {
            return i1Var;
        }
        kotlin.jvm.internal.o.o("coverWidget");
        throw null;
    }

    public final yi G3() {
        yi yiVar = this.f110469p;
        if (yiVar != null) {
            return yiVar;
        }
        kotlin.jvm.internal.o.o("licenseWidget");
        throw null;
    }

    public final View I3() {
        View view = this.f110466m;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("postBtn");
        throw null;
    }

    public final void J3(fv0 fv0Var) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f110460d, "warn_page = " + ah0.b0.g(fv0Var), null);
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((b6) zVar.a((AppCompatActivity) context).a(b6.class)).B3(fv0Var, new g0(this, fv0Var));
    }

    public final boolean K3() {
        zw2 zw2Var = this.f110476w;
        return zw2Var != null && zw2Var.getInteger(13) == 1;
    }

    public final void L3(boolean z16, int i16, String str) {
        Intent intent = new Intent();
        intent.putExtra("SUCC", z16);
        intent.putExtra("TITLE", getResources().getString(i16));
        intent.putExtra("DESC", str);
        intent.putExtra("IS_MINI_GAME", K3());
        ((com.tencent.mm.plugin.finder.assist.j0) ((na) bv4.n0.c(na.class))).Zb(getContext(), intent);
    }

    public final void M3() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        tb2.e eVar = ((u) d05.z.f207384a.a(activity).a(u.class)).f110966e;
        kotlinx.coroutines.q2 q2Var = ((zd2.v0) eVar.a(zd2.v0.class)).f444231u5;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        kotlinx.coroutines.flow.i2 i2Var = ((zd2.v0) eVar.a(zd2.v0.class)).f444237v5;
        Boolean bool = Boolean.FALSE;
        ((kotlinx.coroutines.flow.g3) i2Var).i(bool);
        com.tencent.mm.sdk.platformtools.m2.o(this.f110460d, "isReadyPluginCountDownOk resetData", new Object[0]);
        ((kotlinx.coroutines.flow.g3) ((zd2.v0) eVar.a(zd2.v0.class)).f444225t5).i(new oh5.l(bool, null));
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        kotlinx.coroutines.y0.e(((u) zVar.a((AppCompatActivity) context).a(u.class)).C3().getSecurityDataScope(), null, 1, null);
    }

    public final void N3(LiveAnchorSlice liveAnchorSlice) {
        int intExtra = getIntent().getIntExtra("KEY_PARAMS_ANCHOR_LIVE_PATH_ENTRANCE_TYPE", 0);
        if (liveAnchorSlice != null) {
            liveAnchorSlice.f110594h = intExtra;
        }
        long longExtra = getIntent().getLongExtra("KEY_PARAMS_ANCHOR_LIVE_PATH_ENTRANCE_ID", 0L);
        if (liveAnchorSlice == null) {
            return;
        }
        liveAnchorSlice.f110595i = longExtra;
    }

    public final void O3() {
        boolean z16;
        zw2 zw2Var;
        String str = this.f110460d;
        com.tencent.mm.sdk.platformtools.m2.j(str, "startPost", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "startPost: click too fast!", null);
            return;
        }
        if (!(G3().f113701d == 1)) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "startPost: license not ready!", null);
            vi viVar = this.f110470q;
            if (viVar == null) {
                kotlin.jvm.internal.o.o("licensePanelWidget");
                throw null;
            }
            viVar.f113440b.setVisibility(0);
            viVar.f113442d.f();
            return;
        }
        if (!K3() && (zw2Var = this.f110476w) != null) {
            String string = zw2Var.getString(4);
            if (!(string == null || string.length() == 0) && this.f110474u == 0) {
                kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
                com.tencent.mm.plugin.finder.assist.b3 b3Var = com.tencent.mm.plugin.finder.assist.b3.f96532a;
                Activity context = getContext();
                String string2 = zw2Var.getString(4);
                if (string2 == null) {
                    string2 = "";
                }
                c0Var.f292771d = b3Var.b(context, string2);
                x52.c2 c2Var = x52.c2.f420104a;
                if (((Number) ((o32.g) ((oh5.n) x52.c2.f420113j).getValue()).p()).intValue() == 3) {
                    c0Var.f292771d = false;
                }
                com.tencent.mm.sdk.platformtools.m2.j(str, "game installed: " + c0Var.f292771d + ", packagename:" + zw2Var.getString(4), null);
                if (!c0Var.f292771d) {
                    if (com.tencent.mm.plugin.finder.assist.x2.f97170b == 18) {
                        com.tencent.mm.plugin.finder.assist.x2.f97169a.b(7);
                    }
                    tw4.e1.z(getContext(), getContext().getString(R.string.f3_, zw2Var.getString(1)), "", getContext().getString(R.string.f46478x1), getContext().getString(R.string.f46319sg), new u0(this, c0Var, zw2Var), new v0(this));
                    return;
                }
            }
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        ((u) zVar.a(activity).a(u.class)).getClass();
        M3();
        Activity context2 = getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        kotlinx.coroutines.l.b(((u) zVar.a((AppCompatActivity) context2).a(u.class)).C3().checkActiveAndGet(), kotlinx.coroutines.p1.f293216c, null, new y0(this, null), 2, null);
        com.tencent.mm.plugin.finder.live.widget.i1 i1VarF3 = F3();
        if (!(!com.tencent.mm.sdk.platformtools.x8.K0(i1VarF3.f112037i) && com.tencent.mm.vfs.w6.k(i1VarF3.f112037i))) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "choose default cover:" + F3().f112038m, null);
            E3(F3().f112039n);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "choose live cover:" + F3().f112037i, null);
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
        im2.e0.f270956a.v(F3().f112037i, np2.c.e(getContext()), new z0(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.ajt;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) throws JSONException {
        Uri data;
        Uri data2;
        StringBuilder sb6 = new StringBuilder("onActivityResult,requestCode:");
        sb6.append(i16);
        sb6.append(",resultCode:");
        sb6.append(i17);
        sb6.append(",face verify result:");
        sb6.append(intent != null ? Integer.valueOf(intent.getIntExtra("FACE_VERIFY_RESULT", 0)) : null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f110460d, sb6.toString(), null);
        super.onActivityResult(i16, i17, intent);
        if (i16 == 10000) {
            if (i17 == -1) {
                if (intent != null && intent.getIntExtra("FACE_VERIFY_RESULT", 0) == 1) {
                    z = true;
                }
                if (z) {
                    O3();
                    return;
                }
                return;
            }
            return;
        }
        com.tencent.mm.plugin.finder.live.widget.i1 i1VarF3 = F3();
        if (i16 != 10010 && i16 != 10011) {
            if (i16 != 100112) {
                return;
            }
            if (i17 == -1) {
                kotlinx.coroutines.l.d(i1VarF3.f112036h, null, null, new com.tencent.mm.plugin.finder.live.widget.d1(intent, i1VarF3, null), 3, null);
                return;
            } else {
                i1VarF3.f112042q.b(i17);
                return;
            }
        }
        if (i17 != -1) {
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ed(yc2.o1.f434185e);
            i1VarF3.a(i16 == 10011 ? 4 : 5);
            return;
        }
        String path = (intent == null || (data2 = intent.getData()) == null) ? null : data2.getPath();
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0((intent == null || (data = intent.getData()) == null) ? null : data.getPath());
        Activity activity = i1VarF3.f112032d;
        if (zK0) {
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            ((dz0.d2) ((pa) bv4.n0.c(pa.class))).getClass();
            String str = com.tencent.mm.plugin.finder.assist.j9.f96809j;
            ((i70.e) oVar).getClass();
            path = com.tencent.mm.pluginsdk.ui.tools.g7.b(activity, intent, str);
        }
        String str2 = path;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostCoverWidget", "filePath[" + str2 + "] " + intent, null);
        if (str2 == null || str2.length() == 0) {
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ed(yc2.o1.f434185e);
        } else {
            com.tencent.mm.plugin.finder.assist.y1.a(i1VarF3.f112042q, str2, com.tencent.mm.plugin.finder.assist.y1.f97190h.a(), 0.75f, activity.getResources().getColor(R.color.a3c), true, false, 32, null);
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ed(i16 == 10011 ? yc2.o1.f434186f : yc2.o1.f434187g);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        boolean z16;
        vi viVar = this.f110470q;
        if (viVar == null) {
            kotlin.jvm.internal.o.o("licensePanelWidget");
            throw null;
        }
        boolean z17 = false;
        if (viVar.f113440b.getVisibility() == 0) {
            viVar.a();
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16) {
            return true;
        }
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.finder.live.plugin.v5 v5Var = (com.tencent.mm.plugin.finder.live.plugin.v5) ((u) zVar.a((AppCompatActivity) context).a(u.class)).C3().getPlugin(com.tencent.mm.plugin.finder.live.plugin.v5.class);
        if (v5Var != null && v5Var.B0()) {
            z17 = true;
        }
        if (z17) {
            return true;
        }
        return super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        int integer;
        dv6 dv6Var;
        String string;
        String stringExtra = getIntent().getStringExtra("COVER_URL");
        String str = "";
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f110471r = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("TICKET");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f110472s = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("APPID");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.f110473t = stringExtra3;
        this.f110474u = getIntent().getIntExtra("POST_FROM_SCENE", 0);
        this.f110479z = getIntent().getBooleanExtra("IS_FROM_WEAPP", false);
        ny2 ny2Var = new ny2();
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("GameUserInfo");
        if (byteArrayExtra == null) {
            ny2Var = null;
        } else {
            try {
                ny2Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        this.f110475v = ny2Var;
        this.f110476w = ny2Var != null ? (zw2) ny2Var.getCustom(1) : null;
        m86 m86Var = new m86();
        byte[] byteArrayExtra2 = getIntent().getByteArrayExtra("KEY_FROM_THIRD_PARTY_SHARE");
        if (byteArrayExtra2 == null) {
            m86Var = null;
        } else {
            try {
                m86Var.parseFrom(byteArrayExtra2);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e17);
            }
        }
        this.f110477x = m86Var;
        StringBuilder sb6 = new StringBuilder("initData thirdAppInfo ");
        m86 m86Var2 = this.f110477x;
        sb6.append(m86Var2 != null ? m86Var2.getString(0) : null);
        sb6.append(", ");
        m86 m86Var3 = this.f110477x;
        sb6.append(m86Var3 != null ? Integer.valueOf(m86Var3.getInteger(2)) : null);
        sb6.append(", ");
        m86 m86Var4 = this.f110477x;
        sb6.append(m86Var4 != null ? m86Var4.getString(3) : null);
        sb6.append(", ");
        sb6.append(this.f110472s);
        sb6.append(", ");
        m86 m86Var5 = this.f110477x;
        sb6.append(m86Var5 != null ? m86Var5.getString(4) : null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f110460d, sb6.toString(), null);
        if (getIntent().hasExtra("VERSION_TYPE")) {
            integer = getIntent().getIntExtra("VERSION_TYPE", 0);
        } else {
            zw2 zw2Var = this.f110476w;
            integer = (zw2Var == null || (dv6Var = (dv6) zw2Var.getCustom(14)) == null) ? 0 : dv6Var.getInteger(1);
        }
        this.f110478y = integer;
        getIntent().getIntExtra("MINI_GAME_SCENE", 0);
        getIntent().getStringExtra("WXA_DEVELOPER_CUSTOM_PARAM");
        getIntent().getStringExtra("REPORT_INFO");
        if (this.f110476w == null) {
            i62.v vVar = new i62.v(this.f110473t, this.f110474u, false, null, false, null, 60, null);
            vVar.q(getContext(), getResources().getString(R.string.f9y), 500L);
            ma5.g gVarJ = vVar.j();
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
            gVarJ.m((MMFragmentActivity) activity);
            gVarJ.K(new h0(this));
        } else {
            D3();
        }
        View viewFindViewById = getActivity().findViewById(R.id.f41625go4);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f110461e = viewFindViewById;
        View viewFindViewById2 = getActivity().findViewById(R.id.go5);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f110462f = (TextView) viewFindViewById2;
        View viewFindViewById3 = getActivity().findViewById(R.id.fgt);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f110463g = (FinderLiveTaskBannerView) viewFindViewById3;
        View viewFindViewById4 = getActivity().findViewById(R.id.f41622go1);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f110464h = (ImageView) viewFindViewById4;
        View viewFindViewById5 = getActivity().findViewById(R.id.goh);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f110465i = viewFindViewById5;
        View viewFindViewById6 = getActivity().findViewById(R.id.f42680l02);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f110466m = viewFindViewById6;
        View viewFindViewById7 = getActivity().findViewById(R.id.icr);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        MMEditText mMEditText = (MMEditText) viewFindViewById7;
        this.B = mMEditText;
        mMEditText.setHint(md2.j4.f304079a.n());
        I3().setEnabled(false);
        AppCompatActivity activity2 = getActivity();
        ImageView imageView = this.f110464h;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("coverIv");
            throw null;
        }
        View view = this.f110465i;
        if (view == null) {
            kotlin.jvm.internal.o.o("replaceCoverIv");
            throw null;
        }
        this.f110467n = new com.tencent.mm.plugin.finder.live.widget.i1(activity2, imageView, view, new j0(this));
        com.tencent.mm.plugin.finder.live.widget.i1 i1VarF3 = F3();
        String str2 = this.f110471r;
        zw2 zw2Var2 = this.f110476w;
        String string2 = zw2Var2 != null ? zw2Var2.getString(9) : null;
        zw2 zw2Var3 = this.f110476w;
        i1VarF3.b(str2, string2, zw2Var3 != null ? zw2Var3.getString(0) : null);
        AppCompatActivity activity3 = getActivity();
        FinderLiveTaskBannerView finderLiveTaskBannerView = this.f110463g;
        if (finderLiveTaskBannerView == null) {
            kotlin.jvm.internal.o.o("taskBannerView");
            throw null;
        }
        com.tencent.mm.plugin.finder.live.widget.q1 q1Var = new com.tencent.mm.plugin.finder.live.widget.q1(activity3, finderLiveTaskBannerView);
        this.f110468o = q1Var;
        ny2 ny2Var2 = this.f110475v;
        if (ny2Var2 != null) {
            q1Var.a(ny2Var2);
        }
        AppCompatActivity activity4 = getActivity();
        kotlin.jvm.internal.o.e(activity4, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity4;
        View viewFindViewById8 = getActivity().findViewById(R.id.f41623go2);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f110469p = new yi(mMActivity, (ViewGroup) viewFindViewById8, this.f110474u == 1, new k0());
        yi yiVarG3 = G3();
        String appId = this.f110473t;
        boolean zK3 = K3();
        kotlin.jvm.internal.o.g(appId, "appId");
        yiVarG3.f113706i = appId;
        if (yiVarG3.f113705h != zK3) {
            yiVarG3.f113705h = zK3;
            SpannableString spannableStringH = com.tencent.mm.plugin.finder.assist.b3.f96532a.h(yiVarG3.f113698a, R.string.dgc, zK3);
            MovementMethod linkMovementMethod = LinkMovementMethod.getInstance();
            TextView textView = yiVarG3.f113704g;
            textView.setMovementMethod(linkMovementMethod);
            textView.setText(spannableStringH);
        }
        AppCompatActivity activity5 = getActivity();
        kotlin.jvm.internal.o.e(activity5, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        View viewFindViewById9 = getActivity().findViewById(R.id.eyj);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        vi viVar = new vi((MMActivity) activity5, (ViewGroup) viewFindViewById9, new l0(this));
        this.f110470q = viVar;
        boolean zK32 = K3();
        if (viVar.f113446h != zK32) {
            viVar.f113446h = zK32;
            TextView tipTv = viVar.f113443e;
            kotlin.jvm.internal.o.f(tipTv, "tipTv");
            viVar.b(tipTv);
        }
        G3().a();
        C3();
        ld2.f fVar = ld2.f.f297606a;
        String strE = np2.c.e(getContext());
        View view2 = this.f110461e;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        fVar.b(strE, "", view2, null);
        View viewFindViewById10 = findViewById(R.id.go6);
        viewFindViewById10.post(new m0(viewFindViewById10));
        viewFindViewById10.setOnClickListener(new n0(this));
        TextView textView2 = this.f110462f;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("titleTv");
            throw null;
        }
        zw2 zw2Var4 = this.f110476w;
        if (zw2Var4 != null && (string = zw2Var4.getString(1)) != null) {
            str = string;
        }
        textView2.setText(str);
        I3().setOnClickListener(new p0(this));
        if (com.tencent.mm.plugin.finder.assist.x2.f97170b == 19) {
            com.tencent.mm.plugin.finder.assist.x2.f97169a.b(1);
        }
        this.E = nc.f334685c;
        B3(F3().f112039n, false);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_GAME_PROTOCOL_SHOW_GUIDE_BOOLEAN_SYNC, Boolean.FALSE);
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) objM).booleanValue()) {
            return;
        }
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((k2) zVar.a((AppCompatActivity) context).a(k2.class)).C3();
        Activity context2 = getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((k2) zVar.a((AppCompatActivity) context2).a(k2.class)).f110729o = new y(this);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        if (!this.F) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            if (this.E == null || this.C) {
                nc.Q(nc.f334681a, "game", false, false, null, false, 30, null);
            } else {
                nc ncVar = nc.f334681a;
                if (nc.f334685c instanceof di0.b) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCoreSecondaryDevice", "releaseInstance", null);
                    di0.b bVar = di0.b.T1;
                    if (bVar != null) {
                        bVar.j0();
                    }
                    di0.b.T1 = null;
                }
                nc.f334685c = this.E;
            }
        }
        if (this.G) {
            nc ncVar2 = nc.f334681a;
            ncVar2.Y(null);
            tb2.e.f363001m = null;
            com.tencent.mm.sdk.platformtools.m2.j("LivingBuContext", "LivingBuContext set value " + ((Object) null) + " ", null);
            ncVar2.X(null);
        }
        M3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        com.tencent.mm.plugin.finder.live.widget.q1 q1Var = this.f110468o;
        if (q1Var == null) {
            kotlin.jvm.internal.o.o("taskWidget");
            throw null;
        }
        FinderLiveTaskBannerView finderLiveTaskBannerView = q1Var.f112882b;
        finderLiveTaskBannerView.f111173p = false;
        finderLiveTaskBannerView.f111175r.removeMessages(finderLiveTaskBannerView.f111170m);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        com.tencent.mm.plugin.finder.live.widget.q1 q1Var = this.f110468o;
        Object obj = null;
        if (q1Var == null) {
            kotlin.jvm.internal.o.o("taskWidget");
            throw null;
        }
        FinderLiveTaskBannerView finderLiveTaskBannerView = q1Var.f112882b;
        finderLiveTaskBannerView.f111173p = true;
        finderLiveTaskBannerView.d();
        if (this.C) {
            FinderGamePostEvent finderGamePostEvent = new FinderGamePostEvent();
            finderGamePostEvent.f51625g.f213266a = true;
            finderGamePostEvent.e();
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        tb2.e eVar = ((u) d05.z.f207384a.a(activity).a(u.class)).f110966e;
        if (eVar != null) {
            Iterator it = ((zd2.v0) eVar.a(zd2.v0.class)).N3().f334755f.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((be) next).f334207b == 2) {
                    obj = next;
                    break;
                }
            }
            if (((be) obj) != null) {
                AppCompatActivity activity2 = getActivity();
                kotlin.jvm.internal.o.g(activity2, "activity");
                d05.z zVar = d05.z.f207384a;
                AppCompatActivity activity3 = getActivity();
                kotlin.jvm.internal.o.g(activity3, "activity");
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        Object next;
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        tb2.e eVar = ((u) d05.z.f207384a.a(activity).a(u.class)).f110966e;
        if (eVar != null) {
            if (!((zd2.v0) eVar.a(zd2.v0.class)).f444184m5) {
                if (md2.k4.f304092a.M(eVar)) {
                    long j16 = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0);
                    byte[] bArr = ((zd2.x0) eVar.a(zd2.x0.class)).f444314n;
                    String strE = np2.c.e(getContext());
                    long j17 = ((zd2.x0) eVar.a(zd2.x0.class)).f444313m;
                    sf1 sf1VarF = ((zd2.v0) eVar.a(zd2.v0.class)).N3().f();
                    new rb2.d1(j16, bArr, strE, j17, sf1VarF, 0, new jd2.a(j16, bArr, strE, j17, sf1VarF)).j();
                }
                ((zd2.v0) eVar.a(zd2.v0.class)).f444184m5 = true;
            }
            if (this.F) {
                return;
            }
            AppCompatActivity activity2 = getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            Iterator it = ((zd2.v0) eVar.a(zd2.v0.class)).N3().f334755f.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((be) next).f334207b == 1) {
                        break;
                    }
                }
            }
            if (((be) next) != null) {
                AppCompatActivity activity3 = getActivity();
                kotlin.jvm.internal.o.g(activity3, "activity");
            }
        }
    }
}
