package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_icons_filled_share extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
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
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(13.0034f, 2.99805f);
                pathInstancePath.cubicTo(13.267f, 2.99805f, 13.5199f, 3.1021f, 13.7072f, 3.28758f);
                pathInstancePath.lineTo(20.8785f, 10.3908f);
                pathInstancePath.cubicTo(21.2407f, 10.7496f, 21.2711f, 11.3167f, 20.9679f, 11.7104f);
                pathInstancePath.lineTo(20.8785f, 11.8118f);
                pathInstancePath.lineTo(13.7072f, 18.915f);
                pathInstancePath.cubicTo(13.3148f, 19.3037f, 12.6816f, 19.3006f, 12.293f, 18.9083f);
                pathInstancePath.cubicTo(12.1075f, 18.721f, 12.0034f, 18.4681f, 12.0034f, 18.2045f);
                pathInstancePath.lineTo(12.0034f, 14.9216f);
                pathInstancePath.cubicTo(9.66482f, 15.1096f, 6.25138f, 16.4914f, 4.4756f, 20.8218f);
                pathInstancePath.cubicTo(4.18058f, 21.5413f, 3.45685f, 21.5351f, 3.29934f, 20.6026f);
                pathInstancePath.cubicTo(2.05286f, 13.2228f, 6.25138f, 8.21482f, 12.0034f, 7.3084f);
                pathInstancePath.lineTo(12.0034f, 3.99805f);
                pathInstancePath.cubicTo(12.0034f, 3.44576f, 12.4512f, 2.99805f, 13.0034f, 2.99805f);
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
