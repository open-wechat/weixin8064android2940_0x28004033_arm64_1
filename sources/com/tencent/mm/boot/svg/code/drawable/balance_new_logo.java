package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class balance_new_logo extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setStrokeWidth(1.0f);
        c.instancePaint(paintInstancePaint3, looper).setStrokeWidth(1.0f);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 3.333333f, 0.0f, 1.0f, 3.333333f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-15616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(16.666666f, 33.333332f);
        pathInstancePath.cubicTo(7.4619207f, 33.333332f, 0.0f, 25.871412f, 0.0f, 16.666666f);
        pathInstancePath.cubicTo(0.0f, 7.4619207f, 7.4619207f, 0.0f, 16.666666f, 0.0f);
        pathInstancePath.cubicTo(25.871412f, 0.0f, 33.333332f, 7.4619207f, 33.333332f, 16.666666f);
        pathInstancePath.cubicTo(33.333332f, 25.871412f, 25.871412f, 33.333332f, 16.666666f, 33.333332f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(17.333323f, 15.333354f);
        pathInstancePath2.lineTo(20.0f, 10.0f);
        pathInstancePath2.lineTo(22.5f, 10.0f);
        pathInstancePath2.lineTo(19.833323f, 15.333354f);
        pathInstancePath2.lineTo(22.5f, 15.333354f);
        pathInstancePath2.lineTo(22.5f, 17.333353f);
        pathInstancePath2.lineTo(17.666708f, 17.333353f);
        pathInstancePath2.lineTo(17.666708f, 19.166666f);
        pathInstancePath2.lineTo(22.5f, 19.166666f);
        pathInstancePath2.lineTo(22.5f, 21.166666f);
        pathInstancePath2.lineTo(17.666708f, 21.166666f);
        pathInstancePath2.lineTo(17.666708f, 24.166666f);
        pathInstancePath2.lineTo(15.666707f, 24.166666f);
        pathInstancePath2.lineTo(15.666707f, 21.166666f);
        pathInstancePath2.lineTo(10.833333f, 21.166666f);
        pathInstancePath2.lineTo(10.833333f, 19.166666f);
        pathInstancePath2.lineTo(15.666707f, 19.166666f);
        pathInstancePath2.lineTo(15.666707f, 17.333353f);
        pathInstancePath2.lineTo(10.833333f, 17.333353f);
        pathInstancePath2.lineTo(10.833333f, 15.333354f);
        pathInstancePath2.lineTo(13.5000105f, 15.333354f);
        pathInstancePath2.lineTo(10.833333f, 10.0f);
        pathInstancePath2.lineTo(13.333333f, 10.0f);
        pathInstancePath2.lineTo(16.00001f, 15.333354f);
        pathInstancePath2.lineTo(17.333323f, 15.333354f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-1);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(0.0f, 0.0f);
        pathInstancePath3.lineTo(40.0f, 0.0f);
        pathInstancePath3.lineTo(40.0f, 40.0f);
        pathInstancePath3.lineTo(0.0f, 40.0f);
        pathInstancePath3.lineTo(0.0f, 0.0f);
        pathInstancePath3.close();
        canvas.saveLayerAlpha(null, 0, 31);
        canvas.drawPath(pathInstancePath3, c.instancePaint(paintInstancePaint6, looper));
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
