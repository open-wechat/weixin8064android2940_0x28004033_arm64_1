package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class biz_heart_medium_darkmode extends c {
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-1);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(11.2905f, 6.26451f);
                pathInstancePath.lineTo(11.6766f, 6.64168f);
                pathInstancePath.lineTo(11.9976f, 6.94659f);
                pathInstancePath.lineTo(12.4599f, 6.50527f);
                pathInstancePath.lineTo(12.7047f, 6.26451f);
                pathInstancePath.cubicTo(14.6573f, 4.31189f, 17.8231f, 4.31189f, 19.7758f, 6.26451f);
                pathInstancePath.cubicTo(21.7102f, 8.19897f, 21.7282f, 11.3242f, 19.8297f, 13.2808f);
                pathInstancePath.lineTo(12.7046f, 20.4066f);
                pathInstancePath.cubicTo(12.3442f, 20.7671f, 11.777f, 20.7949f, 11.3847f, 20.4899f);
                pathInstancePath.lineTo(11.2905f, 20.4067f);
                pathInstancePath.lineTo(4.16501f, 13.2812f);
                pathInstancePath.cubicTo(2.26695f, 11.3242f, 2.28494f, 8.19897f, 4.2194f, 6.26451f);
                pathInstancePath.cubicTo(6.17202f, 4.31189f, 9.33785f, 4.31189f, 11.2905f, 6.26451f);
                pathInstancePath.close();
                pathInstancePath.moveTo(10.2298f, 7.32518f);
                pathInstancePath.cubicTo(8.86297f, 5.95834f, 6.6469f, 5.95834f, 5.28006f, 7.32518f);
                pathInstancePath.cubicTo(3.97578f, 8.62945f, 3.91468f, 10.7104f, 5.08999f, 12.0723f);
                pathInstancePath.lineTo(5.22567f, 12.2205f);
                pathInstancePath.lineTo(11.9949f, 18.994f);
                pathInstancePath.lineTo(18.7532f, 12.2362f);
                pathInstancePath.cubicTo(20.0357f, 10.9144f, 20.0671f, 8.83299f, 18.8549f, 7.47322f);
                pathInstancePath.lineTo(18.7151f, 7.32518f);
                pathInstancePath.cubicTo(17.3971f, 6.00716f, 15.2894f, 5.96008f, 13.9071f, 7.19177f);
                pathInstancePath.lineTo(13.7566f, 7.33389f);
                pathInstancePath.lineTo(13.4956f, 7.59031f);
                pathInstancePath.lineTo(12.0f, 9.01795f);
                pathInstancePath.lineTo(10.6286f, 7.71479f);
                pathInstancePath.lineTo(10.2298f, 7.32518f);
                pathInstancePath.close();
                canvas.saveLayerAlpha(null, 76, 31);
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
