package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_expand extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(looper);
        paintInstancePaint3.setFlags(385);
        paintInstancePaint3.setStyle(Paint.Style.FILL);
        Paint paintInstancePaint4 = c.instancePaint(looper);
        paintInstancePaint4.setFlags(385);
        paintInstancePaint4.setStyle(Paint.Style.STROKE);
        paintInstancePaint3.setColor(-16777216);
        paintInstancePaint4.setStrokeWidth(1.0f);
        paintInstancePaint4.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint4.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint4.setStrokeMiter(4.0f);
        paintInstancePaint4.setPathEffect(null);
        Path pathInstancePath = c.instancePath(looper);
        c.instancePaint(paintInstancePaint3, looper).setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.0f, 0.0f);
        pathInstancePath2.lineTo(24.0f, 0.0f);
        pathInstancePath2.lineTo(24.0f, 24.0f);
        pathInstancePath2.lineTo(0.0f, 24.0f);
        pathInstancePath2.lineTo(0.0f, 0.0f);
        pathInstancePath2.close();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        WeChatSVGRenderC2Java.addPath(pathInstancePath, matrixInstanceMatrix, pathInstancePath2, true);
        canvas.clipPath(pathInstancePath);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-436207616);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(18.5001f, 10.5f);
        pathInstancePath3.lineTo(20.0001f, 10.5f);
        pathInstancePath3.lineTo(20.0001f, 5.0f);
        pathInstancePath3.cubicTo(20.0001f, 4.44772f, 19.5524f, 4.0f, 19.0001f, 4.0f);
        pathInstancePath3.lineTo(13.4992f, 4.0f);
        pathInstancePath3.lineTo(13.4992f, 5.5f);
        pathInstancePath3.lineTo(17.4394f, 5.5f);
        pathInstancePath3.lineTo(12.8839f, 10.0555f);
        pathInstancePath3.lineTo(13.9446f, 11.1161f);
        pathInstancePath3.lineTo(18.5001f, 6.56066f);
        pathInstancePath3.lineTo(18.5001f, 10.5f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(11.1162f, 13.9445f);
        pathInstancePath3.lineTo(10.0555f, 12.8839f);
        pathInstancePath3.lineTo(5.5f, 17.4394f);
        pathInstancePath3.lineTo(5.5f, 13.4994f);
        pathInstancePath3.lineTo(4.0f, 13.4994f);
        pathInstancePath3.lineTo(4.0f, 19.0003f);
        pathInstancePath3.cubicTo(4.0f, 19.5526f, 4.44772f, 20.0003f, 5.0f, 20.0003f);
        pathInstancePath3.lineTo(10.5f, 20.0003f);
        pathInstancePath3.lineTo(10.5f, 18.5003f);
        pathInstancePath3.lineTo(6.56041f, 18.5003f);
        pathInstancePath3.lineTo(11.1162f, 13.9445f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
