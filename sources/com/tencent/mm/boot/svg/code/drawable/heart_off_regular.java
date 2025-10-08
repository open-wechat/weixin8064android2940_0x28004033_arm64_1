package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class heart_off_regular extends c {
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
                pathInstancePath.moveTo(4.21956f, 6.26445f);
                pathInstancePath.cubicTo(5.99981f, 4.48421f, 8.81903f, 4.31097f, 10.7979f, 5.83179f);
                pathInstancePath.lineTo(10.987f, 5.98231f);
                pathInstancePath.cubicTo(11.0143f, 6.00516f, 11.0394f, 6.02696f, 11.0625f, 6.04782f);
                pathInstancePath.lineTo(11.1253f, 6.10767f);
                pathInstancePath.lineTo(10.2711f, 6.95048f);
                pathInstancePath.lineTo(10.1744f, 6.86796f);
                pathInstancePath.lineTo(10.0666f, 6.78325f);
                pathInstancePath.cubicTo(8.56404f, 5.62846f, 6.42093f, 5.76015f, 5.06809f, 7.11298f);
                pathInstancePath.cubicTo(3.70393f, 8.47715f, 3.58626f, 10.6368f, 4.74133f, 12.1193f);
                pathInstancePath.lineTo(4.87491f, 12.2811f);
                pathInstancePath.lineTo(5.01375f, 12.4327f);
                pathInstancePath.lineTo(11.997f, 19.417f);
                pathInstancePath.lineTo(18.9687f, 12.4451f);
                pathInstancePath.cubicTo(20.3635f, 11.0076f, 20.3949f, 8.74377f, 19.0741f, 7.26801f);
                pathInstancePath.lineTo(18.9274f, 7.11298f);
                pathInstancePath.cubicTo(17.5473f, 5.73288f, 15.3598f, 5.63174f, 13.871f, 6.82788f);
                pathInstancePath.lineTo(13.7085f, 6.96612f);
                pathInstancePath.lineTo(13.5463f, 7.12003f);
                pathInstancePath.lineTo(13.2886f, 7.37324f);
                pathInstancePath.lineTo(12.4215f, 8.20083f);
                pathInstancePath.lineTo(11.755f, 8.86199f);
                pathInstancePath.lineTo(13.6788f, 11.0525f);
                pathInstancePath.cubicTo(13.9083f, 11.314f, 13.9079f, 11.6984f, 13.6938f, 11.9585f);
                pathInstancePath.lineTo(13.6145f, 12.0403f);
                pathInstancePath.lineTo(11.785f, 13.568f);
                pathInstancePath.lineTo(12.7748f, 16.15f);
                pathInstancePath.lineTo(11.6543f, 16.5794f);
                pathInstancePath.lineTo(10.5369f, 13.6639f);
                pathInstancePath.cubicTo(10.4433f, 13.4195f, 10.4946f, 13.1465f, 10.6628f, 12.9536f);
                pathInstancePath.lineTo(10.7419f, 12.8761f);
                pathInstancePath.lineTo(12.438f, 11.459f);
                pathInstancePath.lineTo(10.5439f, 9.30001f);
                pathInstancePath.cubicTo(10.3243f, 9.04981f, 10.314f, 8.68471f, 10.5054f, 8.42419f);
                pathInstancePath.lineTo(10.5767f, 8.34153f);
                pathInstancePath.lineTo(11.5844f, 7.34106f);
                pathInstancePath.lineTo(12.4537f, 6.5114f);
                pathInstancePath.lineTo(12.7125f, 6.25703f);
                pathInstancePath.lineTo(12.8939f, 6.08514f);
                pathInstancePath.cubicTo(14.8672f, 4.30776f, 17.8926f, 4.38111f, 19.7759f, 6.26445f);
                pathInstancePath.cubicTo(21.6491f, 8.1376f, 21.7279f, 11.133f, 19.9917f, 13.1053f);
                pathInstancePath.lineTo(19.8236f, 13.2871f);
                pathInstancePath.lineTo(12.6577f, 20.4489f);
                pathInstancePath.lineTo(12.5401f, 20.5396f);
                pathInstancePath.cubicTo(12.2207f, 20.7459f, 11.8127f, 20.7522f, 11.4637f, 20.5394f);
                pathInstancePath.lineTo(11.3498f, 20.4604f);
                pathInstancePath.lineTo(11.2636f, 20.3812f);
                pathInstancePath.lineTo(4.14803f, 13.2633f);
                pathInstancePath.lineTo(3.98167f, 13.0823f);
                pathInstancePath.cubicTo(2.26048f, 11.1123f, 2.35802f, 8.126f, 4.21956f, 6.26445f);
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
