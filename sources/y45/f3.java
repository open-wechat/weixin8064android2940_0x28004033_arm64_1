package y45;

import android.graphics.Rect;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.tencent.mm.ui.widget.TouchMediaPreviewLayout;
import tw4.e7;

/* loaded from: classes4.dex */
public final class f3 implements m3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f429828d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h3 f429829e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TouchMediaPreviewLayout f429830f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i3 f429831g;

    public f3(View view, h3 h3Var, TouchMediaPreviewLayout touchMediaPreviewLayout, i3 i3Var) {
        this.f429828d = view;
        this.f429829e = h3Var;
        this.f429830f = touchMediaPreviewLayout;
        this.f429831g = i3Var;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector detector) {
        kotlin.jvm.internal.o.g(detector, "detector");
        return false;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector detector) {
        kotlin.jvm.internal.o.g(detector, "detector");
        g3 g3Var = j3.f429866a;
        View view = this.f429828d;
        e7 e7VarA = g3Var.a(view);
        h3 h3Var = this.f429829e;
        Rect rectA = h3Var != null ? h3Var.a() : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TouchLayoutHelper", "initScale >> onScaleBegin: " + rectA, null);
        if (e7VarA != null) {
            e7VarA.setInterceptDetach(true);
        }
        TouchMediaPreviewLayout touchMediaPreviewLayout = this.f429830f;
        if (rectA != null) {
            if (rectA.bottom - rectA.top > 0) {
                touchMediaPreviewLayout.setRealViewHeight(r3 - r4);
                touchMediaPreviewLayout.setViewRect(rectA);
            }
        }
        touchMediaPreviewLayout.b(view);
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector detector) {
        kotlin.jvm.internal.o.g(detector, "detector");
        i3 i3Var = this.f429831g;
        if (i3Var != null) {
            i3Var.a(2, this.f429830f.getCurrentScale());
        }
    }
}
