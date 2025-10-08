package d15;

import android.animation.TimeInterpolator;
import android.graphics.Rect;
import android.view.Window;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class g {
    public int A;

    /* renamed from: a, reason: collision with root package name */
    public final b f207479a;

    /* renamed from: b, reason: collision with root package name */
    public Window f207480b;

    /* renamed from: c, reason: collision with root package name */
    public Window f207481c;

    /* renamed from: d, reason: collision with root package name */
    public i f207482d;

    /* renamed from: e, reason: collision with root package name */
    public di5.l f207483e;

    /* renamed from: f, reason: collision with root package name */
    public h f207484f;

    /* renamed from: g, reason: collision with root package name */
    public WeakReference f207485g;

    /* renamed from: h, reason: collision with root package name */
    public WeakReference f207486h;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f207487i;

    /* renamed from: j, reason: collision with root package name */
    public final Rect f207488j;

    /* renamed from: k, reason: collision with root package name */
    public final Rect f207489k;

    /* renamed from: l, reason: collision with root package name */
    public final float f207490l;

    /* renamed from: m, reason: collision with root package name */
    public final float f207491m;

    /* renamed from: n, reason: collision with root package name */
    public FrameLayout.LayoutParams f207492n;

    /* renamed from: o, reason: collision with root package name */
    public FrameLayout.LayoutParams f207493o;

    /* renamed from: p, reason: collision with root package name */
    public long f207494p;

    /* renamed from: q, reason: collision with root package name */
    public long f207495q;

    /* renamed from: r, reason: collision with root package name */
    public long f207496r;

    /* renamed from: s, reason: collision with root package name */
    public TimeInterpolator f207497s;

    /* renamed from: t, reason: collision with root package name */
    public int f207498t;

    /* renamed from: u, reason: collision with root package name */
    public Class f207499u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f207500v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f207501w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f207502x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f207503y;

    /* renamed from: z, reason: collision with root package name */
    public final float[] f207504z;

    public g(b action) {
        kotlin.jvm.internal.o.g(action, "action");
        this.f207479a = action;
        this.f207487i = new HashMap();
        this.f207488j = new Rect();
        this.f207489k = new Rect();
        this.f207490l = 1.0f;
        this.f207491m = 1.0f;
        int i16 = xk5.a.f424571f;
        xk5.d dVar = xk5.d.f424574f;
        this.f207494p = xk5.a.d(xk5.c.d(200, dVar), dVar);
        this.f207497s = new DecelerateInterpolator(2.0f);
        this.f207498t = -16777216;
        this.f207501w = action == b.f207474e;
        this.f207503y = true;
        this.f207504z = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f207479a == ((g) obj).f207479a;
    }

    public int hashCode() {
        return this.f207479a.hashCode();
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("fromRect=");
        sb6.append(this.f207488j);
        sb6.append(", toRect=");
        sb6.append(this.f207489k);
        sb6.append(", supportClipCanvas=");
        sb6.append(this.f207503y);
        sb6.append(" useTransparentActivity=");
        Class cls = this.f207499u;
        sb6.append(cls != null ? cls.getSimpleName() : null);
        sb6.append(" durationMs=");
        sb6.append(this.f207494p);
        sb6.append(" delayStartMs=");
        sb6.append(this.f207495q);
        sb6.append(" delayCompletedMs=0, isAutoCompleteAfterAnim=");
        sb6.append(this.f207502x);
        sb6.append(", isFinishActivityAfterCompleted=");
        sb6.append(this.f207501w);
        sb6.append(" timeoutCompleted: ");
        sb6.append(this.f207496r);
        sb6.append(" isFinishTransparentActivityAfterCompleted=");
        sb6.append(this.f207500v);
        sb6.append(" extras: ");
        sb6.append(this.f207487i);
        return sb6.toString();
    }
}
