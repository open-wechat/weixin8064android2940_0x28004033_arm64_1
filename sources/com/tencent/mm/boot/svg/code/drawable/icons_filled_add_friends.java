package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_add_friends extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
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
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(56.24998f, 32.25f);
                pathInstancePath.lineTo(56.24998f, 24.0f);
                pathInstancePath.lineTo(60.74998f, 24.0f);
                pathInstancePath.lineTo(60.74998f, 32.25f);
                pathInstancePath.lineTo(69.0f, 32.25f);
                pathInstancePath.lineTo(69.0f, 36.75f);
                pathInstancePath.lineTo(60.74998f, 36.75f);
                pathInstancePath.lineTo(60.74998f, 45.0f);
                pathInstancePath.lineTo(56.24998f, 45.0f);
                pathInstancePath.lineTo(56.24998f, 36.75f);
                pathInstancePath.lineTo(48.0f, 36.75f);
                pathInstancePath.lineTo(48.0f, 34.5f);
                pathInstancePath.lineTo(48.0f, 32.25f);
                pathInstancePath.close();
                pathInstancePath.moveTo(23.495739f, 37.050415f);
                pathInstancePath.cubicTo(21.288954f, 34.434856f, 19.5f, 29.54849f, 19.5f, 26.127872f);
                pathInstancePath.lineTo(19.5f, 20.998741f);
                pathInstancePath.cubicTo(19.5f, 14.372019f, 24.886068f, 9.0f, 31.5f, 9.0f);
                pathInstancePath.cubicTo(38.12742f, 9.0f, 43.5f, 14.378941f, 43.5f, 21.000622f);
                pathInstancePath.lineTo(43.5f, 26.130556f);
                pathInstancePath.cubicTo(43.5f, 29.547886f, 41.702797f, 34.448578f, 39.50426f, 37.054718f);
                pathInstancePath.lineTo(38.419662f, 38.340397f);
                pathInstancePath.cubicTo(36.651096f, 40.43685f, 37.20356f, 43.10519f, 39.676647f, 44.31153f);
                pathInstancePath.lineTo(56.657707f, 52.594673f);
                pathInstancePath.cubicTo(58.503605f, 53.49508f, 60.0f, 55.87551f, 60.0f, 57.946392f);
                pathInstancePath.lineTo(60.0f, 60.00469f);
                pathInstancePath.cubicTo(60.0f, 61.658955f, 58.647224f, 63.000004f, 56.995712f, 63.000004f);
                pathInstancePath.lineTo(6.0042915f, 63.000004f);
                pathInstancePath.cubicTo(4.345069f, 63.000004f, 3.0000026f, 61.66727f, 3.0000026f, 60.00469f);
                pathInstancePath.lineTo(3.0000026f, 57.946392f);
                pathInstancePath.cubicTo(3.0000026f, 55.891125f, 4.4944553f, 53.495728f, 6.3422956f, 52.594f);
                pathInstancePath.lineTo(23.323357f, 44.307434f);
                pathInstancePath.cubicTo(25.786137f, 43.105625f, 26.358782f, 40.443794f, 24.58034f, 38.335922f);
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
