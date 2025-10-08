package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class chatfrom_voice_playing_new_f3 extends c {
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
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-15028967);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(45.4242f, 69.0f);
                pathInstancePath.lineTo(39.6252f, 63.291f);
                pathInstancePath.cubicTo(47.0982f, 56.445f, 51.7692f, 46.713f, 51.7692f, 35.919f);
                pathInstancePath.cubicTo(51.7692f, 25.209f, 47.1732f, 15.546f, 39.8022f, 8.709f);
                pathInstancePath.lineTo(45.6012f, 3.0f);
                pathInstancePath.cubicTo(54.4722f, 11.295f, 60.0012f, 22.977f, 60.0012f, 35.919f);
                pathInstancePath.cubicTo(60.0012f, 48.945f, 54.4002f, 60.696f, 45.4242f, 69.0f);
                pathInstancePath.moveTo(31.8912f, 55.674f);
                pathInstancePath.lineTo(26.0892f, 49.959f);
                pathInstancePath.cubicTo(30.0582f, 46.524f, 32.5602f, 41.505f, 32.5602f, 35.919f);
                pathInstancePath.cubicTo(32.5602f, 30.417f, 30.1332f, 25.467f, 26.2692f, 22.035f);
                pathInstancePath.lineTo(32.0712f, 16.323f);
                pathInstancePath.cubicTo(37.4382f, 21.213f, 40.7922f, 28.185f, 40.7922f, 35.919f);
                pathInstancePath.cubicTo(40.7922f, 43.737f, 37.3632f, 50.775f, 31.8912f, 55.674f);
                pathInstancePath.moveTo(19.3032f, 43.278f);
                pathInstancePath.lineTo(12.0012f, 36.087f);
                pathInstancePath.lineTo(19.4952f, 28.707f);
                pathInstancePath.cubicTo(21.6102f, 30.429f, 22.9572f, 33.018f, 22.9572f, 35.919f);
                pathInstancePath.cubicTo(22.9572f, 38.904f, 21.5292f, 41.562f, 19.3032f, 43.278f);
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
