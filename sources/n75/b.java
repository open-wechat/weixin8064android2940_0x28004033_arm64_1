package n75;

import android.content.Context;
import android.view.animation.AnimationUtils;
import kotlin.jvm.internal.o;
import s65.x;

/* loaded from: classes14.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public float f309333d;

    /* renamed from: e, reason: collision with root package name */
    public final int f309334e;

    /* renamed from: f, reason: collision with root package name */
    public int f309335f;

    /* renamed from: g, reason: collision with root package name */
    public long f309336g = AnimationUtils.currentAnimationTimeMillis();

    /* renamed from: h, reason: collision with root package name */
    public float f309337h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f f309338i;

    public b(f fVar, float f16, int i16) {
        this.f309338i = fVar;
        this.f309333d = f16;
        this.f309334e = i16;
        fVar.f309347a.getF200392w().postDelayed(this, 10);
        float f17 = this.f309333d;
        a aVar = fVar.f309348b;
        if (f17 > 0.0f) {
            aVar.e(m75.b.f303039r);
        } else {
            aVar.e(m75.b.f303041t);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        double dPow;
        f fVar = this.f309338i;
        if (fVar.f309350d != this || fVar.f309348b.f309330b.f303052h) {
            return;
        }
        float f16 = this.f309333d;
        g75.b bVar = fVar.f309349c;
        if (bVar == null) {
            o.o("cValues");
            throw null;
        }
        int iAbs = Math.abs(bVar.f236617b);
        int i16 = this.f309334e;
        if (iAbs < Math.abs(i16)) {
            this.f309335f = this.f309335f + 1;
            dPow = Math.pow(0.95d, r2 * 2);
        } else if (i16 != 0) {
            this.f309335f = this.f309335f + 1;
            dPow = Math.pow(0.45d, r2 * 2);
        } else {
            this.f309335f = this.f309335f + 1;
            dPow = Math.pow(0.85d, r2 * 2);
        }
        this.f309333d = f16 * ((float) dPow);
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        float f17 = this.f309333d * (((jCurrentAnimationTimeMillis - this.f309336g) * 1.0f) / 1000);
        if (Math.abs(f17) >= 1.0f) {
            this.f309336g = jCurrentAnimationTimeMillis;
            float f18 = this.f309337h + f17;
            this.f309337h = f18;
            fVar.f309347a.u(f18);
            fVar.f309347a.getF200392w().postDelayed(this, 10);
            return;
        }
        a aVar = fVar.f309348b;
        m75.b bVar2 = aVar.f309331c;
        boolean z16 = bVar2.f303050f;
        if (z16 && bVar2.f303048d) {
            aVar.e(m75.b.f303038q);
        } else if (z16 && bVar2.f303049e) {
            aVar.e(m75.b.f303040s);
        }
        fVar.f309350d = null;
        g75.b bVar3 = fVar.f309349c;
        if (bVar3 == null) {
            o.o("cValues");
            throw null;
        }
        if (Math.abs(bVar3.f236617b) >= Math.abs(i16)) {
            Context context = fVar.f309347a.getContext();
            if (fVar.f309349c == null) {
                o.o("cValues");
                throw null;
            }
            fVar.a(i16, 0, fVar.f309347a.getInterpolator(), 10 * Math.min(Math.max((int) x.b(context, Math.abs(r2.f236617b - i16)), 30), 100));
        }
    }
}
