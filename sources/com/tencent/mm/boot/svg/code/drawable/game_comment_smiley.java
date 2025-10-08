package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class game_comment_smiley extends c {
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
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(2.66656f, 16.0f);
                pathInstancePath.cubicTo(2.66656f, 23.3638f, 8.6361f, 29.3333f, 15.9999f, 29.3333f);
                pathInstancePath.cubicTo(23.3637f, 29.3333f, 29.3332f, 23.3638f, 29.3332f, 16.0f);
                pathInstancePath.cubicTo(29.3332f, 8.63616f, 23.3637f, 2.66663f, 15.9999f, 2.66663f);
                pathInstancePath.cubicTo(8.6361f, 2.66663f, 2.66656f, 8.63616f, 2.66656f, 16.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(27.7332f, 15.9999f);
                pathInstancePath.cubicTo(27.7332f, 22.48f, 22.48f, 27.7332f, 15.9999f, 27.7332f);
                pathInstancePath.cubicTo(9.51971f, 27.7332f, 4.26652f, 22.48f, 4.26652f, 15.9999f);
                pathInstancePath.cubicTo(4.26652f, 9.51975f, 9.51971f, 4.26656f, 15.9999f, 4.26656f);
                pathInstancePath.cubicTo(22.48f, 4.26656f, 27.7332f, 9.51975f, 27.7332f, 15.9999f);
                pathInstancePath.close();
                pathInstancePath.moveTo(23.9999f, 16.6666f);
                pathInstancePath.cubicTo(23.9999f, 21.0849f, 20.4182f, 24.6666f, 15.9999f, 24.6666f);
                pathInstancePath.cubicTo(11.5816f, 24.6666f, 7.9999f, 21.0849f, 7.9999f, 16.6666f);
                pathInstancePath.lineTo(23.9999f, 16.6666f);
                pathInstancePath.close();
                pathInstancePath.moveTo(22.1984f, 18.2666f);
                pathInstancePath.cubicTo(21.4879f, 21.027f, 18.9821f, 23.0666f, 16.0f, 23.0666f);
                pathInstancePath.cubicTo(13.0179f, 23.0666f, 10.5121f, 21.027f, 9.80163f, 18.2666f);
                pathInstancePath.lineTo(22.1984f, 18.2666f);
                pathInstancePath.close();
                pathInstancePath.moveTo(13.3332f, 11.9999f);
                pathInstancePath.cubicTo(13.3332f, 13.1045f, 12.4378f, 13.9999f, 11.3332f, 13.9999f);
                pathInstancePath.cubicTo(10.2287f, 13.9999f, 9.33324f, 13.1045f, 9.33324f, 11.9999f);
                pathInstancePath.cubicTo(9.33324f, 10.8954f, 10.2287f, 9.99994f, 11.3332f, 9.99994f);
                pathInstancePath.cubicTo(12.4378f, 9.99994f, 13.3332f, 10.8954f, 13.3332f, 11.9999f);
                pathInstancePath.close();
                pathInstancePath.moveTo(20.6665f, 13.9999f);
                pathInstancePath.cubicTo(21.7711f, 13.9999f, 22.6665f, 13.1045f, 22.6665f, 11.9999f);
                pathInstancePath.cubicTo(22.6665f, 10.8954f, 21.7711f, 9.99994f, 20.6665f, 9.99994f);
                pathInstancePath.cubicTo(19.562f, 9.99994f, 18.6665f, 10.8954f, 18.6665f, 11.9999f);
                pathInstancePath.cubicTo(18.6665f, 13.1045f, 19.562f, 13.9999f, 20.6665f, 13.9999f);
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
