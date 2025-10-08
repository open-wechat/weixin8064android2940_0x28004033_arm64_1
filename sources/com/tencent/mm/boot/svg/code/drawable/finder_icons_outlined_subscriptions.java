package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_icons_outlined_subscriptions extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
            pathInstancePath.moveTo(4.0f, 3.0f);
            pathInstancePath.cubicTo(4.0f, 2.4477153f, 4.4477153f, 2.0f, 5.0f, 2.0f);
            pathInstancePath.lineTo(19.0f, 2.0f);
            pathInstancePath.cubicTo(19.552284f, 2.0f, 20.0f, 2.4477153f, 20.0f, 3.0f);
            pathInstancePath.lineTo(20.0f, 21.0f);
            pathInstancePath.cubicTo(20.0f, 21.552284f, 19.552284f, 22.0f, 19.0f, 22.0f);
            pathInstancePath.lineTo(5.0f, 22.0f);
            pathInstancePath.cubicTo(4.4477153f, 22.0f, 4.0f, 21.552284f, 4.0f, 21.0f);
            pathInstancePath.lineTo(4.0f, 3.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(5.2f, 3.2f);
            pathInstancePath.lineTo(5.2f, 20.8f);
            pathInstancePath.lineTo(18.8f, 20.8f);
            pathInstancePath.lineTo(18.8f, 3.2f);
            pathInstancePath.lineTo(5.2f, 3.2f);
            pathInstancePath.close();
            pathInstancePath.moveTo(8.5f, 8.0f);
            pathInstancePath.cubicTo(7.6715727f, 8.0f, 7.0f, 7.3284273f, 7.0f, 6.5f);
            pathInstancePath.cubicTo(7.0f, 5.6715727f, 7.6715727f, 5.0f, 8.5f, 5.0f);
            pathInstancePath.cubicTo(9.328427f, 5.0f, 10.0f, 5.6715727f, 10.0f, 6.5f);
            pathInstancePath.cubicTo(10.0f, 7.3284273f, 9.328427f, 8.0f, 8.5f, 8.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(7.0f, 10.0f);
            pathInstancePath.lineTo(14.5f, 10.0f);
            pathInstancePath.lineTo(14.5f, 11.2f);
            pathInstancePath.lineTo(7.0f, 11.2f);
            pathInstancePath.lineTo(7.0f, 10.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(7.0f, 13.0f);
            pathInstancePath.lineTo(11.0f, 13.0f);
            pathInstancePath.lineTo(11.0f, 14.2f);
            pathInstancePath.lineTo(7.0f, 14.2f);
            pathInstancePath.lineTo(7.0f, 13.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(7.0f, 16.0f);
            pathInstancePath.lineTo(11.0f, 16.0f);
            pathInstancePath.lineTo(11.0f, 17.2f);
            pathInstancePath.lineTo(7.0f, 17.2f);
            pathInstancePath.lineTo(7.0f, 16.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
