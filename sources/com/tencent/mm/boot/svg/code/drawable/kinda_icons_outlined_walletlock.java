package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class kinda_icons_outlined_walletlock extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 32;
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
                pathInstancePath.moveTo(16.0f, 3.2f);
                pathInstancePath.cubicTo(20.123726f, 3.2f, 23.466667f, 6.5429406f, 23.466667f, 10.666667f);
                pathInstancePath.cubicTo(23.466667f, 11.108495f, 23.108494f, 11.466667f, 22.666666f, 11.466667f);
                pathInstancePath.cubicTo(22.224838f, 11.466667f, 21.866667f, 11.108495f, 21.866667f, 10.666667f);
                pathInstancePath.cubicTo(21.866667f, 7.426596f, 19.24007f, 4.8f, 16.0f, 4.8f);
                pathInstancePath.cubicTo(12.833568f, 4.8f, 10.253041f, 7.3085623f, 10.13738f, 10.446727f);
                pathInstancePath.lineTo(10.133333f, 10.666667f);
                pathInstancePath.lineTo(10.133333f, 13.333333f);
                pathInstancePath.lineTo(25.466667f, 13.333333f);
                pathInstancePath.cubicTo(26.129408f, 13.333333f, 26.666666f, 13.870591f, 26.666666f, 14.533333f);
                pathInstancePath.lineTo(26.666666f, 28.133333f);
                pathInstancePath.cubicTo(26.666666f, 28.796076f, 26.129408f, 29.333334f, 25.466667f, 29.333334f);
                pathInstancePath.lineTo(6.5333333f, 29.333334f);
                pathInstancePath.cubicTo(5.8705916f, 29.333334f, 5.3333335f, 28.796076f, 5.3333335f, 28.133333f);
                pathInstancePath.lineTo(5.3333335f, 14.533333f);
                pathInstancePath.cubicTo(5.3333335f, 13.870591f, 5.8705916f, 13.333333f, 6.5333333f, 13.333333f);
                pathInstancePath.lineTo(8.533334f, 13.333333f);
                pathInstancePath.lineTo(8.533334f, 10.666667f);
                pathInstancePath.cubicTo(8.533334f, 6.5429406f, 11.876274f, 3.2f, 16.0f, 3.2f);
                pathInstancePath.close();
                pathInstancePath.moveTo(25.066668f, 14.933333f);
                pathInstancePath.lineTo(6.9333334f, 14.933333f);
                pathInstancePath.lineTo(6.9333334f, 27.733334f);
                pathInstancePath.lineTo(25.066668f, 27.733334f);
                pathInstancePath.lineTo(25.066668f, 14.933333f);
                pathInstancePath.close();
                pathInstancePath.moveTo(20.788368f, 17.414328f);
                pathInstancePath.lineTo(21.8783f, 18.585672f);
                pathInstancePath.lineTo(14.713658f, 25.252338f);
                pathInstancePath.cubicTo(14.406543f, 25.538109f, 13.930842f, 25.538109f, 13.623727f, 25.252338f);
                pathInstancePath.lineTo(10.121701f, 21.99372f);
                pathInstancePath.lineTo(11.211633f, 20.822374f);
                pathInstancePath.lineTo(14.168693f, 23.573906f);
                pathInstancePath.lineTo(20.788368f, 17.414328f);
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
