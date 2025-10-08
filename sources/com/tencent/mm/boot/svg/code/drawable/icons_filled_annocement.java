package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_annocement extends c {
    private final int width = 14;
    private final int height = 15;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 14;
        }
        if (i16 == 1) {
            return 15;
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
            paintInstancePaint3.setColor(-855638017);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(2.77301f, 5.74969f);
            pathInstancePath.cubicTo(2.86781f, 5.74969f, 2.96162f, 5.73043f, 3.04875f, 5.69309f);
            pathInstancePath.lineTo(10.4329f, 2.52847f);
            pathInstancePath.cubicTo(10.7408f, 2.3965f, 11.0834f, 2.62238f, 11.0834f, 2.9574f);
            pathInstancePath.lineTo(11.0834f, 12.0512f);
            pathInstancePath.cubicTo(11.0834f, 12.3838f, 10.7453f, 12.6097f, 10.4381f, 12.4824f);
            pathInstancePath.lineTo(3.04534f, 9.41965f);
            pathInstancePath.cubicTo(2.96041f, 9.38446f, 2.86937f, 9.36635f, 2.77743f, 9.36635f);
            pathInstancePath.lineTo(1.86669f, 9.36635f);
            pathInstancePath.cubicTo(1.48009f, 9.36635f, 1.16669f, 9.05295f, 1.16669f, 8.66635f);
            pathInstancePath.lineTo(1.16669f, 6.44969f);
            pathInstancePath.cubicTo(1.16669f, 6.06309f, 1.48009f, 5.74969f, 1.86669f, 5.74969f);
            pathInstancePath.lineTo(2.77301f, 5.74969f);
            pathInstancePath.close();
            pathInstancePath.moveTo(12.7167f, 7.49989f);
            pathInstancePath.cubicTo(12.7167f, 8.07978f, 12.2466f, 8.54989f, 11.6667f, 8.54989f);
            pathInstancePath.lineTo(11.6667f, 6.44997f);
            pathInstancePath.lineTo(11.6535f, 6.44997f);
            pathInstancePath.lineTo(11.6667f, 6.44989f);
            pathInstancePath.cubicTo(12.2466f, 6.44989f, 12.7167f, 6.91999f, 12.7167f, 7.49989f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
