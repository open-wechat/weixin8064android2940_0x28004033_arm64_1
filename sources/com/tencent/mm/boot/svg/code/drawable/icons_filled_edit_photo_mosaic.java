package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_edit_photo_mosaic extends c {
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
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(4.0f, 3.0f);
        pathInstancePath.cubicTo(3.44772f, 3.0f, 3.0f, 3.44772f, 3.0f, 4.0f);
        pathInstancePath.lineTo(3.0f, 20.0f);
        pathInstancePath.cubicTo(3.0f, 20.5523f, 3.44772f, 21.0f, 4.0f, 21.0f);
        pathInstancePath.lineTo(20.0f, 21.0f);
        pathInstancePath.cubicTo(20.5523f, 21.0f, 21.0f, 20.5523f, 21.0f, 20.0f);
        pathInstancePath.lineTo(21.0f, 4.0f);
        pathInstancePath.cubicTo(21.0f, 3.44772f, 20.5523f, 3.0f, 20.0f, 3.0f);
        pathInstancePath.lineTo(4.0f, 3.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(15.6f, 6.0f);
        pathInstancePath.lineTo(18.0f, 6.0f);
        pathInstancePath.lineTo(18.0f, 8.4f);
        pathInstancePath.lineTo(15.6f, 8.4f);
        pathInstancePath.lineTo(15.6f, 6.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(15.6f, 10.8f);
        pathInstancePath.lineTo(15.6f, 8.4f);
        pathInstancePath.lineTo(13.2f, 8.40002f);
        pathInstancePath.lineTo(13.2f, 6.0f);
        pathInstancePath.lineTo(10.8f, 6.0f);
        pathInstancePath.lineTo(10.8f, 8.40002f);
        pathInstancePath.lineTo(8.4f, 8.4f);
        pathInstancePath.lineTo(8.4f, 6.0f);
        pathInstancePath.lineTo(6.0f, 6.0f);
        pathInstancePath.lineTo(6.0f, 8.4f);
        pathInstancePath.lineTo(8.4f, 8.4f);
        pathInstancePath.lineTo(8.4f, 10.8f);
        pathInstancePath.lineTo(6.0f, 10.8f);
        pathInstancePath.lineTo(6.0f, 13.2f);
        pathInstancePath.lineTo(8.4f, 13.2f);
        pathInstancePath.lineTo(8.4f, 15.6f);
        pathInstancePath.lineTo(6.0f, 15.6f);
        pathInstancePath.lineTo(6.0f, 18.0f);
        pathInstancePath.lineTo(8.4f, 18.0f);
        pathInstancePath.lineTo(8.4f, 15.6f);
        pathInstancePath.lineTo(10.8f, 15.6f);
        pathInstancePath.lineTo(10.8f, 18.0f);
        pathInstancePath.lineTo(13.2f, 18.0f);
        pathInstancePath.lineTo(13.2f, 15.6f);
        pathInstancePath.lineTo(15.6f, 15.6f);
        pathInstancePath.lineTo(15.6f, 18.0f);
        pathInstancePath.lineTo(18.0f, 18.0f);
        pathInstancePath.lineTo(18.0f, 15.6f);
        pathInstancePath.lineTo(15.6f, 15.6f);
        pathInstancePath.lineTo(15.6f, 13.2f);
        pathInstancePath.lineTo(18.0f, 13.2f);
        pathInstancePath.lineTo(18.0f, 10.8f);
        pathInstancePath.lineTo(15.6f, 10.8f);
        pathInstancePath.close();
        pathInstancePath.moveTo(13.2f, 10.8f);
        pathInstancePath.lineTo(15.6f, 10.8f);
        pathInstancePath.lineTo(15.6f, 13.2f);
        pathInstancePath.lineTo(13.2f, 13.2f);
        pathInstancePath.lineTo(13.2f, 10.8f);
        pathInstancePath.close();
        pathInstancePath.moveTo(10.8f, 10.8f);
        pathInstancePath.lineTo(8.4f, 10.8f);
        pathInstancePath.lineTo(8.4f, 13.2f);
        pathInstancePath.lineTo(10.8f, 13.2f);
        pathInstancePath.lineTo(10.8f, 15.6f);
        pathInstancePath.lineTo(13.2f, 15.6f);
        pathInstancePath.lineTo(13.2f, 13.2f);
        pathInstancePath.lineTo(10.8f, 13.2f);
        pathInstancePath.lineTo(10.8f, 10.8f);
        pathInstancePath.close();
        pathInstancePath.moveTo(10.8f, 10.8f);
        pathInstancePath.lineTo(10.8f, 8.40002f);
        pathInstancePath.lineTo(13.2f, 8.40002f);
        pathInstancePath.lineTo(13.2f, 10.8f);
        pathInstancePath.lineTo(10.8f, 10.8f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
