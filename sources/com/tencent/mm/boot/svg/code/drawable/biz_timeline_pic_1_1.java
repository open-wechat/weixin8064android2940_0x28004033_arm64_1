package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class biz_timeline_pic_1_1 extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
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
                paintInstancePaint3.setColor(-1);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 2.0f, 0.0f, 1.0f, 4.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(19.008198f, 0.0f);
                pathInstancePath.cubicTo(19.544695f, 0.0f, 20.0f, 0.481137f, 20.0f, 1.0746496f);
                pathInstancePath.lineTo(20.0f, 14.92535f);
                pathInstancePath.cubicTo(20.0f, 15.521152f, 19.555954f, 16.0f, 19.008198f, 16.0f);
                pathInstancePath.lineTo(0.9918031f, 16.0f);
                pathInstancePath.cubicTo(0.45530558f, 16.0f, 0.0f, 15.518863f, 0.0f, 14.92535f);
                pathInstancePath.lineTo(0.0f, 1.0746496f);
                pathInstancePath.cubicTo(0.0f, 0.47884822f, 0.44404536f, 0.0f, 0.9918031f, 0.0f);
                pathInstancePath.lineTo(19.008198f, 0.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(7.0060563f, 6.940083f);
                pathInstancePath.lineTo(1.199f, 11.635f);
                pathInstancePath.lineTo(1.2f, 14.8f);
                pathInstancePath.lineTo(18.8f, 14.8f);
                pathInstancePath.lineTo(18.8f, 11.993609f);
                pathInstancePath.lineTo(15.426184f, 8.957891f);
                pathInstancePath.lineTo(13.237976f, 10.818708f);
                pathInstancePath.lineTo(14.582438f, 12.0f);
                pathInstancePath.lineTo(12.811167f, 12.0f);
                pathInstancePath.lineTo(7.0060563f, 6.940083f);
                pathInstancePath.close();
                pathInstancePath.moveTo(18.8f, 1.2f);
                pathInstancePath.lineTo(1.2f, 1.2f);
                pathInstancePath.lineTo(1.199f, 10.092f);
                pathInstancePath.lineTo(6.1992455f, 6.0492587f);
                pathInstancePath.cubicTo(6.661799f, 5.675185f, 7.4046254f, 5.693327f, 7.8504953f, 6.0850835f);
                pathInstancePath.lineTo(12.326923f, 10.018227f);
                pathInstancePath.lineTo(14.609102f, 8.0774975f);
                pathInstancePath.cubicTo(15.071318f, 7.6844378f, 15.806723f, 7.6924224f, 16.255432f, 8.095083f);
                pathInstancePath.lineTo(18.799f, 10.408f);
                pathInstancePath.lineTo(18.8f, 1.2f);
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
