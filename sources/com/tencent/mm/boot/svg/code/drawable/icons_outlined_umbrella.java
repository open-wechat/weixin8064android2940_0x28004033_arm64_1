package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_umbrella extends c {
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
        pathInstancePath.moveTo(36.0f, 33.617188f);
        pathInstancePath.cubicTo(36.89453f, 33.617188f, 37.63672f, 34.26953f, 37.777344f, 35.125f);
        pathInstancePath.lineTo(37.80078f, 35.41797f);
        pathInstancePath.lineTo(37.80078f, 58.460938f);
        pathInstancePath.cubicTo(37.80078f, 62.601562f, 34.570312f, 65.98828f, 30.492188f, 66.24609f);
        pathInstancePath.lineTo(30.0f, 66.25781f);
        pathInstancePath.lineTo(29.363281f, 66.25781f);
        pathInstancePath.cubicTo(25.222656f, 66.25781f, 21.832031f, 63.03125f, 21.578125f, 58.953125f);
        pathInstancePath.lineTo(21.5625f, 58.460938f);
        pathInstancePath.lineTo(21.5625f, 57.722656f);
        pathInstancePath.cubicTo(21.5625f, 56.73047f, 22.371094f, 55.921875f, 23.363281f, 55.921875f);
        pathInstancePath.cubicTo(24.257812f, 55.921875f, 25.0f, 56.578125f, 25.140625f, 57.433594f);
        pathInstancePath.lineTo(25.164062f, 57.722656f);
        pathInstancePath.lineTo(25.164062f, 58.460938f);
        pathInstancePath.cubicTo(25.164062f, 60.64453f, 26.828125f, 62.4375f, 28.960938f, 62.640625f);
        pathInstancePath.lineTo(29.363281f, 62.660156f);
        pathInstancePath.lineTo(30.0f, 62.660156f);
        pathInstancePath.cubicTo(32.183594f, 62.660156f, 33.976562f, 60.992188f, 34.179688f, 58.86328f);
        pathInstancePath.lineTo(34.19922f, 58.460938f);
        pathInstancePath.lineTo(34.19922f, 35.41797f);
        pathInstancePath.cubicTo(34.19922f, 34.42578f, 35.007812f, 33.617188f, 36.0f, 33.617188f);
        pathInstancePath.close();
        pathInstancePath.moveTo(36.0f, 33.617188f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(36.0f, 6.0f);
        pathInstancePath2.cubicTo(36.89453f, 6.0f, 37.63672f, 6.652344f, 37.777344f, 7.507812f);
        pathInstancePath2.lineTo(37.80078f, 7.800781f);
        pathInstancePath2.lineTo(37.80078f, 10.164062f);
        pathInstancePath2.cubicTo(37.80078f, 11.15625f, 36.992188f, 11.964844f, 36.0f, 11.964844f);
        pathInstancePath2.cubicTo(35.10547f, 11.964844f, 34.36328f, 11.3125f, 34.222656f, 10.457031f);
        pathInstancePath2.lineTo(34.19922f, 10.164062f);
        pathInstancePath2.lineTo(34.19922f, 7.800781f);
        pathInstancePath2.cubicTo(34.19922f, 6.804688f, 35.007812f, 6.0f, 36.0f, 6.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(36.0f, 6.0f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(36.0f, 9.0f);
        pathInstancePath3.cubicTo(52.570312f, 9.0f, 66.0f, 22.429688f, 66.0f, 39.0f);
        pathInstancePath3.lineTo(65.99219f, 39.76953f);
        pathInstancePath3.cubicTo(63.13672f, 37.410156f, 59.484375f, 36.0f, 55.5f, 36.0f);
        pathInstancePath3.cubicTo(51.66797f, 36.0f, 48.140625f, 37.304688f, 45.339844f, 39.496094f);
        pathInstancePath3.cubicTo(42.6875f, 37.66797f, 39.46875f, 36.601562f, 36.0f, 36.601562f);
        pathInstancePath3.cubicTo(32.53125f, 36.601562f, 29.3125f, 37.66797f, 26.660156f, 39.5f);
        pathInstancePath3.cubicTo(23.859375f, 37.304688f, 20.332031f, 36.0f, 16.5f, 36.0f);
        pathInstancePath3.cubicTo(12.515625f, 36.0f, 8.859375f, 37.414062f, 6.007812f, 39.765625f);
        pathInstancePath3.lineTo(6.0f, 39.0f);
        pathInstancePath3.cubicTo(6.0f, 22.429688f, 19.429688f, 9.0f, 36.0f, 9.0f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(36.0f, 12.601562f);
        pathInstancePath3.cubicTo(23.503906f, 12.601562f, 13.035156f, 21.285156f, 10.296875f, 32.92578f);
        pathInstancePath3.lineTo(10.1875f, 33.414062f);
        pathInstancePath3.lineTo(10.492188f, 33.3125f);
        pathInstancePath3.cubicTo(12.136719f, 32.80078f, 13.855469f, 32.496094f, 15.617188f, 32.41797f);
        pathInstancePath3.lineTo(16.5f, 32.398438f);
        pathInstancePath3.cubicTo(19.835938f, 32.398438f, 23.046875f, 33.214844f, 25.910156f, 34.734375f);
        pathInstancePath3.lineTo(26.792969f, 35.23047f);
        pathInstancePath3.lineTo(27.011719f, 35.117188f);
        pathInstancePath3.cubicTo(29.492188f, 33.875f, 32.222656f, 33.152344f, 35.054688f, 33.023438f);
        pathInstancePath3.lineTo(36.0f, 33.0f);
        pathInstancePath3.cubicTo(39.16797f, 33.0f, 42.23047f, 33.73828f, 44.98828f, 35.117188f);
        pathInstancePath3.lineTo(45.20703f, 35.23047f);
        pathInstancePath3.lineTo(45.320312f, 35.164062f);
        pathInstancePath3.cubicTo(48.11328f, 33.51953f, 51.285156f, 32.566406f, 54.59375f, 32.421875f);
        pathInstancePath3.lineTo(55.5f, 32.398438f);
        pathInstancePath3.cubicTo(57.566406f, 32.398438f, 59.589844f, 32.714844f, 61.507812f, 33.316406f);
        pathInstancePath3.lineTo(61.804688f, 33.414062f);
        pathInstancePath3.lineTo(61.703125f, 32.945312f);
        pathInstancePath3.cubicTo(59.023438f, 21.527344f, 48.929688f, 12.964844f, 36.777344f, 12.609375f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(36.0f, 12.601562f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
