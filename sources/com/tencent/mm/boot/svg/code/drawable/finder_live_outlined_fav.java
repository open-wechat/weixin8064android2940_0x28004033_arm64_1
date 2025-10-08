package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_outlined_fav extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 16;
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
                paintInstancePaint3.setColor(-1946157056);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(7.99992f, 11.3023f);
                pathInstancePath.lineTo(11.6286f, 13.2099f);
                pathInstancePath.lineTo(10.9356f, 9.16939f);
                pathInstancePath.lineTo(13.8712f, 6.30786f);
                pathInstancePath.lineTo(9.81424f, 5.71835f);
                pathInstancePath.lineTo(7.99992f, 2.04213f);
                pathInstancePath.lineTo(6.1856f, 5.71835f);
                pathInstancePath.lineTo(2.12865f, 6.30786f);
                pathInstancePath.lineTo(5.06429f, 9.16939f);
                pathInstancePath.lineTo(4.37128f, 13.2099f);
                pathInstancePath.lineTo(7.99992f, 11.3023f);
                pathInstancePath.close();
                pathInstancePath.moveTo(4.2047f, 9.44869f);
                pathInstancePath.lineTo(3.55729f, 13.2234f);
                pathInstancePath.cubicTo(3.45914f, 13.7956f, 4.08372f, 14.2649f, 4.61003f, 13.9882f);
                pathInstancePath.lineTo(7.99992f, 12.2061f);
                pathInstancePath.lineTo(11.3898f, 13.9882f);
                pathInstancePath.cubicTo(11.9037f, 14.2584f, 12.5431f, 13.8094f, 12.4425f, 13.2234f);
                pathInstancePath.lineTo(11.7951f, 9.44869f);
                pathInstancePath.lineTo(14.5376f, 6.77543f);
                pathInstancePath.cubicTo(14.9534f, 6.37015f, 14.7239f, 5.62337f, 14.1355f, 5.53786f);
                pathInstancePath.lineTo(10.3455f, 4.98714f);
                pathInstancePath.lineTo(8.65055f, 1.5528f);
                pathInstancePath.cubicTo(8.39359f, 1.03215f, 7.61244f, 1.0196f, 7.34929f, 1.5528f);
                pathInstancePath.lineTo(5.65435f, 4.98714f);
                pathInstancePath.lineTo(1.86433f, 5.53786f);
                pathInstancePath.cubicTo(1.28975f, 5.62135f, 1.03643f, 6.36039f, 1.46222f, 6.77543f);
                pathInstancePath.lineTo(4.2047f, 9.44869f);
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
