package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class liteapp_pay_keyboard_del extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(25.5f, 12.0f);
                pathInstancePath.lineTo(63.0f, 12.0f);
                pathInstancePath.cubicTo(64.65685f, 12.0f, 66.0f, 13.343145f, 66.0f, 15.0f);
                pathInstancePath.lineTo(66.0f, 57.0f);
                pathInstancePath.cubicTo(66.0f, 58.656853f, 64.65685f, 60.0f, 63.0f, 60.0f);
                pathInstancePath.lineTo(25.5f, 60.0f);
                pathInstancePath.cubicTo(24.555729f, 60.0f, 23.666563f, 59.555416f, 23.1f, 58.8f);
                pathInstancePath.lineTo(7.35f, 37.8f);
                pathInstancePath.cubicTo(6.55f, 36.733334f, 6.55f, 35.266666f, 7.35f, 34.2f);
                pathInstancePath.lineTo(23.1f, 13.2f);
                pathInstancePath.cubicTo(23.666563f, 12.444583f, 24.555729f, 12.0f, 25.5f, 12.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(42.0f, 33.454414f);
                pathInstancePath.lineTo(34.272793f, 25.727207f);
                pathInstancePath.cubicTo(33.569847f, 25.024263f, 32.430153f, 25.024263f, 31.727207f, 25.727207f);
                pathInstancePath.cubicTo(31.024263f, 26.430151f, 31.024263f, 27.569849f, 31.727207f, 28.272793f);
                pathInstancePath.lineTo(39.454414f, 36.0f);
                pathInstancePath.lineTo(31.727207f, 43.727207f);
                pathInstancePath.cubicTo(31.024263f, 44.430153f, 31.024263f, 45.569847f, 31.727207f, 46.272793f);
                pathInstancePath.cubicTo(32.430153f, 46.975735f, 33.569847f, 46.975735f, 34.272793f, 46.272793f);
                pathInstancePath.lineTo(42.0f, 38.545586f);
                pathInstancePath.lineTo(49.727207f, 46.272793f);
                pathInstancePath.cubicTo(50.430153f, 46.975735f, 51.569847f, 46.975735f, 52.272793f, 46.272793f);
                pathInstancePath.cubicTo(52.975735f, 45.569847f, 52.975735f, 44.430153f, 52.272793f, 43.727207f);
                pathInstancePath.lineTo(44.545586f, 36.0f);
                pathInstancePath.lineTo(52.272793f, 28.272793f);
                pathInstancePath.cubicTo(52.975735f, 27.569849f, 52.975735f, 26.430151f, 52.272793f, 25.727207f);
                pathInstancePath.cubicTo(51.569847f, 25.024263f, 50.430153f, 25.024263f, 49.727207f, 25.727207f);
                pathInstancePath.lineTo(42.0f, 33.454414f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
