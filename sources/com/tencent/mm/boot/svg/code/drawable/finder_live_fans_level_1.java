package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_fans_level_1 extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 16;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(8.00256f, 12.0334f);
        pathInstancePath.lineTo(4.71873f, 13.7384f);
        pathInstancePath.cubicTo(4.37514f, 13.9167f, 3.95018f, 13.7863f, 3.76955f, 13.447f);
        pathInstancePath.cubicTo(3.69762f, 13.3119f, 3.6728f, 13.1571f, 3.69893f, 13.0066f);
        pathInstancePath.lineTo(4.32608f, 9.39547f);
        pathInstancePath.lineTo(1.66941f, 6.83803f);
        pathInstancePath.cubicTo(1.39144f, 6.57044f, 1.38575f, 6.13099f, 1.6567f, 5.85648f);
        pathInstancePath.cubicTo(1.7646f, 5.74717f, 1.90597f, 5.67603f, 2.05894f, 5.65408f);
        pathInstancePath.lineTo(5.73037f, 5.12721f);
        pathInstancePath.lineTo(7.37229f, 1.84167f);
        pathInstancePath.cubicTo(7.54408f, 1.49791f, 7.96553f, 1.35676f, 8.31362f, 1.52642f);
        pathInstancePath.cubicTo(8.45223f, 1.59398f, 8.56442f, 1.70478f, 8.63283f, 1.84167f);
        pathInstancePath.lineTo(10.2748f, 5.12721f);
        pathInstancePath.lineTo(13.9462f, 5.65408f);
        pathInstancePath.cubicTo(14.3303f, 5.7092f, 14.5965f, 6.06143f, 14.5407f, 6.44079f);
        pathInstancePath.cubicTo(14.5184f, 6.59186f, 14.4464f, 6.73147f, 14.3357f, 6.83803f);
        pathInstancePath.lineTo(11.679f, 9.39547f);
        pathInstancePath.lineTo(12.3062f, 13.0066f);
        pathInstancePath.cubicTo(12.3718f, 13.3845f, 12.1149f, 13.7433f, 11.7323f, 13.8081f);
        pathInstancePath.cubicTo(11.5799f, 13.8339f, 11.4232f, 13.8094f, 11.2864f, 13.7384f);
        pathInstancePath.lineTo(8.00256f, 12.0334f);
        pathInstancePath.close();
        Paint paintInstancePaint4 = c.instancePaint(looper);
        paintInstancePaint4.setFlags(385);
        paintInstancePaint4.setStyle(Paint.Style.FILL);
        Paint paintInstancePaint5 = c.instancePaint(looper);
        paintInstancePaint5.setFlags(385);
        paintInstancePaint5.setStyle(Paint.Style.STROKE);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint5.setStrokeWidth(1.0f);
        paintInstancePaint5.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint5.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint5.setStrokeMiter(4.0f);
        paintInstancePaint5.setPathEffect(null);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint3, 8.00261f, 1.45459f, 8.00261f, 13.8182f, new int[]{-337567, -1067520}, new float[]{0.0f, 1.0f}, matrixInstanceMatrix, 0);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-15616);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(13.4506f, 3.53f);
        pathInstancePath2.lineTo(12.5276f, 3.21479f);
        pathInstancePath2.cubicTo(12.4971f, 3.20441f, 12.4809f, 3.17134f, 12.4913f, 3.14093f);
        pathInstancePath2.cubicTo(12.4971f, 3.12388f, 12.5105f, 3.11049f, 12.5276f, 3.10467f);
        pathInstancePath2.lineTo(13.4506f, 2.78946f);
        pathInstancePath2.lineTo(13.7658f, 1.86642f);
        pathInstancePath2.cubicTo(13.7762f, 1.83601f, 13.8093f, 1.81978f, 13.8397f, 1.83016f);
        pathInstancePath2.cubicTo(13.8567f, 1.83599f, 13.8701f, 1.84937f, 13.8759f, 1.86642f);
        pathInstancePath2.lineTo(14.1911f, 2.78946f);
        pathInstancePath2.lineTo(15.1142f, 3.10467f);
        pathInstancePath2.cubicTo(15.1446f, 3.11506f, 15.1608f, 3.14812f, 15.1504f, 3.17853f);
        pathInstancePath2.cubicTo(15.1446f, 3.19558f, 15.1312f, 3.20897f, 15.1142f, 3.21479f);
        pathInstancePath2.lineTo(14.1911f, 3.53f);
        pathInstancePath2.lineTo(13.8759f, 4.45304f);
        pathInstancePath2.cubicTo(13.8655f, 4.48345f, 13.8325f, 4.49968f, 13.8021f, 4.4893f);
        pathInstancePath2.cubicTo(13.785f, 4.48348f, 13.7716f, 4.47009f, 13.7658f, 4.45304f);
        pathInstancePath2.lineTo(13.4506f, 3.53f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
