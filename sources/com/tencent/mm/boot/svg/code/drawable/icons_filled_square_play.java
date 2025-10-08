package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_square_play extends c {
    private final int width = 20;
    private final int height = 21;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 20;
        }
        if (i16 == 1) {
            return 21;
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(4.16659f, 2.16675f);
            pathInstancePath.cubicTo(3.70635f, 2.16675f, 3.33325f, 2.53984f, 3.33325f, 3.00008f);
            pathInstancePath.lineTo(3.33325f, 18.0001f);
            pathInstancePath.cubicTo(3.33325f, 18.4603f, 3.70635f, 18.8334f, 4.16659f, 18.8334f);
            pathInstancePath.lineTo(15.8333f, 18.8334f);
            pathInstancePath.cubicTo(16.2935f, 18.8334f, 16.6666f, 18.4603f, 16.6666f, 18.0001f);
            pathInstancePath.lineTo(16.6666f, 3.00008f);
            pathInstancePath.cubicTo(16.6666f, 2.53984f, 16.2935f, 2.16675f, 15.8333f, 2.16675f);
            pathInstancePath.lineTo(4.16659f, 2.16675f);
            pathInstancePath.close();
            pathInstancePath.moveTo(13.1648f, 10.1927f);
            pathInstancePath.lineTo(8.46494f, 7.22185f);
            pathInstancePath.cubicTo(8.40798f, 7.18584f, 8.34216f, 7.16675f, 8.27499f, 7.16675f);
            pathInstancePath.cubicTo(8.07705f, 7.16675f, 7.91658f, 7.32904f, 7.91658f, 7.52923f);
            pathInstancePath.lineTo(7.91658f, 13.4709f);
            pathInstancePath.cubicTo(7.91658f, 13.5388f, 7.93546f, 13.6054f, 7.97106f, 13.663f);
            pathInstancePath.cubicTo(8.07597f, 13.8328f, 8.29709f, 13.8844f, 8.46494f, 13.7783f);
            pathInstancePath.lineTo(13.1648f, 10.8074f);
            pathInstancePath.cubicTo(13.2109f, 10.7783f, 13.2499f, 10.7389f, 13.2787f, 10.6922f);
            pathInstancePath.cubicTo(13.3836f, 10.5224f, 13.3326f, 10.2988f, 13.1648f, 10.1927f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
