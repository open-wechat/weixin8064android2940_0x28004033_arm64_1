package d15;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class v {

    /* renamed from: g */
    public static final f f207547g = new f(null);

    /* renamed from: h */
    public static final HashMap f207548h = new HashMap();

    /* renamed from: i */
    public static final HashMap f207549i = new HashMap();

    /* renamed from: a */
    public final g f207550a;

    /* renamed from: b */
    public FrameLayout f207551b;

    /* renamed from: c */
    public View f207552c;

    /* renamed from: d */
    public View f207553d;

    /* renamed from: e */
    public boolean f207554e;

    /* renamed from: f */
    public di5.a f207555f;

    static {
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        e eVar = e.f207478d;
        m2.j("ViewFluentPerformer", "registerActivityDestroyCallback callback: " + eVar + "  ", null);
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(new w(eVar, context));
        }
    }

    public v(g params) {
        kotlin.jvm.internal.o.g(params, "params");
        this.f207550a = params;
    }

    public static final RectF a(v vVar, int i16, int i17, float f16, float f17) {
        vVar.getClass();
        RectF rectF = new RectF();
        float f18 = i16;
        float f19 = i17;
        rectF.set(0.0f, 0.0f, f18, f19);
        float f26 = (f18 - (f16 * f18)) / 2.0f;
        rectF.left += f26;
        float f27 = (f19 - (f17 * f19)) / 2.0f;
        rectF.top += f27;
        rectF.right = f18 - f26;
        rectF.bottom = f19 - f27;
        return rectF;
    }

    public final void b(boolean z16) {
        di5.a aVar;
        if (this.f207554e) {
            return;
        }
        this.f207554e = true;
        g gVar = this.f207550a;
        Window window = gVar.f207480b;
        if (window == null) {
            return;
        }
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf((gVar.A * 1000.0f) / gVar.f207494p)}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        m2.j("ViewFluentPerformer", "[complete#" + gVar.f207479a + "] fps=" + str + " refreshRate=" + x.a(window), null);
        if (gVar.f207499u != null && gVar.f207500v) {
            WeakReference weakReference = gVar.f207486h;
            if (weakReference == null) {
                kotlin.jvm.internal.o.o("displayActivity");
                throw null;
            }
            Activity activity = (Activity) weakReference.get();
            if (activity != null) {
                activity.finish();
                activity.overridePendingTransition(0, 0);
            }
        }
        if (gVar.f207501w) {
            WeakReference weakReference2 = gVar.f207485g;
            if (weakReference2 == null) {
                kotlin.jvm.internal.o.o("startActivity");
                throw null;
            }
            Activity activity2 = (Activity) weakReference2.get();
            if (activity2 != null) {
                activity2.finish();
                activity2.overridePendingTransition(0, 0);
            }
        }
        FrameLayout frameLayout = this.f207551b;
        if (frameLayout != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = frameLayout.animate();
            if (viewPropertyAnimatorAnimate != null) {
                viewPropertyAnimatorAnimate.cancel();
            }
            Window window2 = gVar.f207480b;
            View decorView = window2 != null ? window2.getDecorView() : null;
            FrameLayout frameLayout2 = decorView instanceof FrameLayout ? (FrameLayout) decorView : null;
            if (frameLayout2 != null) {
                frameLayout2.removeView(frameLayout);
            }
            this.f207551b = null;
        }
        View view = this.f207553d;
        if (view != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view.animate();
            if (viewPropertyAnimatorAnimate2 != null) {
                viewPropertyAnimatorAnimate2.cancel();
            }
            Window window3 = gVar.f207481c;
            if (window3 == null) {
                window3 = gVar.f207480b;
            }
            View decorView2 = window3 != null ? window3.getDecorView() : null;
            FrameLayout frameLayout3 = decorView2 instanceof FrameLayout ? (FrameLayout) decorView2 : null;
            if (frameLayout3 != null) {
                frameLayout3.removeView(view);
            }
            this.f207553d = null;
        }
        if (z16 && (aVar = this.f207555f) != null) {
            aVar.invoke();
        }
        this.f207555f = null;
        this.f207552c = null;
        h hVar = gVar.f207484f;
        if (hVar != null) {
            Context context = window.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            hVar.e(context, z16, this);
        }
        gVar.f207484f = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:202:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x02c4 A[PHI: r12 r13
  0x02c4: PHI (r12v28 float) = (r12v4 float), (r12v29 float) binds: [B:250:0x02e2, B:247:0x02c2] A[DONT_GENERATE, DONT_INLINE]
  0x02c4: PHI (r13v20 float) = (r13v5 float), (r13v26 float) binds: [B:250:0x02e2, B:247:0x02c2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x03f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() {
        /*
            Method dump skipped, instructions count: 1307
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d15.v.c():void");
    }

    public final Object d(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        return this.f207550a.f207487i.get(key);
    }

    public final void e(v vVar, String str) {
        m2.j("ViewFluentPerformer", "onPerformAnimationFail: " + str, null);
        h hVar = this.f207550a.f207484f;
        if (hVar != null) {
            hVar.b(vVar);
        }
        vVar.b(false);
    }

    public final void f(String key, Object obj) {
        kotlin.jvm.internal.o.g(key, "key");
        this.f207550a.f207487i.put(key, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.app.Activity, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r5v4, types: [android.content.Context] */
    public final void g(Activity activity) {
        View decorView;
        WeakReference weakReference = new WeakReference(activity);
        g gVar = this.f207550a;
        gVar.getClass();
        gVar.f207485g = weakReference;
        WeakReference weakReference2 = new WeakReference(activity);
        gVar.getClass();
        gVar.f207486h = weakReference2;
        if (activity != 0 && gVar.f207499u == null) {
            h();
            return;
        }
        if (activity == 0) {
            activity = a3.f181960a;
        }
        m2.j("ViewFluentPerformer", "startTransparentActivity start", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        h hVar = gVar.f207484f;
        if (hVar != null) {
            hVar.f();
        }
        u uVar = new u(activity, this, jCurrentTimeMillis);
        Window window = gVar.f207480b;
        if (window == null || (decorView = window.getDecorView()) == null) {
            uVar.invoke();
        } else {
            decorView.post(new t(uVar));
        }
    }

    public final void h() {
        View decorView;
        g gVar = this.f207550a;
        Object obj = gVar.f207487i.get("intent_key_cost");
        Long l16 = obj instanceof Long ? (Long) obj : null;
        m2.j("ViewFluentPerformer", "[start#" + gVar.f207479a + "] cost=" + (System.currentTimeMillis() - (l16 != null ? l16.longValue() : System.currentTimeMillis())) + "ms", null);
        if (gVar.f207495q <= 0) {
            c();
            return;
        }
        Window window = gVar.f207480b;
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.postDelayed(new s(this), gVar.f207495q);
    }
}
