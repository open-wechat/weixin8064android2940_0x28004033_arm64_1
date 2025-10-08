package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_feed_dislike_new extends c {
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
                paintInstancePaint3.setColor(-16777216);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(12.658556f, 17.32395f);
                pathInstancePath.cubicTo(17.9993f, 11.983208f, 26.45697f, 11.463497f, 32.39344f, 16.025959f);
                pathInstancePath.lineTo(32.96079f, 16.47753f);
                pathInstancePath.cubicTo(33.04267f, 16.546074f, 33.11821f, 16.611471f, 33.187397f, 16.674042f);
                pathInstancePath.lineTo(33.375893f, 16.853596f);
                pathInstancePath.lineTo(30.813261f, 19.382017f);
                pathInstancePath.lineTo(30.52293f, 19.13447f);
                pathInstancePath.lineTo(30.199705f, 18.880346f);
                pathInstancePath.cubicTo(25.692f, 15.415958f, 19.262644f, 15.811032f, 15.204141f, 19.869535f);
                pathInstancePath.cubicTo(11.1116495f, 23.962027f, 10.75865f, 30.441008f, 14.223859f, 34.888336f);
                pathInstancePath.lineTo(14.6245985f, 35.373898f);
                pathInstancePath.lineTo(15.041107f, 35.828537f);
                pathInstancePath.lineTo(35.991f, 56.78155f);
                pathInstancePath.lineTo(56.90587f, 35.865837f);
                pathInstancePath.cubicTo(61.09029f, 31.55327f, 61.184597f, 24.76189f, 57.222095f, 20.33462f);
                pathInstancePath.lineTo(56.78202f, 19.869535f);
                pathInstancePath.cubicTo(52.6417f, 15.729217f, 46.079338f, 15.425817f, 41.612907f, 19.014229f);
                pathInstancePath.lineTo(41.125492f, 19.42896f);
                pathInstancePath.lineTo(40.638657f, 19.890686f);
                pathInstancePath.lineTo(39.865818f, 20.65031f);
                pathInstancePath.lineTo(37.26429f, 23.133064f);
                pathInstancePath.lineTo(35.265f, 25.116552f);
                pathInstancePath.lineTo(41.036255f, 31.688015f);
                pathInstancePath.cubicTo(41.72483f, 32.4725f, 41.723717f, 33.625687f, 41.081173f, 34.406227f);
                pathInstancePath.lineTo(40.843304f, 34.65159f);
                pathInstancePath.lineTo(35.355f, 39.23455f);
                pathInstancePath.lineTo(38.324383f, 46.980595f);
                pathInstancePath.lineTo(34.9628f, 48.268913f);
                pathInstancePath.lineTo(31.610716f, 39.522392f);
                pathInstancePath.cubicTo(31.329624f, 38.788944f, 31.483654f, 37.970127f, 31.988134f, 37.391407f);
                pathInstancePath.lineTo(32.225548f, 37.15903f);
                pathInstancePath.lineTo(37.314f, 32.90755f);
                pathInstancePath.lineTo(31.631512f, 26.430605f);
                pathInstancePath.cubicTo(30.972692f, 25.680025f, 30.941782f, 24.584719f, 31.516209f, 23.80316f);
                pathInstancePath.lineTo(31.730072f, 23.555164f);
                pathInstancePath.lineTo(34.753128f, 20.55376f);
                pathInstancePath.lineTo(37.360966f, 18.064774f);
                pathInstancePath.lineTo(38.137444f, 17.301683f);
                pathInstancePath.lineTo(38.68162f, 16.785994f);
                pathInstancePath.cubicTo(44.601494f, 11.45386f, 53.67758f, 11.673928f, 59.327602f, 17.32395f);
                pathInstancePath.cubicTo(64.94703f, 22.943377f, 65.18365f, 31.92952f, 59.974842f, 37.846497f);
                pathInstancePath.lineTo(59.470562f, 38.392025f);
                pathInstancePath.lineTo(37.973045f, 59.877323f);
                pathInstancePath.lineTo(37.620205f, 60.149483f);
                pathInstancePath.cubicTo(36.662056f, 60.76835f, 35.43806f, 60.787308f, 34.39102f, 60.1489f);
                pathInstancePath.lineTo(34.049168f, 59.91167f);
                pathInstancePath.lineTo(33.790787f, 59.674217f);
                pathInstancePath.lineTo(12.443951f, 38.32038f);
                pathInstancePath.lineTo(11.9448805f, 37.77742f);
                pathInstancePath.cubicTo(6.78132f, 31.86755f, 7.0739346f, 22.908573f, 12.658556f, 17.32395f);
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
