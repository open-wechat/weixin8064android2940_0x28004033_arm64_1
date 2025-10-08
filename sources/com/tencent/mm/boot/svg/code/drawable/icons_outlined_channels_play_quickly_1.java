package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_channels_play_quickly_1 extends c {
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
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(45.612f, 45.576f);
                pathInstancePath.cubicTo(49.196f, 45.576f, 50.988f, 48.032f, 50.988f, 52.944f);
                pathInstancePath.lineTo(50.988f, 55.896f);
                pathInstancePath.cubicTo(50.988f, 60.856f, 49.196f, 63.336f, 45.612f, 63.336f);
                pathInstancePath.cubicTo(42.028f, 63.336f, 40.236f, 60.856f, 40.236f, 55.896f);
                pathInstancePath.lineTo(40.236f, 52.944f);
                pathInstancePath.cubicTo(40.236f, 48.032f, 42.028f, 45.576f, 45.612f, 45.576f);
                pathInstancePath.close();
                pathInstancePath.moveTo(36.828f, 60.0f);
                pathInstancePath.lineTo(36.828f, 63.0f);
                pathInstancePath.lineTo(33.804f, 63.0f);
                pathInstancePath.lineTo(33.804f, 60.0f);
                pathInstancePath.lineTo(36.828f, 60.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(28.932f, 45.912f);
                pathInstancePath.lineTo(28.932f, 63.0f);
                pathInstancePath.lineTo(25.788f, 63.0f);
                pathInstancePath.lineTo(25.788f, 49.992f);
                pathInstancePath.lineTo(22.716f, 52.176f);
                pathInstancePath.lineTo(21.012f, 49.68f);
                pathInstancePath.lineTo(26.076f, 45.912f);
                pathInstancePath.lineTo(28.932f, 45.912f);
                pathInstancePath.close();
                pathInstancePath.moveTo(45.612f, 48.552f);
                pathInstancePath.cubicTo(44.844f, 48.552f, 44.276f, 48.904f, 43.908f, 49.608f);
                pathInstancePath.cubicTo(43.54f, 50.312f, 43.356f, 51.392f, 43.356f, 52.848f);
                pathInstancePath.lineTo(43.356f, 55.992f);
                pathInstancePath.cubicTo(43.356f, 57.48f, 43.54f, 58.576f, 43.908f, 59.28f);
                pathInstancePath.cubicTo(44.276f, 59.984f, 44.844f, 60.336f, 45.612f, 60.336f);
                pathInstancePath.cubicTo(46.38f, 60.336f, 46.948f, 59.98f, 47.316f, 59.268f);
                pathInstancePath.cubicTo(47.684f, 58.556f, 47.868f, 57.464f, 47.868f, 55.992f);
                pathInstancePath.lineTo(47.868f, 52.848f);
                pathInstancePath.cubicTo(47.868f, 51.392f, 47.68f, 50.312f, 47.304f, 49.608f);
                pathInstancePath.cubicTo(46.928f, 48.904f, 46.364f, 48.552f, 45.612f, 48.552f);
                pathInstancePath.close();
                pathInstancePath.moveTo(36.0f, 6.0f);
                pathInstancePath.cubicTo(52.568542f, 6.0f, 66.0f, 19.431458f, 66.0f, 36.0f);
                pathInstancePath.cubicTo(66.0f, 40.82369f, 64.86155f, 45.381477f, 62.838688f, 49.419334f);
                pathInstancePath.lineTo(59.618267f, 47.80858f);
                pathInstancePath.cubicTo(61.39825f, 44.255367f, 62.4f, 40.24467f, 62.4f, 36.0f);
                pathInstancePath.cubicTo(62.4f, 21.419683f, 50.58032f, 9.6f, 36.0f, 9.6f);
                pathInstancePath.cubicTo(21.419683f, 9.6f, 9.6f, 21.419683f, 9.6f, 36.0f);
                pathInstancePath.cubicTo(9.6f, 40.245068f, 10.601939f, 44.256123f, 12.3822365f, 47.80958f);
                pathInstancePath.lineTo(9.161311f, 49.419334f);
                pathInstancePath.cubicTo(7.138447f, 45.381477f, 6.0f, 40.82369f, 6.0f, 36.0f);
                pathInstancePath.cubicTo(6.0f, 19.431458f, 19.431458f, 6.0f, 36.0f, 6.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(36.0f, 15.0f);
                pathInstancePath.cubicTo(36.845173f, 15.0f, 37.546654f, 15.653162f, 37.60687f, 16.496187f);
                pathInstancePath.lineTo(37.60687f, 16.496187f);
                pathInstancePath.lineTo(38.745247f, 32.434105f);
                pathInstancePath.cubicTo(39.812473f, 33.25694f, 40.5f, 34.54818f, 40.5f, 36.0f);
                pathInstancePath.cubicTo(40.5f, 38.485283f, 38.485283f, 40.5f, 36.0f, 40.5f);
                pathInstancePath.cubicTo(33.514717f, 40.5f, 31.5f, 38.485283f, 31.5f, 36.0f);
                pathInstancePath.cubicTo(31.5f, 34.548634f, 32.1871f, 33.257744f, 33.253757f, 32.43487f);
                pathInstancePath.lineTo(34.39313f, 16.496187f);
                pathInstancePath.cubicTo(34.453346f, 15.653162f, 35.154827f, 15.0f, 36.0f, 15.0f);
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
