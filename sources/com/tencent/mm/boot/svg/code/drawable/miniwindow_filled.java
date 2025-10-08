package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class miniwindow_filled extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
        paintInstancePaint3.setColor(-16777216);
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(5.19995f, 5.0f);
        pathInstancePath.lineTo(13.2f, 5.0f);
        pathInstancePath.lineTo(13.2f, 19.0f);
        pathInstancePath.lineTo(5.19995f, 19.0f);
        pathInstancePath.lineTo(5.19995f, 5.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(3.19995f, 5.0f);
        pathInstancePath.cubicTo(3.19995f, 3.89543f, 4.09538f, 3.0f, 5.19995f, 3.0f);
        pathInstancePath.lineTo(13.2f, 3.0f);
        pathInstancePath.cubicTo(14.3045f, 3.0f, 15.2f, 3.89543f, 15.2f, 5.0f);
        pathInstancePath.lineTo(15.2f, 19.0f);
        pathInstancePath.cubicTo(15.2f, 20.1046f, 14.3045f, 21.0f, 13.2f, 21.0f);
        pathInstancePath.lineTo(5.19995f, 21.0f);
        pathInstancePath.cubicTo(4.09538f, 21.0f, 3.19995f, 20.1046f, 3.19995f, 19.0f);
        pathInstancePath.lineTo(3.19995f, 5.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(18.5999f, 19.0f);
        pathInstancePath.lineTo(17.2f, 19.0f);
        pathInstancePath.lineTo(17.2f, 17.0f);
        pathInstancePath.lineTo(18.47f, 17.0f);
        pathInstancePath.lineTo(18.47f, 7.0f);
        pathInstancePath.lineTo(17.2f, 7.0f);
        pathInstancePath.lineTo(17.2f, 5.0f);
        pathInstancePath.lineTo(18.5999f, 5.0f);
        pathInstancePath.cubicTo(19.6309f, 5.0f, 20.4666f, 5.83574f, 20.4666f, 6.86667f);
        pathInstancePath.lineTo(20.4666f, 17.1333f);
        pathInstancePath.cubicTo(20.4666f, 18.1643f, 19.6309f, 19.0f, 18.5999f, 19.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
