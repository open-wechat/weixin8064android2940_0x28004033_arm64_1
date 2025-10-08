package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_mini_app_reference extends c {
    private final int width = 96;
    private final int height = 96;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 96;
        }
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
            paintInstancePaint3.setColor(-436207616);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(12.8f, 47.997f);
            pathInstancePath.cubicTo(12.8f, 29.7275f, 27.6104f, 14.9172f, 45.8799f, 14.9172f);
            pathInstancePath.cubicTo(64.1494f, 14.9172f, 78.9597f, 29.7275f, 78.9597f, 47.997f);
            pathInstancePath.lineTo(83.7597f, 47.997f);
            pathInstancePath.cubicTo(83.7597f, 27.0766f, 66.8003f, 10.1172f, 45.8799f, 10.1172f);
            pathInstancePath.cubicTo(24.9594f, 10.1172f, 8.0f, 27.0766f, 8.0f, 47.997f);
            pathInstancePath.cubicTo(8.0f, 68.9175f, 24.9594f, 85.8769f, 45.8799f, 85.8769f);
            pathInstancePath.cubicTo(50.5397f, 85.8769f, 55.0083f, 85.0344f, 59.1379f, 83.4912f);
            pathInstancePath.lineTo(57.4577f, 78.9949f);
            pathInstancePath.cubicTo(53.8574f, 80.3403f, 49.9574f, 81.0769f, 45.8799f, 81.0769f);
            pathInstancePath.cubicTo(27.6104f, 81.0769f, 12.8f, 66.2666f, 12.8f, 47.997f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-436207616);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(55.4784f, 50.2141f);
            pathInstancePath2.lineTo(55.9693f, 50.2089f);
            pathInstancePath2.cubicTo(61.1802f, 49.3026f, 64.972f, 45.2167f, 64.972f, 40.2905f);
            pathInstancePath2.cubicTo(64.972f, 34.7282f, 59.9875f, 30.2594f, 53.8657f, 30.2594f);
            pathInstancePath2.cubicTo(47.7439f, 30.2594f, 42.7594f, 34.7282f, 42.7594f, 40.2905f);
            pathInstancePath2.lineTo(42.7594f, 56.4177f);
            pathInstancePath2.cubicTo(42.7594f, 59.773f, 39.5776f, 62.5138f, 35.5882f, 62.5138f);
            pathInstancePath2.cubicTo(31.5988f, 62.5138f, 28.417f, 59.773f, 28.417f, 56.4177f);
            pathInstancePath2.cubicTo(28.417f, 53.7236f, 30.5147f, 51.36f, 33.5212f, 50.6343f);
            pathInstancePath2.cubicTo(34.5092f, 50.3873f, 35.4458f, 49.6588f, 35.8068f, 48.8164f);
            pathInstancePath2.cubicTo(35.8651f, 48.7013f, 35.9046f, 48.5871f, 35.9247f, 48.4662f);
            pathInstancePath2.cubicTo(35.9405f, 48.3714f, 35.9435f, 48.2954f, 35.943f, 48.1391f);
            pathInstancePath2.cubicTo(35.943f, 47.2408f, 35.184f, 46.6016f, 34.083f, 46.6016f);
            pathInstancePath2.lineTo(33.6529f, 46.6016f);
            pathInstancePath2.cubicTo(28.4444f, 47.3901f, 24.5895f, 51.5442f, 24.5895f, 56.4177f);
            pathInstancePath2.cubicTo(24.5895f, 61.98f, 29.5739f, 66.4488f, 35.6957f, 66.4488f);
            pathInstancePath2.cubicTo(41.8175f, 66.4488f, 46.802f, 61.98f, 46.802f, 56.4177f);
            pathInstancePath2.lineTo(46.802f, 40.2905f);
            pathInstancePath2.cubicTo(46.802f, 36.9352f, 49.9839f, 34.1944f, 53.9732f, 34.1944f);
            pathInstancePath2.cubicTo(57.9626f, 34.1944f, 61.1445f, 36.9352f, 61.1445f, 40.2905f);
            pathInstancePath2.cubicTo(61.1445f, 43.0773f, 59.0631f, 45.4518f, 56.0403f, 46.1815f);
            pathInstancePath2.cubicTo(55.0009f, 46.4124f, 54.135f, 47.1117f, 53.7546f, 47.9993f);
            pathInstancePath2.cubicTo(53.2167f, 49.2095f, 54.0466f, 50.2141f, 55.4784f, 50.2141f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint5.setColor(-436207616);
            Path pathInstancePath3 = c.instancePath(looper);
            pathInstancePath3.moveTo(76.3725f, 66.4209f);
            pathInstancePath3.cubicTo(72.7068f, 64.866f, 68.347f, 64.6546f, 64.8243f, 65.0357f);
            pathInstancePath3.lineTo(73.0934f, 73.3083f);
            pathInstancePath3.lineTo(70.3898f, 76.0119f);
            pathInstancePath3.lineTo(61.4924f, 67.1107f);
            pathInstancePath3.cubicTo(59.5022f, 65.1197f, 59.5022f, 61.8921f, 61.4924f, 59.9011f);
            pathInstancePath3.lineTo(70.3898f, 51.0f);
            pathInstancePath3.lineTo(73.0934f, 53.7036f);
            pathInstancePath3.lineTo(65.677f, 61.1232f);
            pathInstancePath3.cubicTo(69.4347f, 60.8664f, 73.8996f, 61.2184f, 77.8651f, 62.9006f);
            pathInstancePath3.cubicTo(80.626f, 64.0717f, 83.1869f, 65.9076f, 85.049f, 68.6646f);
            pathInstancePath3.cubicTo(86.9141f, 71.4261f, 87.9897f, 74.9811f, 87.9897f, 79.44f);
            pathInstancePath3.lineTo(84.1667f, 79.44f);
            pathInstancePath3.cubicTo(84.1667f, 75.6129f, 83.2513f, 72.8339f, 81.8811f, 70.8051f);
            pathInstancePath3.cubicTo(80.5078f, 68.7719f, 78.5891f, 67.3612f, 76.3725f, 66.4209f);
            pathInstancePath3.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
            canvas.drawPath(pathInstancePath3, paintInstancePaint5);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
