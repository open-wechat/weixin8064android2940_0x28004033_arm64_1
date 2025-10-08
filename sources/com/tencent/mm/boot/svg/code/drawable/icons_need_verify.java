package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_need_verify extends c {
    private final int width = 64;
    private final int height = 64;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 64;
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-15616);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(32.0f, 5.3333335f);
                pathInstancePath.cubicTo(46.727592f, 5.3333335f, 58.666668f, 17.272408f, 58.666668f, 32.0f);
                pathInstancePath.cubicTo(58.666668f, 46.727592f, 46.727592f, 58.666668f, 32.0f, 58.666668f);
                pathInstancePath.cubicTo(17.272408f, 58.666668f, 5.3333335f, 46.727592f, 5.3333335f, 32.0f);
                pathInstancePath.cubicTo(5.3333335f, 17.272408f, 17.272408f, 5.3333335f, 32.0f, 5.3333335f);
                pathInstancePath.close();
                pathInstancePath.moveTo(31.988022f, 40.903645f);
                pathInstancePath.cubicTo(30.657293f, 40.903645f, 29.6f, 41.92448f, 29.6f, 43.255207f);
                pathInstancePath.cubicTo(29.6f, 44.585938f, 30.657293f, 45.60677f, 31.988022f, 45.60677f);
                pathInstancePath.cubicTo(33.35521f, 45.60677f, 34.39427f, 44.585938f, 34.39427f, 43.255207f);
                pathInstancePath.cubicTo(34.39427f, 41.92448f, 33.35521f, 40.903645f, 31.988022f, 40.903645f);
                pathInstancePath.close();
                pathInstancePath.moveTo(34.02969f, 16.361979f);
                pathInstancePath.lineTo(29.964584f, 16.361979f);
                pathInstancePath.lineTo(30.25625f, 36.619793f);
                pathInstancePath.lineTo(33.73802f, 36.619793f);
                pathInstancePath.lineTo(34.02969f, 16.361979f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
