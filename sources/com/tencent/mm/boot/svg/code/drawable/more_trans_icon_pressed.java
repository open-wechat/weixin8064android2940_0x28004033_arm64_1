package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class more_trans_icon_pressed extends c {
    private final int width = 96;
    private final int height = 96;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 96;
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
                pathInstancePath.moveTo(51.0113f, 20.9941f);
                pathInstancePath.cubicTo(51.802f, 20.9941f, 52.5607f, 21.3063f, 53.1225f, 21.8627f);
                pathInstancePath.lineTo(74.6364f, 43.1725f);
                pathInstancePath.cubicTo(75.723f, 44.2487f, 75.8143f, 45.95f, 74.9048f, 47.1312f);
                pathInstancePath.lineTo(74.6364f, 47.4353f);
                pathInstancePath.lineTo(53.1225f, 68.745f);
                pathInstancePath.cubicTo(51.9453f, 69.911f, 50.0459f, 69.9019f, 48.8799f, 68.7248f);
                pathInstancePath.cubicTo(48.3235f, 68.163f, 48.0113f, 67.4043f, 48.0113f, 66.6136f);
                pathInstancePath.lineTo(48.0113f, 56.7648f);
                pathInstancePath.cubicTo(40.9954f, 57.3287f, 30.7551f, 61.4741f, 25.4278f, 74.4655f);
                pathInstancePath.cubicTo(24.5427f, 76.6239f, 22.3715f, 76.6053f, 21.899f, 73.8077f);
                pathInstancePath.cubicTo(18.1595f, 51.6684f, 30.7551f, 36.6444f, 48.0113f, 33.9252f);
                pathInstancePath.lineTo(48.0113f, 23.9941f);
                pathInstancePath.cubicTo(48.0113f, 22.3373f, 49.3544f, 20.9941f, 51.0113f, 20.9941f);
                pathInstancePath.close();
                pathInstancePath.moveTo(51.6092f, 25.4341f);
                pathInstancePath.lineTo(51.6113f, 37.0023f);
                pathInstancePath.lineTo(48.5717f, 37.4813f);
                pathInstancePath.cubicTo(34.095f, 39.7626f, 24.6432f, 51.0402f, 24.8504f, 66.7583f);
                pathInstancePath.lineTo(24.8702f, 67.6201f);
                pathInstancePath.cubicTo(29.6516f, 59.7813f, 37.6764f, 54.27f, 46.8655f, 53.258f);
                pathInstancePath.lineTo(51.6113f, 52.8638f);
                pathInstancePath.lineTo(51.6092f, 65.1721f);
                pathInstancePath.lineTo(71.6732f, 45.3031f);
                pathInstancePath.lineTo(51.6092f, 25.4341f);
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
