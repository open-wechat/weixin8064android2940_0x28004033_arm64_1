package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_menu_night extends c {
    private final int width = 30;
    private final int height = 30;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 30;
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
                paintInstancePaint3.setColor(-855638017);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(18.8425f, 3.60738f);
                pathInstancePath.cubicTo(18.6229f, 3.52639f, 18.3762f, 3.58054f, 18.2107f, 3.74607f);
                pathInstancePath.cubicTo(18.0452f, 3.91159f, 17.991f, 4.15827f, 18.072f, 4.3779f);
                pathInstancePath.cubicTo(18.4955f, 5.5264f, 18.727f, 6.7685f, 18.727f, 8.06603f);
                pathInstancePath.cubicTo(18.727f, 13.9539f, 13.954f, 18.7269f, 8.06615f, 18.7269f);
                pathInstancePath.cubicTo(6.76862f, 18.7269f, 5.52652f, 18.4954f, 4.37803f, 18.0719f);
                pathInstancePath.cubicTo(4.15839f, 17.9909f, 3.91171f, 18.0451f, 3.74619f, 18.2106f);
                pathInstancePath.cubicTo(3.58066f, 18.3761f, 3.52652f, 18.6228f, 3.6075f, 18.8424f);
                pathInstancePath.cubicTo(5.27691f, 23.3699f, 9.63011f, 26.6f, 14.7393f, 26.6f);
                pathInstancePath.cubicTo(21.2898f, 26.6f, 26.6001f, 21.2897f, 26.6001f, 14.7391f);
                pathInstancePath.cubicTo(26.6001f, 9.62999f, 23.37f, 5.27679f, 18.8425f, 3.60738f);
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
