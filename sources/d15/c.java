package d15;

import android.animation.TimeInterpolator;
import android.graphics.Rect;
import android.view.Window;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes3.dex */
public class c {

    /* renamed from: a */
    public final g f207476a;

    public c(b action) {
        kotlin.jvm.internal.o.g(action, "action");
        this.f207476a = new g(action);
    }

    public static /* synthetic */ c h(c cVar, Class cls, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startTransparentActivity");
        }
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        cVar.g(cls, z16);
        return cVar;
    }

    public final v a() {
        g gVar = this.f207476a;
        i iVar = gVar.f207482d;
        gVar.f207488j.isEmpty();
        gVar.f207489k.isEmpty();
        Window window = gVar.f207480b;
        if (window == null && window == null) {
            Class cls = gVar.f207499u;
        }
        m2.j("ViewFluentPerformer", "[build] " + gVar, null);
        return new v(gVar);
    }

    public final c b(float f16) {
        float[] fArr = this.f207476a.f207504z;
        fArr[0] = f16;
        fArr[1] = f16;
        fArr[2] = f16;
        fArr[3] = f16;
        return this;
    }

    public final c c(String key, Object obj) {
        kotlin.jvm.internal.o.g(key, "key");
        this.f207476a.f207487i.put(key, obj);
        return this;
    }

    public final c d(Map extra) {
        kotlin.jvm.internal.o.g(extra, "extra");
        this.f207476a.f207487i.putAll(extra);
        return this;
    }

    public final c e(Rect rect) {
        kotlin.jvm.internal.o.g(rect, "rect");
        this.f207476a.f207488j.set(rect);
        return this;
    }

    public final c f(TimeInterpolator interpolator) {
        kotlin.jvm.internal.o.g(interpolator, "interpolator");
        g gVar = this.f207476a;
        gVar.getClass();
        gVar.f207497s = interpolator;
        return this;
    }

    public final c g(Class cls, boolean z16) {
        g gVar = this.f207476a;
        gVar.f207499u = cls;
        gVar.f207500v = z16;
        return this;
    }

    public final c i(Rect rect) {
        kotlin.jvm.internal.o.g(rect, "rect");
        this.f207476a.f207489k.set(rect);
        return this;
    }
}
