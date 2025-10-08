package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_channels_like_thick extends c {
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
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(33.87176f, 18.193398f);
                pathInstancePath.lineTo(35.030296f, 19.324907f);
                pathInstancePath.lineTo(35.99308f, 20.239637f);
                pathInstancePath.lineTo(37.380127f, 18.915659f);
                pathInstancePath.lineTo(38.1144f, 18.193398f);
                pathInstancePath.cubicTo(43.972263f, 12.335534f, 53.469738f, 12.335534f, 59.327602f, 18.193398f);
                pathInstancePath.cubicTo(65.13098f, 23.996773f, 65.18496f, 33.37236f, 59.48955f, 39.242195f);
                pathInstancePath.lineTo(38.11429f, 60.619694f);
                pathInstancePath.cubicTo(37.032997f, 61.701305f, 35.331314f, 61.78459f, 34.154396f, 60.86958f);
                pathInstancePath.lineTo(33.87176f, 60.619804f);
                pathInstancePath.lineTo(12.495378f, 39.243423f);
                pathInstancePath.cubicTo(6.801199f, 33.37236f, 6.8551817f, 23.996773f, 12.658556f, 18.193398f);
                pathInstancePath.cubicTo(18.51642f, 12.335534f, 28.013895f, 12.335534f, 33.87176f, 18.193398f);
                pathInstancePath.close();
                pathInstancePath.moveTo(31.326176f, 20.738983f);
                pathInstancePath.cubicTo(26.874199f, 16.287006f, 19.656118f, 16.287006f, 15.204141f, 20.738983f);
                pathInstancePath.cubicTo(10.950482f, 24.992641f, 10.75639f, 31.782394f, 14.612329f, 36.230446f);
                pathInstancePath.lineTo(15.040962f, 36.697838f);
                pathInstancePath.lineTo(35.988f, 57.654f);
                pathInstancePath.lineTo(56.90587f, 36.735287f);
                pathInstancePath.cubicTo(61.08883f, 32.42422f, 61.185925f, 25.632872f, 57.222237f, 21.20422f);
                pathInstancePath.lineTo(56.78202f, 20.738983f);
                pathInstancePath.cubicTo(52.330044f, 16.287006f, 45.11196f, 16.287006f, 40.659985f, 20.738983f);
                pathInstancePath.lineTo(39.453827f, 21.917252f);
                pathInstancePath.lineTo(35.99308f, 25.185825f);
                pathInstancePath.lineTo(32.092857f, 21.493258f);
                pathInstancePath.lineTo(31.326176f, 20.738983f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
