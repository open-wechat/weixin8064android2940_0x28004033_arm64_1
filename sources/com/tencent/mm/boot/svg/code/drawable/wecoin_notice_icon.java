package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class wecoin_notice_icon extends c {
    private final int width = 21;
    private final int height = 18;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 21;
        }
        if (i16 == 1) {
            return 18;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-15658735);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -1574.0f, 0.0f, 1.0f, -6077.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 191.0f, 0.0f, 1.0f, 5493.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 87.0f, 0.0f, 1.0f, 40.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, 1.0f, 0.0f, 1294.0f, 0.0f, 1.0f, 541.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray4);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(15.333333f, 3.536165f);
        pathInstancePath.cubicTo(15.701523f, 3.536165f, 16.0f, 3.834642f, 16.0f, 4.2028317f);
        pathInstancePath.lineTo(16.0f, 4.2028317f);
        pathInstancePath.lineTo(16.0f, 19.797169f);
        pathInstancePath.cubicTo(16.0f, 19.922115f, 15.964887f, 20.044546f, 15.898665f, 20.150501f);
        pathInstancePath.cubicTo(15.703526f, 20.462725f, 15.292225f, 20.55764f, 14.9800005f, 20.362501f);
        pathInstancePath.lineTo(14.9800005f, 20.362501f);
        pathInstancePath.lineTo(8.0f, 16.0f);
        pathInstancePath.lineTo(6.0f, 16.0f);
        pathInstancePath.cubicTo(3.790861f, 16.0f, 2.0f, 14.209139f, 2.0f, 12.0f);
        pathInstancePath.cubicTo(2.0f, 9.790861f, 3.790861f, 8.0f, 6.0f, 8.0f);
        pathInstancePath.lineTo(6.0f, 8.0f);
        pathInstancePath.lineTo(8.0f, 8.0f);
        pathInstancePath.lineTo(14.9800005f, 3.6374996f);
        pathInstancePath.cubicTo(15.085955f, 3.571278f, 15.208387f, 3.536165f, 15.333333f, 3.536165f);
        pathInstancePath.close();
        pathInstancePath.moveTo(18.442959f, 15.105398f);
        pathInstancePath.lineTo(22.446865f, 17.105398f);
        pathInstancePath.lineTo(21.553135f, 18.894602f);
        pathInstancePath.lineTo(17.549229f, 16.894602f);
        pathInstancePath.lineTo(18.442959f, 15.105398f);
        pathInstancePath.close();
        pathInstancePath.moveTo(22.0f, 11.0f);
        pathInstancePath.lineTo(22.0f, 13.0f);
        pathInstancePath.lineTo(17.996094f, 13.0f);
        pathInstancePath.lineTo(17.996094f, 11.0f);
        pathInstancePath.lineTo(22.0f, 11.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(21.553135f, 5.105398f);
        pathInstancePath.lineTo(22.446865f, 6.894602f);
        pathInstancePath.lineTo(18.442959f, 8.894602f);
        pathInstancePath.lineTo(17.549229f, 7.105398f);
        pathInstancePath.lineTo(21.553135f, 5.105398f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
