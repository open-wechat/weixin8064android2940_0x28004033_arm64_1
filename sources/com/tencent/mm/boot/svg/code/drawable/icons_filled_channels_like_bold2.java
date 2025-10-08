package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_channels_like_bold2 extends c {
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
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
                pathInstancePath.moveTo(29.62912f, 22.436039f);
                pathInstancePath.cubicTo(26.1144f, 18.92132f, 20.415916f, 18.92132f, 16.901197f, 22.436039f);
                pathInstancePath.cubicTo(13.562268f, 25.774967f, 13.391701f, 31.093847f, 16.351715f, 34.57543f);
                pathInstancePath.lineTo(16.738018f, 35.000782f);
                pathInstancePath.lineTo(35.991f, 54.255f);
                pathInstancePath.lineTo(55.183414f, 35.064014f);
                pathInstancePath.cubicTo(58.466125f, 31.680769f, 58.56064f, 26.36075f, 55.48582f, 22.863438f);
                pathInstancePath.lineTo(55.084965f, 22.436039f);
                pathInstancePath.cubicTo(51.710835f, 19.061909f, 46.324146f, 18.926945f, 42.757923f, 22.061974f);
                pathInstancePath.lineTo(42.321907f, 22.470886f);
                pathInstancePath.lineTo(41.522945f, 23.255825f);
                pathInstancePath.lineTo(36.002728f, 28.525042f);
                pathInstancePath.lineTo(30.838024f, 23.617325f);
                pathInstancePath.lineTo(29.62912f, 22.436039f);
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
