package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class fav_note_toolbar_album extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
            c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            canvas.save();
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 6.0f, 0.0f, 1.0f, 10.5f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(56.4f, 32.72654f);
            pathInstancePath.lineTo(56.4f, 5.1f);
            pathInstancePath.lineTo(3.6f, 5.1f);
            pathInstancePath.lineTo(3.6f, 31.776659f);
            pathInstancePath.lineTo(18.597736f, 19.647776f);
            pathInstancePath.cubicTo(19.985397f, 18.525555f, 22.213877f, 18.57998f, 23.551487f, 19.75525f);
            pathInstancePath.lineTo(36.98077f, 31.55468f);
            pathInstancePath.lineTo(43.82731f, 25.732492f);
            pathInstancePath.cubicTo(45.21395f, 24.553312f, 47.42017f, 24.577269f, 48.766293f, 25.785252f);
            pathInstancePath.lineTo(56.4f, 32.72654f);
            pathInstancePath.close();
            pathInstancePath.moveTo(56.399998f, 37.480827f);
            pathInstancePath.lineTo(46.278553f, 28.373676f);
            pathInstancePath.lineTo(39.71393f, 33.956127f);
            pathInstancePath.lineTo(43.74732f, 37.5f);
            pathInstancePath.lineTo(38.433502f, 37.5f);
            pathInstancePath.lineTo(21.01817f, 22.32025f);
            pathInstancePath.lineTo(3.6f, 36.40657f);
            pathInstancePath.lineTo(3.6f, 45.9f);
            pathInstancePath.lineTo(56.4f, 45.9f);
            pathInstancePath.lineTo(56.4f, 37.480827f);
            pathInstancePath.close();
            pathInstancePath.moveTo(2.9754093f, 1.5f);
            pathInstancePath.lineTo(57.02459f, 1.5f);
            pathInstancePath.cubicTo(58.634083f, 1.5f, 60.0f, 2.943411f, 60.0f, 4.723949f);
            pathInstancePath.lineTo(60.0f, 46.27605f);
            pathInstancePath.cubicTo(60.0f, 48.063454f, 58.667866f, 49.5f, 57.02459f, 49.5f);
            pathInstancePath.lineTo(2.9754093f, 49.5f);
            pathInstancePath.cubicTo(1.3659167f, 49.5f, 0.0f, 48.056587f, 0.0f, 46.27605f);
            pathInstancePath.lineTo(0.0f, 4.723949f);
            pathInstancePath.cubicTo(0.0f, 2.9365447f, 1.3321362f, 1.5f, 2.9754093f, 1.5f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
