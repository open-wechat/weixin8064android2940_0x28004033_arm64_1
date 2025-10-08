package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class state_icon_main extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
        }
        if (i16 != 2) {
            return 0;
        }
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
        pathInstancePath.moveTo(10.019531f, 21.0f);
        pathInstancePath.cubicTo(18.304688f, 6.652344f, 36.652344f, 1.734375f, 51.0f, 10.019531f);
        pathInstancePath.lineTo(51.29297f, 10.210938f);
        pathInstancePath.cubicTo(52.5f, 11.109375f, 52.867188f, 12.785156f, 52.097656f, 14.117188f);
        pathInstancePath.cubicTo(51.328125f, 15.449219f, 49.691406f, 15.96875f, 48.3125f, 15.371094f);
        pathInstancePath.lineTo(48.0f, 15.214844f);
        pathInstancePath.cubicTo(36.51953f, 8.589844f, 21.84375f, 12.519531f, 15.214844f, 24.0f);
        pathInstancePath.cubicTo(10.773438f, 31.691406f, 11.074219f, 40.820312f, 15.210938f, 48.0f);
        pathInstancePath.lineTo(15.214844f, 48.0f);
        pathInstancePath.cubicTo(15.832031f, 49.066406f, 16.515625f, 50.066406f, 17.261719f, 51.0f);
        pathInstancePath.cubicTo(17.324219f, 51.085938f, 17.390625f, 51.16797f, 17.460938f, 51.25f);
        pathInstancePath.lineTo(17.261719f, 51.0f);
        pathInstancePath.cubicTo(17.597656f, 51.421875f, 17.949219f, 51.83203f, 18.3125f, 52.226562f);
        pathInstancePath.cubicTo(18.378906f, 52.304688f, 18.449219f, 52.378906f, 18.519531f, 52.453125f);
        pathInstancePath.lineTo(18.3125f, 52.226562f);
        pathInstancePath.cubicTo(18.417969f, 52.347656f, 18.53125f, 52.464844f, 18.640625f, 52.58203f);
        pathInstancePath.lineTo(18.519531f, 52.453125f);
        pathInstancePath.cubicTo(20.085938f, 54.117188f, 21.917969f, 55.58203f, 24.0f, 56.785156f);
        pathInstancePath.lineTo(24.324219f, 56.972656f);
        pathInstancePath.cubicTo(31.453125f, 60.933594f, 40.42578f, 61.160156f, 48.0f, 56.785156f);
        pathInstancePath.cubicTo(59.48047f, 50.15625f, 63.410156f, 35.48047f, 56.785156f, 24.0f);
        pathInstancePath.lineTo(56.628906f, 23.6875f);
        pathInstancePath.cubicTo(56.03125f, 22.308594f, 56.55078f, 20.671875f, 57.882812f, 19.902344f);
        pathInstancePath.cubicTo(59.214844f, 19.132812f, 60.890625f, 19.5f, 61.789062f, 20.707031f);
        pathInstancePath.lineTo(61.98047f, 21.0f);
        pathInstancePath.cubicTo(70.265625f, 35.347656f, 65.34766f, 53.695312f, 51.0f, 61.98047f);
        pathInstancePath.cubicTo(39.085938f, 68.859375f, 24.410156f, 66.63672f, 15.035156f, 57.46875f);
        pathInstancePath.cubicTo(14.964844f, 57.402344f, 14.898438f, 57.335938f, 14.832031f, 57.26953f);
        pathInstancePath.cubicTo(14.714844f, 57.152344f, 14.597656f, 57.03125f, 14.476562f, 56.910156f);
        pathInstancePath.cubicTo(5.355469f, 47.53125f, 3.152344f, 32.890625f, 10.019531f, 21.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(10.019531f, 21.0f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
