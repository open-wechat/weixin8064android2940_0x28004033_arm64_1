package qf1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.vas.VASCommonFragment;
import java.util.Iterator;

/* loaded from: classes14.dex */
public final class x extends rf1.f {

    /* renamed from: a */
    public final /* synthetic */ c0 f336495a;

    public x(c0 c0Var) {
        this.f336495a = c0Var;
    }

    @Override // rf1.g
    public void b(v layout) {
        kotlin.jvm.internal.o.g(layout, "layout");
        c0 c0Var = this.f336495a;
        VASCommonFragment vASCommonFragment = c0Var.f336447d;
        Iterator it = c0Var.f336455o.iterator();
        while (it.hasNext()) {
            ((w65.d) it.next()).c(false, false, 0);
        }
    }

    @Override // rf1.g
    public void c(v layout) {
        kotlin.jvm.internal.o.g(layout, "layout");
        c0 c0Var = this.f336495a;
        VASCommonFragment vASCommonFragment = c0Var.f336447d;
        Iterator it = c0Var.f336455o.iterator();
        while (it.hasNext()) {
            ((w65.d) it.next()).c(true, false, 0);
        }
    }

    @Override // rf1.g
    public void e(v layout, float f16, String source) {
        kotlin.jvm.internal.o.g(layout, "layout");
        kotlin.jvm.internal.o.g(source, "source");
        super.e(layout, f16, source);
        c0 c0Var = this.f336495a;
        for (w65.d dVar : c0Var.f336455o) {
            float f17 = 1.0f;
            float borderExpand = ((f16 - layout.getBorderExpand()) * 1.0f) / (layout.getBorderClose() - layout.getBorderExpand());
            if (borderExpand < 0.0f) {
                borderExpand = 0.0f;
            }
            if (borderExpand <= 1.0f) {
                f17 = borderExpand;
            }
            m2.j(c0Var.f336454n, "onTranslationChange translation: " + f16 + " percent: " + f17, null);
            dVar.a(f17);
        }
    }
}
