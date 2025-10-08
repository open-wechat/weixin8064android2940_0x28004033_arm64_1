package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;

/* loaded from: classes12.dex */
public final class r3 implements p2 {

    /* renamed from: g, reason: collision with root package name */
    public static boolean f6401g = true;

    /* renamed from: a, reason: collision with root package name */
    public final RenderNode f6402a;

    /* renamed from: b, reason: collision with root package name */
    public int f6403b;

    /* renamed from: c, reason: collision with root package name */
    public int f6404c;

    /* renamed from: d, reason: collision with root package name */
    public int f6405d;

    /* renamed from: e, reason: collision with root package name */
    public int f6406e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f6407f;

    public r3(AndroidComposeView ownerView) {
        kotlin.jvm.internal.o.g(ownerView, "ownerView");
        RenderNode renderNodeCreate = RenderNode.create("Compose", ownerView);
        kotlin.jvm.internal.o.f(renderNodeCreate, "create(\"Compose\", ownerView)");
        this.f6402a = renderNodeCreate;
        if (f6401g) {
            renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
            renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
            renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
            renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
            renderNodeCreate.setElevation(renderNodeCreate.getElevation());
            renderNodeCreate.setRotation(renderNodeCreate.getRotation());
            renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
            renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
            renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
            renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
            renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
            renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
            renderNodeCreate.setClipToBounds(false);
            renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
            renderNodeCreate.isValid();
            renderNodeCreate.setLeftTopRightBottom(0, 0, 0, 0);
            renderNodeCreate.offsetLeftAndRight(0);
            renderNodeCreate.offsetTopAndBottom(0);
            if (Build.VERSION.SDK_INT >= 28) {
                x3 x3Var = x3.f6507a;
                x3Var.c(renderNodeCreate, x3Var.a(renderNodeCreate));
                x3Var.d(renderNodeCreate, x3Var.b(renderNodeCreate));
            }
            w3.f6478a.a(renderNodeCreate);
            f6401g = false;
        }
    }

    @Override // androidx.compose.ui.platform.p2
    public boolean A(int i16, int i17, int i18, int i19) {
        this.f6403b = i16;
        this.f6404c = i17;
        this.f6405d = i18;
        this.f6406e = i19;
        return this.f6402a.setLeftTopRightBottom(i16, i17, i18, i19);
    }

    @Override // androidx.compose.ui.platform.p2
    public void B() {
        w3.f6478a.a(this.f6402a);
    }

    @Override // androidx.compose.ui.platform.p2
    public boolean C() {
        return this.f6407f;
    }

    @Override // androidx.compose.ui.platform.p2
    public void D(int i16) {
        if (Build.VERSION.SDK_INT >= 28) {
            x3.f6507a.c(this.f6402a, i16);
        }
    }

    @Override // androidx.compose.ui.platform.p2
    public void E(float f16) {
        this.f6402a.setTranslationX(f16);
    }

    @Override // androidx.compose.ui.platform.p2
    public void F(a2.v canvasHolder, a2.p0 p0Var, di5.l drawBlock) {
        kotlin.jvm.internal.o.g(canvasHolder, "canvasHolder");
        kotlin.jvm.internal.o.g(drawBlock, "drawBlock");
        int i16 = this.f6405d - this.f6403b;
        int i17 = this.f6406e - this.f6404c;
        RenderNode renderNode = this.f6402a;
        Canvas canvasStart = renderNode.start(i16, i17);
        kotlin.jvm.internal.o.f(canvasStart, "renderNode.start(width, height)");
        a2.b bVar = canvasHolder.f746a;
        Canvas canvas = bVar.f684a;
        bVar.f684a = canvasStart;
        if (p0Var != null) {
            bVar.c();
            a2.t.a(bVar, p0Var, 0, 2, null);
        }
        drawBlock.invoke(bVar);
        if (p0Var != null) {
            bVar.b();
        }
        kotlin.jvm.internal.o.g(canvas, "<set-?>");
        bVar.f684a = canvas;
        renderNode.end(canvasStart);
    }

    @Override // androidx.compose.ui.platform.p2
    public void G(int i16) {
        if (Build.VERSION.SDK_INT >= 28) {
            x3.f6507a.d(this.f6402a, i16);
        }
    }

