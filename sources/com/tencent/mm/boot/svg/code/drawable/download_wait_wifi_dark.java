package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class download_wait_wifi_dark extends c {
    private final int width = 24;
    private final int height = 25;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 24;
        }
        if (i16 == 1) {
            return 25;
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-2130706433);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -300.0f, 0.0f, 1.0f, -361.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 80.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray2);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 256.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray3);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, -1.0f, -1.2246469E-16f, 336.0f, 1.2246469E-16f, -1.0f, 62.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray4);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            float[] matrixFloatArray5 = c.setMatrixFloatArray(matrixFloatArray4, 1.0f, 0.0f, 12.0f, 0.0f, 1.0f, 12.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray5);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            float[] matrixFloatArray6 = c.setMatrixFloatArray(matrixFloatArray5, 1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 25.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray6);
            canvas.concat(matrixInstanceMatrix);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(12.0f, 14.631578f);
            pathInstancePath.cubicTo(12.616123f, 14.631578f, 13.1739645f, 14.896249f, 13.577975f, 15.324244f);
            pathInstancePath.lineTo(11.996474f, 17.0f);
            pathInstancePath.lineTo(10.420135f, 15.326248f);
            pathInstancePath.cubicTo(10.824295f, 14.897076f, 11.3829155f, 14.631578f, 12.0f, 14.631578f);
            pathInstancePath.close();
            pathInstancePath.moveTo(12.0f, 11.315789f);
            pathInstancePath.cubicTo(13.479392f, 11.315789f, 14.818777f, 11.951595f, 15.788511f, 12.979636f);
            pathInstancePath.lineTo(14.524904f, 14.318941f);
            pathInstancePath.cubicTo(13.878475f, 13.634061f, 12.985869f, 13.210526f, 12.0f, 13.210526f);
            pathInstancePath.cubicTo(11.012694f, 13.210526f, 10.118925f, 13.635295f, 9.472273f, 14.321935f);
            pathInstancePath.lineTo(8.209602f, 12.981636f);
            pathInstancePath.cubicTo(9.179486f, 11.95242f, 10.519649f, 11.315789f, 12.0f, 11.315789f);
            pathInstancePath.close();
            pathInstancePath.moveTo(12.0f, 8.0f);
            pathInstancePath.cubicTo(14.343145f, 8.0f, 16.464466f, 9.0073595f, 18.0f, 10.636039f);
            pathInstancePath.lineTo(16.736841f, 11.975821f);
            pathInstancePath.cubicTo(15.524578f, 10.690021f, 13.849852f, 9.894737f, 12.0f, 9.894737f);
            pathInstancePath.cubicTo(10.149678f, 9.894737f, 8.47457f, 10.690425f, 7.262234f, 11.9768f);
            pathInstancePath.lineTo(6.0f, 10.636039f);
            pathInstancePath.cubicTo(7.535534f, 9.0073595f, 9.656855f, 8.0f, 12.0f, 8.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.restore();
            canvas.restore();
            canvas.restore();
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
