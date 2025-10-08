package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_ringtone extends c {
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
            c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 0.0f);
            pathInstancePath.lineTo(96.0f, 0.0f);
            pathInstancePath.lineTo(96.0f, 96.0f);
            pathInstancePath.lineTo(0.0f, 96.0f);
            pathInstancePath.lineTo(0.0f, 0.0f);
            pathInstancePath.close();
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-6247);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(48.0f, 10.0f);
            pathInstancePath2.cubicTo(50.20914f, 10.0f, 52.0f, 11.790861f, 52.0f, 14.0f);
            pathInstancePath2.cubicTo(52.0f, 16.209139f, 50.20914f, 18.0f, 48.0f, 18.0f);
            pathInstancePath2.cubicTo(31.431458f, 18.0f, 18.0f, 31.431458f, 18.0f, 48.0f);
            pathInstancePath2.cubicTo(18.0f, 64.56854f, 31.431458f, 78.0f, 48.0f, 78.0f);
            pathInstancePath2.cubicTo(64.56854f, 78.0f, 78.0f, 64.56854f, 78.0f, 48.0f);
            pathInstancePath2.cubicTo(78.0f, 45.79086f, 79.79086f, 44.0f, 82.0f, 44.0f);
            pathInstancePath2.cubicTo(84.20914f, 44.0f, 86.0f, 45.79086f, 86.0f, 48.0f);
            pathInstancePath2.cubicTo(86.0f, 68.986824f, 68.986824f, 86.0f, 48.0f, 86.0f);
            pathInstancePath2.cubicTo(27.01318f, 86.0f, 10.0f, 68.986824f, 10.0f, 48.0f);
            pathInstancePath2.cubicTo(10.0f, 27.01318f, 27.01318f, 10.0f, 48.0f, 10.0f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-15616);
            Path pathInstancePath3 = c.instancePath(looper);
            pathInstancePath3.moveTo(48.0f, 24.0f);
            pathInstancePath3.cubicTo(50.20914f, 24.0f, 52.0f, 25.790861f, 52.0f, 28.0f);
            pathInstancePath3.cubicTo(52.0f, 30.209139f, 50.20914f, 32.0f, 48.0f, 32.0f);
            pathInstancePath3.cubicTo(39.163445f, 32.0f, 32.0f, 39.163445f, 32.0f, 48.0f);
            pathInstancePath3.cubicTo(32.0f, 56.836555f, 39.163445f, 64.0f, 48.0f, 64.0f);
            pathInstancePath3.cubicTo(56.836555f, 64.0f, 64.0f, 56.836555f, 64.0f, 48.0f);
            pathInstancePath3.cubicTo(64.0f, 45.79086f, 65.79086f, 44.0f, 68.0f, 44.0f);
            pathInstancePath3.cubicTo(70.20914f, 44.0f, 72.0f, 45.79086f, 72.0f, 48.0f);
            pathInstancePath3.cubicTo(72.0f, 61.254833f, 61.254833f, 72.0f, 48.0f, 72.0f);
            pathInstancePath3.cubicTo(34.745167f, 72.0f, 24.0f, 61.254833f, 24.0f, 48.0f);
            pathInstancePath3.cubicTo(24.0f, 34.745167f, 34.745167f, 24.0f, 48.0f, 24.0f);
            pathInstancePath3.close();
            pathInstancePath3.moveTo(65.10037f, 17.689407f);
            pathInstancePath3.lineTo(65.557724f, 17.784908f);
            pathInstancePath3.lineTo(74.25105f, 20.114279f);
            pathInstancePath3.cubicTo(75.19944f, 20.368399f, 75.80509f, 21.263142f, 75.72719f, 22.208176f);
            pathInstancePath3.lineTo(75.66527f, 22.563768f);
            pathInstancePath3.lineTo(74.11235f, 28.359324f);
            pathInstancePath3.cubicTo(73.85824f, 29.307709f, 72.96349f, 29.913363f, 72.018456f, 29.835459f);
            pathInstancePath3.lineTo(71.662865f, 29.773537f);
            pathInstancePath3.lineTo(63.935455f, 27.702986f);
            pathInstancePath3.lineTo(57.7238f, 50.885204f);
            pathInstancePath3.cubicTo(56.293823f, 56.221947f, 50.86139f, 59.39919f, 45.5005f, 57.96274f);
            pathInstancePath3.cubicTo(40.13961f, 56.5263f, 36.975307f, 51.045563f, 38.405285f, 45.708824f);
            pathInstancePath3.cubicTo(39.83526f, 40.372086f, 45.31599f, 37.207783f, 50.67688f, 38.644226f);
            pathInstancePath3.cubicTo(51.009815f, 38.733437f, 51.33423f, 38.840294f, 51.6498f, 38.963257f);
            pathInstancePath3.cubicTo(54.59986f, 39.75893f, 55.555965f, 39.287758f, 56.12228f, 37.633373f);
            pathInstancePath3.lineTo(60.659763f, 20.60953f);
            pathInstancePath3.lineTo(60.80649f, 20.165907f);
            pathInstancePath3.cubicTo(61.431007f, 18.590582f, 62.98243f, 17.593792f, 64.644844f, 17.648163f);
            pathInstancePath3.lineTo(65.10037f, 17.689407f);
            pathInstancePath3.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
            canvas.drawPath(pathInstancePath3, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
