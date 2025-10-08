package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_camera_medium extends c {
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
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(16.0f, 13.0f);
        pathInstancePath.cubicTo(16.0f, 15.2091f, 14.2091f, 17.0f, 12.0f, 17.0f);
        pathInstancePath.cubicTo(9.79086f, 17.0f, 8.0f, 15.2091f, 8.0f, 13.0f);
        pathInstancePath.cubicTo(8.0f, 10.7909f, 9.79086f, 9.0f, 12.0f, 9.0f);
        pathInstancePath.cubicTo(14.2091f, 9.0f, 16.0f, 10.7909f, 16.0f, 13.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(14.5f, 13.0f);
        pathInstancePath.cubicTo(14.5f, 14.3807f, 13.3807f, 15.5f, 12.0f, 15.5f);
        pathInstancePath.cubicTo(10.6193f, 15.5f, 9.5f, 14.3807f, 9.5f, 13.0f);
        pathInstancePath.cubicTo(9.5f, 11.6193f, 10.6193f, 10.5f, 12.0f, 10.5f);
        pathInstancePath.cubicTo(13.3807f, 10.5f, 14.5f, 11.6193f, 14.5f, 13.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(15.1484f, 4.22265f);
        pathInstancePath2.cubicTo(15.0557f, 4.08355f, 14.8996f, 4.0f, 14.7324f, 4.0f);
        pathInstancePath2.lineTo(9.26759f, 4.0f);
        pathInstancePath2.cubicTo(9.10042f, 4.0f, 8.9443f, 4.08355f, 8.85157f, 4.22265f);
        pathInstancePath2.lineTo(7.0f, 7.0f);
        pathInstancePath2.lineTo(3.0f, 7.0f);
        pathInstancePath2.cubicTo(2.44772f, 7.0f, 2.0f, 7.44772f, 2.0f, 8.0f);
        pathInstancePath2.lineTo(2.0f, 19.0f);
        pathInstancePath2.cubicTo(2.0f, 19.5523f, 2.44772f, 20.0f, 3.0f, 20.0f);
        pathInstancePath2.lineTo(21.0f, 20.0f);
        pathInstancePath2.cubicTo(21.5523f, 20.0f, 22.0f, 19.5523f, 22.0f, 19.0f);
        pathInstancePath2.lineTo(22.0f, 8.0f);
        pathInstancePath2.cubicTo(22.0f, 7.44772f, 21.5523f, 7.0f, 21.0f, 7.0f);
        pathInstancePath2.lineTo(17.0f, 7.0f);
        pathInstancePath2.lineTo(15.1484f, 4.22265f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(7.80278f, 8.5f);
        pathInstancePath2.lineTo(9.80278f, 5.5f);
        pathInstancePath2.lineTo(14.1972f, 5.5f);
        pathInstancePath2.lineTo(16.1972f, 8.5f);
        pathInstancePath2.lineTo(20.5f, 8.5f);
        pathInstancePath2.lineTo(20.5f, 18.5f);
        pathInstancePath2.lineTo(3.5f, 18.5f);
        pathInstancePath2.lineTo(3.5f, 8.5f);
        pathInstancePath2.lineTo(7.80278f, 8.5f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
