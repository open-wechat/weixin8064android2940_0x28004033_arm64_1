package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class lucky_money_mute_icon extends c {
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
                pathInstancePath.moveTo(15.364f, 9.0f);
                pathInstancePath.lineTo(12.182f, 12.182f);
                pathInstancePath.lineTo(24.0f, 24.0f);
                pathInstancePath.lineTo(39.0f, 39.0f);
                pathInstancePath.lineTo(63.0937f, 63.0937f);
                pathInstancePath.lineTo(66.2756f, 59.9117f);
                pathInstancePath.lineTo(57.1724f, 50.8085f);
                pathInstancePath.cubicTo(60.4575f, 46.5094f, 62.1f, 41.46f, 62.1f, 36.0f);
                pathInstancePath.cubicTo(62.1f, 29.4f, 59.4f, 23.1f, 54.9f, 18.6f);
                pathInstancePath.lineTo(54.6f, 18.3f);
                pathInstancePath.lineTo(51.3f, 21.6f);
                pathInstancePath.lineTo(51.6f, 21.9f);
                pathInstancePath.cubicTo(55.2f, 25.8f, 57.3f, 30.6f, 57.3f, 36.0f);
                pathInstancePath.cubicTo(57.3f, 40.2392f, 56.1907f, 44.1085f, 53.827f, 47.463f);
                pathInstancePath.lineTo(51.0712f, 44.7073f);
                pathInstancePath.cubicTo(52.7467f, 42.1132f, 53.7f, 39.0566f, 53.7f, 36.0f);
                pathInstancePath.cubicTo(53.7f, 31.8f, 51.9f, 27.6f, 48.9f, 24.6f);
                pathInstancePath.lineTo(48.6f, 24.3f);
                pathInstancePath.lineTo(45.3f, 27.6f);
                pathInstancePath.lineTo(45.6f, 27.9f);
                pathInstancePath.cubicTo(47.7f, 30.0f, 48.9f, 33.0f, 48.9f, 36.0f);
                pathInstancePath.cubicTo(48.9f, 37.8247f, 48.456f, 39.6495f, 47.6356f, 41.2717f);
                pathInstancePath.lineTo(39.0f, 32.636f);
                pathInstancePath.lineTo(39.0f, 16.2f);
                pathInstancePath.cubicTo(39.0f, 15.3f, 38.7f, 14.7f, 38.1f, 14.1f);
                pathInstancePath.cubicTo(36.9f, 12.9f, 35.1f, 12.9f, 33.9f, 14.1f);
                pathInstancePath.lineTo(27.182f, 20.818f);
                pathInstancePath.lineTo(15.364f, 9.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(9.0f, 25.5f);
                pathInstancePath.lineTo(19.136f, 25.5f);
                pathInstancePath.lineTo(39.0f, 45.364f);
                pathInstancePath.lineTo(39.0f, 55.8f);
                pathInstancePath.cubicTo(39.0f, 57.6f, 37.8f, 58.8f, 36.0f, 58.8f);
                pathInstancePath.cubicTo(35.1f, 58.8f, 34.5f, 58.5f, 33.9f, 57.9f);
                pathInstancePath.lineTo(22.5f, 46.5f);
                pathInstancePath.lineTo(9.0f, 46.5f);
                pathInstancePath.cubicTo(7.2f, 46.5f, 6.0f, 45.3f, 6.0f, 43.5f);
                pathInstancePath.lineTo(6.0f, 28.5f);
                pathInstancePath.cubicTo(6.0f, 26.7f, 7.2f, 25.5f, 9.0f, 25.5f);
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
