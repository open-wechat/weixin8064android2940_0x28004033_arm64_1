package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_notice_icon extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 16;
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
            pathInstancePath.lineTo(16.0f, 0.0f);
            pathInstancePath.lineTo(16.0f, 16.0f);
            pathInstancePath.lineTo(0.0f, 16.0f);
            pathInstancePath.lineTo(0.0f, 0.0f);
            pathInstancePath.close();
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(8.0f, 1.3333334f);
            pathInstancePath2.cubicTo(11.681898f, 1.3333334f, 14.666667f, 4.318102f, 14.666667f, 8.0f);
            pathInstancePath2.cubicTo(14.666667f, 11.681898f, 11.681898f, 14.666667f, 8.0f, 14.666667f);
            pathInstancePath2.cubicTo(4.318102f, 14.666667f, 1.3333334f, 11.681898f, 1.3333334f, 8.0f);
            pathInstancePath2.cubicTo(1.3333334f, 4.318102f, 4.318102f, 1.3333334f, 8.0f, 1.3333334f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(8.0f, 2.3333333f);
            pathInstancePath2.cubicTo(4.8703866f, 2.3333333f, 2.3333333f, 4.8703866f, 2.3333333f, 8.0f);
            pathInstancePath2.cubicTo(2.3333333f, 11.129614f, 4.8703866f, 13.666667f, 8.0f, 13.666667f);
            pathInstancePath2.cubicTo(11.129614f, 13.666667f, 13.666667f, 11.129614f, 13.666667f, 8.0f);
            pathInstancePath2.cubicTo(13.666667f, 4.8703866f, 11.129614f, 2.3333333f, 8.0f, 2.3333333f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-16777216);
            Path pathInstancePath3 = c.instancePath(looper);
            pathInstancePath3.moveTo(8.0f, 4.333333f);
            pathInstancePath3.cubicTo(10.025044f, 4.333333f, 11.666667f, 5.9749556f, 11.666667f, 8.0f);
            pathInstancePath3.cubicTo(11.666667f, 10.025044f, 10.025044f, 11.666667f, 8.0f, 11.666667f);
            pathInstancePath3.cubicTo(5.9749556f, 11.666667f, 4.333333f, 10.025044f, 4.333333f, 8.0f);
            pathInstancePath3.cubicTo(4.333333f, 5.9749556f, 5.9749556f, 4.333333f, 8.0f, 4.333333f);
            pathInstancePath3.close();
            canvas.drawPath(pathInstancePath3, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
