package dz0;

import android.animation.Animator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class q8 extends d15.h {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pp2.k4 f217346e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Intent f217347f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f217348g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.p f217349h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ w8 f217350i;

    public q8(pp2.k4 k4Var, Intent intent, long j16, di5.p pVar, w8 w8Var) {
        this.f217346e = k4Var;
        this.f217347f = intent;
        this.f217348g = j16;
        this.f217349h = pVar;
        this.f217350i = w8Var;
    }

    @Override // d15.h
    public void a(Animator animation, d15.v performer) {
        kotlin.jvm.internal.o.g(animation, "animation");
        kotlin.jvm.internal.o.g(performer, "performer");
        super.a(animation, performer);
        up2.e eVar = up2.g.f374700a;
        if (eVar != null) {
            eVar.e();
        }
        String str = ah0.v.t(this.f217348g) + '_' + this.f217346e.hashCode();
        Intent intent = this.f217347f;
        d15.x.d(intent, performer, str);
        this.f217349h.invoke(Boolean.FALSE, intent);
    }

    @Override // d15.h
    public void c(Animator animation, d15.v performer) {
        kotlin.jvm.internal.o.g(animation, "animation");
        kotlin.jvm.internal.o.g(performer, "performer");
        super.c(animation, performer);
        up2.e eVar = up2.g.f374700a;
        if (eVar != null) {
            eVar.f(240L);
        }
    }

    @Override // d15.h
    public void d(float f16, Rect clipRect, Rect canvasRect, d15.v performer) {
        kotlin.jvm.internal.o.g(clipRect, "clipRect");
        kotlin.jvm.internal.o.g(canvasRect, "canvasRect");
        kotlin.jvm.internal.o.g(performer, "performer");
        super.d(f16, clipRect, canvasRect, performer);
    }

    @Override // d15.h
    public void e(Context context, boolean z16, d15.v performer) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(performer, "performer");
        super.e(context, z16, performer);
        this.f217350i.fa(performer, z16);
    }

    @Override // d15.h
    public void f() {
        up2.e eVar = up2.g.f374700a;
        if (eVar != null) {
            eVar.c();
        }
    }

    @Override // d15.h
    public void g(Context context, d15.v performer) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(performer, "performer");
        super.g(context, performer);
        up2.e eVar = up2.g.f374700a;
        if (eVar != null) {
            eVar.d();
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderVideoSurfaceViewService", "onPerformStart " + performer.f207552c, null);
        pp2.k4 k4Var = this.f217346e;
        pp2.q6 q6Var = k4Var instanceof pp2.q6 ? (pp2.q6) k4Var : null;
        if (q6Var != null) {
            q6Var.setFirstVideoFrameRenderedAfterSurfaceChange(new o8(k4Var, performer));
        }
        KeyEvent.Callback callback = performer.f207552c;
        a74.b bVar = callback instanceof a74.b ? (a74.b) callback : null;
        if (bVar != null) {
            bVar.setSurfaceListener(new p8(k4Var));
        }
    }
}
