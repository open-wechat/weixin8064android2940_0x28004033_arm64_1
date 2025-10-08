package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_favour_on extends c {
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
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(46.964844f, 20.390625f);
            pathInstancePath.lineTo(46.429688f, 28.664062f);
            pathInstancePath.lineTo(58.45703f, 28.664062f);
            pathInstancePath.cubicTo(62.5f, 28.664062f, 65.53516f, 32.820312f, 64.92578f, 36.953125f);
            pathInstancePath.lineTo(64.84375f, 37.398438f);
            pathInstancePath.lineTo(60.558594f, 57.628906f);
            pathInstancePath.cubicTo(59.921875f, 60.60547f, 57.5f, 62.765625f, 54.628906f, 62.976562f);
            pathInstancePath.lineTo(54.171875f, 62.992188f);
            pathInstancePath.lineTo(13.050781f, 62.976562f);
            pathInstancePath.cubicTo(11.394531f, 62.976562f, 10.050781f, 61.632812f, 10.050781f, 59.976562f);
            pathInstancePath.lineTo(10.050781f, 34.234375f);
            pathInstancePath.cubicTo(10.050781f, 32.578125f, 11.394531f, 31.234375f, 13.050781f, 31.234375f);
            pathInstancePath.lineTo(20.375f, 31.234375f);
            pathInstancePath.lineTo(24.160156f, 31.144531f);
            pathInstancePath.lineTo(25.410156f, 31.089844f);
            pathInstancePath.lineTo(25.914062f, 31.046875f);
            pathInstancePath.cubicTo(25.949219f, 31.042969f, 25.976562f, 31.039062f, 26.0f, 31.03125f);
            pathInstancePath.cubicTo(30.066406f, 30.085938f, 33.16797f, 23.8125f, 33.73828f, 18.203125f);
            pathInstancePath.lineTo(33.76953f, 17.722656f);
            pathInstancePath.lineTo(33.835938f, 16.007812f);
            pathInstancePath.lineTo(33.902344f, 15.179688f);
            pathInstancePath.cubicTo(34.121094f, 13.058594f, 34.80078f, 10.5625f, 37.14453f, 9.53125f);
            pathInstancePath.cubicTo(43.304688f, 6.828125f, 47.30078f, 15.035156f, 46.964844f, 20.390625f);
            pathInstancePath.close();
            pathInstancePath.moveTo(38.589844f, 12.828125f);
            pathInstancePath.cubicTo(38.109375f, 13.039062f, 37.746094f, 13.710938f, 37.554688f, 14.96875f);
            pathInstancePath.lineTo(37.492188f, 15.46875f);
            pathInstancePath.lineTo(37.433594f, 16.144531f);
            pathInstancePath.lineTo(37.36328f, 17.957031f);
            pathInstancePath.lineTo(37.320312f, 18.566406f);
            pathInstancePath.cubicTo(36.5625f, 26.023438f, 32.476562f, 33.222656f, 26.816406f, 34.539062f);
            pathInstancePath.lineTo(26.523438f, 34.59375f);
            pathInstancePath.lineTo(25.914062f, 34.660156f);
            pathInstancePath.lineTo(25.367188f, 34.69922f);
            pathInstancePath.lineTo(24.597656f, 34.726562f);
            pathInstancePath.lineTo(24.597656f, 59.382812f);
            pathInstancePath.lineTo(54.04297f, 59.39453f);
            pathInstancePath.lineTo(54.367188f, 59.38672f);
            pathInstancePath.cubicTo(55.51172f, 59.30078f, 56.53125f, 58.472656f, 56.933594f, 57.257812f);
            pathInstancePath.lineTo(57.039062f, 56.882812f);
            pathInstancePath.lineTo(61.30078f, 36.757812f);
            pathInstancePath.lineTo(61.36328f, 36.42578f);
            pathInstancePath.cubicTo(61.660156f, 34.421875f, 60.30078f, 32.503906f, 58.75f, 32.285156f);
            pathInstancePath.lineTo(58.45703f, 32.265625f);
            pathInstancePath.lineTo(42.59375f, 32.265625f);
            pathInstancePath.lineTo(43.371094f, 20.164062f);
            pathInstancePath.cubicTo(43.64453f, 15.820312f, 40.78125f, 11.867188f, 38.589844f, 12.828125f);
            pathInstancePath.close();
            pathInstancePath.moveTo(20.996094f, 34.820312f);
            pathInstancePath.lineTo(20.375f, 34.835938f);
            pathInstancePath.lineTo(13.648438f, 34.83203f);
            pathInstancePath.lineTo(13.648438f, 59.375f);
            pathInstancePath.lineTo(20.996094f, 59.378906f);
            pathInstancePath.close();
            pathInstancePath.moveTo(20.996094f, 34.820312f);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
