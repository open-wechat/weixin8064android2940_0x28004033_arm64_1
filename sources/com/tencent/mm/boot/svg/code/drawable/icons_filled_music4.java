package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_music4 extends c {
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
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(21.18497f, 5.593624f);
                pathInstancePath.cubicTo(21.188822f, 5.6305904f, 21.1875f, 5.6679134f, 21.181046f, 5.7045155f);
                pathInstancePath.lineTo(18.92888f, 18.477184f);
                pathInstancePath.cubicTo(18.689121f, 19.83692f, 17.392475f, 20.74484f, 16.03274f, 20.505083f);
                pathInstancePath.cubicTo(14.673004f, 20.265326f, 13.765083f, 18.96868f, 14.004841f, 17.608944f);
                pathInstancePath.cubicTo(14.244599f, 16.249208f, 15.541245f, 15.341287f, 16.90098f, 15.581044f);
                pathInstancePath.cubicTo(16.941025f, 15.588105f, 16.983501f, 15.597667f, 17.028412f, 15.60973f);
                pathInstancePath.cubicTo(17.455112f, 15.724352f, 17.893942f, 15.471366f, 18.008568f, 15.044666f);
                pathInstancePath.cubicTo(18.014408f, 15.022923f, 18.01933f, 15.000944f, 18.023321f, 14.978787f);
                pathInstancePath.lineTo(19.02683f, 9.283521f);
                pathInstancePath.lineTo(11.268818f, 10.090618f);
                pathInstancePath.lineTo(9.718313f, 18.883966f);
                pathInstancePath.cubicTo(9.488146f, 20.189312f, 8.28395f, 21.078266f, 6.984976f, 20.935171f);
                pathInstancePath.lineTo(6.8221736f, 20.911865f);
                pathInstancePath.cubicTo(5.462438f, 20.672108f, 4.554517f, 19.375462f, 4.794275f, 18.015726f);
                pathInstancePath.cubicTo(5.034033f, 16.65599f, 6.330679f, 15.748069f, 7.690415f, 15.987826f);
                pathInstancePath.cubicTo(7.7303443f, 15.994867f, 7.772693f, 16.004395f, 7.817461f, 16.016409f);
                pathInstancePath.cubicTo(8.244114f, 16.13121f, 8.683082f, 15.878462f, 8.797937f, 15.451824f);
                pathInstancePath.cubicTo(8.804301f, 15.428186f, 8.809577f, 15.404268f, 8.813751f, 15.380148f);
                pathInstancePath.lineTo(10.306957f, 6.9077296f);
                pathInstancePath.cubicTo(10.3689575f, 6.555943f, 10.656663f, 6.287887f, 11.0119505f, 6.250887f);
                pathInstancePath.lineTo(20.745691f, 5.237208f);
                pathInstancePath.cubicTo(20.965416f, 5.2143254f, 21.162088f, 5.3738985f, 21.18497f, 5.593624f);
                pathInstancePath.close();
                pathInstancePath.moveTo(7.9968905f, 2.7497308f);
                pathInstancePath.cubicTo(8.233397f, 3.7416131f, 7.6210427f, 4.7374187f, 6.6291604f, 4.9739246f);
                pathInstancePath.cubicTo(6.5838647f, 4.984725f, 6.538177f, 4.993808f, 6.492194f, 5.001154f);
                pathInstancePath.lineTo(5.562836f, 5.1496243f);
                pathInstancePath.lineTo(6.9431186f, 10.300907f);
                pathInstancePath.cubicTo(7.229002f, 11.367839f, 6.595837f, 12.464513f, 5.528905f, 12.750397f);
                pathInstancePath.cubicTo(4.4619727f, 13.036281f, 3.3652987f, 12.403115f, 3.079415f, 11.336183f);
                pathInstancePath.cubicTo(2.8065262f, 10.317748f, 3.3710349f, 9.272213f, 4.350872f, 8.930624f);
                pathInstancePath.lineTo(4.4936285f, 8.886693f);
                pathInstancePath.lineTo(4.4936285f, 8.886693f);
                pathInstancePath.cubicTo(4.731164f, 8.823046f, 4.8828583f, 8.598946f, 4.863346f, 8.362249f);
                pathInstancePath.lineTo(4.8478055f, 8.2731f);
                pathInstancePath.lineTo(4.8478055f, 8.2731f);
                pathInstancePath.lineTo(3.6762078f, 3.9038484f);
                pathInstancePath.cubicTo(3.6186173f, 3.6905732f, 3.7448242f, 3.4709928f, 3.9580991f, 3.4134016f);
                pathInstancePath.cubicTo(3.9800189f, 3.4074826f, 4.0024033f, 3.4034405f, 4.025008f, 3.4013119f);
                pathInstancePath.cubicTo(5.076047f, 3.3025703f, 5.8471026f, 3.2148006f, 6.338175f, 3.1380024f);
                pathInstancePath.cubicTo(6.9000273f, 3.0501351f, 7.452933f, 2.9207113f, 7.9968905f, 2.7497308f);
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
