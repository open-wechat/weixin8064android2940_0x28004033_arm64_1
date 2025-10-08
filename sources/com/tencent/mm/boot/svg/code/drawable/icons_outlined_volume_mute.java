package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_volume_mute extends c {
    private final int width = 48;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 48;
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
        pathInstancePath.moveTo(3.53613f, 4.89891f);
        pathInstancePath.lineTo(43.2919f, 44.6542f);
        pathInstancePath.lineTo(45.5361f, 42.4099f);
        pathInstancePath.lineTo(34.8159f, 31.6898f);
        pathInstancePath.lineTo(34.8159f, 7.85796f);
        pathInstancePath.cubicTo(34.8159f, 5.50163f, 31.967f, 4.32158f, 30.3008f, 5.98775f);
        pathInstancePath.lineTo(20.2689f, 16.0195f);
        pathInstancePath.lineTo(19.1454f, 16.0195f);
        pathInstancePath.lineTo(5.78041f, 2.65466f);
        pathInstancePath.lineTo(3.53613f, 4.89891f);
        pathInstancePath.close();
        pathInstancePath.moveTo(21.9514f, 18.8255f);
        pathInstancePath.lineTo(31.642f, 9.13502f);
        pathInstancePath.lineTo(31.642f, 28.516f);
        pathInstancePath.lineTo(21.9514f, 18.8255f);
        pathInstancePath.close();
        pathInstancePath.moveTo(8.89585f, 19.1933f);
        pathInstancePath.lineTo(14.2644f, 19.1933f);
        pathInstancePath.lineTo(11.0905f, 16.0195f);
        pathInstancePath.lineTo(8.36687f, 16.0195f);
        pathInstancePath.cubicTo(6.90613f, 16.0195f, 5.72196f, 17.2036f, 5.72196f, 18.6643f);
        pathInstancePath.lineTo(5.72196f, 31.8887f);
        pathInstancePath.cubicTo(5.72196f, 33.3494f, 6.90613f, 34.5336f, 8.36687f, 34.5336f);
        pathInstancePath.lineTo(20.2689f, 34.5336f);
        pathInstancePath.lineTo(30.3008f, 44.5653f);
        pathInstancePath.cubicTo(31.967f, 46.2315f, 34.8159f, 45.0514f, 34.8159f, 42.6951f);
        pathInstancePath.lineTo(34.8159f, 39.7447f);
        pathInstancePath.lineTo(31.642f, 36.5708f);
        pathInstancePath.lineTo(31.642f, 41.418f);
        pathInstancePath.lineTo(21.5836f, 31.3597f);
        pathInstancePath.lineTo(8.89585f, 31.3597f);
        pathInstancePath.lineTo(8.89585f, 25.2765f);
        pathInstancePath.lineTo(8.89585f, 19.1933f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
