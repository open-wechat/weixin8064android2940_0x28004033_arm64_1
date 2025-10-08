package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class radar_regular extends c {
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
                pathInstancePath.moveTo(2.0f, 12.0f);
                pathInstancePath.cubicTo(2.0f, 17.5228f, 6.47715f, 22.0f, 12.0f, 22.0f);
                pathInstancePath.cubicTo(17.5228f, 22.0f, 22.0f, 17.5228f, 22.0f, 12.0f);
                pathInstancePath.cubicTo(22.0f, 6.47715f, 17.5228f, 2.0f, 12.0f, 2.0f);
                pathInstancePath.cubicTo(6.47715f, 2.0f, 2.0f, 6.47715f, 2.0f, 12.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(20.8f, 12.0f);
                pathInstancePath.cubicTo(20.8f, 16.8601f, 16.8601f, 20.8f, 12.0f, 20.8f);
                pathInstancePath.cubicTo(7.13989f, 20.8f, 3.2f, 16.8601f, 3.2f, 12.0f);
                pathInstancePath.cubicTo(3.2f, 7.13989f, 7.13989f, 3.2f, 12.0f, 3.2f);
                pathInstancePath.cubicTo(14.2247f, 3.2f, 16.2565f, 4.02551f, 17.806f, 5.38692f);
                pathInstancePath.lineTo(15.82f, 7.37292f);
                pathInstancePath.cubicTo(14.7823f, 6.5153f, 13.4513f, 6.0f, 12.0f, 6.0f);
                pathInstancePath.cubicTo(8.68629f, 6.0f, 6.0f, 8.68629f, 6.0f, 12.0f);
                pathInstancePath.cubicTo(6.0f, 15.3137f, 8.68629f, 18.0f, 12.0f, 18.0f);
                pathInstancePath.cubicTo(15.3137f, 18.0f, 18.0f, 15.3137f, 18.0f, 12.0f);
                pathInstancePath.cubicTo(18.0f, 10.5698f, 17.4996f, 9.2565f, 16.6644f, 8.22559f);
                pathInstancePath.lineTo(18.6517f, 6.23826f);
                pathInstancePath.cubicTo(19.9901f, 7.78204f, 20.8f, 9.79644f, 20.8f, 12.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(14.9666f, 8.22626f);
                pathInstancePath.cubicTo(14.1501f, 7.58347f, 13.1198f, 7.2f, 12.0f, 7.2f);
                pathInstancePath.cubicTo(9.34903f, 7.2f, 7.2f, 9.34903f, 7.2f, 12.0f);
                pathInstancePath.cubicTo(7.2f, 14.651f, 9.34903f, 16.8f, 12.0f, 16.8f);
                pathInstancePath.cubicTo(14.651f, 16.8f, 16.8f, 14.651f, 16.8f, 12.0f);
                pathInstancePath.cubicTo(16.8f, 10.9014f, 16.4309f, 9.88896f, 15.81f, 9.07998f);
                pathInstancePath.lineTo(13.4081f, 11.4818f);
                pathInstancePath.cubicTo(13.4675f, 11.6433f, 13.5f, 11.8179f, 13.5f, 12.0f);
                pathInstancePath.cubicTo(13.5f, 12.8284f, 12.8284f, 13.5f, 12.0f, 13.5f);
                pathInstancePath.cubicTo(11.1716f, 13.5f, 10.5f, 12.8284f, 10.5f, 12.0f);
                pathInstancePath.cubicTo(10.5f, 11.1716f, 11.1716f, 10.5f, 12.0f, 10.5f);
                pathInstancePath.cubicTo(12.2047f, 10.5f, 12.3998f, 10.541f, 12.5776f, 10.6153f);
                pathInstancePath.lineTo(14.9666f, 8.22626f);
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
