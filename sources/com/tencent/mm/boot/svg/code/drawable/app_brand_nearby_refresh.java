package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_brand_nearby_refresh extends c {
    private final int width = 63;
    private final int height = 63;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 63;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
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
                paintInstancePaint3.setColor(-11048043);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -131.0f, 0.0f, 1.0f, -206.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(161.0f, 261.92117f);
                pathInstancePath.cubicTo(148.12799f, 260.90228f, 138.0f, 250.13391f, 138.0f, 237.0f);
                pathInstancePath.cubicTo(138.0f, 230.57487f, 140.42381f, 224.71585f, 144.40697f, 220.28743f);
                pathInstancePath.lineTo(148.24004f, 223.50375f);
                pathInstancePath.cubicTo(144.98555f, 227.06102f, 143.0f, 231.79863f, 143.0f, 237.0f);
                pathInstancePath.cubicTo(143.0f, 247.27452f, 150.74763f, 255.7395f, 160.71942f, 256.8714f);
                pathInstancePath.lineTo(161.0f, 257.10684f);
                pathInstancePath.lineTo(161.0f, 253.35852f);
                pathInstancePath.cubicTo(161.0f, 253.00606f, 161.22818f, 252.89862f, 161.50964f, 253.09564f);
                pathInstancePath.lineTo(170.49036f, 259.38214f);
                pathInstancePath.cubicTo(170.77235f, 259.57953f, 170.77182f, 259.89862f, 170.49036f, 260.09564f);
                pathInstancePath.lineTo(161.50964f, 266.38214f);
                pathInstancePath.cubicTo(161.22765f, 266.57953f, 161.0f, 266.4615f, 161.0f, 266.11926f);
                pathInstancePath.lineTo(161.0f, 261.92117f);
                pathInstancePath.close();
                pathInstancePath.moveTo(161.0f, 212.07884f);
                pathInstancePath.cubicTo(161.65979f, 212.02661f, 162.32678f, 212.0f, 163.0f, 212.0f);
                pathInstancePath.cubicTo(176.80711f, 212.0f, 188.0f, 223.19289f, 188.0f, 237.0f);
                pathInstancePath.cubicTo(188.0f, 244.6545f, 184.55992f, 251.50551f, 179.14146f, 256.09134f);
                pathInstancePath.lineTo(175.24045f, 252.81801f);
                pathInstancePath.cubicTo(179.96123f, 249.15959f, 183.0f, 243.43468f, 183.0f, 237.0f);
                pathInstancePath.cubicTo(183.0f, 225.9543f, 174.0457f, 217.0f, 163.0f, 217.0f);
                pathInstancePath.cubicTo(162.325f, 217.0f, 161.6578f, 217.03343f, 161.0f, 217.09875f);
                pathInstancePath.lineTo(161.0f, 221.11926f);
                pathInstancePath.cubicTo(161.0f, 221.47173f, 160.77182f, 221.57916f, 160.49036f, 221.38214f);
                pathInstancePath.lineTo(151.50964f, 215.09564f);
                pathInstancePath.cubicTo(151.22765f, 214.89825f, 151.22818f, 214.57916f, 151.50964f, 214.38214f);
                pathInstancePath.lineTo(160.49036f, 208.09564f);
                pathInstancePath.cubicTo(160.77235f, 207.89825f, 161.0f, 208.01631f, 161.0f, 208.35852f);
                pathInstancePath.lineTo(161.0f, 212.07884f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
