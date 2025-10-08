package d94;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.vas.VASCommonFragment;
import java.util.Iterator;

/* loaded from: classes14.dex */
public final class d0 extends e94.f {

    /* renamed from: a */
    public final /* synthetic */ i0 f209272a;

    public d0(i0 i0Var) {
        this.f209272a = i0Var;
    }

    @Override // e94.g
    public void b(b0 layout) {
        kotlin.jvm.internal.o.g(layout, "layout");
        i0 i0Var = this.f209272a;
        VASCommonFragment vASCommonFragment = i0Var.f209284d;
        Iterator it = i0Var.f209292o.iterator();
        while (it.hasNext()) {
            ((w65.d) it.next()).c(false, false, 0);
        }
    }

    @Override // e94.g
    public void c(b0 layout) {
        kotlin.jvm.internal.o.g(layout, "layout");
        i0 i0Var = this.f209272a;
        VASCommonFragment vASCommonFragment = i0Var.f209284d;
        Iterator it = i0Var.f209292o.iterator();
        while (it.hasNext()) {
            ((w65.d) it.next()).c(true, false, 0);
        }
    }

    @Override // e94.g
    public void e(b0 layout, float f16, String source) {
        kotlin.jvm.internal.o.g(layout, "layout");
        kotlin.jvm.internal.o.g(source, "source");
        super.e(layout, f16, source);
        i0 i0Var = this.f209272a;
        for (w65.d dVar : i0Var.f209292o) {
            float f17 = 1.0f;
            float borderExpand = ((f16 - layout.getBorderExpand()) * 1.0f) / (layout.getBorderClose() - layout.getBorderExpand());
            if (borderExpand < 0.0f) {
                borderExpand = 0.0f;
            }
            if (borderExpand <= 1.0f) {
                f17 = borderExpand;
            }
            m2.j(i0Var.f209291n, "onTranslationChange translation: " + f16 + " percent: " + f17, null);
            dVar.a(f17);
        }
    }
}
