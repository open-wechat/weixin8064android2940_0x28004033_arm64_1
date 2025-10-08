package f82;

import android.animation.Animator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.rtmp.ui.TXCloudVideoView;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import y00.y0;

/* loaded from: classes3.dex */
public final class e0 extends d15.h {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xh0.w f227218e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0 f227219f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.q f227220g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f227221h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ j0 f227222i;

    public e0(xh0.w wVar, y0 y0Var, di5.q qVar, long j16, j0 j0Var) {
        this.f227218e = wVar;
        this.f227219f = y0Var;
        this.f227220g = qVar;
        this.f227221h = j16;
        this.f227222i = j0Var;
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
        xh0.w wVar = this.f227218e;
        yh0.c cVar = wVar instanceof yh0.c ? (yh0.c) wVar : null;
        if (cVar != null) {
            cVar.S(new RectF());
        }
        Intent intent = new Intent();
        d15.x.d(intent, performer, String.valueOf(this.f227221h));
        this.f227220g.invoke(Boolean.TRUE, performer, intent);
    }

    @Override // d15.h
    public void b(d15.v performer) {
        kotlin.jvm.internal.o.g(performer, "performer");
        Intent intent = new Intent();
        d15.x.d(intent, performer, String.valueOf(this.f227221h));
        this.f227220g.invoke(Boolean.FALSE, performer, intent);
    }

    @Override // d15.h
    public void c(Animator animation, d15.v performer) {
        kotlin.jvm.internal.o.g(animation, "animation");
        kotlin.jvm.internal.o.g(performer, "performer");
        super.c(animation, performer);
        up2.e eVar = up2.g.f374700a;
        if (eVar != null) {
            y0 y0Var = this.f227219f;
            eVar.f(y0Var != null ? y0Var.f428605b : 240L);
        }
    }

    @Override // d15.h
    public void d(float f16, Rect clipRect, Rect canvasRect, d15.v performer) {
        kotlin.jvm.internal.o.g(clipRect, "clipRect");
        kotlin.jvm.internal.o.g(canvasRect, "canvasRect");
        kotlin.jvm.internal.o.g(performer, "performer");
        super.d(f16, clipRect, canvasRect, performer);
        xh0.w wVar = this.f227218e;
        yh0.c cVar = wVar instanceof yh0.c ? (yh0.c) wVar : null;
        if (cVar != null) {
            cVar.S(d15.x.g(clipRect, canvasRect));
        }
    }

    @Override // d15.h
    public void e(Context context, boolean z16, d15.v performer) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(performer, "performer");
        super.e(context, z16, performer);
        j0.da(this.f227222i, performer, z16);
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
        zh1.x xVarDa;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(performer, "performer");
        super.g(context, performer);
        up2.e eVar = up2.g.f374700a;
        if (eVar != null) {
            eVar.d();
        }
        xh0.w wVar = this.f227218e;
        performer.f("key_player_view", new WeakReference(((xh0.t) wVar).l()));
        performer.f207550a.f207487i.put("key_first_frame_render", Boolean.TRUE);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        TXCloudVideoView tXCloudVideoView = (TXCloudVideoView) performer.f207552c;
        if (tXCloudVideoView != null) {
            ((xh0.t) wVar).I(tXCloudVideoView, new d0(this.f227219f, performer, jElapsedRealtime));
        }
        Object objD = performer.d("key_ball_info");
        BallInfo ballInfo = objD instanceof BallInfo ? (BallInfo) objD : null;
        if (ballInfo == null || (xVarDa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da()) == null) {
            return;
        }
        xVarDa.l(ballInfo, 0.001f);
    }
}
