package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_music_album extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(39.7975f, 25.2227f);
        pathInstancePath.cubicTo(39.7975f, 24.2286f, 38.9917f, 23.4227f, 37.9975f, 23.4227f);
        pathInstancePath.cubicTo(37.0034f, 23.4227f, 36.1975f, 24.2286f, 36.1975f, 25.2227f);
        pathInstancePath.lineTo(36.1975f, 41.9695f);
        pathInstancePath.cubicTo(34.75f, 41.4592f, 33.0349f, 41.4588f, 31.3842f, 42.0895f);
        pathInstancePath.cubicTo(28.0367f, 43.3684f, 26.2219f, 46.758f, 27.3307f, 49.6604f);
        pathInstancePath.cubicTo(28.4396f, 52.5628f, 32.0522f, 53.8789f, 35.3998f, 52.5999f);
        pathInstancePath.cubicTo(37.9972f, 51.6076f, 39.6718f, 49.3445f, 39.7739f, 47.0243f);
        pathInstancePath.cubicTo(39.7895f, 46.9291f, 39.7975f, 46.8315f, 39.7975f, 46.7319f);
        pathInstancePath.lineTo(39.7975f, 33.16f);
        pathInstancePath.cubicTo(39.7975f, 32.7212f, 40.2531f, 32.4308f, 40.6508f, 32.616f);
        pathInstancePath.lineTo(43.7716f, 34.0692f);
        pathInstancePath.cubicTo(44.6728f, 34.4889f, 45.7436f, 34.0985f, 46.1632f, 33.1973f);
        pathInstancePath.cubicTo(46.5829f, 32.2961f, 46.1925f, 31.2254f, 45.2913f, 30.8057f);
        pathInstancePath.lineTo(40.6643f, 28.6512f);
        pathInstancePath.cubicTo(40.1356f, 28.405f, 39.7975f, 27.8746f, 39.7975f, 27.2914f);
        pathInstancePath.lineTo(39.7975f, 25.2227f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(6.0f, 9.0f);
        pathInstancePath2.cubicTo(6.0f, 7.34315f, 7.34315f, 6.0f, 9.0f, 6.0f);
        pathInstancePath2.lineTo(63.0f, 6.0f);
        pathInstancePath2.cubicTo(64.6569f, 6.0f, 66.0f, 7.34315f, 66.0f, 9.0f);
        pathInstancePath2.lineTo(66.0f, 63.0f);
        pathInstancePath2.cubicTo(66.0f, 64.6569f, 64.6569f, 66.0f, 63.0f, 66.0f);
        pathInstancePath2.lineTo(9.0f, 66.0f);
        pathInstancePath2.cubicTo(7.34315f, 66.0f, 6.0f, 64.6569f, 6.0f, 63.0f);
        pathInstancePath2.lineTo(6.0f, 9.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(9.6f, 62.4f);
        pathInstancePath2.lineTo(9.6f, 9.6f);
        pathInstancePath2.lineTo(62.4f, 9.6f);
        pathInstancePath2.lineTo(62.4f, 62.4f);
        pathInstancePath2.lineTo(9.6f, 62.4f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
