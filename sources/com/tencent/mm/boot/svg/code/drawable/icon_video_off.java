package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_video_off extends c {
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
                pathInstancePath.moveTo(22.4996f, 6.37614f);
                pathInstancePath.lineTo(22.4996f, 11.5591f);
                pathInstancePath.cubicTo(22.1372f, 11.2115f, 21.7346f, 10.9054f, 21.2996f, 10.6485f);
                pathInstancePath.lineTo(21.2996f, 6.75137f);
                pathInstancePath.lineTo(17.0f, 9.63882f);
                pathInstancePath.lineTo(17.0f, 9.82645f);
                pathInstancePath.cubicTo(16.5854f, 9.89047f, 16.1837f, 9.99368f, 15.7988f, 10.1322f);
                pathInstancePath.lineTo(15.7988f, 9.53301f);
                pathInstancePath.cubicTo(15.7988f, 9.5168f, 15.7992f, 9.50064f, 15.8f, 9.48454f);
                pathInstancePath.lineTo(15.8f, 5.2f);
                pathInstancePath.lineTo(2.7f, 5.2f);
                pathInstancePath.lineTo(2.7f, 15.8f);
                pathInstancePath.lineTo(11.5153f, 15.8f);
                pathInstancePath.cubicTo(11.5052f, 15.9487f, 11.5f, 16.0987f, 11.5f, 16.25f);
                pathInstancePath.cubicTo(11.5f, 16.5037f, 11.5145f, 16.7539f, 11.5428f, 17.0f);
                pathInstancePath.lineTo(2.5f, 17.0f);
                pathInstancePath.cubicTo(1.94772f, 17.0f, 1.5f, 16.5523f, 1.5f, 16.0f);
                pathInstancePath.lineTo(1.5f, 5.0f);
                pathInstancePath.cubicTo(1.5f, 4.44772f, 1.94772f, 4.0f, 2.5f, 4.0f);
                pathInstancePath.lineTo(16.0f, 4.0f);
                pathInstancePath.cubicTo(16.5523f, 4.0f, 17.0f, 4.44772f, 17.0f, 5.0f);
                pathInstancePath.lineTo(17.0f, 8.19333f);
                pathInstancePath.lineTo(20.942f, 5.54598f);
                pathInstancePath.cubicTo(21.6064f, 5.09984f, 22.4996f, 5.57591f, 22.4996f, 6.37614f);
                pathInstancePath.close();
                pathInstancePath.moveTo(18.0f, 11.25f);
                pathInstancePath.cubicTo(20.7614f, 11.25f, 23.0f, 13.4886f, 23.0f, 16.25f);
                pathInstancePath.cubicTo(23.0f, 19.0114f, 20.7614f, 21.25f, 18.0f, 21.25f);
                pathInstancePath.cubicTo(15.2386f, 21.25f, 13.0f, 19.0114f, 13.0f, 16.25f);
                pathInstancePath.cubicTo(13.0f, 13.4886f, 15.2386f, 11.25f, 18.0f, 11.25f);
                pathInstancePath.close();
                pathInstancePath.moveTo(14.9222f, 14.0208f);
                pathInstancePath.cubicTo(14.4679f, 14.647f, 14.2f, 15.4172f, 14.2f, 16.25f);
                pathInstancePath.cubicTo(14.2f, 18.3487f, 15.9013f, 20.05f, 18.0f, 20.05f);
                pathInstancePath.cubicTo(18.8328f, 20.05f, 19.603f, 19.7821f, 20.2292f, 19.3278f);
                pathInstancePath.lineTo(14.9222f, 14.0208f);
                pathInstancePath.close();
                pathInstancePath.moveTo(15.7708f, 13.1722f);
                pathInstancePath.cubicTo(16.397f, 12.7179f, 17.1672f, 12.45f, 18.0f, 12.45f);
                pathInstancePath.cubicTo(20.0987f, 12.45f, 21.8f, 14.1513f, 21.8f, 16.25f);
                pathInstancePath.cubicTo(21.8f, 17.0828f, 21.5321f, 17.8531f, 21.0778f, 18.4792f);
                pathInstancePath.lineTo(15.7708f, 13.1722f);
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
