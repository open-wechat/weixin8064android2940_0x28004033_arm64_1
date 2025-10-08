package o85;

import android.util.Size;
import f85.g;
import f85.j;
import kotlin.jvm.internal.o;
import xm4.c;

/* loaded from: classes13.dex */
public final class a extends j {

    /* renamed from: c, reason: collision with root package name */
    public final c f317335c = new c(3);

    /* renamed from: d, reason: collision with root package name */
    public final c f317336d = new c(2);

    /* renamed from: e, reason: collision with root package name */
    public final int f317337e = 30;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f317338f = true;

    @Override // f85.j
    public void a() {
        super.a();
        this.f317336d.a();
        this.f317335c.a();
    }

    @Override // f85.j
    public Object b(g params) {
        o.g(params, "params");
        boolean z16 = params.f227381a;
        Size size = params.f227384d;
        return Integer.valueOf(z16 ? this.f317336d.c(params.f227382b, size.getWidth(), size.getHeight(), this.f317337e, this.f317338f) : this.f317335c.c(params.f227382b, size.getWidth(), size.getHeight(), this.f317337e, this.f317338f));
    }
}
