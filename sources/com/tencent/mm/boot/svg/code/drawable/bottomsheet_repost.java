package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class bottomsheet_repost extends c {
    private final int width = 144;
    private final int height = 144;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 144;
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
                paintInstancePaint3.setColor(-9276814);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(18.0f, 118.0f);
                pathInstancePath.lineTo(18.0f, 48.0f);
                pathInstancePath.lineTo(37.602036f, 48.0f);
                pathInstancePath.cubicTo(40.250168f, 42.636612f, 43.392544f, 37.607285f, 46.872543f, 34.0f);
                pathInstancePath.lineTo(10.101695f, 34.0f);
                pathInstancePath.cubicTo(6.7315254f, 34.00932f, 4.0f, 36.740845f, 4.0f, 40.0f);
                pathInstancePath.lineTo(4.0f, 125.89831f);
                pathInstancePath.cubicTo(4.0f, 129.26848f, 6.7315254f, 132.0f, 10.101695f, 132.0f);
                pathInstancePath.lineTo(119.932205f, 132.0f);
                pathInstancePath.cubicTo(123.30034f, 132.0f, 126.0339f, 129.26848f, 126.0f, 125.89831f);
                pathInstancePath.lineTo(126.0f, 81.6f);
                pathInstancePath.lineTo(112.0f, 93.62034f);
                pathInstancePath.lineTo(112.0f, 118.0f);
                pathInstancePath.lineTo(18.0f, 118.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(95.0f, 34.411526f);
                pathInstancePath.cubicTo(92.118645f, 34.389153f, 88.57559f, 34.372883f, 85.355934f, 34.372883f);
                pathInstancePath.cubicTo(57.560677f, 34.372883f, 38.688137f, 61.49085f, 38.688137f, 97.42373f);
                pathInstancePath.cubicTo(48.178307f, 75.376274f, 57.458984f, 64.881355f, 95.0f, 64.881355f);
                pathInstancePath.lineTo(95.0f, 87.254234f);
                pathInstancePath.lineTo(140.27118f, 49.627117f);
                pathInstancePath.lineTo(95.0f, 12.0f);
                pathInstancePath.lineTo(95.0f, 34.411526f);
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
