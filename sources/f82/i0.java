package f82;

import android.animation.Animator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONException;
import y00.y0;

/* loaded from: classes3.dex */
public final class i0 extends d15.h {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f227241e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ yh0.c f227242f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f227243g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j0 f227244h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ y0 f227245i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f227246m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Rect f227247n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f227248o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ View f227249p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f227250q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ di5.q f227251r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ long f227252s;

    public i0(boolean z16, yh0.c cVar, boolean z17, j0 j0Var, y0 y0Var, boolean z18, Rect rect, kotlin.jvm.internal.h0 h0Var, View view, boolean z19, di5.q qVar, long j16) {
        this.f227241e = z16;
        this.f227242f = cVar;
        this.f227243g = z17;
        this.f227244h = j0Var;
        this.f227245i = y0Var;
        this.f227246m = z18;
        this.f227247n = rect;
        this.f227248o = h0Var;
        this.f227249p = view;
        this.f227250q = z19;
        this.f227251r = qVar;
        this.f227252s = j16;
    }

    @Override // d15.h
    public void a(Animator animation, d15.v performer) {
        kotlin.jvm.internal.o.g(animation, "animation");
        kotlin.jvm.internal.o.g(performer, "performer");
        super.a(animation, performer);
        d15.g gVar = performer.f207550a;
        Object obj = gVar.f207487i.get("key_first_frame_render");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        StringBuilder sb6 = new StringBuilder("onPerformAnimationEnd firstFrameRender=");
        sb6.append(zBooleanValue);
        sb6.append(" isAudioMode=");
        boolean z16 = this.f227246m;
        sb6.append(z16);
        m2.j("FinderLiveSurfaceViewService", sb6.toString(), null);
        HashMap map = gVar.f207487i;
        Boolean bool2 = Boolean.TRUE;
        map.put("key_enter_anim_complete", bool2);
        if (!this.f227250q && !z16) {
            j0.Fa(this.f227244h, performer, this.f227242f, this.f227245i, null, 8, null);
        }
        up2.e eVar = up2.g.f374700a;
        if (eVar != null) {
            eVar.e();
        }
        yh0.c cVar = this.f227242f;
        yh0.c cVar2 = cVar instanceof yh0.c ? cVar : null;
        if (cVar2 != null) {
            cVar2.S(new RectF());
        }
        Intent intent = new Intent();
        d15.x.d(intent, performer, String.valueOf(this.f227252s));
        this.f227251r.invoke(bool2, performer, intent);
    }

    @Override // d15.h
    public void b(d15.v performer) {
        kotlin.jvm.internal.o.g(performer, "performer");
        Intent intent = new Intent();
        d15.x.d(intent, performer, String.valueOf(this.f227252s));
        this.f227251r.invoke(Boolean.FALSE, performer, intent);
    }

