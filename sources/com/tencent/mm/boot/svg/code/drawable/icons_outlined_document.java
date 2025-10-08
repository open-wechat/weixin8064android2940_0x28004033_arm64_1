package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_document extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setStrokeWidth(1.0f);
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint5.setColor(-16777216);
        paintInstancePaint5.setStrokeWidth(1.5f);
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint4, looper);
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint5, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(41.993713f, 6.0f);
        pathInstancePath.lineTo(60.0f, 24.0f);
        pathInstancePath.lineTo(60.0f, 63.004063f);
        pathInstancePath.cubicTo(60.0f, 64.66269f, 58.662483f, 66.0f, 57.012573f, 66.0f);
        pathInstancePath.lineTo(17.987425f, 66.0f);
        pathInstancePath.cubicTo(16.34676f, 66.0f, 15.0f, 64.658676f, 15.0f, 63.004063f);
        pathInstancePath.lineTo(15.0f, 8.995937f);
        pathInstancePath.cubicTo(15.0f, 7.33731f, 16.337517f, 6.0f, 17.987425f, 6.0f);
        pathInstancePath.lineTo(41.993713f, 6.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(37.199f, 9.6f);
        pathInstancePath.lineTo(18.6f, 9.6f);
        pathInstancePath.lineTo(18.6f, 62.4f);
        pathInstancePath.lineTo(56.4f, 62.4f);
        pathInstancePath.lineTo(56.4f, 28.799f);
        pathInstancePath.lineTo(42.0f, 28.8f);
        pathInstancePath.cubicTo(39.349033f, 28.8f, 37.2f, 26.650967f, 37.2f, 24.0f);
        pathInstancePath.lineTo(37.199f, 9.6f);
        pathInstancePath.close();
        pathInstancePath.moveTo(56.109f, 25.2f);
        pathInstancePath.lineTo(40.799f, 9.897f);
        pathInstancePath.lineTo(40.8f, 24.0f);
        pathInstancePath.cubicTo(40.8f, 24.662743f, 41.337257f, 25.2f, 42.0f, 25.2f);
        pathInstancePath.lineTo(56.109f, 25.2f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint6);
        canvas.drawPath(pathInstancePath, paintInstancePaint7);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
