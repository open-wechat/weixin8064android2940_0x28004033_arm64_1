package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class settings extends c {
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
        pathInstancePath.moveTo(56.9808f, 48.6911f);
        pathInstancePath.cubicTo(57.2902f, 48.5125f, 57.4808f, 48.1823f, 57.4808f, 47.8251f);
        pathInstancePath.lineTo(57.4808f, 24.1759f);
        pathInstancePath.cubicTo(57.4808f, 23.8186f, 57.2902f, 23.4885f, 56.9808f, 23.3099f);
        pathInstancePath.lineTo(36.5f, 11.4853f);
        pathInstancePath.cubicTo(36.1906f, 11.3067f, 35.8094f, 11.3067f, 35.5f, 11.4853f);
        pathInstancePath.lineTo(15.0193f, 23.3099f);
        pathInstancePath.cubicTo(14.7099f, 23.4885f, 14.5193f, 23.8186f, 14.5193f, 24.1759f);
        pathInstancePath.lineTo(14.5193f, 47.8251f);
        pathInstancePath.cubicTo(14.5193f, 48.1823f, 14.7099f, 48.5125f, 15.0193f, 48.6911f);
        pathInstancePath.lineTo(35.5f, 60.5157f);
        pathInstancePath.cubicTo(35.8094f, 60.6943f, 36.1906f, 60.6943f, 36.5f, 60.5157f);
        pathInstancePath.lineTo(56.9808f, 48.6911f);
        pathInstancePath.close();
        pathInstancePath.moveTo(35.5f, 65.7118f);
        pathInstancePath.cubicTo(35.8094f, 65.8905f, 36.1906f, 65.8905f, 36.5f, 65.7118f);
        pathInstancePath.lineTo(61.4808f, 51.2892f);
        pathInstancePath.cubicTo(61.7902f, 51.1105f, 61.9808f, 50.7804f, 61.9808f, 50.4231f);
        pathInstancePath.lineTo(61.9808f, 21.5778f);
        pathInstancePath.cubicTo(61.9808f, 21.2206f, 61.7902f, 20.8904f, 61.4808f, 20.7118f);
        pathInstancePath.lineTo(36.5f, 6.28916f);
        pathInstancePath.cubicTo(36.1906f, 6.11053f, 35.8094f, 6.11053f, 35.5f, 6.28916f);
        pathInstancePath.lineTo(10.5193f, 20.7118f);
        pathInstancePath.cubicTo(10.2099f, 20.8904f, 10.0193f, 21.2206f, 10.0193f, 21.5778f);
        pathInstancePath.lineTo(10.0193f, 50.4231f);
        pathInstancePath.cubicTo(10.0193f, 50.7804f, 10.2099f, 51.1105f, 10.5193f, 51.2892f);
        pathInstancePath.lineTo(35.5f, 65.7118f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(36.0f, 43.5f);
        pathInstancePath2.cubicTo(40.1421f, 43.5f, 43.5f, 40.1421f, 43.5f, 36.0f);
        pathInstancePath2.cubicTo(43.5f, 31.8579f, 40.1421f, 28.5f, 36.0f, 28.5f);
        pathInstancePath2.cubicTo(31.8579f, 28.5f, 28.5f, 31.8579f, 28.5f, 36.0f);
        pathInstancePath2.cubicTo(28.5f, 40.1421f, 31.8579f, 43.5f, 36.0f, 43.5f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(36.0f, 48.0f);
        pathInstancePath2.cubicTo(42.6274f, 48.0f, 48.0f, 42.6274f, 48.0f, 36.0f);
        pathInstancePath2.cubicTo(48.0f, 29.3726f, 42.6274f, 24.0f, 36.0f, 24.0f);
        pathInstancePath2.cubicTo(29.3726f, 24.0f, 24.0f, 29.3726f, 24.0f, 36.0f);
        pathInstancePath2.cubicTo(24.0f, 42.6274f, 29.3726f, 48.0f, 36.0f, 48.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
