package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class appbrand_menu_sales_driving extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
        paintInstancePaint3.setColor(-40634);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(16.0f, 2.1333334f);
        pathInstancePath.cubicTo(18.50369f, 2.1333334f, 20.533333f, 3.9838898f, 20.533333f, 6.266667f);
        pathInstancePath.lineTo(20.532515f, 8.799334f);
        pathInstancePath.lineTo(23.552595f, 8.8f);
        pathInstancePath.cubicTo(24.254547f, 8.8f, 24.836283f, 9.344244f, 24.882977f, 10.0446415f);
        pathInstancePath.lineTo(26.038532f, 27.377975f);
        pathInstancePath.cubicTo(26.087515f, 28.112724f, 25.531591f, 28.748064f, 24.796843f, 28.797047f);
        pathInstancePath.lineTo(24.70815f, 28.8f);
        pathInstancePath.lineTo(7.2918487f, 28.8f);
        pathInstancePath.cubicTo(6.555469f, 28.8f, 5.958515f, 28.203047f, 5.958515f, 27.466667f);
        pathInstancePath.lineTo(7.117024f, 10.0446415f);
        pathInstancePath.cubicTo(7.1637173f, 9.344244f, 7.7454524f, 8.8f, 8.447404f, 8.8f);
        pathInstancePath.lineTo(11.466516f, 8.799334f);
        pathInstancePath.lineTo(11.466667f, 6.266667f);
        pathInstancePath.cubicTo(11.466667f, 3.9838898f, 13.496309f, 2.1333334f, 16.0f, 2.1333334f);
        pathInstancePath.close();
        pathInstancePath.moveTo(16.0f, 4.0f);
        pathInstancePath.cubicTo(14.5626f, 4.0f, 13.44436f, 4.9571643f, 13.34112f, 6.0947695f);
        pathInstancePath.lineTo(13.333333f, 6.266667f);
        pathInstancePath.lineTo(13.331515f, 8.799334f);
        pathInstancePath.lineTo(18.665516f, 8.799334f);
        pathInstancePath.lineTo(18.666666f, 6.266667f);
        pathInstancePath.cubicTo(18.666666f, 5.112959f, 17.616873f, 4.1008563f, 16.213129f, 4.0070815f);
        pathInstancePath.lineTo(16.0f, 4.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
