package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class bottomsheet_icon_jd_index extends c {
    private final int width = 96;
    private final int height = 96;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 96;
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-8617851);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(69.0f, 73.0f);
        pathInstancePath.cubicTo(69.0f, 75.18871f, 67.16411f, 77.0f, 65.0f, 77.0f);
        pathInstancePath.lineTo(57.0f, 77.0f);
        pathInstancePath.lineTo(57.0f, 57.0f);
        pathInstancePath.lineTo(40.0f, 57.0f);
        pathInstancePath.lineTo(40.0f, 77.0f);
        pathInstancePath.lineTo(32.0f, 77.0f);
        pathInstancePath.cubicTo(29.835434f, 77.0f, 28.0f, 75.18871f, 28.0f, 73.0f);
        pathInstancePath.lineTo(28.0f, 38.0f);
        pathInstancePath.lineTo(49.0f, 18.0f);
        pathInstancePath.lineTo(69.0f, 38.0f);
        pathInstancePath.lineTo(69.0f, 73.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(52.0f, 9.0f);
        pathInstancePath.lineTo(52.0f, 9.0f);
        pathInstancePath.cubicTo(50.78988f, 8.532246f, 49.708397f, 8.0f, 49.0f, 8.0f);
        pathInstancePath.cubicTo(47.291603f, 8.0f, 46.21012f, 8.532246f, 45.0f, 9.0f);
        pathInstancePath.lineTo(45.0f, 9.0f);
        pathInstancePath.lineTo(8.0f, 47.0f);
        pathInstancePath.lineTo(14.0f, 53.0f);
        pathInstancePath.lineTo(20.0f, 46.0f);
        pathInstancePath.lineTo(20.0f, 73.0f);
        pathInstancePath.cubicTo(20.146534f, 79.55686f, 25.5868f, 85.0f, 32.0f, 85.0f);
        pathInstancePath.lineTo(40.0f, 85.0f);
        pathInstancePath.lineTo(57.0f, 85.0f);
        pathInstancePath.lineTo(65.0f, 85.0f);
        pathInstancePath.cubicTo(71.4132f, 85.0f, 76.85346f, 79.55686f, 77.0f, 73.0f);
        pathInstancePath.lineTo(77.0f, 46.0f);
        pathInstancePath.lineTo(83.0f, 53.0f);
        pathInstancePath.lineTo(89.0f, 47.0f);
        pathInstancePath.lineTo(52.0f, 9.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
