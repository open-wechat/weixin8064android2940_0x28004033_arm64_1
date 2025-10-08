package gw4;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes9.dex */
public class g extends b {

    /* renamed from: g, reason: collision with root package name */
    public final WeakReference f256650g;

    /* renamed from: h, reason: collision with root package name */
    public long f256651h;

    /* renamed from: l, reason: collision with root package name */
    public Interpolator f256655l;

    /* renamed from: i, reason: collision with root package name */
    public boolean f256652i = false;

    /* renamed from: j, reason: collision with root package name */
    public long f256653j = 0;

    /* renamed from: k, reason: collision with root package name */
    public boolean f256654k = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f256656m = false;

    /* renamed from: n, reason: collision with root package name */
    public Animator.AnimatorListener f256657n = null;

    /* renamed from: o, reason: collision with root package name */
    public final d f256658o = new d(this);

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f256659p = new ArrayList();

    /* renamed from: q, reason: collision with root package name */
    public final Runnable f256660q = new c(this);

    /* renamed from: r, reason: collision with root package name */
    public final HashMap f256661r = new HashMap();

    public g(View view) {
        this.f256650g = new WeakReference(view);
    }

    @Override // gw4.b
    public b a(float f16) {
        p(512, f16);
        return this;
    }

    @Override // gw4.b
    public b c(float f16) {
        p(16, f16);
        return this;
    }

    @Override // gw4.b
    public b d(float f16) {
        p(4, f16);
        return this;
    }

    @Override // gw4.b
    public b e(float f16) {
        p(8, f16);
        return this;
    }

    @Override // gw4.b
    public b f(long j16) {
        if (j16 >= 0) {
            this.f256652i = true;
            this.f256651h = j16;
            return this;
        }
        throw new IllegalArgumentException("Animators cannot have negative duration: " + j16);
    }

    @Override // gw4.b
    public b g(Interpolator interpolator) {
        this.f256656m = true;
        this.f256655l = interpolator;
        return this;
    }

    @Override // gw4.b
    public b h(Animator.AnimatorListener animatorListener) {
        this.f256657n = animatorListener;
        return this;
    }

    @Override // gw4.b
    public b i(long j16) {
        if (j16 >= 0) {
            this.f256654k = true;
            this.f256653j = j16;
            return this;
        }
        throw new IllegalArgumentException("Animators cannot have negative duration: " + j16);
    }

    @Override // gw4.b
    public void k() {
        View view = (View) this.f256650g.get();
        if (view != null) {
            view.removeCallbacks(this.f256660q);
        }
        q();
    }

    @Override // gw4.b
    public b l(float f16) {
        p(1, f16);
        return this;
    }

    @Override // gw4.b
    public b m(float f16) {
        p(2, f16);
        return this;
    }

    @Override // gw4.b
    public b n(Runnable runnable) {
        this.f256641d = runnable;
        if (runnable != null && this.f256639b == null) {
            this.f256639b = new HashMap();
        }
        return this;
    }

