package gw4;

import android.animation.Animator;
import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;
import java.util.HashMap;
import java.util.WeakHashMap;

/* loaded from: classes9.dex */
public abstract class b {

    /* renamed from: f */
    public static final WeakHashMap f256637f = new WeakHashMap(0);

    /* renamed from: a */
    public HashMap f256638a;

    /* renamed from: b */
    public HashMap f256639b;

    /* renamed from: c */
    public Runnable f256640c;

    /* renamed from: d */
    public Runnable f256641d;

    /* renamed from: e */
    public a f256642e;

    public static b b(View view) {
        WeakHashMap weakHashMap = f256637f;
        b mVar = (b) weakHashMap.get(view);
        if (mVar == null) {
            int iIntValue = Integer.valueOf(Build.VERSION.SDK).intValue();
            mVar = iIntValue >= 19 ? new m(view) : iIntValue >= 16 ? new j(view) : new g(view);
            weakHashMap.put(view, mVar);
        }
        return mVar;
    }

    public abstract b a(float f16);

    public abstract b c(float f16);

    public abstract b d(float f16);

    public abstract b e(float f16);

    public abstract b f(long j16);

    public abstract b g(Interpolator interpolator);

    public abstract b h(Animator.AnimatorListener animatorListener);

    public abstract b i(long j16);

    public b j(a aVar) {
        this.f256642e = aVar;
        return this;
    }

    public abstract void k();

    public abstract b l(float f16);

    public abstract b m(float f16);

    public abstract b n(Runnable runnable);

    public abstract b o(Runnable runnable);
}
