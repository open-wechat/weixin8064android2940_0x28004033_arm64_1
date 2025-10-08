package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_pause_cricle extends c {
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
        pathInstancePath.moveTo(36.0f, 66.0f);
        pathInstancePath.cubicTo(52.5685f, 66.0f, 66.0f, 52.5685f, 66.0f, 36.0f);
        pathInstancePath.cubicTo(66.0f, 19.4315f, 52.5685f, 6.0f, 36.0f, 6.0f);
        pathInstancePath.cubicTo(19.4315f, 6.0f, 6.0f, 19.4315f, 6.0f, 36.0f);
        pathInstancePath.cubicTo(6.0f, 52.5685f, 19.4315f, 66.0f, 36.0f, 66.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(36.0f, 62.4f);
        pathInstancePath.cubicTo(50.5803f, 62.4f, 62.4f, 50.5803f, 62.4f, 36.0f);
        pathInstancePath.cubicTo(62.4f, 21.4197f, 50.5803f, 9.6f, 36.0f, 9.6f);
        pathInstancePath.cubicTo(21.4197f, 9.6f, 9.6f, 21.4197f, 9.6f, 36.0f);
        pathInstancePath.cubicTo(9.6f, 50.5803f, 21.4197f, 62.4f, 36.0f, 62.4f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(29.7002f, 23.4004f);
        pathInstancePath2.lineTo(27.3002f, 23.4004f);
        pathInstancePath2.cubicTo(26.1404f, 23.4004f, 25.2002f, 24.3406f, 25.2002f, 25.5004f);
        pathInstancePath2.lineTo(25.2002f, 46.5004f);
        pathInstancePath2.cubicTo(25.2002f, 47.6602f, 26.1404f, 48.6004f, 27.3002f, 48.6004f);
        pathInstancePath2.lineTo(29.7002f, 48.6004f);
        pathInstancePath2.cubicTo(30.86f, 48.6004f, 31.8002f, 47.6602f, 31.8002f, 46.5004f);
        pathInstancePath2.lineTo(31.8002f, 25.5004f);
        pathInstancePath2.cubicTo(31.8002f, 24.3406f, 30.86f, 23.4004f, 29.7002f, 23.4004f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(42.3002f, 23.4004f);
        pathInstancePath3.lineTo(44.7002f, 23.4004f);
        pathInstancePath3.cubicTo(45.86f, 23.4004f, 46.8002f, 24.3406f, 46.8002f, 25.5004f);
        pathInstancePath3.lineTo(46.8002f, 46.5004f);
        pathInstancePath3.cubicTo(46.8002f, 47.6602f, 45.86f, 48.6004f, 44.7002f, 48.6004f);
        pathInstancePath3.lineTo(42.3002f, 48.6004f);
        pathInstancePath3.cubicTo(41.1404f, 48.6004f, 40.2002f, 47.6602f, 40.2002f, 46.5004f);
        pathInstancePath3.lineTo(40.2002f, 25.5004f);
        pathInstancePath3.cubicTo(40.2002f, 24.3406f, 41.1404f, 23.4004f, 42.3002f, 23.4004f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
