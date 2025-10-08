package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_icon_live extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
            pathInstancePath.lineTo(72.0f, 0.0f);
            pathInstancePath.lineTo(72.0f, 72.0f);
            pathInstancePath.lineTo(0.0f, 72.0f);
            pathInstancePath.lineTo(0.0f, 0.0f);
            pathInstancePath.close();
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(36.0f, 6.0f);
            pathInstancePath2.cubicTo(52.568542f, 6.0f, 66.0f, 19.431458f, 66.0f, 36.0f);
            pathInstancePath2.cubicTo(66.0f, 52.568542f, 52.568542f, 66.0f, 36.0f, 66.0f);
            pathInstancePath2.cubicTo(19.431458f, 66.0f, 6.0f, 52.568542f, 6.0f, 36.0f);
            pathInstancePath2.cubicTo(6.0f, 19.431458f, 19.431458f, 6.0f, 36.0f, 6.0f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(36.0f, 10.5f);
            pathInstancePath2.cubicTo(21.916739f, 10.5f, 10.5f, 21.916739f, 10.5f, 36.0f);
            pathInstancePath2.cubicTo(10.5f, 50.08326f, 21.916739f, 61.5f, 36.0f, 61.5f);
            pathInstancePath2.cubicTo(50.08326f, 61.5f, 61.5f, 50.08326f, 61.5f, 36.0f);
            pathInstancePath2.cubicTo(61.5f, 21.916739f, 50.08326f, 10.5f, 36.0f, 10.5f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-16777216);
            Path pathInstancePath3 = c.instancePath(looper);
            pathInstancePath3.moveTo(36.0f, 19.5f);
            pathInstancePath3.cubicTo(45.112698f, 19.5f, 52.5f, 26.887302f, 52.5f, 36.0f);
            pathInstancePath3.cubicTo(52.5f, 45.112698f, 45.112698f, 52.5f, 36.0f, 52.5f);
            pathInstancePath3.cubicTo(26.887302f, 52.5f, 19.5f, 45.112698f, 19.5f, 36.0f);
            pathInstancePath3.cubicTo(19.5f, 26.887302f, 26.887302f, 19.5f, 36.0f, 19.5f);
            pathInstancePath3.close();
            canvas.drawPath(pathInstancePath3, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
