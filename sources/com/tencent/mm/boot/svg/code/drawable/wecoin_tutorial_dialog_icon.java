package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class wecoin_tutorial_dialog_icon extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
        }
        if (i16 == 2) {
            Canvas canvas = (Canvas) objArr[0];
            Looper looper = (Looper) objArr[1];
            Matrix matrixInstanceMatrix = c.instanceMatrix(looper);
            float[] fArrInstanceMatrixArray = c.instanceMatrixArray(looper);
            Paint paintInstancePaint = c.instancePaint(looper);
            paintInstancePaint.setFlags(385);
            paintInstancePaint.setStyle(Paint.Style.FILL);
            Paint paintInstancePaint2 = c.instancePaint(looper);
            paintInstancePaint2.setFlags(385);
            paintInstancePaint2.setStyle(Paint.Style.STROKE);
            paintInstancePaint.setColor(-16777216);
            paintInstancePaint2.setStrokeWidth(1.0f);
            paintInstancePaint2.setStrokeCap(Paint.Cap.BUTT);
            paintInstancePaint2.setStrokeJoin(Paint.Join.MITER);
            paintInstancePaint2.setStrokeMiter(4.0f);
            paintInstancePaint2.setPathEffect(null);
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
            paintInstancePaint3.setStrokeWidth(1.0f);
            canvas.save();
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -195.0f, 0.0f, 1.0f, -606.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 558.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray2);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 195.0f, 0.0f, 1.0f, 48.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray3);
            canvas.concat(matrixInstanceMatrix);
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-1);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 0.0f);
            pathInstancePath.lineTo(24.0f, 0.0f);
            pathInstancePath.lineTo(24.0f, 24.0f);
            pathInstancePath.lineTo(0.0f, 24.0f);
            pathInstancePath.lineTo(0.0f, 0.0f);
            pathInstancePath.close();
            canvas.saveLayerAlpha(null, 0, 31);
            canvas.drawPath(pathInstancePath, c.instancePaint(paintInstancePaint4, looper));
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
            paintInstancePaint5.setColor(1275068416);
            paintInstancePaint5.setStrokeWidth(1.2f);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(10.130432f, 10.2078705f);
            pathInstancePath2.cubicTo(10.130432f, 10.2078705f, 13.099432f, 8.420871f, 13.363432f, 4.9158707f);
            pathInstancePath2.cubicTo(13.434432f, 3.9878707f, 13.132432f, 2.5408707f, 12.721432f, 2.1248705f);
            pathInstancePath2.cubicTo(12.476432f, 1.8758706f, 12.055431f, 2.0208707f, 12.022431f, 2.3688707f);
            pathInstancePath2.cubicTo(11.966432f, 2.9388707f, 11.754432f, 4.018871f, 11.199431f, 4.7588706f);
            pathInstancePath2.cubicTo(10.753432f, 5.3528705f, 9.809432f, 6.0378704f, 9.471432f, 6.2718706f);
            pathInstancePath2.cubicTo(8.657432f, 6.749871f, 7.8724318f, 7.3488708f, 7.152432f, 8.068871f);
            pathInstancePath2.cubicTo(3.626432f, 11.594871f, 2.9574318f, 16.64187f, 5.657432f, 19.34287f);
            pathInstancePath2.cubicTo(8.358432f, 22.042871f, 13.405432f, 21.37387f, 16.931433f, 17.84787f);
            pathInstancePath2.cubicTo(20.457432f, 14.321871f, 21.126432f, 9.27387f, 18.426432f, 6.5738707f);
            pathInstancePath2.cubicTo(17.480433f, 5.6278706f, 16.081432f, 5.0628705f, 15.037432f, 4.945871f);
            pathInstancePath2.cubicTo(13.993432f, 4.8298707f, 13.397431f, 4.9158707f, 13.397431f, 4.9158707f);
            canvas.drawPath(pathInstancePath2, paintInstancePaint5);
            canvas.restore();
            canvas.restore();
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
