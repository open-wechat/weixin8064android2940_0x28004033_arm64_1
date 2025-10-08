package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class recharge_card extends c {
    private final int width = 46;
    private final int height = 36;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 46;
        }
        if (i16 == 1) {
            return 36;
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
            paintInstancePaint3.setColor(-9205837);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(9.0f, 12.0f);
            pathInstancePath.lineTo(36.0f, 12.0f);
            pathInstancePath.lineTo(36.0f, 17.0f);
            pathInstancePath.lineTo(9.0f, 17.0f);
            pathInstancePath.lineTo(9.0f, 12.0f);
            pathInstancePath.lineTo(9.0f, 12.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(0.0f, 3.0074198f);
            pathInstancePath2.cubicTo(0.0f, 1.3464677f, 1.3517805f, 0.0f, 3.0004442f, 0.0f);
            pathInstancePath2.lineTo(42.999557f, 0.0f);
            pathInstancePath2.cubicTo(44.656654f, 0.0f, 46.0f, 1.3455393f, 46.0f, 3.0074198f);
            pathInstancePath2.lineTo(46.0f, 32.99258f);
            pathInstancePath2.cubicTo(46.0f, 34.653534f, 44.64822f, 36.0f, 42.999557f, 36.0f);
            pathInstancePath2.lineTo(3.0004442f, 36.0f);
            pathInstancePath2.cubicTo(1.3433446f, 36.0f, 0.0f, 34.65446f, 0.0f, 32.99258f);
            pathInstancePath2.lineTo(0.0f, 3.0074198f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(3.0666666f, 3.0f);
            pathInstancePath2.lineTo(43.0f, 3.0f);
            pathInstancePath2.lineTo(43.0f, 33.0f);
            pathInstancePath2.lineTo(3.0666666f, 33.0f);
            pathInstancePath2.lineTo(3.0666666f, 3.0f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(9.2f, 12.0f);
            pathInstancePath2.lineTo(37.0f, 12.0f);
            pathInstancePath2.lineTo(37.0f, 17.0f);
            pathInstancePath2.lineTo(9.2f, 17.0f);
            pathInstancePath2.lineTo(9.2f, 12.0f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
            canvas.drawPath(pathInstancePath2, paintInstancePaint5);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
