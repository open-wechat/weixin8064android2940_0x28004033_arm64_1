package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_listen extends c {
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
                pathInstancePath.moveTo(16.2634f, 3.61809f);
                pathInstancePath.cubicTo(13.9474f, 3.21009f, 11.5204f, 4.25609f, 10.2764f, 6.41109f);
                pathInstancePath.cubicTo(8.68642f, 9.16509f, 9.62943f, 12.6871f, 12.3834f, 14.2771f);
                pathInstancePath.cubicTo(12.7234f, 14.4731f, 13.0754f, 14.6301f, 13.4334f, 14.7501f);
                pathInstancePath.lineTo(11.0674f, 18.8491f);
                pathInstancePath.cubicTo(10.4304f, 19.9521f, 10.8084f, 21.3621f, 11.9114f, 21.9991f);
                pathInstancePath.cubicTo(12.1514f, 22.1371f, 12.4064f, 22.2281f, 12.6644f, 22.2731f);
                pathInstancePath.cubicTo(13.5914f, 22.4371f, 14.5634f, 22.0181f, 15.0614f, 21.1551f);
                pathInstancePath.lineTo(20.2494f, 12.1691f);
                pathInstancePath.cubicTo(21.8394f, 9.41509f, 20.8964f, 5.89409f, 18.1414f, 4.30309f);
                pathInstancePath.cubicTo(17.5424f, 3.95809f, 16.9074f, 3.73209f, 16.2634f, 3.61809f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.8246f, 10.2423f);
                pathInstancePath.cubicTo(12.7311f, 10.226f, 12.6403f, 10.1935f, 12.5536f, 10.1433f);
                pathInstancePath.cubicTo(12.1565f, 9.91431f, 12.021f, 9.40746f, 12.25f, 9.00902f);
                pathInstancePath.lineTo(13.4508f, 6.93009f);
                pathInstancePath.cubicTo(13.6798f, 6.53165f, 14.1866f, 6.39477f, 14.5851f, 6.62652f);
                pathInstancePath.cubicTo(14.9822f, 6.8542f, 15.1177f, 7.36241f, 14.8887f, 7.75949f);
                pathInstancePath.lineTo(13.6879f, 9.83977f);
                pathInstancePath.cubicTo(13.5077f, 10.1501f, 13.158f, 10.3006f, 12.8246f, 10.2423f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-16777216);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(7.25981f, 8.1798f);
                pathInstancePath2.cubicTo(7.59101f, 6.30179f, 8.45382f, 4.65298f, 9.65742f, 3.34257f);
                pathInstancePath2.lineTo(8.59302f, 2.36816f);
                pathInstancePath2.cubicTo(7.21181f, 3.87297f, 6.22301f, 5.76899f, 5.84141f, 7.9302f);
                pathInstancePath2.cubicTo(5.69861f, 8.74261f, 5.65421f, 9.54901f, 5.68901f, 10.341f);
                pathInstancePath2.lineTo(7.12781f, 10.2786f);
                pathInstancePath2.cubicTo(7.09781f, 9.58861f, 7.13501f, 8.88661f, 7.25981f, 8.1798f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint5.setColor(-16777216);
                Path pathInstancePath3 = c.instancePath(looper);
                pathInstancePath3.moveTo(4.2248f, 7.74234f);
                pathInstancePath3.cubicTo(4.67962f, 5.16111f, 5.86526f, 2.89429f, 7.52012f, 1.09426f);
                pathInstancePath3.lineTo(6.45448f, 0.118652f);
                pathInstancePath3.cubicTo(4.62321f, 2.11428f, 3.31157f, 4.62831f, 2.80635f, 7.49274f);
                pathInstancePath3.cubicTo(2.61674f, 8.57035f, 2.55794f, 9.63837f, 2.60354f, 10.6884f);
                pathInstancePath3.lineTo(4.04359f, 10.626f);
                pathInstancePath3.cubicTo(4.00159f, 9.67797f, 4.05319f, 8.71436f, 4.2248f, 7.74234f);
                pathInstancePath3.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
                canvas.drawPath(pathInstancePath3, paintInstancePaint5);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