    @Override // d15.h
    public void c(Animator animation, d15.v performer) {
        kotlin.jvm.internal.o.g(animation, "animation");
        kotlin.jvm.internal.o.g(performer, "performer");
        super.c(animation, performer);
        up2.e eVar = up2.g.f374700a;
        if (eVar != null) {
            y0 y0Var = this.f227245i;
            eVar.f(y0Var != null ? y0Var.f428605b : 240L);
        }
        View view = this.f227249p;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/fluent/performer/FinderLiveSurfaceViewService$triggerLiveEnterAnim$fluentPerformer$3", "onPerformAnimationStart", "(Landroid/animation/Animator;Lcom/tencent/mm/ui/fluent/ViewFluentPerformer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/fluent/performer/FinderLiveSurfaceViewService$triggerLiveEnterAnim$fluentPerformer$3", "onPerformAnimationStart", "(Landroid/animation/Animator;Lcom/tencent/mm/ui/fluent/ViewFluentPerformer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (view == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/fluent/performer/FinderLiveSurfaceViewService$triggerLiveEnterAnim$fluentPerformer$3", "onPerformAnimationStart", "(Landroid/animation/Animator;Lcom/tencent/mm/ui/fluent/ViewFluentPerformer;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/fluent/performer/FinderLiveSurfaceViewService$triggerLiveEnterAnim$fluentPerformer$3", "onPerformAnimationStart", "(Landroid/animation/Animator;Lcom/tencent/mm/ui/fluent/ViewFluentPerformer;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    @Override // d15.h
    public void d(float f16, Rect clipRect, Rect canvasRect, d15.v performer) {
        kotlin.jvm.internal.o.g(clipRect, "clipRect");
        kotlin.jvm.internal.o.g(canvasRect, "canvasRect");
        kotlin.jvm.internal.o.g(performer, "performer");
        super.d(f16, clipRect, canvasRect, performer);
        if (this.f227241e) {
            Rect rect = this.f227247n;
            int i16 = rect.top - ((int) ((r1 - r1) * f16));
            int i17 = rect.left - ((int) ((r2 - r2) * f16));
            float fWidth = rect.width();
            int iWidth = rect.width();
            kotlin.jvm.internal.h0 h0Var = this.f227248o;
            m2.j("FinderLiveSurfaceViewService", "onPerformClipRectUpdate animatedFraction: " + f16 + " currentRect: " + new Rect(i17, i16, ((int) (fWidth - ((iWidth - ((Rect) h0Var.f292782d).width()) * f16))) + i17, ((int) (rect.height() - ((rect.height() - ((Rect) h0Var.f292782d).height()) * f16))) + i16) + " clipRect: " + clipRect + " canvasRect: " + canvasRect, null);
        } else {
            yh0.c cVar = this.f227242f;
            yh0.c cVar2 = cVar instanceof yh0.c ? cVar : null;
            if (cVar2 != null) {
                cVar2.S(d15.x.g(clipRect, canvasRect));
            }
        }
        View view = this.f227249p;
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/fluent/performer/FinderLiveSurfaceViewService$triggerLiveEnterAnim$fluentPerformer$3", "onPerformClipRectUpdate", "(FLandroid/graphics/Rect;Landroid/graphics/Rect;Lcom/tencent/mm/ui/fluent/ViewFluentPerformer;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/fluent/performer/FinderLiveSurfaceViewService$triggerLiveEnterAnim$fluentPerformer$3", "onPerformClipRectUpdate", "(FLandroid/graphics/Rect;Landroid/graphics/Rect;Lcom/tencent/mm/ui/fluent/ViewFluentPerformer;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    @Override // d15.h
    public void e(Context context, boolean z16, d15.v performer) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(performer, "performer");
        super.e(context, z16, performer);
        j0.da(this.f227244h, performer, z16);
        View view = this.f227249p;
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/fluent/performer/FinderLiveSurfaceViewService$triggerLiveEnterAnim$fluentPerformer$3", "onPerformCompleted", "(Landroid/content/Context;ZLcom/tencent/mm/ui/fluent/ViewFluentPerformer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/fluent/performer/FinderLiveSurfaceViewService$triggerLiveEnterAnim$fluentPerformer$3", "onPerformCompleted", "(Landroid/content/Context;ZLcom/tencent/mm/ui/fluent/ViewFluentPerformer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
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
        boolean z16 = this.f227241e;
        d15.g gVar = performer.f207550a;
        if (z16) {
            gVar.f207487i.put("key_first_frame_render", Boolean.TRUE);
        } else {
            up2.e eVar = up2.g.f374700a;
            if (eVar != null) {
                eVar.d();
            }
            yh0.c cVar = this.f227242f;
            performer.f("key_player_view", new WeakReference(cVar.l()));
            HashMap map = gVar.f207487i;
            Boolean bool = Boolean.TRUE;
            map.put("key_enter_anim_from_opt", bool);
            if (this.f227243g) {
                gVar.f207487i.put("key_first_frame_render", bool);
                j0.Fa(this.f227244h, performer, this.f227242f, this.f227245i, null, 8, null);
            } else if (!this.f227246m) {
                j0 j0Var = this.f227244h;
                j0Var.getClass();
                cVar.E(new i(performer, j0Var));
            }
        }
        Object objD = performer.d("key_ball_info");
        BallInfo ballInfo = objD instanceof BallInfo ? (BallInfo) objD : null;
        if (ballInfo == null || (xVarDa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da()) == null) {
            return;
        }
        xVarDa.l(ballInfo, 0.001f);
    }
}
