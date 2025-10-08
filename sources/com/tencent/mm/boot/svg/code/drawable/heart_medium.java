package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class heart_medium extends c {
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
                c.instanceMatrix(looper);
                c.instanceMatrixArray(looper);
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
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(11.2905f, 6.26427f);
                pathInstancePath.lineTo(11.6766f, 6.64144f);
                pathInstancePath.lineTo(11.9976f, 6.94635f);
                pathInstancePath.lineTo(12.4599f, 6.50502f);
                pathInstancePath.lineTo(12.7047f, 6.26427f);
                pathInstancePath.cubicTo(14.6573f, 4.31165f, 17.8231f, 4.31165f, 19.7758f, 6.26427f);
                pathInstancePath.cubicTo(21.7102f, 8.19873f, 21.7282f, 11.3239f, 19.8297f, 13.2805f);
                pathInstancePath.lineTo(12.7046f, 20.4064f);
                pathInstancePath.cubicTo(12.3442f, 20.7669f, 11.777f, 20.7947f, 11.3847f, 20.4897f);
                pathInstancePath.lineTo(11.2905f, 20.4064f);
                pathInstancePath.lineTo(4.16501f, 13.2809f);
                pathInstancePath.cubicTo(2.26695f, 11.3239f, 2.28494f, 8.19873f, 4.2194f, 6.26427f);
                pathInstancePath.cubicTo(6.17202f, 4.31165f, 9.33785f, 4.31165f, 11.2905f, 6.26427f);
                pathInstancePath.close();
                pathInstancePath.moveTo(10.2298f, 7.32493f);
                pathInstancePath.cubicTo(8.86297f, 5.9581f, 6.6469f, 5.9581f, 5.28006f, 7.32493f);
                pathInstancePath.cubicTo(3.97578f, 8.62921f, 3.91468f, 10.7102f, 5.08999f, 12.072f);
                pathInstancePath.lineTo(5.22567f, 12.2203f);
                pathInstancePath.lineTo(11.9949f, 18.9938f);
                pathInstancePath.lineTo(18.7532f, 12.236f);
                pathInstancePath.cubicTo(20.0357f, 10.9142f, 20.0671f, 8.83275f, 18.8549f, 7.47297f);
                pathInstancePath.lineTo(18.7151f, 7.32493f);
                pathInstancePath.cubicTo(17.3971f, 6.00691f, 15.2894f, 5.95984f, 13.9071f, 7.19153f);
                pathInstancePath.lineTo(13.7566f, 7.33364f);
                pathInstancePath.lineTo(13.4956f, 7.59007f);
                pathInstancePath.lineTo(12.0f, 9.0177f);
                pathInstancePath.lineTo(10.6286f, 7.71454f);
                pathInstancePath.lineTo(10.2298f, 7.32493f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
