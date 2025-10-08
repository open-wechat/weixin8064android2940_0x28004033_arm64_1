package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_play extends c {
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
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(22.488417f, 14.56481f);
                pathInstancePath.lineTo(55.441723f, 33.39527f);
                pathInstancePath.cubicTo(56.880276f, 34.2173f, 57.380066f, 36.049866f, 56.558037f, 37.48842f);
                pathInstancePath.cubicTo(56.292267f, 37.95351f, 55.90682f, 38.338963f, 55.441723f, 38.60473f);
                pathInstancePath.lineTo(22.488417f, 57.435192f);
                pathInstancePath.cubicTo(21.049864f, 58.25722f, 19.2173f, 57.75743f, 18.395271f, 56.31888f);
                pathInstancePath.cubicTo(18.136246f, 55.865585f, 18.0f, 55.352543f, 18.0f, 54.83046f);
                pathInstancePath.lineTo(18.0f, 17.169538f);
                pathInstancePath.cubicTo(18.0f, 15.512685f, 19.343145f, 14.169539f, 21.0f, 14.169539f);
                pathInstancePath.cubicTo(21.522081f, 14.169539f, 22.035124f, 14.305785f, 22.488417f, 14.56481f);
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
