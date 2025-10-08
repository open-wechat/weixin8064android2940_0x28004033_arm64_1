package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_icons_outlined_cast_screen_2 extends c {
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(37.8585f, 42.2231f);
                pathInstancePath.lineTo(52.1415f, 60.0768f);
                pathInstancePath.cubicTo(53.1679f, 61.3599f, 52.6327f, 62.4f, 50.9926f, 62.4f);
                pathInstancePath.lineTo(21.0074f, 62.4f);
                pathInstancePath.cubicTo(19.3465f, 62.4f, 18.844f, 61.345f, 19.8585f, 60.0768f);
                pathInstancePath.lineTo(34.1415f, 42.2231f);
                pathInstancePath.cubicTo(35.1679f, 40.9401f, 36.844f, 40.955f, 37.8585f, 42.2231f);
                pathInstancePath.close();
                pathInstancePath.moveTo(36.0f, 45.6628f);
                pathInstancePath.lineTo(25.4902f, 58.8f);
                pathInstancePath.lineTo(46.5098f, 58.8f);
                pathInstancePath.lineTo(36.0f, 45.6628f);
                pathInstancePath.close();
                pathInstancePath.moveTo(63.0f, 9.0f);
                pathInstancePath.cubicTo(64.6569f, 9.0f, 66.0f, 10.3431f, 66.0f, 12.0f);
                pathInstancePath.lineTo(66.0f, 51.0f);
                pathInstancePath.cubicTo(66.0f, 52.6569f, 64.6569f, 54.0f, 63.0f, 54.0f);
                pathInstancePath.lineTo(54.0f, 54.0f);
                pathInstancePath.lineTo(54.0f, 50.397f);
                pathInstancePath.lineTo(62.4f, 50.4f);
                pathInstancePath.lineTo(62.4f, 12.6f);
                pathInstancePath.lineTo(9.6f, 12.6f);
                pathInstancePath.lineTo(9.6f, 50.4f);
                pathInstancePath.lineTo(18.0f, 50.397f);
                pathInstancePath.lineTo(18.0f, 54.0f);
                pathInstancePath.lineTo(9.0f, 54.0f);
                pathInstancePath.cubicTo(7.34315f, 54.0f, 6.0f, 52.6569f, 6.0f, 51.0f);
                pathInstancePath.lineTo(6.0f, 12.0f);
                pathInstancePath.cubicTo(6.0f, 10.3431f, 7.34315f, 9.0f, 9.0f, 9.0f);
                pathInstancePath.lineTo(63.0f, 9.0f);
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
