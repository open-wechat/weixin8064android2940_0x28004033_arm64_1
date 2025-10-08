package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_more2 extends c {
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(36.0f, 66.0f);
            pathInstancePath.cubicTo(19.431458f, 66.0f, 6.0f, 52.568542f, 6.0f, 36.0f);
            pathInstancePath.cubicTo(6.0f, 19.431458f, 19.431458f, 6.0f, 36.0f, 6.0f);
            pathInstancePath.cubicTo(52.568542f, 6.0f, 66.0f, 19.431458f, 66.0f, 36.0f);
            pathInstancePath.cubicTo(66.0f, 52.568542f, 52.568542f, 66.0f, 36.0f, 66.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(36.0f, 40.5f);
            pathInstancePath.cubicTo(38.485283f, 40.5f, 40.5f, 38.485283f, 40.5f, 36.0f);
            pathInstancePath.cubicTo(40.5f, 33.514717f, 38.485283f, 31.5f, 36.0f, 31.5f);
            pathInstancePath.cubicTo(33.514717f, 31.5f, 31.5f, 33.514717f, 31.5f, 36.0f);
            pathInstancePath.cubicTo(31.5f, 38.485283f, 33.514717f, 40.5f, 36.0f, 40.5f);
            pathInstancePath.close();
            pathInstancePath.moveTo(49.5f, 40.5f);
            pathInstancePath.cubicTo(51.985283f, 40.5f, 54.0f, 38.485283f, 54.0f, 36.0f);
            pathInstancePath.cubicTo(54.0f, 33.514717f, 51.985283f, 31.5f, 49.5f, 31.5f);
            pathInstancePath.cubicTo(47.014717f, 31.5f, 45.0f, 33.514717f, 45.0f, 36.0f);
            pathInstancePath.cubicTo(45.0f, 38.485283f, 47.014717f, 40.5f, 49.5f, 40.5f);
            pathInstancePath.close();
            pathInstancePath.moveTo(22.5f, 40.5f);
            pathInstancePath.cubicTo(24.985281f, 40.5f, 27.0f, 38.485283f, 27.0f, 36.0f);
            pathInstancePath.cubicTo(27.0f, 33.514717f, 24.985281f, 31.5f, 22.5f, 31.5f);
            pathInstancePath.cubicTo(20.014719f, 31.5f, 18.0f, 33.514717f, 18.0f, 36.0f);
            pathInstancePath.cubicTo(18.0f, 38.485283f, 20.014719f, 40.5f, 22.5f, 40.5f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
