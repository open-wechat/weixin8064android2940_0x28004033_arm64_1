package sr0;

import android.content.Context;
import android.graphics.Canvas;

/* loaded from: classes12.dex */
public final class l implements tr0.c {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f358100a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f358101b;

    public l(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f358100a = oh5.h.a(new j(context));
        this.f358101b = oh5.h.a(new k(context));
    }

    @Override // tr0.c
    public void c(Canvas canvas, z2 context) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(context, "context");
        if (context.f358287f == null) {
            ((i) ((oh5.n) this.f358100a).getValue()).c(canvas, context);
        } else {
            ((g0) ((oh5.n) this.f358101b).getValue()).c(canvas, context);
        }
    }
}
