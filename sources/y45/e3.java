package y45;

import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.ui.widget.TouchMediaPreviewLayout;
import tw4.e7;

/* loaded from: classes4.dex */
public final class e3 implements k3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TouchMediaPreviewLayout f429819a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f429820b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h3 f429821c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i3 f429822d;

    public e3(TouchMediaPreviewLayout touchMediaPreviewLayout, View view, h3 h3Var, i3 i3Var) {
        this.f429819a = touchMediaPreviewLayout;
        this.f429820b = view;
        this.f429821c = h3Var;
        this.f429822d = i3Var;
    }

    @Override // y45.k3
    public void a() {
        i3 i3Var = this.f429822d;
        if (i3Var != null) {
            i3Var.a(1, this.f429819a.getCurrentScale());
        }
    }

    @Override // y45.k3
    public void onDoubleTap(float f16, float f17) {
        TouchMediaPreviewLayout touchMediaPreviewLayout = this.f429819a;
        if (!touchMediaPreviewLayout.getAddTouchView()) {
            g3 g3Var = j3.f429866a;
            View view = this.f429820b;
            e7 e7VarA = g3Var.a(view);
            h3 h3Var = this.f429821c;
            Rect rectA = h3Var != null ? h3Var.a() : null;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TouchLayoutHelper", "initScale >> doubleTap: " + rectA, null);
            if (e7VarA != null) {
                e7VarA.setInterceptDetach(true);
            }
            if (rectA != null) {
                if (rectA.bottom - rectA.top > 0) {
                    touchMediaPreviewLayout.setRealViewHeight(r1 - r3);
                    touchMediaPreviewLayout.setViewRect(rectA);
                }
            }
            touchMediaPreviewLayout.b(view);
        }
        touchMediaPreviewLayout.e(f16, f17);
    }
}
