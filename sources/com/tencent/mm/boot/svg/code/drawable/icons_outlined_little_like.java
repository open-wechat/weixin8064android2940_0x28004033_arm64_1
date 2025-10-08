package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_little_like extends c {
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
            pathInstancePath.moveTo(34.819805f, 19.393398f);
            pathInstancePath.lineTo(35.978344f, 20.524906f);
            pathInstancePath.cubicTo(36.27388f, 20.808432f, 36.594807f, 21.11334f, 36.941124f, 21.439636f);
            pathInstancePath.lineTo(38.32817f, 20.11566f);
            pathInstancePath.cubicTo(38.59832f, 19.85352f, 38.84308f, 19.612766f, 39.062447f, 19.393398f);
            pathInstancePath.cubicTo(44.92031f, 13.535534f, 54.417786f, 13.535534f, 60.27565f, 19.393398f);
            pathInstancePath.cubicTo(66.079025f, 25.196774f, 66.133f, 34.57236f, 60.4376f, 40.442192f);
            pathInstancePath.lineTo(39.062447f, 61.819805f);
            pathInstancePath.cubicTo(37.890934f, 62.99144f, 35.99144f, 62.99154f, 34.819805f, 61.820026f);
            pathInstancePath.lineTo(13.443423f, 40.443424f);
            pathInstancePath.cubicTo(7.749244f, 34.57236f, 7.803227f, 25.196774f, 13.606602f, 19.393398f);
            pathInstancePath.cubicTo(19.464466f, 13.535534f, 28.96194f, 13.535534f, 34.819805f, 19.393398f);
            pathInstancePath.close();
            pathInstancePath.moveTo(57.16438f, 22.504667f);
            pathInstancePath.cubicTo(53.024822f, 18.36511f, 46.313274f, 18.36511f, 42.173717f, 22.504667f);
            pathInstancePath.lineTo(40.956974f, 23.693327f);
            pathInstancePath.lineTo(39.958447f, 24.642101f);
            pathInstancePath.lineTo(36.941124f, 27.48498f);
            pathInstancePath.lineTo(32.925278f, 23.693327f);
            pathInstancePath.cubicTo(32.46368f, 23.250423f, 32.058395f, 22.854528f, 31.708536f, 22.504667f);
            pathInstancePath.cubicTo(27.568977f, 18.36511f, 20.85743f, 18.36511f, 16.71787f, 22.504667f);
            pathInstancePath.cubicTo(12.767772f, 26.45477f, 12.58272f, 32.757175f, 16.143637f, 36.88294f);
            pathInstancePath.lineTo(16.554708f, 37.33217f);
            pathInstancePath.lineTo(36.939f, 57.717f);
            pathInstancePath.lineTo(57.279762f, 37.378197f);
            pathInstancePath.cubicTo(61.163967f, 33.375034f, 61.258965f, 27.0712f, 57.587784f, 22.95302f);
            pathInstancePath.lineTo(57.16438f, 22.504667f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
