package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class biz_rec_card_close_icon extends c {
    private final int width = 22;
    private final int height = 14;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 22;
        }
        if (i16 == 1) {
            return 14;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(13.0f, 0.0f);
        pathInstancePath.cubicTo(16.865993f, 0.0f, 20.0f, 3.1340067f, 20.0f, 7.0f);
        pathInstancePath.cubicTo(20.0f, 10.8659935f, 16.865993f, 14.0f, 13.0f, 14.0f);
        pathInstancePath.lineTo(7.0f, 14.0f);
        pathInstancePath.cubicTo(3.1340067f, 14.0f, 0.0f, 10.8659935f, 0.0f, 7.0f);
        pathInstancePath.cubicTo(0.0f, 3.1340067f, 3.1340067f, 0.0f, 7.0f, 0.0f);
        pathInstancePath.lineTo(13.0f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(13.0f, 0.5f);
        pathInstancePath.lineTo(7.0f, 0.5f);
        pathInstancePath.cubicTo(3.410149f, 0.5f, 0.5f, 3.410149f, 0.5f, 7.0f);
        pathInstancePath.cubicTo(0.5f, 10.51181f, 3.2849963f, 13.373151f, 6.7668657f, 13.495897f);
        pathInstancePath.lineTo(7.0f, 13.5f);
        pathInstancePath.lineTo(13.0f, 13.5f);
        pathInstancePath.cubicTo(16.589851f, 13.5f, 19.5f, 10.58985f, 19.5f, 7.0f);
        pathInstancePath.cubicTo(19.5f, 3.4881895f, 16.715004f, 0.6268495f, 13.233134f, 0.504103f);
        pathInstancePath.lineTo(13.0f, 0.5f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(12.353554f, 4.0202203f);
        pathInstancePath2.lineTo(13.02022f, 4.686887f);
        pathInstancePath2.lineTo(10.686f, 7.02f);
        pathInstancePath2.lineTo(13.02022f, 9.353554f);
        pathInstancePath2.lineTo(12.353554f, 10.02022f);
        pathInstancePath2.lineTo(10.02f, 7.686f);
        pathInstancePath2.lineTo(7.686887f, 10.02022f);
        pathInstancePath2.lineTo(7.0202203f, 9.353554f);
        pathInstancePath2.lineTo(9.353f, 7.02f);
        pathInstancePath2.lineTo(7.0202203f, 4.686887f);
        pathInstancePath2.lineTo(7.686887f, 4.0202203f);
        pathInstancePath2.lineTo(10.02f, 6.353f);
        pathInstancePath2.lineTo(12.353554f, 4.0202203f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
