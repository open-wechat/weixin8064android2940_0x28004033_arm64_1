package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_brand_task_home_btn extends c {
    private final int width = 20;
    private final int height = 20;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 20;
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
        pathInstancePath.moveTo(10.0f, 12.5f);
        pathInstancePath.cubicTo(11.3807f, 12.5f, 12.5f, 11.3807f, 12.5f, 10.0f);
        pathInstancePath.cubicTo(12.5f, 8.61929f, 11.3807f, 7.5f, 10.0f, 7.5f);
        pathInstancePath.cubicTo(8.61929f, 7.5f, 7.5f, 8.61929f, 7.5f, 10.0f);
        pathInstancePath.cubicTo(7.5f, 11.3807f, 8.61929f, 12.5f, 10.0f, 12.5f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-855638017);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(17.5f, 10.0f);
        pathInstancePath2.cubicTo(17.5f, 14.1421f, 14.1421f, 17.5f, 10.0f, 17.5f);
        pathInstancePath2.cubicTo(5.85786f, 17.5f, 2.5f, 14.1421f, 2.5f, 10.0f);
        pathInstancePath2.cubicTo(2.5f, 5.85786f, 5.85786f, 2.5f, 10.0f, 2.5f);
        pathInstancePath2.cubicTo(14.1421f, 2.5f, 17.5f, 5.85786f, 17.5f, 10.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(15.8333f, 10.0f);
        pathInstancePath2.cubicTo(15.8333f, 13.2217f, 13.2217f, 15.8333f, 10.0f, 15.8333f);
        pathInstancePath2.cubicTo(6.77834f, 15.8333f, 4.16667f, 13.2217f, 4.16667f, 10.0f);
        pathInstancePath2.cubicTo(4.16667f, 6.77834f, 6.77834f, 4.16667f, 10.0f, 4.16667f);
        pathInstancePath2.cubicTo(13.2217f, 4.16667f, 15.8333f, 6.77834f, 15.8333f, 10.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
