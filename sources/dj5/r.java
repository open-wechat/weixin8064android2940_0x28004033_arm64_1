package dj5;

import java.util.Map;
import jk5.b0;
import jk5.x;
import ki5.v;
import kotlin.jvm.internal.a0;
import kotlin.jvm.internal.i0;
import qi5.w;

/* loaded from: classes14.dex */
public final class r extends e {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ v[] f212068g = {i0.e(new a0(i0.a(r.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};

    /* renamed from: f, reason: collision with root package name */
    public final x f212069f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(jj5.a annotation, fj5.l c16) {
        super(c16, annotation, w.f337550u);
        kotlin.jvm.internal.o.g(annotation, "annotation");
        kotlin.jvm.internal.o.g(c16, "c");
        this.f212069f = ((jk5.u) c16.f229900a.f229866a).b(new q(this));
    }

    @Override // dj5.e, ui5.c
    public Map c() {
        return (Map) b0.a(this.f212069f, this, f212068g[0]);
    }
}
