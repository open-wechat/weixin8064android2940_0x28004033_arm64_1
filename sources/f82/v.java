package f82;

import android.animation.Animator;
import android.content.Context;
import android.content.Intent;
import android.graphics.RectF;
import com.tencent.mm.plugin.ball.model.BallInfo;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class v extends d15.h {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xh0.w f227311e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.q f227312f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f227313g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j0 f227314h;

    public v(xh0.w wVar, di5.q qVar, long j16, j0 j0Var) {
        this.f227311e = wVar;
        this.f227312f = qVar;
        this.f227313g = j16;
        this.f227314h = j0Var;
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
        xh0.w wVar = this.f227311e;
        yh0.c cVar = wVar instanceof yh0.c ? (yh0.c) wVar : null;
        if (cVar != null) {
            cVar.S(new RectF());
        }
        Intent intent = new Intent();
        d15.x.d(intent, performer, String.valueOf(this.f227313g));
        this.f227312f.invoke(Boolean.TRUE, performer, intent);
    }

    @Override // d15.h
    public void b(d15.v performer) {
        kotlin.jvm.internal.o.g(performer, "performer");
        Intent intent = new Intent();
        d15.x.d(intent, performer, String.valueOf(this.f227313g));
        this.f227312f.invoke(Boolean.FALSE, performer, intent);
    }

    @Override // d15.h
    public void e(Context context, boolean z16, d15.v performer) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(performer, "performer");
        super.e(context, z16, performer);
        j0.da(this.f227314h, performer, z16);
    }

    @Override // d15.h
    public void g(Context context, d15.v performer) {
        zh1.x xVarDa;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(performer, "performer");
        super.g(context, performer);
        performer.f207550a.f207487i.put("key_first_frame_render", Boolean.TRUE);
        Object objD = performer.d("key_ball_info");
        BallInfo ballInfo = objD instanceof BallInfo ? (BallInfo) objD : null;
        if (ballInfo == null || (xVarDa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da()) == null) {
            return;
        }
        xVarDa.l(ballInfo, 0.001f);
    }
}
