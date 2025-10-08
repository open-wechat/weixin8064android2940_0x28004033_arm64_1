package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_shop extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(36.0f, 6.0f);
        pathInstancePath.cubicTo(43.45703f, 6.0f, 49.5f, 12.042969f, 49.5f, 19.5f);
        pathInstancePath.lineTo(49.5f, 21.0f);
        pathInstancePath.lineTo(45.0f, 21.0f);
        pathInstancePath.lineTo(45.0f, 33.0f);
        pathInstancePath.lineTo(49.5f, 33.0f);
        pathInstancePath.lineTo(49.5f, 21.0f);
        pathInstancePath.lineTo(56.996094f, 21.0f);
        pathInstancePath.cubicTo(58.65625f, 21.0f, 60.0f, 22.347656f, 60.0f, 24.023438f);
        pathInstancePath.lineTo(60.0f, 60.023438f);
        pathInstancePath.cubicTo(60.0f, 63.32422f, 57.316406f, 66.0f, 54.01953f, 66.0f);
        pathInstancePath.lineTo(17.980469f, 66.0f);
        pathInstancePath.cubicTo(14.679688f, 66.0f, 12.0f, 63.320312f, 12.0f, 60.023438f);
        pathInstancePath.lineTo(12.0f, 24.023438f);
        pathInstancePath.cubicTo(12.0f, 22.351562f, 13.332031f, 21.0f, 15.003906f, 21.0f);
        pathInstancePath.lineTo(22.5f, 21.0f);
        pathInstancePath.lineTo(22.5f, 19.5f);
        pathInstancePath.cubicTo(22.5f, 12.042969f, 28.542969f, 6.0f, 36.0f, 6.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(36.0f, 10.5f);
        pathInstancePath.cubicTo(31.03125f, 10.5f, 27.0f, 14.53125f, 27.0f, 19.5f);
        pathInstancePath.lineTo(27.0f, 21.0f);
        pathInstancePath.lineTo(22.5f, 21.0f);
        pathInstancePath.lineTo(22.5f, 33.0f);
        pathInstancePath.lineTo(27.0f, 33.0f);
        pathInstancePath.lineTo(27.0f, 21.0f);
        pathInstancePath.lineTo(45.0f, 21.0f);
        pathInstancePath.lineTo(45.0f, 19.5f);
        pathInstancePath.cubicTo(45.0f, 14.53125f, 40.96875f, 10.5f, 36.0f, 10.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(36.0f, 10.5f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
