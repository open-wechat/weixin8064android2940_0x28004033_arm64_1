package tf;

import com.tencent.maas.base.Rect2;
import com.tencent.maas.base.Vec2;
import kotlin.jvm.internal.o;
import uf.f;

/* loaded from: classes6.dex */
public final class c extends f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f364183a;

    public c(a aVar) {
        this.f364183a = aVar;
    }

    @Override // uf.f
    public void a(Rect2 curRect, Vec2 scale, float f16) {
        d dVar;
        o.g(curRect, "curRect");
        o.g(scale, "scale");
        a aVar = this.f364183a;
        if (aVar.f364174e == null || (dVar = aVar.f364173d) == null) {
            return;
        }
        dVar.a(curRect, scale, f16);
    }
}
