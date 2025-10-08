package rq0;

import android.graphics.Bitmap;
import android.util.Size;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class w1 implements com.tencent.maas.moviecomposing.j0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Size f348442a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bitmap f348443b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Continuation f348444c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ii3.q f348445d;

    public w1(Size size, Bitmap bitmap, Continuation continuation, ii3.q qVar) {
        this.f348442a = size;
        this.f348443b = bitmap;
        this.f348444c = continuation;
        this.f348445d = qVar;
    }

    @Override // com.tencent.maas.moviecomposing.j0
    public final void a(com.tencent.maas.moviecomposing.k0 k0Var, int i16, com.tencent.maas.moviecomposing.l0 l0Var) {
        Bitmap bitmapB;
        Bitmap bitmap;
        kotlin.jvm.internal.o.g(k0Var, "<anonymous parameter 0>");
        Size size = this.f348442a;
        if (l0Var == null || (bitmap = l0Var.f29953a) == null || (bitmapB = oq0.o.b(bitmap, size)) == null) {
            bitmapB = this.f348443b;
        }
        Bitmap bitmap2 = bitmapB;
        Result.Companion companion = Result.INSTANCE;
        this.f348444c.resumeWith(Result.m311constructorimpl(this.f348445d.b(bitmap2, size.getWidth(), size.getHeight(), 0L)));
    }
}
