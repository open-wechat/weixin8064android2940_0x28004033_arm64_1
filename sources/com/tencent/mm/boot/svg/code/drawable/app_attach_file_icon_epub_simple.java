package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_attach_file_icon_epub_simple extends c {
    private final int width = 40;
    private final int height = 40;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 40;
        }
        if (i16 != 2) {
            return 0;
        }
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
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 8.0f, 0.0f, 1.0f, 4.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-9061376);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(16.235294f, 0.0f);
        pathInstancePath.lineTo(24.0f, 7.822222f);
        pathInstancePath.lineTo(24.0f, 30.933332f);
        pathInstancePath.cubicTo(24.0f, 31.522436f, 23.525948f, 32.0f, 22.941177f, 32.0f);
        pathInstancePath.lineTo(1.0588236f, 32.0f);
        pathInstancePath.cubicTo(0.47405145f, 32.0f, 0.0f, 31.522436f, 0.0f, 30.933332f);
        pathInstancePath.lineTo(0.0f, 1.0666667f);
        pathInstancePath.cubicTo(0.0f, 0.47756293f, 0.47405145f, 0.0f, 1.0588236f, 0.0f);
        pathInstancePath.lineTo(16.235294f, 0.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-10643968);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(24.0f, 7.822222f);
        pathInstancePath2.lineTo(17.294117f, 7.822222f);
        pathInstancePath2.cubicTo(16.709345f, 7.822222f, 16.235294f, 7.3446593f, 16.235294f, 6.7555556f);
        pathInstancePath2.lineTo(16.235294f, 0.0f);
        pathInstancePath2.lineTo(24.0f, 7.822222f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
