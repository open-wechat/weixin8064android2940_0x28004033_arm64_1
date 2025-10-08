package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_menu_countdown extends c {
    private final int width = 30;
    private final int height = 30;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 30;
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-855638017);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(7.22182f, 7.22183f);
        pathInstancePath.cubicTo(5.23122f, 9.21243f, 4.0f, 11.9624f, 4.0f, 15.0f);
        pathInstancePath.cubicTo(4.0f, 21.0751f, 8.92487f, 26.0f, 15.0f, 26.0f);
        pathInstancePath.cubicTo(21.0751f, 26.0f, 26.0f, 21.0751f, 26.0f, 15.0f);
        pathInstancePath.cubicTo(26.0f, 8.92487f, 21.0751f, 4.0f, 15.0f, 4.0f);
        pathInstancePath.lineTo(15.0f, 2.0f);
        pathInstancePath.cubicTo(22.1797f, 2.0f, 28.0f, 7.8203f, 28.0f, 15.0f);
        pathInstancePath.cubicTo(28.0f, 22.1797f, 22.1797f, 28.0f, 15.0f, 28.0f);
        pathInstancePath.cubicTo(7.8203f, 28.0f, 2.0f, 22.1797f, 2.0f, 15.0f);
        pathInstancePath.cubicTo(2.0f, 11.4101f, 3.45507f, 8.16015f, 5.80761f, 5.80761f);
        pathInstancePath.lineTo(7.22182f, 7.22183f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-855638017);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(10.2892f, 8.34438f);
        pathInstancePath2.cubicTo(10.0442f, 8.09142f, 9.64538f, 8.07082f, 9.37561f, 8.29718f);
        pathInstancePath2.cubicTo(9.13582f, 8.49839f, 9.07048f, 8.83392f, 9.204f, 9.10631f);
        pathInstancePath2.lineTo(9.26344f, 9.20511f);
        pathInstancePath2.lineTo(13.1679f, 14.5994f);
        pathInstancePath2.cubicTo(13.1398f, 14.7285f, 13.125f, 14.8626f, 13.125f, 15.0001f);
        pathInstancePath2.cubicTo(13.125f, 16.0356f, 13.9645f, 16.8751f, 15.0f, 16.8751f);
        pathInstancePath2.cubicTo(16.0355f, 16.8751f, 16.875f, 16.0356f, 16.875f, 15.0001f);
        pathInstancePath2.cubicTo(16.875f, 13.9645f, 16.0355f, 13.1251f, 15.0f, 13.1251f);
        pathInstancePath2.lineTo(14.923f, 13.1266f);
        pathInstancePath2.lineTo(14.923f, 13.1266f);
        pathInstancePath2.lineTo(10.2892f, 8.34438f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
