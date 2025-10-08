package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class biz_finder_red_packet extends c {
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
                paintInstancePaint3.setColor(-372399);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(13.5f, 8.75149f);
                pathInstancePath.lineTo(12.0311f, 8.75149f);
                pathInstancePath.cubicTo(12.1352f, 8.54415f, 12.1938f, 8.30977f, 12.1938f, 8.06133f);
                pathInstancePath.cubicTo(12.1938f, 7.21422f, 11.5121f, 6.52993f, 10.6741f, 6.52993f);
                pathInstancePath.cubicTo(10.259f, 6.52993f, 9.86934f, 6.69916f, 9.58508f, 6.99323f);
                pathInstancePath.cubicTo(8.72588f, 7.85576f, 8.3398f, 8.24353f, 8.00001f, 8.58458f);
                pathInstancePath.lineTo(6.3806f, 6.95894f);
                pathInstancePath.cubicTo(6.09366f, 6.68304f, 5.72113f, 6.52993f, 5.32607f, 6.52993f);
                pathInstancePath.cubicTo(4.48806f, 6.52993f, 3.80619f, 7.21422f, 3.80619f, 8.06133f);
                pathInstancePath.cubicTo(3.80619f, 8.30977f, 3.86495f, 8.54415f, 3.96891f, 8.75149f);
                pathInstancePath.lineTo(2.50001f, 8.75149f);
                pathInstancePath.lineTo(2.50001f, 2.96628f);
                pathInstancePath.cubicTo(2.50001f, 2.57865f, 2.76965f, 2.12287f, 3.11454f, 1.95118f);
                pathInstancePath.cubicTo(3.11454f, 1.95118f, 3.14324f, 1.9352f, 3.23554f, 1.89586f);
                pathInstancePath.cubicTo(4.52227f, 1.34706f, 6.18193f, 1.0f, 8.00001f, 1.0f);
                pathInstancePath.cubicTo(9.81582f, 1.0f, 11.4782f, 1.33491f, 12.7595f, 1.89368f);
                pathInstancePath.cubicTo(12.8369f, 1.92741f, 12.8815f, 1.94927f, 12.8815f, 1.94927f);
                pathInstancePath.cubicTo(13.2231f, 2.12341f, 13.5f, 2.57879f, 13.5f, 2.96628f);
                pathInstancePath.lineTo(13.5f, 8.75149f);
                pathInstancePath.close();
                pathInstancePath.moveTo(13.5f, 9.59145f);
                pathInstancePath.lineTo(13.5f, 14.3f);
                pathInstancePath.cubicTo(13.5f, 14.6875f, 13.1943f, 15.0f, 12.812f, 15.0f);
                pathInstancePath.lineTo(3.18804f, 15.0f);
                pathInstancePath.cubicTo(2.808f, 15.0f, 2.5f, 14.6873f, 2.5f, 14.3f);
                pathInstancePath.lineTo(2.5f, 9.59145f);
                pathInstancePath.lineTo(5.2614f, 9.59145f);
                pathInstancePath.cubicTo(5.28287f, 9.59241f, 5.30446f, 9.59282f, 5.32606f, 9.59282f);
                pathInstancePath.lineTo(6.99551f, 9.59282f);
                pathInstancePath.cubicTo(6.41345f, 10.1719f, 5.51816f, 10.9309f, 4.31259f, 11.8659f);
                pathInstancePath.lineTo(4.81241f, 12.534f);
                pathInstancePath.cubicTo(6.06655f, 11.5614f, 6.99726f, 10.7707f, 7.60789f, 10.1579f);
                pathInstancePath.lineTo(8.0f, 9.76423f);
                pathInstancePath.cubicTo(8.11617f, 9.88088f, 8.2467f, 10.0119f, 8.4007f, 10.1663f);
                pathInstancePath.cubicTo(9.00932f, 10.7774f, 9.93721f, 11.5654f, 11.1877f, 12.5342f);
                pathInstancePath.lineTo(11.6873f, 11.8657f);
                pathInstancePath.cubicTo(10.4797f, 10.93f, 9.5844f, 10.1711f, 9.00449f, 9.59282f);
                pathInstancePath.lineTo(10.6741f, 9.59282f);
                pathInstancePath.cubicTo(10.6958f, 9.59282f, 10.7173f, 9.59241f, 10.7387f, 9.59145f);
                pathInstancePath.lineTo(13.5f, 9.59145f);
                pathInstancePath.close();
                pathInstancePath.moveTo(10.7182f, 8.75143f);
                pathInstancePath.lineTo(9.00887f, 8.75143f);
                pathInstancePath.lineTo(10.1688f, 7.58691f);
                pathInstancePath.cubicTo(10.3036f, 7.44745f, 10.4821f, 7.36987f, 10.6742f, 7.36987f);
                pathInstancePath.cubicTo(11.0592f, 7.36987f, 11.3688f, 7.68088f, 11.3688f, 8.06127f);
                pathInstancePath.cubicTo(11.3688f, 8.42732f, 11.0825f, 8.72876f, 10.7182f, 8.75143f);
                pathInstancePath.lineTo(10.7182f, 8.75143f);
                pathInstancePath.close();
                pathInstancePath.moveTo(5.28211f, 8.75143f);
                pathInstancePath.cubicTo(4.91777f, 8.72876f, 4.63136f, 8.42718f, 4.63136f, 8.06127f);
                pathInstancePath.cubicTo(4.63136f, 7.68088f, 4.94111f, 7.36987f, 5.32611f, 7.36987f);
                pathInstancePath.cubicTo(5.50895f, 7.36987f, 5.67945f, 7.43994f, 5.80796f, 7.56341f);
                pathInstancePath.cubicTo(6.35675f, 8.11426f, 6.71506f, 8.47417f, 6.99127f, 8.75143f);
                pathInstancePath.lineTo(5.28211f, 8.75143f);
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
