package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_wish extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
            paintInstancePaint3.setColor(-16777216);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 2.25f, 0.0f, 1.0f, 9.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(29.090195f, 4.973805f);
            pathInstancePath.lineTo(29.924355f, 5.7914824f);
            pathInstancePath.lineTo(31.50009f, 7.2903695f);
            pathInstancePath.lineTo(33.075825f, 5.7914824f);
            pathInstancePath.lineTo(33.909985f, 4.973805f);
            pathInstancePath.cubicTo(37.122936f, 1.7719597f, 41.2997f, 0.115985245f, 45.50961f, 0.0058815526f);
            pathInstancePath.lineTo(45.50931f, 3.6074605f);
            pathInstancePath.cubicTo(42.219185f, 3.7165506f, 38.961636f, 5.0219946f, 36.45116f, 7.5237927f);
            pathInstancePath.lineTo(35.584538f, 8.3734255f);
            pathInstancePath.lineTo(33.964275f, 9.91483f);
            pathInstancePath.lineTo(31.50009f, 12.228526f);
            pathInstancePath.lineTo(27.912859f, 8.851456f);
            pathInstancePath.lineTo(26.54902f, 7.5237927f);
            pathInstancePath.cubicTo(21.29915f, 2.2920692f, 12.782281f, 2.2920692f, 7.53241f, 7.5237927f);
            pathInstancePath.cubicTo(2.5114386f, 12.527409f, 2.2934105f, 20.516182f, 6.8730874f, 25.741629f);
            pathInstancePath.lineTo(7.347047f, 26.25475f);
            pathInstancePath.lineTo(31.497f, 50.325f);
            pathInstancePath.lineTo(51.618f, 30.27f);
            pathInstancePath.lineTo(54.174f, 32.808f);
            pathInstancePath.lineTo(33.909985f, 53.00511f);
            pathInstancePath.cubicTo(32.579105f, 54.33153f, 30.421213f, 54.331642f, 29.090195f, 53.005363f);
            pathInstancePath.lineTo(4.8058605f, 28.804724f);
            pathInstancePath.cubicTo(-1.6629304f, 22.158043f, -1.6016039f, 11.543857f, 4.991237f, 4.973805f);
            pathInstancePath.cubicTo(11.64598f, -1.6579349f, 22.435452f, -1.6579349f, 29.090195f, 4.973805f);
            pathInstancePath.close();
            pathInstancePath.moveTo(56.322712f, 0.48331445f);
            pathInstancePath.cubicTo(56.388638f, 0.5058267f, 56.440414f, 0.5576055f, 56.46293f, 0.62352985f);
            pathInstancePath.lineTo(59.68654f, 10.063461f);
            pathInstancePath.lineTo(69.12647f, 13.287073f);
            pathInstancePath.cubicTo(69.244064f, 13.32723f, 69.30685f, 13.455115f, 69.266685f, 13.572712f);
            pathInstancePath.cubicTo(69.24417f, 13.638636f, 69.1924f, 13.690414f, 69.12647f, 13.712927f);
            pathInstancePath.lineTo(59.68654f, 16.936539f);
            pathInstancePath.lineTo(56.46293f, 26.37647f);
            pathInstancePath.cubicTo(56.42277f, 26.494066f, 56.294884f, 26.556843f, 56.177288f, 26.516685f);
            pathInstancePath.cubicTo(56.111362f, 26.494173f, 56.059586f, 26.442394f, 56.03707f, 26.37647f);
            pathInstancePath.lineTo(52.81346f, 16.936539f);
            pathInstancePath.lineTo(43.37353f, 13.712927f);
            pathInstancePath.cubicTo(43.25593f, 13.67277f, 43.193157f, 13.544885f, 43.233315f, 13.427288f);
            pathInstancePath.cubicTo(43.255825f, 13.361363f, 43.307606f, 13.309586f, 43.37353f, 13.287073f);
            pathInstancePath.lineTo(52.81346f, 10.063461f);
            pathInstancePath.lineTo(56.03707f, 0.62352985f);
            pathInstancePath.cubicTo(56.07723f, 0.50593334f, 56.205116f, 0.4431568f, 56.322712f, 0.48331445f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
