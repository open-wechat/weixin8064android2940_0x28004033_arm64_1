package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_nearby extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
        }
        if (i16 != 2) {
            return 0;
        }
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
        pathInstancePath.moveTo(21.0f, 17.4f);
        pathInstancePath.cubicTo(23.15391f, 17.4f, 24.9f, 15.653911f, 24.9f, 13.5f);
        pathInstancePath.cubicTo(24.9f, 11.346089f, 23.15391f, 9.6f, 21.0f, 9.6f);
        pathInstancePath.cubicTo(18.84609f, 9.6f, 17.1f, 11.346089f, 17.1f, 13.5f);
        pathInstancePath.cubicTo(17.1f, 15.653911f, 18.84609f, 17.4f, 21.0f, 17.4f);
        pathInstancePath.close();
        pathInstancePath.moveTo(21.0f, 21.0f);
        pathInstancePath.cubicTo(16.857864f, 21.0f, 13.5f, 17.642136f, 13.5f, 13.5f);
        pathInstancePath.cubicTo(13.5f, 9.357864f, 16.857864f, 6.0f, 21.0f, 6.0f);
        pathInstancePath.cubicTo(25.142136f, 6.0f, 28.5f, 9.357864f, 28.5f, 13.5f);
        pathInstancePath.cubicTo(28.5f, 17.642136f, 25.142136f, 21.0f, 21.0f, 21.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(51.0f, 17.4f);
        pathInstancePath.cubicTo(53.15391f, 17.4f, 54.9f, 15.653911f, 54.9f, 13.5f);
        pathInstancePath.cubicTo(54.9f, 11.346089f, 53.15391f, 9.6f, 51.0f, 9.6f);
        pathInstancePath.cubicTo(48.84609f, 9.6f, 47.1f, 11.346089f, 47.1f, 13.5f);
        pathInstancePath.cubicTo(47.1f, 15.653911f, 48.84609f, 17.4f, 51.0f, 17.4f);
        pathInstancePath.close();
        pathInstancePath.moveTo(51.0f, 21.0f);
        pathInstancePath.cubicTo(46.857864f, 21.0f, 43.5f, 17.642136f, 43.5f, 13.5f);
        pathInstancePath.cubicTo(43.5f, 9.357864f, 46.857864f, 6.0f, 51.0f, 6.0f);
        pathInstancePath.cubicTo(55.142136f, 6.0f, 58.5f, 9.357864f, 58.5f, 13.5f);
        pathInstancePath.cubicTo(58.5f, 17.642136f, 55.142136f, 21.0f, 51.0f, 21.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(18.23489f, 62.4f);
        pathInstancePath.lineTo(23.76511f, 62.4f);
        pathInstancePath.lineTo(27.209145f, 30.25568f);
        pathInstancePath.cubicTo(27.218243f, 30.170757f, 27.222803f, 30.08541f, 27.222803f, 30.0f);
        pathInstancePath.cubicTo(27.222803f, 28.674517f, 26.148285f, 27.6f, 24.822802f, 27.6f);
        pathInstancePath.lineTo(17.177198f, 27.6f);
        pathInstancePath.cubicTo(17.09179f, 27.6f, 17.006441f, 27.604559f, 16.921518f, 27.613659f);
        pathInstancePath.cubicTo(15.603578f, 27.754866f, 14.649648f, 28.937738f, 14.790855f, 30.25568f);
        pathInstancePath.lineTo(18.23489f, 62.4f);
        pathInstancePath.close();
        pathInstancePath.moveTo(17.177198f, 24.0f);
        pathInstancePath.lineTo(24.822802f, 24.0f);
        pathInstancePath.cubicTo(28.13651f, 24.0f, 30.822802f, 26.68629f, 30.822802f, 30.0f);
        pathInstancePath.cubicTo(30.822802f, 30.213522f, 30.811405f, 30.426891f, 30.788658f, 30.639198f);
        pathInstancePath.lineTo(27.287186f, 63.3196f);
        pathInstancePath.cubicTo(27.123856f, 64.84402f, 25.837402f, 66.0f, 24.304258f, 66.0f);
        pathInstancePath.lineTo(17.695742f, 66.0f);
        pathInstancePath.cubicTo(16.162598f, 66.0f, 14.876144f, 64.84402f, 14.712814f, 63.3196f);
        pathInstancePath.lineTo(11.211343f, 30.639198f);
        pathInstancePath.cubicTo(10.858323f, 27.344349f, 13.243148f, 24.387165f, 16.537998f, 24.034145f);
        pathInstancePath.cubicTo(16.750305f, 24.011398f, 16.963676f, 24.0f, 17.177198f, 24.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(53.76511f, 62.4f);
        pathInstancePath.lineTo(57.209145f, 30.25568f);
        pathInstancePath.cubicTo(57.218243f, 30.170757f, 57.2228f, 30.08541f, 57.2228f, 30.0f);
        pathInstancePath.cubicTo(57.2228f, 28.674517f, 56.148285f, 27.6f, 54.822803f, 27.6f);
        pathInstancePath.lineTo(47.177197f, 27.6f);
        pathInstancePath.cubicTo(47.09179f, 27.6f, 47.00644f, 27.604559f, 46.921516f, 27.613659f);
        pathInstancePath.cubicTo(45.603577f, 27.754866f, 44.649647f, 28.937738f, 44.790855f, 30.25568f);
        pathInstancePath.lineTo(48.23489f, 62.4f);
        pathInstancePath.lineTo(53.76511f, 62.4f);
        pathInstancePath.close();
        pathInstancePath.moveTo(47.177197f, 24.0f);
        pathInstancePath.lineTo(54.822803f, 24.0f);
        pathInstancePath.cubicTo(58.136513f, 24.0f, 60.822803f, 26.68629f, 60.822803f, 30.0f);
        pathInstancePath.cubicTo(60.822803f, 30.213522f, 60.811405f, 30.426891f, 60.78866f, 30.639198f);
        pathInstancePath.lineTo(57.287186f, 63.3196f);
        pathInstancePath.cubicTo(57.123856f, 64.84402f, 55.837402f, 66.0f, 54.304256f, 66.0f);
        pathInstancePath.lineTo(47.695744f, 66.0f);
        pathInstancePath.cubicTo(46.162598f, 66.0f, 44.876144f, 64.84402f, 44.712814f, 63.3196f);
        pathInstancePath.lineTo(41.21134f, 30.639198f);
        pathInstancePath.cubicTo(40.858322f, 27.344349f, 43.24315f, 24.387165f, 46.538f, 24.034145f);
        pathInstancePath.cubicTo(46.750305f, 24.011398f, 46.963676f, 24.0f, 47.177197f, 24.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
