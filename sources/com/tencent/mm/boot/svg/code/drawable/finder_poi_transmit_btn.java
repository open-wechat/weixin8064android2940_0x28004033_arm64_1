package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_poi_transmit_btn extends c {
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(39.0111f, 8.99414f);
                pathInstancePath.cubicTo(39.8017f, 8.99414f, 40.5605f, 9.3063f, 41.1222f, 9.86273f);
                pathInstancePath.lineTo(62.6361f, 31.1724f);
                pathInstancePath.cubicTo(63.7227f, 32.2487f, 63.814f, 33.95f, 62.9046f, 35.1312f);
                pathInstancePath.lineTo(62.6361f, 35.4353f);
                pathInstancePath.lineTo(41.1222f, 56.745f);
                pathInstancePath.cubicTo(39.9451f, 57.911f, 38.0456f, 57.9019f, 36.8796f, 56.7248f);
                pathInstancePath.cubicTo(36.3232f, 56.163f, 36.0111f, 55.4043f, 36.0111f, 54.6136f);
                pathInstancePath.lineTo(36.0111f, 44.7648f);
                pathInstancePath.cubicTo(28.9952f, 45.3287f, 18.7549f, 49.4741f, 13.4275f, 62.4655f);
                pathInstancePath.cubicTo(12.5425f, 64.6239f, 10.3713f, 64.6053f, 9.89875f, 61.8077f);
                pathInstancePath.cubicTo(6.1593f, 39.6684f, 18.7549f, 24.6444f, 36.0111f, 21.9252f);
                pathInstancePath.lineTo(36.0111f, 11.9941f);
                pathInstancePath.cubicTo(36.0111f, 10.3373f, 37.3542f, 8.99414f, 39.0111f, 8.99414f);
                pathInstancePath.close();
                pathInstancePath.moveTo(39.6089f, 13.4341f);
                pathInstancePath.lineTo(39.6111f, 25.0023f);
                pathInstancePath.lineTo(36.5714f, 25.4813f);
                pathInstancePath.cubicTo(22.0947f, 27.7626f, 12.6429f, 39.0402f, 12.8502f, 54.7583f);
                pathInstancePath.lineTo(12.87f, 55.6201f);
                pathInstancePath.lineTo(12.9459f, 55.4956f);
                pathInstancePath.cubicTo(18.2676f, 46.9253f, 26.3082f, 42.2004f, 34.8653f, 41.258f);
                pathInstancePath.lineTo(35.7226f, 41.1764f);
                pathInstancePath.lineTo(39.6111f, 40.8638f);
                pathInstancePath.lineTo(39.6089f, 53.1721f);
                pathInstancePath.lineTo(59.6729f, 33.3031f);
                pathInstancePath.lineTo(39.6089f, 13.4341f);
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