    @Override // androidx.compose.ui.platform.p2
    public float H() {
        return this.f6402a.getElevation();
    }

    @Override // androidx.compose.ui.platform.p2
    public float getAlpha() {
        return this.f6402a.getAlpha();
    }

    @Override // androidx.compose.ui.platform.p2
    public int getBottom() {
        return this.f6406e;
    }

    @Override // androidx.compose.ui.platform.p2
    public int getHeight() {
        return this.f6406e - this.f6404c;
    }

    @Override // androidx.compose.ui.platform.p2
    public int getLeft() {
        return this.f6403b;
    }

    @Override // androidx.compose.ui.platform.p2
    public int getRight() {
        return this.f6405d;
    }

    @Override // androidx.compose.ui.platform.p2
    public int getTop() {
        return this.f6404c;
    }

    @Override // androidx.compose.ui.platform.p2
    public int getWidth() {
        return this.f6405d - this.f6403b;
    }

    @Override // androidx.compose.ui.platform.p2
    public void h(float f16) {
        this.f6402a.setTranslationY(f16);
    }

    @Override // androidx.compose.ui.platform.p2
    public void i(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        ((DisplayListCanvas) canvas).drawRenderNode(this.f6402a);
    }

    @Override // androidx.compose.ui.platform.p2
    public void j(boolean z16) {
        this.f6407f = z16;
        this.f6402a.setClipToBounds(z16);
    }

    @Override // androidx.compose.ui.platform.p2
    public void k(float f16) {
        this.f6402a.setElevation(f16);
    }

    @Override // androidx.compose.ui.platform.p2
    public void l(int i16) {
        this.f6404c += i16;
        this.f6406e += i16;
        this.f6402a.offsetTopAndBottom(i16);
    }

    @Override // androidx.compose.ui.platform.p2
    public boolean m() {
        return this.f6402a.isValid();
    }

    @Override // androidx.compose.ui.platform.p2
    public boolean n() {
        return this.f6402a.getClipToOutline();
    }

    @Override // androidx.compose.ui.platform.p2
    public void o(float f16) {
        this.f6402a.setCameraDistance(-f16);
    }

    @Override // androidx.compose.ui.platform.p2
    public boolean p(boolean z16) {
        return this.f6402a.setHasOverlappingRendering(z16);
    }

    @Override // androidx.compose.ui.platform.p2
    public void q(float f16) {
        this.f6402a.setRotationX(f16);
    }

    @Override // androidx.compose.ui.platform.p2
    public void r(Matrix matrix) {
        kotlin.jvm.internal.o.g(matrix, "matrix");
        this.f6402a.getMatrix(matrix);
    }

    @Override // androidx.compose.ui.platform.p2
    public void s(float f16) {
        this.f6402a.setRotationY(f16);
    }

    @Override // androidx.compose.ui.platform.p2
    public void setAlpha(float f16) {
        this.f6402a.setAlpha(f16);
    }

    @Override // androidx.compose.ui.platform.p2
    public void setScaleX(float f16) {
        this.f6402a.setScaleX(f16);
    }

    @Override // androidx.compose.ui.platform.p2
    public void setScaleY(float f16) {
        this.f6402a.setScaleY(f16);
    }

    @Override // androidx.compose.ui.platform.p2
    public void t(int i16) {
        this.f6403b += i16;
        this.f6405d += i16;
        this.f6402a.offsetLeftAndRight(i16);
    }

    @Override // androidx.compose.ui.platform.p2
    public void u(float f16) {
        this.f6402a.setRotation(f16);
    }

    @Override // androidx.compose.ui.platform.p2
    public void v(float f16) {
        this.f6402a.setPivotX(f16);
    }

    @Override // androidx.compose.ui.platform.p2
    public void w(float f16) {
        this.f6402a.setPivotY(f16);
    }

    @Override // androidx.compose.ui.platform.p2
    public void x(Outline outline) {
        this.f6402a.setOutline(outline);
    }

    @Override // androidx.compose.ui.platform.p2
    public void y(a2.w0 w0Var) {
    }

    @Override // androidx.compose.ui.platform.p2
    public void z(boolean z16) {
        this.f6402a.setClipToOutline(z16);
    }
}
