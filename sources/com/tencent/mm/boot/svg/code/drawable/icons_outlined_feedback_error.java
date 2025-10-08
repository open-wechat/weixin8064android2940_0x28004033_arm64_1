package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_feedback_error extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(22.0f, 12.0f);
                pathInstancePath.cubicTo(22.0f, 6.47715f, 17.5228f, 2.0f, 12.0f, 2.0f);
                pathInstancePath.cubicTo(6.47715f, 2.0f, 2.0f, 6.47715f, 2.0f, 12.0f);
                pathInstancePath.cubicTo(2.0f, 17.5228f, 6.47715f, 22.0f, 12.0f, 22.0f);
                pathInstancePath.cubicTo(17.5228f, 22.0f, 22.0f, 17.5228f, 22.0f, 12.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(3.2f, 12.0f);
                pathInstancePath.cubicTo(3.2f, 7.13989f, 7.1398897f, 3.1999998f, 12.0f, 3.1999998f);
                pathInstancePath.cubicTo(16.8601f, 3.2f, 20.8f, 7.13989f, 20.8f, 12.0f);
                pathInstancePath.cubicTo(20.8f, 16.8601f, 16.8601f, 20.8f, 12.0f, 20.8f);
                pathInstancePath.cubicTo(7.13989f, 20.8f, 3.2f, 16.8601f, 3.2f, 12.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(10.0f, 9.0f);
                pathInstancePath.cubicTo(10.0f, 9.82843f, 9.32843f, 10.5f, 8.5f, 10.5f);
                pathInstancePath.cubicTo(7.67157f, 10.5f, 7.0f, 9.82843f, 7.0f, 9.0f);
                pathInstancePath.cubicTo(7.0f, 8.17157f, 7.67157f, 7.5f, 8.5f, 7.5f);
                pathInstancePath.cubicTo(9.32843f, 7.5f, 10.0f, 8.17157f, 10.0f, 9.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(17.0f, 9.0f);
                pathInstancePath.cubicTo(17.0f, 9.82843f, 16.3284f, 10.5f, 15.5f, 10.5f);
                pathInstancePath.cubicTo(14.6716f, 10.5f, 14.0f, 9.82843f, 14.0f, 9.0f);
                pathInstancePath.cubicTo(14.0f, 8.17157f, 14.6716f, 7.5f, 15.5f, 7.5f);
                pathInstancePath.cubicTo(16.3284f, 7.5f, 17.0f, 8.17157f, 17.0f, 9.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(8.57441f, 16.2379f);
                pathInstancePath.cubicTo(9.29991f, 15.1583f, 10.56f, 14.4391f, 12.0f, 14.4391f);
                pathInstancePath.cubicTo(13.44f, 14.4391f, 14.7001f, 15.1583f, 15.4256f, 16.2379f);
                pathInstancePath.lineTo(16.4216f, 15.5685f);
                pathInstancePath.cubicTo(15.4768f, 14.1627f, 13.8462f, 13.2391f, 12.0f, 13.2391f);
                pathInstancePath.cubicTo(10.1538f, 13.2391f, 8.52318f, 14.1627f, 7.57843f, 15.5685f);
                pathInstancePath.lineTo(8.57441f, 16.2379f);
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
