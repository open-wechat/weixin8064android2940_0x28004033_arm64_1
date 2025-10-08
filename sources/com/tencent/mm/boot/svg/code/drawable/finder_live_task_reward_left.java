package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_task_reward_left extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setColor(-26527);
        paintInstancePaint3.setStrokeWidth(2.0f);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(70.0f, 39.0f);
        pathInstancePath.cubicTo(72.2091f, 39.0f, 74.0f, 37.2091f, 74.0f, 35.0f);
        pathInstancePath.cubicTo(74.0f, 32.7909f, 72.2091f, 31.0f, 70.0f, 31.0f);
        pathInstancePath.cubicTo(67.7909f, 31.0f, 66.0f, 32.7909f, 66.0f, 35.0f);
        pathInstancePath.cubicTo(66.0f, 37.2091f, 67.7909f, 39.0f, 70.0f, 39.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-14080);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(74.3554f, 4.0f);
        pathInstancePath2.lineTo(80.0f, 11.0f);
        pathInstancePath2.lineTo(70.0f, 8.03291f);
        pathInstancePath2.lineTo(74.3554f, 4.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint5.setColor(-299695);
        paintInstancePaint5.setStrokeWidth(2.0f);
        paintInstancePaint5.setStrokeCap(Paint.Cap.ROUND);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(20.0f, 17.79f);
        pathInstancePath3.cubicTo(29.2925f, 9.62301f, 33.0981f, 8.82343f, 31.417f, 15.3913f);
        pathInstancePath3.cubicTo(29.7359f, 21.9592f, 32.5969f, 22.7587f, 40.0f, 17.79f);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
