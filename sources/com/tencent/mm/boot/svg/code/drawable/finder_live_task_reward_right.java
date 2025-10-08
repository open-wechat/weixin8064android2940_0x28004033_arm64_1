package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_task_reward_right extends c {
    private final int width = 80;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 80;
        }
        if (i16 == 1) {
            return 48;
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
            paintInstancePaint3.setColor(-31579);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(18.3963f, 43.7118f);
            pathInstancePath.lineTo(20.4102f, 37.2642f);
            pathInstancePath.lineTo(11.6738f, 39.5469f);
            pathInstancePath.lineTo(18.3963f, 43.7118f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint2, looper);
            paintInstancePaint4.setColor(-27543);
            paintInstancePaint4.setStrokeWidth(2.0f);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(60.0f, 27.0f);
            pathInstancePath2.cubicTo(62.2091f, 27.0f, 64.0f, 25.2091f, 64.0f, 23.0f);
            pathInstancePath2.cubicTo(64.0f, 20.7909f, 62.2091f, 19.0f, 60.0f, 19.0f);
            pathInstancePath2.cubicTo(57.7909f, 19.0f, 56.0f, 20.7909f, 56.0f, 23.0f);
            pathInstancePath2.cubicTo(56.0f, 25.2091f, 57.7909f, 27.0f, 60.0f, 27.0f);
            pathInstancePath2.close();
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint2, looper);
            paintInstancePaint5.setColor(-15616);
            paintInstancePaint5.setStrokeWidth(2.0f);
            paintInstancePaint5.setStrokeCap(Paint.Cap.ROUND);
            Path pathInstancePath3 = c.instancePath(looper);
            pathInstancePath3.moveTo(13.3107f, 3.0f);
            pathInstancePath3.cubicTo(12.1615f, 10.2562f, 14.2004f, 12.3245f, 19.4273f, 9.20509f);
            pathInstancePath3.cubicTo(24.6542f, 6.08565f, 26.2042f, 9.01728f, 24.0773f, 18.0f);
            canvas.drawPath(pathInstancePath3, paintInstancePaint5);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
