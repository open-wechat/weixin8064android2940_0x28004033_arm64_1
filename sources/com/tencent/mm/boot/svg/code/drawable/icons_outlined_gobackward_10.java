package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_gobackward_10 extends c {
    private final int width = 73;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 73;
        }
        if (i16 == 1) {
            return 72;
        }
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
            pathInstancePath.moveTo(42.0482f, 4.47824f);
            pathInstancePath.cubicTo(42.2143f, 4.72554f, 42.303f, 5.0167f, 42.303f, 5.31461f);
            pathInstancePath.lineTo(42.3035f, 10.2952f);
            pathInstancePath.cubicTo(54.9946f, 12.8472f, 64.553f, 24.0574f, 64.553f, 37.5001f);
            pathInstancePath.cubicTo(64.553f, 52.826f, 52.1289f, 65.2501f, 36.803f, 65.2501f);
            pathInstancePath.cubicTo(21.4771f, 65.2501f, 9.05298f, 52.826f, 9.05298f, 37.5001f);
            pathInstancePath.cubicTo(9.05298f, 29.6206f, 12.3574f, 22.2665f, 18.0508f, 17.0447f);
            pathInstancePath.cubicTo(18.9666f, 16.2047f, 20.3899f, 16.2662f, 21.2298f, 17.182f);
            pathInstancePath.cubicTo(22.0697f, 18.0978f, 22.0083f, 19.5211f, 21.0925f, 20.361f);
            pathInstancePath.cubicTo(16.3189f, 24.7392f, 13.553f, 30.8949f, 13.553f, 37.5001f);
            pathInstancePath.cubicTo(13.553f, 50.3407f, 23.9624f, 60.7501f, 36.803f, 60.7501f);
            pathInstancePath.cubicTo(49.6436f, 60.7501f, 60.053f, 50.3407f, 60.053f, 37.5001f);
            pathInstancePath.cubicTo(60.053f, 26.5545f, 52.4892f, 17.3754f, 42.3034f, 14.9046f);
            pathInstancePath.lineTo(42.303f, 20.6856f);
            pathInstancePath.cubicTo(42.303f, 21.5141f, 41.6314f, 22.1856f, 40.803f, 22.1856f);
            pathInstancePath.cubicTo(40.5051f, 22.1856f, 40.2139f, 22.0969f, 39.9666f, 21.9308f);
            pathInstancePath.lineTo(28.5245f, 14.2453f);
            pathInstancePath.cubicTo(27.8368f, 13.7834f, 27.6538f, 12.8514f, 28.1157f, 12.1637f);
            pathInstancePath.cubicTo(28.2241f, 12.0023f, 28.363f, 11.8634f, 28.5245f, 11.7549f);
            pathInstancePath.lineTo(39.9666f, 4.06942f);
            pathInstancePath.cubicTo(40.6543f, 3.60751f, 41.5863f, 3.79054f, 42.0482f, 4.47824f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-16777216);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(29.9722f, 26.8107f);
            pathInstancePath2.cubicTo(30.6453f, 27.1792f, 31.0639f, 27.8855f, 31.0639f, 28.6528f);
            pathInstancePath2.lineTo(31.0639f, 46.5805f);
            pathInstancePath2.cubicTo(31.0639f, 47.7403f, 30.1237f, 48.6805f, 28.9639f, 48.6805f);
            pathInstancePath2.cubicTo(27.8041f, 48.6805f, 26.8639f, 47.7403f, 26.8639f, 46.5805f);
            pathInstancePath2.lineTo(26.8639f, 32.489f);
            pathInstancePath2.lineTo(24.2969f, 34.131f);
            pathInstancePath2.cubicTo(23.3199f, 34.756f, 22.0212f, 34.4706f, 21.3962f, 33.4936f);
            pathInstancePath2.cubicTo(20.7713f, 32.5166f, 21.0567f, 31.2179f, 22.0337f, 30.5929f);
            pathInstancePath2.lineTo(27.8323f, 26.8838f);
            pathInstancePath2.cubicTo(28.4787f, 26.4703f, 29.2992f, 26.4423f, 29.9722f, 26.8107f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint5.setColor(-16777216);
            Path pathInstancePath3 = c.instancePath(looper);
            pathInstancePath3.moveTo(41.2192f, 31.7949f);
            pathInstancePath3.cubicTo(40.2915f, 33.1451f, 39.6591f, 35.1103f, 39.6591f, 37.3709f);
            pathInstancePath3.cubicTo(39.6591f, 39.6315f, 40.2915f, 41.5967f, 41.2192f, 42.9469f);
            pathInstancePath3.cubicTo(42.1494f, 44.3008f, 43.2655f, 44.9096f, 44.303f, 44.9096f);
            pathInstancePath3.cubicTo(45.3405f, 44.9096f, 46.4566f, 44.3008f, 47.3868f, 42.9469f);
            pathInstancePath3.cubicTo(48.3145f, 41.5967f, 48.9469f, 39.6315f, 48.9469f, 37.3709f);
            pathInstancePath3.cubicTo(48.9469f, 35.1103f, 48.3145f, 33.1451f, 47.3868f, 31.7949f);
            pathInstancePath3.cubicTo(46.4566f, 30.441f, 45.3405f, 29.8322f, 44.303f, 29.8322f);
            pathInstancePath3.cubicTo(43.2655f, 29.8322f, 42.1494f, 30.441f, 41.2192f, 31.7949f);
            pathInstancePath3.close();
            pathInstancePath3.moveTo(38.1677f, 29.5288f);
            pathInstancePath3.cubicTo(39.5968f, 27.4488f, 41.7402f, 25.9336f, 44.303f, 25.9336f);
            pathInstancePath3.cubicTo(46.8658f, 25.9336f, 49.0092f, 27.4488f, 50.4383f, 29.5288f);
            pathInstancePath3.cubicTo(51.87f, 31.6126f, 52.6969f, 34.3914f, 52.6969f, 37.3709f);
            pathInstancePath3.cubicTo(52.6969f, 40.3504f, 51.87f, 43.1292f, 50.4383f, 45.213f);
            pathInstancePath3.cubicTo(49.0092f, 47.293f, 46.8658f, 48.8082f, 44.303f, 48.8082f);
            pathInstancePath3.cubicTo(41.7402f, 48.8082f, 39.5968f, 47.293f, 38.1677f, 45.213f);
            pathInstancePath3.cubicTo(36.736f, 43.1292f, 35.9091f, 40.3504f, 35.9091f, 37.3709f);
            pathInstancePath3.cubicTo(35.9091f, 34.3914f, 36.736f, 31.6126f, 38.1677f, 29.5288f);
            pathInstancePath3.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
            canvas.drawPath(pathInstancePath3, paintInstancePaint5);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
