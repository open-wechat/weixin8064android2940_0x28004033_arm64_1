package com.tencent.mm.plugin.finder.megavideo.topstory.flow;

import android.app.Activity;
import android.os.Bundle;
import android.view.ViewGroup;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.l30;
import gf5.s30;
import gf5.sl;
import java.util.ArrayList;
import l52.p1;
import urgen.ur_54A4.UR_E667;
import vj.x6;
import wq4.al2;
import wq4.f94;
import wq4.lk2;

/* loaded from: classes12.dex */
public final class w0 implements j {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f114098a;

    /* renamed from: b, reason: collision with root package name */
    public final String f114099b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f114100c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f114101d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f114102e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f114103f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f114104g;

    /* renamed from: h, reason: collision with root package name */
    public zh1.d0 f114105h;

    public w0(Activity activity, String finderContextId) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(finderContextId, "finderContextId");
        this.f114098a = activity;
        this.f114099b = finderContextId;
        this.f114100c = oh5.h.a(new t0(this));
        this.f114101d = oh5.h.a(new s0(this));
        this.f114104g = oh5.h.a(v0.f114096d);
    }

    @Override // com.tencent.mm.plugin.finder.megavideo.topstory.flow.j
    public void a(int i16, int i17, String reportFeedId, lk2 lk2Var) {
        kotlin.jvm.internal.o.g(reportFeedId, "reportFeedId");
        if (!this.f114103f) {
            this.f114103f = true;
            ViewGroup viewGroup = (ViewGroup) ((oh5.n) this.f114101d).getValue();
            n00.o oVar = (n00.o) bv4.n0.c(n00.o.class);
            kotlin.jvm.internal.o.d(viewGroup);
            androidx.lifecycle.b0 lifecycle = f().f114068f;
            u0 u0Var = new u0(this);
            qq2.h0 h0Var = (qq2.h0) oVar;
            h0Var.getClass();
            Activity context = this.f114098a;
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(lifecycle, "lifecycle");
            String contextId = this.f114099b;
            kotlin.jvm.internal.o.g(contextId, "contextId");
            kotlinx.coroutines.l.d(h0Var.f339054m, null, kotlinx.coroutines.z0.UNDISPATCHED, new qq2.e0(context, viewGroup, h0Var, lifecycle, contextId, u0Var, null), 1, null);
        }
        this.f114102e = false;
        q0 q0VarF = f();
        q0VarF.getClass();
        m2.j("MicroMsg.MegaVideoFlutterTabLifeCycle", "select", null);
        q0VarF.a(new o0(i17, q0VarF));
    }

    @Override // com.tencent.mm.plugin.finder.megavideo.topstory.flow.j
    public void b(i targetPage) {
        kotlin.jvm.internal.o.g(targetPage, "targetPage");
        this.f114102e = true;
    }

    @Override // com.tencent.mm.plugin.finder.megavideo.topstory.flow.j
    public void c(com.tencent.mm.plugin.finder.extension.reddot.a baseRedDotResult) {
        kotlin.jvm.internal.o.g(baseRedDotResult, "baseRedDotResult");
    }

    @Override // com.tencent.mm.plugin.finder.megavideo.topstory.flow.j
    public void d() {
        q0 q0VarF = f();
        q0VarF.getClass();
        m2.j("MicroMsg.MegaVideoFlutterTabLifeCycle", "unSelect", null);
        q0VarF.a(new p0(q0VarF));
    }

    @Override // com.tencent.mm.plugin.finder.megavideo.topstory.flow.j
    public boolean e(boolean z16) {
        zh1.x xVarDa;
        f94 f94Var;
        l52.o0 o0Var = p1.L;
        long jI2 = o0Var.a().I2();
        l52.q0 q0Var = o0Var.a().B;
        StringBuilder sb6 = new StringBuilder("onResume fromCreate=");
        sb6.append(z16);
        sb6.append(" autoPlayMode=");
        we2.u0 u0Var = we2.u0.f391426a;
        sb6.append(we2.u0.f391428c);
        sb6.append(", floatball feedId=");
        sb6.append(ah0.v.t(jI2));
        m2.j("Finder.MegaVideo.MegaVideoFlutterViewStrategy", sb6.toString(), null);
        FinderObject finderObject = (q0Var == null || (f94Var = q0Var.f295965n) == null) ? null : (FinderObject) f94Var.getCustom(11);
        if (u0Var.g() && finderObject != null) {
            if (jI2 != 0) {
                zh1.d0 r0Var = this.f114105h;
                if (r0Var == null) {
                    r0Var = new r0();
                }
                this.f114105h = r0Var;
                zh1.x xVarDa2 = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da();
                if (xVarDa2 != null) {
                    xVarDa2.a0(32, this.f114105h);
                }
                s30 s30Var = new s30();
                s30Var.f244151d = "session-" + System.currentTimeMillis();
                boolean[] zArr = s30Var.f244155h;
                zArr[1] = true;
                al2 al2Var = q0Var.f295955d;
                s30Var.f244152e = al2Var != null ? al2Var.getInteger(5) : 0;
                zArr[2] = true;
                s30Var.f244153f = this.f114099b;
                zArr[3] = true;
                l30 l30Var = new l30();
                l30Var.d(new sl().parseFrom(finderObject.toByteArray()));
                s30Var.f244154g = l30Var;
                zArr[4] = true;
                n53.i0 i0VarA = n53.k0.f308962d.a();
                if (i0VarA != null) {
                    byte[] byteArray = s30Var.toByteArray();
                    long cppPointer = ((n53.k0) i0VarA).getCppPointer();
                    kotlin.jvm.internal.o.d(byteArray);
                    UR_E667.UR_F643(cppPointer, byteArray);
                }
            } else {
                zh1.d0 d0Var = this.f114105h;
                if (d0Var != null && (xVarDa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da()) != null) {
                    xVarDa.n0(32, d0Var);
                }
            }
        }
        boolean z17 = !this.f114102e;
        this.f114102e = false;
        q0 q0VarF = f();
        m2.j("MicroMsg.MegaVideoFlutterTabLifeCycle", "onResume called isTabShow:" + q0VarF.f114071i + ", engineCreateDone:" + q0VarF.f114069g, null);
        if (!q0VarF.f114071i || q0VarF.f114066d) {
            q0VarF.f114066d = false;
        } else {
            q0VarF.a(new l0(q0VarF));
        }
        return z17;
    }

    public final q0 f() {
        return (q0) ((oh5.n) this.f114104g).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.megavideo.topstory.flow.j
    public void onCreate(Bundle bundle) {
        q0 q0VarF = f();
        q0VarF.f114066d = true;
        m2.j("MicroMsg.MegaVideoFlutterTabLifeCycle", "onCreate called isTabShow:" + q0VarF.f114071i + ", engineCreateDone:" + q0VarF.f114069g, null);
    }

    @Override // com.tencent.mm.plugin.finder.megavideo.topstory.flow.j
    public void onDestroy() {
        q0 q0VarF = f();
        m2.j("MicroMsg.MegaVideoFlutterTabLifeCycle", "onDestroy called isTabShow:" + q0VarF.f114071i + ", engineCreateDone:" + q0VarF.f114069g, null);
        q0VarF.a(new j0(q0VarF));
        synchronized (q0VarF) {
            ((ArrayList) q0VarF.f114070h).clear();
        }
        ((x6) ((oh5.n) ((qq2.h0) ((n00.o) bv4.n0.c(n00.o.class))).f339059r).getValue()).c();
    }

    @Override // com.tencent.mm.plugin.finder.megavideo.topstory.flow.j
    public boolean onPause() {
        m2.j("Finder.MegaVideo.MegaVideoFlutterViewStrategy", "onPause jumpToFinderFeedFromJsApi:" + this.f114102e, null);
        q0 q0VarF = f();
        m2.j("MicroMsg.MegaVideoFlutterTabLifeCycle", "onPause called isTabShow:" + q0VarF.f114071i + ", engineCreateDone:" + q0VarF.f114069g, null);
        if (q0VarF.f114071i) {
            q0VarF.a(new k0(q0VarF));
        }
        return !this.f114102e;
    }

    @Override // com.tencent.mm.plugin.finder.megavideo.topstory.flow.j
    public void onStart() {
        q0 q0VarF = f();
        m2.j("MicroMsg.MegaVideoFlutterTabLifeCycle", "onStart called  isTabShow:" + q0VarF.f114071i + ", engineCreateDone:" + q0VarF.f114069g, null);
        if (!q0VarF.f114071i || q0VarF.f114066d) {
            return;
        }
        q0VarF.a(new m0(q0VarF));
    }

    @Override // com.tencent.mm.plugin.finder.megavideo.topstory.flow.j
    public void onStop() {
        zh1.x xVarDa;
        q0 q0VarF = f();
        m2.j("MicroMsg.MegaVideoFlutterTabLifeCycle", "onStop called isTabShow:" + q0VarF.f114071i + ", engineCreateDone:" + q0VarF.f114069g, null);
        if (q0VarF.f114071i) {
            q0VarF.a(new n0(q0VarF));
        }
        zh1.d0 d0Var = this.f114105h;
        if (d0Var == null || (xVarDa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da()) == null) {
            return;
        }
        xVarDa.n0(32, d0Var);
    }
}
