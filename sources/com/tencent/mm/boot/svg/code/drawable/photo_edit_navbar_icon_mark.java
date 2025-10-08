package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class photo_edit_navbar_icon_mark extends c {
    private final int width = 240;
    private final int height = 240;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 240;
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
        canvas.saveLayerAlpha(null, 192, 31);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 92.0f, 0.0f, 1.0f, 95.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(44.0f, 4.0f);
        pathInstancePath.lineTo(57.0f, 4.0f);
        pathInstancePath.lineTo(57.0f, 9.0f);
        pathInstancePath.lineTo(44.0f, 9.0f);
        pathInstancePath.lineTo(44.0f, 14.0f);
        pathInstancePath.lineTo(39.0f, 14.0f);
        pathInstancePath.lineTo(39.0f, 0.0f);
        pathInstancePath.lineTo(44.0f, 0.0f);
        pathInstancePath.lineTo(44.0f, 4.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(0.0f, 4.0f);
        pathInstancePath.lineTo(36.0f, 4.0f);
        pathInstancePath.lineTo(36.0f, 9.0f);
        pathInstancePath.lineTo(0.0f, 9.0f);
        pathInstancePath.lineTo(0.0f, 4.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(22.0f, 24.0f);
        pathInstancePath2.lineTo(57.0f, 24.0f);
        pathInstancePath2.lineTo(57.0f, 29.0f);
        pathInstancePath2.lineTo(22.0f, 29.0f);
        pathInstancePath2.lineTo(22.0f, 32.0f);
        pathInstancePath2.lineTo(17.0f, 32.0f);
        pathInstancePath2.lineTo(17.0f, 21.0f);
        pathInstancePath2.lineTo(22.0f, 21.0f);
        pathInstancePath2.lineTo(22.0f, 24.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(0.0f, 24.0f);
        pathInstancePath2.lineTo(14.0f, 24.0f);
        pathInstancePath2.lineTo(14.0f, 29.0f);
        pathInstancePath2.lineTo(0.0f, 29.0f);
        pathInstancePath2.lineTo(0.0f, 24.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(44.0f, 43.0f);
        pathInstancePath3.lineTo(57.0f, 43.0f);
        pathInstancePath3.lineTo(57.0f, 48.0f);
        pathInstancePath3.lineTo(44.0f, 48.0f);
        pathInstancePath3.lineTo(44.0f, 51.0f);
        pathInstancePath3.lineTo(40.0f, 51.0f);
        pathInstancePath3.lineTo(40.0f, 40.0f);
        pathInstancePath3.lineTo(44.0f, 40.0f);
        pathInstancePath3.lineTo(44.0f, 43.0f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(0.0f, 43.0f);
        pathInstancePath3.lineTo(36.0f, 43.0f);
        pathInstancePath3.lineTo(36.0f, 48.0f);
        pathInstancePath3.lineTo(0.0f, 48.0f);
        pathInstancePath3.lineTo(0.0f, 43.0f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
