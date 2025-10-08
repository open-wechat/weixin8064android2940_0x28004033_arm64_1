package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class share_regular extends c {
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
                pathInstancePath.moveTo(13.0037f, 2.99805f);
                pathInstancePath.cubicTo(13.2673f, 2.99805f, 13.5202f, 3.1021f, 13.7074f, 3.28758f);
                pathInstancePath.lineTo(20.8787f, 10.3908f);
                pathInstancePath.cubicTo(21.2409f, 10.7496f, 21.2713f, 11.3167f, 20.9682f, 11.7104f);
                pathInstancePath.lineTo(20.8787f, 11.8118f);
                pathInstancePath.lineTo(13.7074f, 18.915f);
                pathInstancePath.cubicTo(13.315f, 19.3037f, 12.6819f, 19.3006f, 12.2932f, 18.9083f);
                pathInstancePath.cubicTo(12.1077f, 18.721f, 12.0037f, 18.4681f, 12.0037f, 18.2045f);
                pathInstancePath.lineTo(12.0037f, 14.9216f);
                pathInstancePath.cubicTo(9.66506f, 15.1096f, 6.25162f, 16.4914f, 4.47585f, 20.8218f);
                pathInstancePath.cubicTo(4.18082f, 21.5413f, 3.45709f, 21.5351f, 3.29958f, 20.6026f);
                pathInstancePath.cubicTo(2.0531f, 13.2228f, 6.25162f, 8.21482f, 12.0037f, 7.3084f);
                pathInstancePath.lineTo(12.0037f, 3.99805f);
                pathInstancePath.cubicTo(12.0037f, 3.44576f, 12.4514f, 2.99805f, 13.0037f, 2.99805f);
                pathInstancePath.close();
                pathInstancePath.moveTo(13.203f, 4.47802f);
                pathInstancePath.lineTo(13.2037f, 8.33411f);
                pathInstancePath.lineTo(12.1905f, 8.49377f);
                pathInstancePath.cubicTo(7.36491f, 9.25419f, 4.21431f, 13.0134f, 4.2834f, 18.2528f);
                pathInstancePath.lineTo(4.28998f, 18.54f);
                pathInstancePath.cubicTo(5.8838f, 15.9271f, 8.55872f, 14.09f, 11.6218f, 13.7527f);
                pathInstancePath.lineTo(13.2037f, 13.6213f);
                pathInstancePath.lineTo(13.203f, 17.724f);
                pathInstancePath.lineTo(19.891f, 11.101f);
                pathInstancePath.lineTo(13.203f, 4.47802f);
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
