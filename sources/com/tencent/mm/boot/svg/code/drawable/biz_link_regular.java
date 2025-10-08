package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class biz_link_regular extends c {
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
                pathInstancePath.moveTo(17.6569f, 12.0f);
                pathInstancePath.lineTo(16.8084f, 11.1515f);
                pathInstancePath.lineTo(18.9297f, 9.03013f);
                pathInstancePath.cubicTo(20.0232f, 7.93666f, 20.0232f, 6.1638f, 18.9297f, 5.07033f);
                pathInstancePath.cubicTo(17.8362f, 3.97686f, 16.0634f, 3.97686f, 14.9699f, 5.07033f);
                pathInstancePath.lineTo(11.0808f, 8.95942f);
                pathInstancePath.cubicTo(9.98733f, 10.0529f, 9.98733f, 11.8258f, 11.0808f, 12.9192f);
                pathInstancePath.lineTo(10.2323f, 13.7677f);
                pathInstancePath.cubicTo(8.67018f, 12.2056f, 8.67018f, 9.67299f, 10.2323f, 8.11089f);
                pathInstancePath.lineTo(14.1214f, 4.2218f);
                pathInstancePath.cubicTo(15.6835f, 2.65971f, 18.2161f, 2.65971f, 19.7782f, 4.2218f);
                pathInstancePath.cubicTo(21.3403f, 5.7839f, 21.3403f, 8.31656f, 19.7782f, 9.87866f);
                pathInstancePath.lineTo(17.6569f, 12.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(6.34319f, 12.0f);
                pathInstancePath.lineTo(7.19171f, 12.8485f);
                pathInstancePath.lineTo(5.07039f, 14.9698f);
                pathInstancePath.cubicTo(3.97693f, 16.0633f, 3.97693f, 17.8362f, 5.07039f, 18.9296f);
                pathInstancePath.cubicTo(6.16386f, 20.0231f, 7.93672f, 20.0231f, 9.03019f, 18.9296f);
                pathInstancePath.lineTo(12.9193f, 15.0405f);
                pathInstancePath.cubicTo(14.0127f, 13.9471f, 14.0127f, 12.1742f, 12.9193f, 11.0807f);
                pathInstancePath.lineTo(13.7678f, 10.2322f);
                pathInstancePath.cubicTo(15.3299f, 11.7943f, 15.3299f, 14.327f, 13.7678f, 15.8891f);
                pathInstancePath.lineTo(9.87872f, 19.7782f);
                pathInstancePath.cubicTo(8.31662f, 21.3403f, 5.78396f, 21.3403f, 4.22187f, 19.7782f);
                pathInstancePath.cubicTo(2.65977f, 18.2161f, 2.65977f, 15.6834f, 4.22187f, 14.1213f);
                pathInstancePath.lineTo(6.34319f, 12.0f);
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
