package com.tencent.mm.plugin.finder.megavideo.topstory.flow;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.UUID;
import org.json.JSONException;
import pp2.k9;
import vj.x6;
import wq4.lk2;
import ye2.f1;

/* loaded from: classes9.dex */
public final class i0 implements d05.g {

    /* renamed from: d, reason: collision with root package name */
    public final Activity f114010d;

    /* renamed from: e, reason: collision with root package name */
    public final int f114011e;

    /* renamed from: f, reason: collision with root package name */
    public View f114012f;

    /* renamed from: g, reason: collision with root package name */
    public final String f114013g;

    /* renamed from: h, reason: collision with root package name */
    public j f114014h;

    /* renamed from: i, reason: collision with root package name */
    public lk2 f114015i;

    /* renamed from: m, reason: collision with root package name */
    public String f114016m;

    /* renamed from: n, reason: collision with root package name */
    public we2.q f114017n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f114018o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f114019p;

    public i0(Activity activity, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f114010d = activity;
        this.f114011e = i16;
        this.f114013g = "";
        this.f114016m = "";
        if (!we2.u0.f391427b) {
            if (((qq2.h0) ((n00.o) bv4.n0.c(n00.o.class))).f339055n != null) {
                String str = ((qq2.h0) ((n00.o) bv4.n0.c(n00.o.class))).f339058q;
                this.f114013g = str == null ? "" : str;
            }
        }
        if (this.f114013g.length() == 0) {
            String string = UUID.randomUUID().toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            this.f114013g = "47-2-281-".concat(wk5.i0.r(string, "-", "", false));
        }
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).da(this.f114013g);
        a20 a20Var = a20.f118939a;
        h0 h0Var = ((Number) ((o32.g) ((oh5.n) a20.f118976c6).getValue()).p()).intValue() == 1 ? h0.f114003d : null;
        jz jzVar = activity instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) activity).a(jz.class) : null;
        if (jzVar != null) {
            jzVar.W3(281, 2, h0Var);
        }
        d05.z zVar = d05.z.f207384a;
        if (!(activity instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        k9 k9Var = (k9) zVar.a((AppCompatActivity) activity).c(k9.class);
        String str2 = this.f114013g;
        ((jz) k9Var).f126832o = str2;
        if (i16 == 1 || i16 == 2) {
            if (we2.u0.f391427b) {
                z0 z0Var = new z0(activity, str2);
                View viewH = ((f1) ((oh5.n) z0Var.f114116e).getValue()).h();
                kotlin.jvm.internal.o.f(viewH, "<get-root>(...)");
                this.f114012f = viewH;
                this.f114014h = z0Var;
            } else {
                w0 w0Var = new w0(activity, str2);
                ViewGroup viewGroup = (ViewGroup) ((oh5.n) w0Var.f114101d).getValue();
                n00.o oVar = (n00.o) bv4.n0.c(n00.o.class);
                kotlin.jvm.internal.o.d(viewGroup);
                qq2.h0 h0Var2 = (qq2.h0) oVar;
                h0Var2.getClass();
                Activity context = w0Var.f114098a;
                kotlin.jvm.internal.o.g(context, "context");
                String contextId = w0Var.f114099b;
                kotlin.jvm.internal.o.g(contextId, "contextId");
                ((x6) ((oh5.n) h0Var2.f339059r).getValue()).b();
                kotlinx.coroutines.l.d(h0Var2.f339054m, null, kotlinx.coroutines.z0.UNDISPATCHED, new qq2.d0(h0Var2, context, contextId, null), 1, null);
                this.f114012f = viewGroup;
                this.f114014h = w0Var;
            }
            kotlin.jvm.internal.o.e(this.f114014h, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.megavideo.topstory.flow.IRequest");
        }
        this.f114017n = new we2.q(this.f114013g);
    }

    public final void a(boolean z16) {
        m2.j("Finder.MegaVideo.TopStoryMegaVideoUICProxy", "isCreate from " + this.f114019p + " to " + z16, null);
        this.f114019p = z16;
    }

    @Override // d05.g
    public void onDestroy() {
        we2.u0.f391426a.m("Finder.MegaVideo.TopStoryMegaVideoUICProxy", "onDestroy");
        j jVar = this.f114014h;
        if (jVar != null) {
            jVar.onDestroy();
        }
        this.f114014h = null;
        View view = this.f114012f;
        ViewParent parent = view != null ? view.getParent() : null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this.f114012f);
        }
        this.f114012f = null;
        this.f114017n = null;
    }

    @Override // d05.g
    public void onNewIntent(Intent intent) {
        we2.u0.f391426a.m("Finder.MegaVideo.TopStoryMegaVideoUICProxy", "onNewIntent intent=" + intent);
    }

    @Override // d05.g
    public void onPause() {
        we2.q qVar;
        j jVar = this.f114014h;
        Boolean boolValueOf = jVar != null ? Boolean.valueOf(jVar.onPause()) : null;
        we2.u0.f391426a.m("Finder.MegaVideo.TopStoryMegaVideoUICProxy", "onPause sessionExit=" + boolValueOf);
        we2.q qVar2 = this.f114017n;
        if (qVar2 != null) {
            qVar2.c();
        }
        if (!kotlin.jvm.internal.o.b(boolValueOf, Boolean.TRUE) || (qVar = this.f114017n) == null) {
            return;
        }
        qVar.f();
    }

    @Override // d05.g
    public void onResume() {
        we2.q qVar;
        we2.u0.f391426a.m("Finder.MegaVideo.TopStoryMegaVideoUICProxy", "onResume isCreated=" + this.f114019p);
        j jVar = this.f114014h;
        Boolean boolValueOf = jVar != null ? Boolean.valueOf(jVar.e(this.f114019p)) : null;
        if (this.f114018o && !this.f114019p) {
            we2.q qVar2 = this.f114017n;
            if (qVar2 != null) {
                qVar2.b();
            }
            if (kotlin.jvm.internal.o.b(boolValueOf, Boolean.TRUE) && (qVar = this.f114017n) != null) {
                qVar.e();
            }
        }
        a(false);
    }

    @Override // d05.g
    public void onStart() {
        we2.u0.f391426a.m("Finder.MegaVideo.TopStoryMegaVideoUICProxy", "onStart");
        we2.q qVar = this.f114017n;
        if (qVar != null) {
            qVar.f391401g = "TopStoryHomeUI";
        }
        if (qVar != null) {
            Activity activity = this.f114010d;
            kotlin.jvm.internal.o.g(activity, "activity");
            qVar.d("onStart ".concat(activity.getClass().getName()));
            qVar.f391397c = activity;
        }
        j jVar = this.f114014h;
        if (jVar != null) {
            jVar.onStart();
        }
    }

    @Override // d05.g
    public void onStop() {
        we2.u0.f391426a.m("Finder.MegaVideo.TopStoryMegaVideoUICProxy", "onStop");
        j jVar = this.f114014h;
        if (jVar != null) {
            jVar.onStop();
        }
        we2.q qVar = this.f114017n;
        if (qVar != null) {
            qVar.a(this.f114010d);
        }
    }
}
