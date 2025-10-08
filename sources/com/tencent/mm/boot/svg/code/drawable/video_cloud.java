package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class video_cloud extends c {
    private final int width = 12;
    private final int height = 12;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 12;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -159.0f, 0.0f, 1.0f, -226.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 80.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 32.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, 1.0f, 0.0f, 159.0f, 0.0f, 1.0f, 114.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray4);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(12.0f, 0.0f);
        pathInstancePath.lineTo(12.0f, 12.0f);
        pathInstancePath.lineTo(0.0f, 12.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-2130706433);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(6.339408f, 10.0f);
        pathInstancePath2.lineTo(6.339408f, 6.0954685f);
        pathInstancePath2.lineTo(7.52f, 7.30973f);
        pathInstancePath2.lineTo(8.0f, 6.816041f);
        pathInstancePath2.lineTo(6.4f, 5.1704106f);
        pathInstancePath2.cubicTo(6.179086f, 4.9431963f, 5.820914f, 4.9431963f, 5.6f, 5.1704106f);
        pathInstancePath2.lineTo(4.0f, 6.816041f);
        pathInstancePath2.lineTo(4.48f, 7.30973f);
        pathInstancePath2.lineTo(5.6605854f, 6.0954757f);
        pathInstancePath2.lineTo(5.6605854f, 10.0f);
        pathInstancePath2.lineTo(2.6666667f, 10.0f);
        pathInstancePath2.cubicTo(1.1939074f, 10.0f, 0.0f, 8.806092f, 0.0f, 7.3333335f);
        pathInstancePath2.cubicTo(0.0f, 5.860574f, 1.1939074f, 4.6666665f, 2.6666667f, 4.6666665f);
        pathInstancePath2.cubicTo(2.6889026f, 4.6666665f, 2.7110748f, 4.666939f, 2.7331805f, 4.66748f);
        pathInstancePath2.cubicTo(3.041713f, 3.1455812f, 4.387074f, 2.0f, 6.0f, 2.0f);
        pathInstancePath2.cubicTo(7.840949f, 2.0f, 9.333333f, 3.4923842f, 9.333333f, 5.3333335f);
        pathInstancePath2.cubicTo(9.333333f, 5.3412204f, 9.333306f, 5.3491006f, 9.333251f, 5.3569746f);
        pathInstancePath2.cubicTo(9.442145f, 5.341395f, 9.553465f, 5.3333335f, 9.666667f, 5.3333335f);
        pathInstancePath2.cubicTo(10.955331f, 5.3333335f, 12.0f, 6.378002f, 12.0f, 7.6666665f);
        pathInstancePath2.cubicTo(12.0f, 8.955331f, 10.955331f, 10.0f, 9.666667f, 10.0f);
        pathInstancePath2.lineTo(6.339408f, 10.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint3);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
