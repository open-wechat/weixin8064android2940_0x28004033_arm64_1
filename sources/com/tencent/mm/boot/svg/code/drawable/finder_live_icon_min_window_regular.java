package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_icon_min_window_regular extends c {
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(20.3313f, 12.7998f);
                pathInstancePath.lineTo(27.6646f, 5.46664f);
                pathInstancePath.lineTo(26.5332f, 4.33527f);
                pathInstancePath.lineTo(19.2f, 11.6685f);
                pathInstancePath.lineTo(19.2f, 6.39991f);
                pathInstancePath.lineTo(17.6f, 6.39991f);
                pathInstancePath.lineTo(17.6f, 13.0665f);
                pathInstancePath.cubicTo(17.6f, 13.8029f, 18.1969f, 14.3998f, 18.9333f, 14.3998f);
                pathInstancePath.lineTo(25.5999f, 14.3998f);
                pathInstancePath.lineTo(25.5999f, 12.7998f);
                pathInstancePath.lineTo(20.3313f, 12.7998f);
                pathInstancePath.close();
                pathInstancePath.moveTo(11.6684f, 19.2021f);
                pathInstancePath.lineTo(4.33521f, 26.5353f);
                pathInstancePath.lineTo(5.46658f, 27.6666f);
                pathInstancePath.lineTo(12.7998f, 20.3334f);
                pathInstancePath.lineTo(12.7998f, 25.602f);
                pathInstancePath.lineTo(14.3998f, 25.602f);
                pathInstancePath.lineTo(14.3998f, 18.9354f);
                pathInstancePath.cubicTo(14.3998f, 18.199f, 13.8028f, 17.6021f, 13.0664f, 17.6021f);
                pathInstancePath.lineTo(6.39985f, 17.6021f);
                pathInstancePath.lineTo(6.39985f, 19.2021f);
                pathInstancePath.lineTo(11.6684f, 19.2021f);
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
