package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class biz_profile_verified_news_icon extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 16;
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
                paintInstancePaint3.setColor(-1);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(7.99999f, 13.3333f);
                pathInstancePath.cubicTo(10.9455f, 13.3333f, 13.3333f, 10.9455f, 13.3333f, 8.00001f);
                pathInstancePath.cubicTo(13.3333f, 5.05449f, 10.9455f, 2.66667f, 7.99999f, 2.66667f);
                pathInstancePath.cubicTo(5.05447f, 2.66667f, 2.66666f, 5.05449f, 2.66666f, 8.00001f);
                pathInstancePath.cubicTo(2.66666f, 10.9455f, 5.05447f, 13.3333f, 7.99999f, 13.3333f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-65536);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(8.00003f, 14.8f);
                pathInstancePath2.cubicTo(11.7556f, 14.8f, 14.8f, 11.7556f, 14.8f, 8.00002f);
                pathInstancePath2.cubicTo(14.8f, 4.24448f, 11.7556f, 1.20003f, 8.00003f, 1.20003f);
                pathInstancePath2.cubicTo(4.2445f, 1.20003f, 1.20004f, 4.24448f, 1.20004f, 8.00002f);
                pathInstancePath2.cubicTo(1.20004f, 11.7556f, 4.2445f, 14.8f, 8.00003f, 14.8f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(7.96319f, 10.3807f);
                pathInstancePath2.lineTo(6.09399f, 5.13331f);
                pathInstancePath2.lineTo(4.66668f, 5.13331f);
                pathInstancePath2.lineTo(7.19517f, 11.8f);
                pathInstancePath2.lineTo(8.80134f, 11.8f);
                pathInstancePath2.lineTo(11.3333f, 5.13331f);
                pathInstancePath2.lineTo(9.90252f, 5.13331f);
                pathInstancePath2.lineTo(8.03683f, 10.3807f);
                pathInstancePath2.lineTo(7.96319f, 10.3807f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
