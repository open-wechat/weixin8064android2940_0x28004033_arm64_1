package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;

/* loaded from: classes12.dex */
public final class s3 implements p2 {

    /* renamed from: a, reason: collision with root package name */
    public final RenderNode f6414a;

    public s3(AndroidComposeView ownerView) {
        kotlin.jvm.internal.o.g(ownerView, "ownerView");
        this.f6414a = new RenderNode("Compose");
    }

    @Override // androidx.compose.ui.platform.p2
    public boolean A(int i16, int i17, int i18, int i19) {
        return this.f6414a.setPosition(i16, i17, i18, i19);
    }

    @Override // androidx.compose.ui.platform.p2
    public void B() {
        this.f6414a.discardDisplayList();
    }

    @Override // androidx.compose.ui.platform.p2
    public boolean C() {
        return this.f6414a.getClipToBounds();
    }

    @Override // androidx.compose.ui.platform.p2
    public void D(int i16) {
        this.f6414a.setAmbientShadowColor(i16);
    }

    @Override // androidx.compose.ui.platform.p2
    public void E(float f16) {
        this.f6414a.setTranslationX(f16);
    }

    @Override // androidx.compose.ui.platform.p2
    public void F(a2.v canvasHolder, a2.p0 p0Var, di5.l drawBlock) {
        kotlin.jvm.internal.o.g(canvasHolder, "canvasHolder");
        kotlin.jvm.internal.o.g(drawBlock, "drawBlock");
        RenderNode renderNode = this.f6414a;
        RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
        kotlin.jvm.internal.o.f(recordingCanvasBeginRecording, "renderNode.beginRecording()");
        a2.b bVar = canvasHolder.f746a;
        Canvas canvas = bVar.f684a;
        bVar.f684a = recordingCanvasBeginRecording;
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
        renderNode.endRecording();
    }

    @Override // androidx.compose.ui.platform.p2
    public void G(int i16) {
        this.f6414a.setSpotShadowColor(i16);
    }

    @Override // androidx.compose.ui.platform.p2
    public float H() {
        return this.f6414a.getElevation();
    }

    @Override // androidx.compose.ui.platform.p2
    public float getAlpha() {
        return this.f6414a.getAlpha();
    }

    @Override // androidx.compose.ui.platform.p2
    public int getBottom() {
        return this.f6414a.getBottom();
    }

    @Override // androidx.compose.ui.platform.p2
    public int getHeight() {
        return this.f6414a.getHeight();
    }

    @Override // androidx.compose.ui.platform.p2
    public int getLeft() {
        return this.f6414a.getLeft();
    }

    @Override // androidx.compose.ui.platform.p2
    public int getRight() {
        return this.f6414a.getRight();
    }

    @Override // androidx.compose.ui.platform.p2
    public int getTop() {
        return this.f6414a.getTop();
    }

    @Override // androidx.compose.ui.platform.p2
    public int getWidth() {
        return this.f6414a.getWidth();
    }

    @Override // androidx.compose.ui.platform.p2
    public void h(float f16) {
        this.f6414a.setTranslationY(f16);
    }

    @Override // androidx.compose.ui.platform.p2
    public void i(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        canvas.drawRenderNode(this.f6414a);
    }

    @Override // androidx.compose.ui.platform.p2
    public void j(boolean z16) {
        this.f6414a.setClipToBounds(z16);
    }

    @Override // androidx.compose.ui.platform.p2
    public void k(float f16) {
        this.f6414a.setElevation(f16);
    }

    @Override // androidx.compose.ui.platform.p2
    public void l(int i16) {
        this.f6414a.offsetTopAndBottom(i16);
    }

    @Override // androidx.compose.ui.platform.p2
    public boolean m() {
        return this.f6414a.hasDisplayList();
    }

    @Override // androidx.compose.ui.platform.p2
    public boolean n() {
        return this.f6414a.getClipToOutline();
    }

    @Override // androidx.compose.ui.platform.p2
    public void o(float f16) {
        this.f6414a.setCameraDistance(f16);
    }

    @Override // androidx.compose.ui.platform.p2
    public boolean p(boolean z16) {
        return this.f6414a.setHasOverlappingRendering(z16);
    }

    @Override // androidx.compose.ui.platform.p2
    public void q(float f16) {
        this.f6414a.setRotationX(f16);
    }

    @Override // androidx.compose.ui.platform.p2
    public void r(Matrix matrix) {
        kotlin.jvm.internal.o.g(matrix, "matrix");
        this.f6414a.getMatrix(matrix);
    }

    @Override // androidx.compose.ui.platform.p2
    public void s(float f16) {
        this.f6414a.setRotationY(f16);
    }

    @Override // androidx.compose.ui.platform.p2
    public void setAlpha(float f16) {
        this.f6414a.setAlpha(f16);
    }

    @Override // androidx.compose.ui.platform.p2
    public void setScaleX(float f16) {
        this.f6414a.setScaleX(f16);
    }

    @Override // androidx.compose.ui.platform.p2
    public void setScaleY(float f16) {
        this.f6414a.setScaleY(f16);
    }

    @Override // androidx.compose.ui.platform.p2
    public void t(int i16) {
        this.f6414a.offsetLeftAndRight(i16);
    }

    @Override // androidx.compose.ui.platform.p2
    public void u(float f16) {
        this.f6414a.setRotationZ(f16);
    }

    @Override // androidx.compose.ui.platform.p2
    public void v(float f16) {
        this.f6414a.setPivotX(f16);
    }

    @Override // androidx.compose.ui.platform.p2
    public void w(float f16) {
        this.f6414a.setPivotY(f16);
    }

    @Override // androidx.compose.ui.platform.p2
    public void x(Outline outline) {
        this.f6414a.setOutline(outline);
    }

    @Override // androidx.compose.ui.platform.p2
    public void y(a2.w0 w0Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            t3.f6423a.a(this.f6414a, w0Var);
        }
    }

    @Override // androidx.compose.ui.platform.p2
    public void z(boolean z16) {
        this.f6414a.setClipToOutline(z16);
    }
}
