package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_playbtn extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(16.0f, 0.0f);
            pathInstancePath.cubicTo(24.836555f, 0.0f, 32.0f, 7.163444f, 32.0f, 16.0f);
            pathInstancePath.cubicTo(32.0f, 24.836555f, 24.836555f, 32.0f, 16.0f, 32.0f);
            pathInstancePath.cubicTo(7.163444f, 32.0f, 0.0f, 24.836555f, 0.0f, 16.0f);
            pathInstancePath.cubicTo(0.0f, 7.163444f, 7.163444f, 0.0f, 16.0f, 0.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(16.0f, 1.0f);
            pathInstancePath.cubicTo(7.7157288f, 1.0f, 1.0f, 7.7157288f, 1.0f, 16.0f);
            pathInstancePath.cubicTo(1.0f, 24.284271f, 7.7157288f, 31.0f, 16.0f, 31.0f);
            pathInstancePath.cubicTo(24.284271f, 31.0f, 31.0f, 24.284271f, 31.0f, 16.0f);
            pathInstancePath.cubicTo(31.0f, 7.7157288f, 24.284271f, 1.0f, 16.0f, 1.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(12.8f, 10.178544f);
            pathInstancePath.cubicTo(12.939221f, 10.178544f, 13.076033f, 10.214876f, 13.196911f, 10.283949f);
            pathInstancePath.lineTo(21.984459f, 15.305406f);
            pathInstancePath.cubicTo(22.368074f, 15.524613f, 22.50135f, 16.013298f, 22.282143f, 16.396912f);
            pathInstancePath.cubicTo(22.211271f, 16.520937f, 22.108484f, 16.623724f, 21.984459f, 16.694595f);
            pathInstancePath.lineTo(13.196911f, 21.716051f);
            pathInstancePath.cubicTo(12.813297f, 21.935259f, 12.324614f, 21.801981f, 12.105406f, 21.418367f);
            pathInstancePath.cubicTo(12.036332f, 21.29749f, 12.0f, 21.160677f, 12.0f, 21.021456f);
            pathInstancePath.lineTo(12.0f, 10.978543f);
            pathInstancePath.cubicTo(12.0f, 10.5367155f, 12.358172f, 10.178544f, 12.8f, 10.178544f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
