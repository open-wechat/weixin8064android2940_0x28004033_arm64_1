package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_brand_destop_view_third_party_running_flag extends c {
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
            c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-1);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 2.0f, 0.0f, 1.0f, 2.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            paintInstancePaint4.setColor(436207615);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(10.0f, 0.0f);
            pathInstancePath.cubicTo(15.522848f, 0.0f, 20.0f, 4.4771523f, 20.0f, 10.0f);
            pathInstancePath.cubicTo(20.0f, 15.522848f, 15.522848f, 20.0f, 10.0f, 20.0f);
            pathInstancePath.cubicTo(4.4771523f, 20.0f, 0.0f, 15.522848f, 0.0f, 10.0f);
            pathInstancePath.cubicTo(0.0f, 4.4771523f, 4.4771523f, 0.0f, 10.0f, 0.0f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.save();
            float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 5.0f, 0.0f, 1.0f, 5.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray2);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(6.8161955f, 0.05092412f);
            pathInstancePath2.lineTo(3.1868265f, 0.05092412f);
            pathInstancePath2.cubicTo(2.4464633f, 0.055895973f, 2.0786471f, 0.092503406f, 1.6605703f, 0.22468384f);
            pathInstancePath2.cubicTo(0.98632014f, 0.4696597f, 0.4696597f, 0.98632014f, 0.23089007f, 1.6423111f);
            pathInstancePath2.cubicTo(0.09250536f, 2.0786412f, 0.055896156f, 2.4464912f, 0.05092412f, 3.1838257f);
            pathInstancePath2.lineTo(0.05092412f, 6.8131676f);
            pathInstancePath2.cubicTo(0.05589582f, 7.5534883f, 0.09250185f, 7.9212832f, 0.22467782f, 8.339411f);
            pathInstancePath2.cubicTo(0.46967f, 9.013708f, 0.9863586f, 9.530372f, 1.6423639f, 9.769054f);
            pathInstancePath2.lineTo(1.7805345f, 9.81067f);
            pathInstancePath2.lineTo(1.9534277f, 9.854168f);
            pathInstancePath2.cubicTo(2.3213022f, 9.937167f, 2.6770875f, 9.95f, 3.637775f, 9.95f);
            pathInstancePath2.lineTo(6.938094f, 9.9472475f);
            pathInstancePath2.cubicTo(7.4874487f, 9.94035f, 7.7632103f, 9.918043f, 8.046123f, 9.854258f);
            pathInstancePath2.lineTo(8.218974f, 9.810801f);
            pathInstancePath2.cubicTo(8.279243f, 9.793855f, 8.279243f, 9.793855f, 8.339471f, 9.7752285f);
            pathInstancePath2.cubicTo(9.013641f, 9.530372f, 9.53033f, 9.013708f, 9.76911f, 8.357689f);
            pathInstancePath2.lineTo(9.810876f, 8.21892f);
            pathInstancePath2.lineTo(9.854309f, 8.046077f);
            pathInstancePath2.cubicTo(9.937185f, 7.678309f, 9.95f, 7.3226175f, 9.95f, 6.362225f);
            pathInstancePath2.lineTo(9.947246f, 3.061707f);
            pathInstancePath2.cubicTo(9.9396515f, 2.4572089f, 9.913398f, 2.1838722f, 9.833758f, 1.8678991f);
            pathInstancePath2.lineTo(9.775316f, 1.6605703f);
            pathInstancePath2.cubicTo(9.550755f, 1.0425076f, 9.097903f, 0.55686414f, 8.518707f, 0.29630223f);
            pathInstancePath2.lineTo(8.339411f, 0.22467782f);
            pathInstancePath2.cubicTo(7.9212832f, 0.09250185f, 7.5534883f, 0.05589582f, 6.8161955f, 0.05092412f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(3.1898544f, 0.9509139f);
            pathInstancePath2.lineTo(6.8131676f, 0.9509139f);
            pathInstancePath2.lineTo(7.0174212f, 0.95336545f);
            pathInstancePath2.cubicTo(7.4654655f, 0.96148545f, 7.7221165f, 0.98756665f, 7.9645786f, 1.0525361f);
            pathInstancePath2.lineTo(8.049861f, 1.07661f);
            pathInstancePath2.cubicTo(8.45587f, 1.2243903f, 8.77561f, 1.5441298f, 8.92339f, 1.9501388f);
            pathInstancePath2.lineTo(8.94274f, 2.0184321f);
            pathInstancePath2.cubicTo(9.022876f, 2.3106167f, 9.044674f, 2.5467925f, 9.049063f, 3.2683253f);
            pathInstancePath2.lineTo(9.049063f, 6.7315574f);
            pathInstancePath2.cubicTo(9.045355f, 7.3418927f, 9.029196f, 7.6048403f, 8.975822f, 7.8482695f);
            pathInstancePath2.lineTo(8.917178f, 8.068139f);
            pathInstancePath2.cubicTo(8.775608f, 8.4558735f, 8.455877f, 8.77559f, 8.049914f, 8.923296f);
            pathInstancePath2.lineTo(7.98103f, 8.942824f);
            pathInstancePath2.cubicTo(7.68894f, 9.022897f, 7.45284f, 9.044678f, 6.7315497f, 9.049063f);
            pathInstancePath2.lineTo(3.2683575f, 9.049063f);
            pathInstancePath2.cubicTo(2.6578858f, 9.045349f, 2.394903f, 9.02917f, 2.1514568f, 8.97573f);
            pathInstancePath2.lineTo(1.93194f, 8.917128f);
            pathInstancePath2.cubicTo(1.544123f, 8.77559f, 1.2243915f, 8.4558735f, 1.07661f, 8.049861f);
            pathInstancePath2.cubicTo(0.9844553f, 7.756964f, 0.95531523f, 7.464182f, 0.9509139f, 6.810139f);
            pathInstancePath2.lineTo(0.9509139f, 3.186854f);
            pathInstancePath2.lineTo(0.9580066f, 2.8017626f);
            pathInstancePath2.cubicTo(0.9716862f, 2.4047616f, 1.0063163f, 2.1738431f, 1.0828161f, 1.9318798f);
            pathInstancePath2.cubicTo(1.2243903f, 1.5441298f, 1.5441298f, 1.2243903f, 1.9501388f, 1.07661f);
            pathInstancePath2.cubicTo(2.2429836f, 0.9844567f, 2.5357845f, 0.9553153f, 3.1898544f, 0.9509139f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint5);
            canvas.restore();
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
