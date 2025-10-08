package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.pe0;
import wq4.a02;
import wq4.al2;
import wq4.jp1;

/* loaded from: classes3.dex */
public abstract class n0 extends z7 {

    /* renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f112554y = 0;

    /* renamed from: h, reason: collision with root package name */
    public final String f112555h;

    /* renamed from: i, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f112556i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.v1 f112557m;

    /* renamed from: n, reason: collision with root package name */
    public di5.l f112558n;

    /* renamed from: o, reason: collision with root package name */
    public di5.l f112559o;

    /* renamed from: p, reason: collision with root package name */
    public di5.a f112560p;

    /* renamed from: q, reason: collision with root package name */
    public di5.a f112561q;

    /* renamed from: r, reason: collision with root package name */
    public tb2.e f112562r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f112563s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f112564t;

    /* renamed from: u, reason: collision with root package name */
    public pe0 f112565u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f112566v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f112567w;

    /* renamed from: x, reason: collision with root package name */
    public pp2.xa f112568x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f112555h = "BaseJoinFansClubWidget";
        this.f112556i = kotlinx.coroutines.y0.b();
        this.f112565u = pe0.f107836f;
    }

    public final void b() {
        oh5.f0 f0Var;
        long j16;
        a02 a02VarH;
        qb2.dd ddVarV0;
        long j17;
        jp1 jp1Var;
        tb2.e eVar = this.f112562r;
        if (eVar != null && ((zd2.d) eVar.a(zd2.d.class)).f443676f) {
            tb2.e eVar2 = this.f112562r;
            if (eVar2 != null) {
                md2.k4 k4Var = md2.k4.f304092a;
                Context context = getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                k4Var.R(context, eVar2, new l0(this));
                return;
            }
            return;
        }
        b32.g gVar = b32.h.f11556a;
        tb2.e eVar3 = this.f112562r;
        b32.s1 s1VarB = gVar.b(eVar3 != null ? ((zd2.v0) eVar3.a(zd2.v0.class)).f444185n : null);
        String str = this.f112555h;
        if (s1VarB != null) {
            boolean zF = j42.r.f(s1VarB);
            boolean zA = j42.r.a(s1VarB);
            Context context2 = getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            String strE = np2.c.e(context2);
            tb2.e eVar4 = this.f112562r;
            long j18 = eVar4 != null ? ((zd2.x0) eVar4.a(zd2.x0.class)).f444313m : 0L;
            com.tencent.mm.sdk.platformtools.m2.j(str, "doFollowLogic, nickName:" + s1VarB.G0() + ", objectId:" + j18 + ", participantFinderUsername:" + strE + ", isPrivate:" + zF + " , isBlock" + zA, null);
            bv4.m mVarC = bv4.n0.c(dz0.pa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            dz0.pa paVar = (dz0.pa) mVarC;
            Context context3 = getRoot().getContext();
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context3 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            al2 al2VarJ3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) ((pp2.k9) zVar.a((AppCompatActivity) context3).c(pp2.k9.class))).J3();
            String strO0 = s1VarB.O0();
            com.tencent.mm.plugin.finder.live.plugin.i basePlugin = getBasePlugin();
            if (basePlugin == null || (ddVarV0 = basePlugin.V0()) == null) {
                j16 = j18;
                a02VarH = null;
            } else {
                tb2.e eVar5 = this.f112562r;
                if (eVar5 == null || (jp1Var = ((zd2.x0) eVar5.a(zd2.x0.class)).f444317q) == null) {
                    j16 = j18;
                    j17 = 0;
                } else {
                    j16 = j18;
                    j17 = jp1Var.getLong(0);
                }
                a02VarH = ((qb2.e4) ddVarV0).H(j17);
            }
            dz0.pa.O8(paVar, al2VarJ3, strO0, 1, j16, zF, strE, a02VarH, null, null, null, null, 1920, null);
            if (zA) {
                String strO02 = s1VarB.O0();
                com.tencent.mm.sdk.platformtools.m2.j(str, "[doBlockOpLog] ", null);
                this.f112568x = new k0(this);
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                pp2.g8.a(b32.r.f11603a, strO02, false, null, null, this.f112568x, 12, null);
            }
            this.f112567w = true;
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "doFollowLogic anchorContact is null!", null);
            tw4.u7.g(getContext(), getContext().getString(R.string.ddq));
            this.f112567w = false;
        }
    }

    public abstract void c();

    public final void d() {
        com.tencent.mm.ui.widget.dialog.v1 v1Var = this.f112557m;
        if (v1Var != null) {
            v1Var.o();
        }
        this.f112557m = null;
        this.f112567w = false;
    }

    public abstract void e(tb2.e eVar, boolean z16, pe0 pe0Var);

    public final com.tencent.mm.ui.widget.dialog.v1 getBottomSheet() {
        return this.f112557m;
    }

    public final tb2.e getBuContext() {
        return this.f112562r;
    }

    public final di5.l getDirectJoinListener() {
        return this.f112559o;
    }

    public final boolean getFollow() {
        return this.f112566v;
    }

    public final boolean getFromGiftPanel() {
        return this.f112564t;
    }

    public final pe0 getFromScene() {
        return this.f112565u;
    }

    public final di5.a getHelpClickListener() {
        return this.f112560p;
    }

    public final di5.l getJoinClickListener() {
        return this.f112558n;
    }

    public final boolean getNeedPurcahse() {
        return this.f112563s;
    }

    public abstract View getRoot();

    public final di5.a getSubscribeSuperFansCallback() {
        return this.f112561q;
    }

    public final boolean getTryFollowing() {
        return this.f112567w;
    }

    public final void setBottomSheet(com.tencent.mm.ui.widget.dialog.v1 v1Var) {
        this.f112557m = v1Var;
    }

    public final void setBuContext(tb2.e eVar) {
        this.f112562r = eVar;
    }

    public final void setDirectJoinListener(di5.l lVar) {
        this.f112559o = lVar;
    }

    public final void setFollow(boolean z16) {
        this.f112566v = z16;
    }

    public final void setFromGiftPanel(boolean z16) {
        this.f112564t = z16;
    }

    public final void setFromScene(pe0 pe0Var) {
        kotlin.jvm.internal.o.g(pe0Var, "<set-?>");
        this.f112565u = pe0Var;
    }

    public final void setHelpClickListener(di5.a aVar) {
        this.f112560p = aVar;
    }

    public final void setJoinClickListener(di5.l lVar) {
        this.f112558n = lVar;
    }

    public final void setNeedPurcahse(boolean z16) {
        this.f112563s = z16;
    }

    public final void setSubscribeSuperFansCallback(di5.a aVar) {
        this.f112561q = aVar;
    }

    public final void setTryFollowing(boolean z16) {
        this.f112567w = z16;
    }
}
