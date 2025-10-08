package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_avatar extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(12.6f, 12.6f);
        pathInstancePath.lineTo(12.6f, 59.4f);
        pathInstancePath.lineTo(59.4f, 59.4f);
        pathInstancePath.lineTo(59.4f, 12.6f);
        pathInstancePath.lineTo(12.6f, 12.6f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.0f, 9.0f);
        pathInstancePath.lineTo(60.0f, 9.0f);
        pathInstancePath.cubicTo(61.656853f, 9.0f, 63.0f, 10.343145f, 63.0f, 12.0f);
        pathInstancePath.lineTo(63.0f, 60.0f);
        pathInstancePath.cubicTo(63.0f, 61.656853f, 61.656853f, 63.0f, 60.0f, 63.0f);
        pathInstancePath.lineTo(12.0f, 63.0f);
        pathInstancePath.cubicTo(10.343145f, 63.0f, 9.0f, 61.656853f, 9.0f, 60.0f);
        pathInstancePath.lineTo(9.0f, 12.0f);
        pathInstancePath.cubicTo(9.0f, 10.343145f, 10.343145f, 9.0f, 12.0f, 9.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(50.28695f, 50.4f);
        pathInstancePath.cubicTo(50.238693f, 50.314686f, 50.19275f, 50.238598f, 50.190292f, 50.23709f);
        pathInstancePath.lineTo(39.923733f, 44.741676f);
        pathInstancePath.cubicTo(36.319508f, 42.88591f, 35.44312f, 38.468994f, 37.965595f, 35.312737f);
        pathInstancePath.lineTo(38.650604f, 34.455616f);
        pathInstancePath.cubicTo(39.34484f, 33.58695f, 39.978947f, 31.234459f, 39.978947f, 29.420372f);
        pathInstancePath.lineTo(39.978947f, 26.000416f);
        pathInstancePath.cubicTo(39.978947f, 23.530258f, 38.151016f, 21.6f, 36.0f, 21.6f);
        pathInstancePath.cubicTo(33.852142f, 21.6f, 32.021053f, 23.531115f, 32.021053f, 25.99916f);
        pathInstancePath.lineTo(32.021053f, 29.418581f);
        pathInstancePath.cubicTo(32.021053f, 31.17479f, 32.689404f, 33.54674f, 33.41562f, 34.455296f);
        pathInstancePath.lineTo(34.100628f, 35.312298f);
        pathInstancePath.cubicTo(36.628113f, 38.47439f, 35.74206f, 42.887615f, 32.184887f, 44.719566f);
        pathInstancePath.lineTo(21.759434f, 50.263042f);
        pathInstancePath.cubicTo(21.781796f, 50.251522f, 21.750141f, 50.319286f, 21.7093f, 50.4f);
        pathInstancePath.lineTo(50.28695f, 50.4f);
        pathInstancePath.close();
        pathInstancePath.moveTo(18.0f, 50.630928f);
        pathInstancePath.cubicTo(18.0f, 49.26075f, 18.943865f, 47.663815f, 20.110922f, 47.062664f);
        pathInstancePath.lineTo(30.494669f, 41.54102f);
        pathInstancePath.cubicTo(32.050106f, 40.739815f, 32.411777f, 38.96526f, 31.288553f, 37.560013f);
        pathInstancePath.lineTo(30.603544f, 36.70301f);
        pathInstancePath.cubicTo(29.209784f, 34.959305f, 28.421053f, 31.698994f, 28.421053f, 29.418581f);
        pathInstancePath.lineTo(28.421053f, 25.99916f);
        pathInstancePath.cubicTo(28.421053f, 21.581347f, 31.82278f, 18.0f, 36.0f, 18.0f);
        pathInstancePath.cubicTo(40.185738f, 18.0f, 43.57895f, 21.58596f, 43.57895f, 26.000416f);
        pathInstancePath.lineTo(43.57895f, 29.420372f);
        pathInstancePath.cubicTo(43.57895f, 31.698591f, 42.85138f, 34.96572f, 41.46283f, 36.703148f);
        pathInstancePath.lineTo(40.77782f, 37.560265f);
        pathInstancePath.cubicTo(39.66083f, 38.9579f, 40.009758f, 40.736794f, 41.571705f, 41.54102f);
        pathInstancePath.lineTo(51.889076f, 47.063114f);
        pathInstancePath.cubicTo(53.05491f, 47.663383f, 54.0f, 49.25034f, 54.0f, 50.630928f);
        pathInstancePath.lineTo(54.0f, 52.105263f);
        pathInstancePath.cubicTo(54.0f, 53.1517f, 53.1517f, 54.0f, 52.105263f, 54.0f);
        pathInstancePath.lineTo(19.894737f, 54.0f);
        pathInstancePath.cubicTo(18.848303f, 54.0f, 18.0f, 53.1517f, 18.0f, 52.105263f);
        pathInstancePath.lineTo(18.0f, 50.630928f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
