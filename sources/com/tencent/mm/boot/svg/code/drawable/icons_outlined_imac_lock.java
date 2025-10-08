package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_imac_lock extends c {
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
        pathInstancePath.moveTo(69.015625f, 45.0f);
        pathInstancePath.cubicTo(70.66406f, 45.0f, 72.0f, 46.339844f, 72.0f, 47.98828f);
        pathInstancePath.lineTo(72.0f, 64.51172f);
        pathInstancePath.cubicTo(72.0f, 66.16406f, 70.63281f, 67.5f, 69.015625f, 67.5f);
        pathInstancePath.lineTo(44.984375f, 67.5f);
        pathInstancePath.cubicTo(43.335938f, 67.5f, 42.0f, 66.16016f, 42.0f, 64.51172f);
        pathInstancePath.lineTo(42.0f, 64.5f);
        pathInstancePath.lineTo(26.089844f, 64.5f);
        pathInstancePath.cubicTo(25.925781f, 64.5f, 25.765625f, 64.47266f, 25.609375f, 64.421875f);
        pathInstancePath.cubicTo(24.824219f, 64.15625f, 24.402344f, 63.304688f, 24.667969f, 62.51953f);
        pathInstancePath.lineTo(26.535156f, 57.0f);
        pathInstancePath.lineTo(9.0f, 57.0f);
        pathInstancePath.cubicTo(7.34375f, 57.0f, 6.0f, 55.65625f, 6.0f, 54.0f);
        pathInstancePath.lineTo(6.0f, 15.0f);
        pathInstancePath.cubicTo(6.0f, 13.34375f, 7.34375f, 12.0f, 9.0f, 12.0f);
        pathInstancePath.lineTo(63.0f, 12.0f);
        pathInstancePath.cubicTo(64.65625f, 12.0f, 66.0f, 13.34375f, 66.0f, 15.0f);
        pathInstancePath.lineTo(66.0f, 45.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(68.39844f, 48.601562f);
        pathInstancePath.lineTo(66.0f, 48.597656f);
        pathInstancePath.lineTo(66.0f, 48.601562f);
        pathInstancePath.lineTo(45.597656f, 48.601562f);
        pathInstancePath.lineTo(45.601562f, 63.898438f);
        pathInstancePath.lineTo(68.39844f, 63.898438f);
        pathInstancePath.close();
        pathInstancePath.moveTo(42.0f, 56.996094f);
        pathInstancePath.lineTo(30.332031f, 57.0f);
        pathInstancePath.lineTo(29.015625f, 60.898438f);
        pathInstancePath.lineTo(42.0f, 60.898438f);
        pathInstancePath.close();
        pathInstancePath.moveTo(42.0f, 48.601562f);
        pathInstancePath.lineTo(9.597656f, 48.601562f);
        pathInstancePath.lineTo(9.601562f, 53.398438f);
        pathInstancePath.lineTo(42.0f, 53.398438f);
        pathInstancePath.close();
        pathInstancePath.moveTo(62.398438f, 15.601562f);
        pathInstancePath.lineTo(9.601562f, 15.601562f);
        pathInstancePath.lineTo(9.597656f, 45.0f);
        pathInstancePath.lineTo(48.0f, 45.0f);
        pathInstancePath.lineTo(48.0f, 44.101562f);
        pathInstancePath.cubicTo(48.0f, 38.796875f, 52.03125f, 34.5f, 57.0f, 34.5f);
        pathInstancePath.cubicTo(59.027344f, 34.5f, 60.89453f, 35.214844f, 62.398438f, 36.41797f);
        pathInstancePath.close();
        pathInstancePath.moveTo(57.0f, 38.101562f);
        pathInstancePath.cubicTo(54.070312f, 38.101562f, 51.601562f, 40.734375f, 51.601562f, 44.101562f);
        pathInstancePath.lineTo(51.601562f, 45.0f);
        pathInstancePath.lineTo(62.398438f, 45.0f);
        pathInstancePath.lineTo(62.398438f, 44.101562f);
        pathInstancePath.cubicTo(62.398438f, 40.734375f, 59.929688f, 38.101562f, 57.0f, 38.101562f);
        pathInstancePath.close();
        pathInstancePath.moveTo(57.0f, 38.101562f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
