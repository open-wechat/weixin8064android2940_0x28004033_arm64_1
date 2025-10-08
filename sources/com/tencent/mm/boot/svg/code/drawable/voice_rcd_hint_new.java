package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class voice_rcd_hint_new extends c {
    private final int width = 67;
    private final int height = 67;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 67;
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-1);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(35.416668f, 58.48882f);
                pathInstancePath.lineTo(35.416668f, 67.0f);
                pathInstancePath.lineTo(31.25f, 67.0f);
                pathInstancePath.lineTo(31.25f, 58.48882f);
                pathInstancePath.cubicTo(21.490765f, 57.440975f, 13.888889f, 49.115345f, 13.888889f, 39.0f);
                pathInstancePath.lineTo(13.888889f, 33.4f);
                pathInstancePath.lineTo(18.055555f, 33.4f);
                pathInstancePath.lineTo(18.055555f, 39.0f);
                pathInstancePath.cubicTo(18.055555f, 47.505184f, 24.895649f, 54.4f, 33.333332f, 54.4f);
                pathInstancePath.cubicTo(41.771015f, 54.4f, 48.61111f, 47.505184f, 48.61111f, 39.0f);
                pathInstancePath.lineTo(48.61111f, 33.4f);
                pathInstancePath.lineTo(52.77778f, 33.4f);
                pathInstancePath.lineTo(52.77778f, 39.0f);
                pathInstancePath.cubicTo(52.77778f, 49.115345f, 45.175903f, 57.440975f, 35.416668f, 58.48882f);
                pathInstancePath.close();
                pathInstancePath.moveTo(22.222221f, 22.11111f);
                pathInstancePath.cubicTo(22.222221f, 15.974614f, 27.196836f, 11.0f, 33.333332f, 11.0f);
                pathInstancePath.cubicTo(39.46983f, 11.0f, 44.444443f, 15.974614f, 44.444443f, 22.11111f);
                pathInstancePath.lineTo(44.444443f, 39.08889f);
                pathInstancePath.cubicTo(44.444443f, 45.225388f, 39.46983f, 50.2f, 33.333332f, 50.2f);
                pathInstancePath.cubicTo(27.196836f, 50.2f, 22.222221f, 45.225388f, 22.222221f, 39.08889f);
                pathInstancePath.lineTo(22.222221f, 22.11111f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
