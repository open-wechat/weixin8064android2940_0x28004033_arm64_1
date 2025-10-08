package iw4;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class l implements g {

    /* renamed from: b, reason: collision with root package name */
    public final View f274849b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f274850c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f274851d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f274852e;

    /* renamed from: f, reason: collision with root package name */
    public int f274853f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f274854g;

    /* renamed from: h, reason: collision with root package name */
    public int f274855h;

    /* renamed from: i, reason: collision with root package name */
    public Integer f274856i;

    /* renamed from: j, reason: collision with root package name */
    public ValueAnimator f274857j;

    /* renamed from: k, reason: collision with root package name */
    public f f274858k;

    /* renamed from: l, reason: collision with root package name */
    public Integer f274859l;

    public l(View attachView) {
        o.g(attachView, "attachView");
        this.f274849b = attachView;
        this.f274853f = 200;
        this.f274855h = -1;
    }

    @Override // iw4.g
    public void a(boolean z16) {
        this.f274850c = z16;
    }

    @Override // iw4.g
    public void b(f fVar) {
        this.f274858k = fVar;
    }

    public final oh5.l c(int i16, int i17, boolean z16, di5.a aVar) {
        ValueAnimator valueAnimator = this.f274857j;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z16) {
            this.f274852e = true;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i16, i17);
        int measuredWidth = this.f274849b.getMeasuredWidth();
        this.f274859l = Integer.valueOf(i17);
        valueAnimatorOfInt.addUpdateListener(new h(this));
        valueAnimatorOfInt.addListener(new i(this, aVar));
        if (this.f274854g) {
            valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        } else {
            valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        }
        valueAnimatorOfInt.setDuration(this.f274853f);
        if (this.f274851d) {
            this.f274857j = valueAnimatorOfInt;
        } else {
            valueAnimatorOfInt.start();
            this.f274857j = valueAnimatorOfInt;
        }
        return new oh5.l(Integer.valueOf(measuredWidth), Integer.valueOf(i16));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0012  */
    @Override // iw4.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void cancel() {
        /*
            r3 = this;
            boolean r0 = r3.f274851d
            if (r0 == 0) goto L5
            return
        L5:
            android.animation.ValueAnimator r0 = r3.f274857j
            r1 = 0
            if (r0 == 0) goto L12
            boolean r0 = r0.isRunning()
            r2 = 1
            if (r0 != r2) goto L12
            goto L13
        L12:
            r2 = r1
        L13:
            if (r2 == 0) goto L30
            android.animation.ValueAnimator r0 = r3.f274857j
            if (r0 == 0) goto L1c
            r0.cancel()
        L1c:
            r0 = 0
            r3.f274857j = r0
            r3.f274852e = r1
            java.lang.Integer r0 = r3.f274859l
            if (r0 == 0) goto L2b
            int r0 = r0.intValue()
            r3.f274855h = r0
        L2b:
            android.view.View r0 = r3.f274849b
            r0.requestLayout()
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: iw4.l.cancel():void");
    }

    public void d(boolean z16, int i16, int i17, int i18, int i19) {
        int i26 = i19 - i17;
        ValueAnimator valueAnimator = this.f274857j;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f274852e = true;
        } else {
            this.f274852e = false;
            this.f274855h = i26;
        }
    }

    public oh5.l e(int i16, int i17) {
        if (!this.f274850c) {
            return null;
        }
        View view = this.f274849b;
        view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i18 = this.f274855h;
        if (i18 != -1 && measuredHeight != i18) {
            return c(i18, measuredHeight, false, null);
        }
        ValueAnimator valueAnimator = this.f274857j;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f274857j = null;
        return null;
    }

    public oh5.l f(int i16, int i17) {
        boolean z16 = this.f274850c;
        if (!z16 || !z16 || this.f274856i == null || !this.f274852e) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(this.f274849b.getMeasuredWidth());
        Integer num = this.f274856i;
        o.d(num);
        return new oh5.l(numValueOf, num);
    }

    @Override // iw4.g
    public void pause() {
        this.f274851d = true;
    }

    @Override // iw4.g
    public void resume() {
        this.f274851d = false;
        ValueAnimator valueAnimator = this.f274857j;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
        this.f274857j = null;
    }
}