    @Override // gw4.b
    public b o(Runnable runnable) {
        this.f256640c = runnable;
        if (runnable != null && this.f256638a == null) {
            this.f256638a = new HashMap();
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void p(int r13, float r14) {
        /*
            r12 = this;
            java.lang.ref.WeakReference r0 = r12.f256650g
            java.lang.Object r1 = r0.get()
            android.view.View r1 = (android.view.View) r1
            r2 = 1
            if (r1 == 0) goto L62
            if (r13 == r2) goto L5d
            r3 = 2
            if (r13 == r3) goto L58
            r3 = 4
            if (r13 == r3) goto L53
            r3 = 8
            if (r13 == r3) goto L4e
            r3 = 16
            if (r13 == r3) goto L49
            r3 = 32
            if (r13 == r3) goto L44
            r3 = 64
            if (r13 == r3) goto L3f
            r3 = 128(0x80, float:1.8E-43)
            if (r13 == r3) goto L3a
            r3 = 256(0x100, float:3.59E-43)
            if (r13 == r3) goto L35
            r3 = 512(0x200, float:7.17E-43)
            if (r13 == r3) goto L30
            goto L62
        L30:
            float r1 = r1.getAlpha()
            goto L63
        L35:
            float r1 = r1.getY()
            goto L63
        L3a:
            float r1 = r1.getX()
            goto L63
        L3f:
            float r1 = r1.getRotationY()
            goto L63
        L44:
            float r1 = r1.getRotationX()
            goto L63
        L49:
            float r1 = r1.getRotation()
            goto L63
        L4e:
            float r1 = r1.getScaleY()
            goto L63
        L53:
            float r1 = r1.getScaleX()
            goto L63
        L58:
            float r1 = r1.getTranslationY()
            goto L63
        L5d:
            float r1 = r1.getTranslationX()
            goto L63
        L62:
            r1 = 0
        L63:
            float r14 = r14 - r1
            java.util.HashMap r3 = r12.f256661r
            int r4 = r3.size()
            if (r4 <= 0) goto Lbc
            java.util.Set r4 = r3.keySet()
            java.util.Iterator r4 = r4.iterator()
        L74:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto Lb6
            java.lang.Object r5 = r4.next()
            android.animation.Animator r5 = (android.animation.Animator) r5
            java.lang.Object r6 = r3.get(r5)
            gw4.f r6 = (gw4.f) r6
            int r7 = r6.f256648a
            r7 = r7 & r13
            r8 = 0
            if (r7 == 0) goto Laf
            java.util.ArrayList r7 = r6.f256649b
            if (r7 == 0) goto Laf
            int r9 = r7.size()
            r10 = r8
        L95:
            if (r10 >= r9) goto Laf
            java.lang.Object r11 = r7.get(r10)
            gw4.e r11 = (gw4.e) r11
            int r11 = r11.f256645a
            if (r11 != r13) goto Lac
            r7.remove(r10)
            int r7 = r6.f256648a
            int r8 = ~r13
            r7 = r7 & r8
            r6.f256648a = r7
            r8 = r2
            goto Laf
        Lac:
            int r10 = r10 + 1
            goto L95
        Laf:
            if (r8 == 0) goto L74
            int r6 = r6.f256648a
            if (r6 != 0) goto L74
            goto Lb7
        Lb6:
            r5 = 0
        Lb7:
            if (r5 == 0) goto Lbc
            r5.cancel()
        Lbc:
            gw4.e r2 = new gw4.e
            r2.<init>(r13, r1, r14)
            java.util.ArrayList r13 = r12.f256659p
            r13.add(r2)
            java.lang.Object r13 = r0.get()
            android.view.View r13 = (android.view.View) r13
            if (r13 == 0) goto Ld6
            java.lang.Runnable r14 = r12.f256660q
            r13.removeCallbacks(r14)
            r13.post(r14)
        Ld6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gw4.g.p(int, float):void");
    }

    public void q() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f);
        ArrayList arrayList = this.f256659p;
        ArrayList arrayList2 = (ArrayList) arrayList.clone();
        arrayList.clear();
        int size = arrayList2.size();
        int i16 = 0;
        for (int i17 = 0; i17 < size; i17++) {
            i16 |= ((e) arrayList2.get(i17)).f256645a;
        }
        Runnable runnable = this.f256640c;
        if (runnable != null) {
            this.f256638a.put(valueAnimatorOfFloat, runnable);
            this.f256640c = null;
        }
        Runnable runnable2 = this.f256641d;
        if (runnable2 != null) {
            this.f256639b.put(valueAnimatorOfFloat, runnable2);
            this.f256641d = null;
        }
        this.f256661r.put(valueAnimatorOfFloat, new f(i16, arrayList2));
        d dVar = this.f256658o;
        valueAnimatorOfFloat.addUpdateListener(dVar);
        valueAnimatorOfFloat.addListener(dVar);
        if (this.f256654k) {
            valueAnimatorOfFloat.setStartDelay(this.f256653j);
        }
        if (this.f256652i) {
            valueAnimatorOfFloat.setDuration(this.f256651h);
        }
        if (this.f256656m) {
            valueAnimatorOfFloat.setInterpolator(this.f256655l);
        }
        valueAnimatorOfFloat.start();
    }
}
