package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class audio_panel_taskbar_icon_audio_new extends c {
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
        paintInstancePaint3.setColor(-16727297);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(42.299f, 16.1719f);
        pathInstancePath.cubicTo(40.1329f, 16.1719f, 38.377f, 17.9279f, 38.377f, 20.094f);
        pathInstancePath.cubicTo(38.377f, 22.2601f, 40.1329f, 24.016f, 42.299f, 24.016f);
        pathInstancePath.cubicTo(44.4651f, 24.016f, 46.2211f, 22.2601f, 46.2211f, 20.094f);
        pathInstancePath.cubicTo(46.2211f, 17.9279f, 44.4651f, 16.1719f, 42.299f, 16.1719f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16727297);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(17.2188f, 30.1879f);
        pathInstancePath2.cubicTo(17.2188f, 28.6143f, 18.4944f, 27.3387f, 20.0679f, 27.3387f);
        pathInstancePath2.cubicTo(21.6414f, 27.3387f, 22.9171f, 28.6143f, 22.9171f, 30.1879f);
        pathInstancePath2.lineTo(22.9171f, 38.7353f);
        pathInstancePath2.cubicTo(22.9171f, 40.3089f, 21.6414f, 41.5845f, 20.0679f, 41.5845f);
        pathInstancePath2.cubicTo(18.4944f, 41.5845f, 17.2188f, 40.3089f, 17.2188f, 38.7353f);
        pathInstancePath2.lineTo(17.2188f, 30.1879f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16727297);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(39.442f, 30.1879f);
        pathInstancePath3.cubicTo(39.442f, 28.6143f, 40.7176f, 27.3387f, 42.2911f, 27.3387f);
        pathInstancePath3.cubicTo(43.8647f, 27.3387f, 45.1403f, 28.6143f, 45.1403f, 30.1879f);
        pathInstancePath3.lineTo(45.1403f, 44.4336f);
        pathInstancePath3.cubicTo(45.1403f, 46.0072f, 43.8647f, 47.2828f, 42.2911f, 47.2828f);
        pathInstancePath3.cubicTo(40.7176f, 47.2828f, 39.442f, 46.0072f, 39.442f, 44.4336f);
        pathInstancePath3.lineTo(39.442f, 30.1879f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-16727297);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(50.5536f, 33.0371f);
        pathInstancePath4.cubicTo(50.5536f, 31.4635f, 51.8292f, 30.1879f, 53.4027f, 30.1879f);
        pathInstancePath4.cubicTo(54.9763f, 30.1879f, 56.2519f, 31.4635f, 56.2519f, 33.0371f);
        pathInstancePath4.lineTo(56.2519f, 38.7354f);
        pathInstancePath4.cubicTo(56.2519f, 40.3089f, 54.9763f, 41.5845f, 53.4027f, 41.5845f);
        pathInstancePath4.cubicTo(51.8292f, 41.5845f, 50.5536f, 40.3089f, 50.5536f, 38.7354f);
        pathInstancePath4.lineTo(50.5536f, 33.0371f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint7.setColor(-16727297);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(31.1795f, 30.1879f);
        pathInstancePath5.cubicTo(29.606f, 30.1879f, 28.3304f, 31.4635f, 28.3304f, 33.0371f);
        pathInstancePath5.lineTo(28.3304f, 52.9811f);
        pathInstancePath5.cubicTo(28.3304f, 54.5547f, 29.606f, 55.8303f, 31.1795f, 55.8303f);
        pathInstancePath5.cubicTo(32.7531f, 55.8303f, 34.0287f, 54.5547f, 34.0287f, 52.9811f);
        pathInstancePath5.lineTo(34.0287f, 33.0371f);
        pathInstancePath5.cubicTo(34.0287f, 31.4635f, 32.7531f, 30.1879f, 31.1795f, 30.1879f);
        pathInstancePath5.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 1);
        canvas.drawPath(pathInstancePath5, paintInstancePaint7);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
