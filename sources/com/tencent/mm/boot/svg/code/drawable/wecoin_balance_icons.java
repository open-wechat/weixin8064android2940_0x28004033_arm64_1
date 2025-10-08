package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class wecoin_balance_icons extends c {
    private final int width = 20;
    private final int height = 20;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 20;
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
                paintInstancePaint3.setColor(-8727808);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(14.660116f, 5.9295855f);
                pathInstancePath.cubicTo(13.89521f, 5.1705894f, 12.896751f, 4.7460914f, 11.80079f, 4.6335917f);
                pathInstancePath.cubicTo(11.662472f, 4.96959f, 11.447815f, 5.349088f, 11.123562f, 5.793086f);
                pathInstancePath.cubicTo(10.205221f, 7.0515804f, 8.798612f, 7.6478276f, 8.798612f, 7.6478276f);
                pathInstancePath.cubicTo(8.798612f, 7.6478276f, 10.273247f, 6.090085f, 10.4478445f, 4.599842f);
                pathInstancePath.cubicTo(10.534765f, 3.8580954f, 10.381331f, 2.9341f, 10.048763f, 2.6003513f);
                pathInstancePath.cubicTo(9.850735f, 2.4001024f, 9.511364f, 2.5171018f, 9.483398f, 2.7961006f);
                pathInstancePath.cubicTo(9.438804f, 3.2535982f, 9.267229f, 3.8798454f, 8.818263f, 4.4738426f);
                pathInstancePath.cubicTo(8.458486f, 4.9500904f, 7.6950917f, 5.499088f, 7.422235f, 5.687337f);
                pathInstancePath.cubicTo(6.764658f, 6.070585f, 6.130512f, 6.5505824f, 5.547763f, 7.12883f);
                pathInstancePath.cubicTo(2.698263f, 9.956316f, 2.1570847f, 14.004797f, 4.3399377f, 16.170786f);
                pathInstancePath.cubicTo(6.5220346f, 18.336027f, 10.602035f, 17.79978f, 13.451535f, 14.971542f);
                pathInstancePath.cubicTo(16.30179f, 12.143306f, 16.842968f, 8.095575f, 14.660116f, 5.9295855f);
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
