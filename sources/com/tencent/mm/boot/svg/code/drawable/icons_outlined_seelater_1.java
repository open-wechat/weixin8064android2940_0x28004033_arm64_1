package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_seelater_1 extends c {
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
        pathInstancePath.moveTo(43.5f, 58.1722f);
        pathInstancePath.cubicTo(41.1456f, 58.9684f, 38.6232f, 59.4f, 36.0f, 59.4f);
        pathInstancePath.cubicTo(23.0765f, 59.4f, 12.6f, 48.9235f, 12.6f, 36.0f);
        pathInstancePath.cubicTo(12.6f, 23.0765f, 23.0765f, 12.6f, 36.0f, 12.6f);
        pathInstancePath.cubicTo(48.9235f, 12.6f, 59.4f, 23.0765f, 59.4f, 36.0f);
        pathInstancePath.cubicTo(59.4f, 38.1798f, 59.1019f, 40.29f, 58.5443f, 42.2921f);
        pathInstancePath.lineTo(61.716f, 44.2511f);
        pathInstancePath.cubicTo(62.5498f, 41.6502f, 63.0f, 38.8777f, 63.0f, 36.0f);
        pathInstancePath.cubicTo(63.0f, 21.0883f, 50.9117f, 9.0f, 36.0f, 9.0f);
        pathInstancePath.cubicTo(21.0883f, 9.0f, 9.0f, 21.0883f, 9.0f, 36.0f);
        pathInstancePath.cubicTo(9.0f, 50.9117f, 21.0883f, 63.0f, 36.0f, 63.0f);
        pathInstancePath.cubicTo(38.6024f, 63.0f, 41.1188f, 62.6318f, 43.5f, 61.9447f);
        pathInstancePath.lineTo(43.5f, 58.1722f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(37.7997f, 20.9997f);
        pathInstancePath2.cubicTo(37.7997f, 20.0056f, 36.9938f, 19.1997f, 35.9997f, 19.1997f);
        pathInstancePath2.cubicTo(35.0056f, 19.1997f, 34.1997f, 20.0056f, 34.1997f, 20.9997f);
        pathInstancePath2.lineTo(34.1997f, 36.7453f);
        pathInstancePath2.lineTo(40.7269f, 43.2725f);
        pathInstancePath2.cubicTo(41.4299f, 43.9754f, 42.5696f, 43.9754f, 43.2725f, 43.2725f);
        pathInstancePath2.cubicTo(43.9754f, 42.5696f, 43.9754f, 41.4299f, 43.2725f, 40.7269f);
        pathInstancePath2.lineTo(37.7997f, 35.2541f);
        pathInstancePath2.lineTo(37.7997f, 20.9997f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(51.0472f, 43.0117f);
        pathInstancePath2.cubicTo(50.3821f, 42.5768f, 49.5f, 43.054f, 49.5f, 43.8486f);
        pathInstancePath2.lineTo(49.5f, 65.6514f);
        pathInstancePath2.cubicTo(49.5f, 66.446f, 50.3821f, 66.9232f, 51.0472f, 66.4883f);
        pathInstancePath2.lineTo(67.7199f, 55.587f);
        pathInstancePath2.cubicTo(68.3236f, 55.1923f, 68.3236f, 54.3077f, 67.7199f, 53.913f);
        pathInstancePath2.lineTo(51.0472f, 43.0117f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
