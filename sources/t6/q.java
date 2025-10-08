package t6;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import coil.target.ImageViewTarget;

/* loaded from: classes12.dex */
public final class q extends b0 {

    /* renamed from: a, reason: collision with root package name */
    public final x6.a f361723a;

    /* renamed from: b, reason: collision with root package name */
    public final l6.c f361724b;

    /* renamed from: c, reason: collision with root package name */
    public final k6.g f361725c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(x6.a target, l6.c referenceCounter, k6.g eventListener, z6.k kVar) {
        super(null);
        kotlin.jvm.internal.o.g(target, "target");
        kotlin.jvm.internal.o.g(referenceCounter, "referenceCounter");
        kotlin.jvm.internal.o.g(eventListener, "eventListener");
        this.f361723a = target;
        this.f361724b = referenceCounter;
        this.f361725c = eventListener;
    }

    public static final void f(q qVar, Bitmap bitmap) {
        t0.n nVar = z6.d.b(((ImageViewTarget) qVar.f361723a).f25616d).f361684h;
        Bitmap bitmap2 = bitmap != null ? (Bitmap) nVar.put(qVar, bitmap) : (Bitmap) nVar.remove(qVar);
        if (bitmap2 == null) {
            return;
        }
        qVar.f361724b.b(bitmap2);
    }

    @Override // t6.b0
    public void a() {
        boolean z16 = this.f361724b instanceof l6.e;
        x6.a aVar = this.f361723a;
        if (z16) {
            ((ImageViewTarget) aVar).d(null);
        } else {
            ((ImageViewTarget) aVar).d(null);
            f(this, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // t6.b0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(v6.f r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instructions count: 218
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t6.q.b(v6.f, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // t6.b0
    public x6.b c() {
        return this.f361723a;
    }

    @Override // t6.b0
    public void d(Drawable drawable, Bitmap bitmap) {
        l6.c cVar = this.f361724b;
        boolean z16 = cVar instanceof l6.e;
        x6.a aVar = this.f361723a;
        if (z16) {
            ((ImageViewTarget) aVar).d(drawable);
            return;
        }
        if (bitmap != null) {
            cVar.c(bitmap);
        }
        ((ImageViewTarget) aVar).d(drawable);
        f(this, bitmap);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // t6.b0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object e(v6.q r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t6.q.e(v6.q, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
