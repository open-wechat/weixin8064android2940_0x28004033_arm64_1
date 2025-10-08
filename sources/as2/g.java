package as2;

import android.content.Context;
import android.view.View;

/* loaded from: classes7.dex */
public abstract class g implements View.OnKeyListener {

    /* renamed from: e, reason: collision with root package name */
    public View f8932e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f8933f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f8934g;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f8931d = oh5.h.a(b.f8914d);

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f8935h = oh5.h.a(new d(this));

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f8936i = oh5.h.a(new f(this));

    public final Context b() {
        Object value = ((oh5.n) this.f8931d).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (Context) value;
    }

    public void c() {
        if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(b())) {
            ((rd5.t0) rd5.t0.f344539d).B(new e(this));
        }
    }
}
