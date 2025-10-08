package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_thanks extends c {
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
        pathInstancePath.moveTo(27.9852f, 18.2959f);
        pathInstancePath.cubicTo(27.5651f, 19.0679f, 26.5845f, 19.3922f, 25.7773f, 19.0444f);
        pathInstancePath.cubicTo(23.8229f, 18.2024f, 20.3986f, 17.0772f, 18.4998f, 18.5012f);
        pathInstancePath.cubicTo(16.1269f, 20.2808f, 16.5595f, 22.9383f, 17.0286f, 25.8203f);
        pathInstancePath.cubicTo(17.1054f, 26.2923f, 17.1832f, 26.7703f, 17.2498f, 27.2514f);
        pathInstancePath.cubicTo(19.2233f, 41.5031f, 25.9077f, 45.179f, 33.0029f, 45.8676f);
        pathInstancePath.cubicTo(33.001f, 45.9117f, 33.0f, 45.956f, 33.0f, 46.0005f);
        pathInstancePath.lineTo(33.0f, 61.0009f);
        pathInstancePath.cubicTo(33.0f, 62.6578f, 34.3431f, 64.0009f, 36.0f, 64.0009f);
        pathInstancePath.cubicTo(37.6569f, 64.0009f, 39.0f, 62.6578f, 39.0f, 61.0009f);
        pathInstancePath.lineTo(39.0f, 46.0005f);
        pathInstancePath.cubicTo(39.0f, 45.956f, 38.999f, 45.9116f, 38.9971f, 45.8676f);
        pathInstancePath.cubicTo(46.0922f, 45.1789f, 52.7767f, 41.503f, 54.7499f, 27.2514f);
        pathInstancePath.cubicTo(54.8165f, 26.7702f, 54.8943f, 26.2921f, 54.9711f, 25.8201f);
        pathInstancePath.cubicTo(55.4402f, 22.9381f, 55.8727f, 20.2808f, 53.4999f, 18.5012f);
        pathInstancePath.cubicTo(51.6011f, 17.0772f, 48.1768f, 18.2024f, 46.2224f, 19.0444f);
        pathInstancePath.cubicTo(45.4152f, 19.3922f, 44.4346f, 19.0679f, 44.0145f, 18.2959f);
        pathInstancePath.cubicTo(42.6605f, 15.8076f, 39.5815f, 11.001f, 35.9999f, 11.001f);
        pathInstancePath.cubicTo(32.4182f, 11.001f, 29.3392f, 15.8076f, 27.9852f, 18.2959f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(15.4207f, 43.6959f);
        pathInstancePath2.cubicTo(14.1478f, 42.6352f, 12.2561f, 42.8072f, 11.1954f, 44.08f);
        pathInstancePath2.cubicTo(10.1347f, 45.3528f, 10.3067f, 47.2445f, 11.5795f, 48.3052f);
        pathInstancePath2.lineTo(23.9485f, 58.613f);
        pathInstancePath2.cubicTo(25.2213f, 59.6737f, 27.113f, 59.5017f, 28.1737f, 58.2289f);
        pathInstancePath2.cubicTo(29.2344f, 56.9561f, 29.0625f, 55.0644f, 27.7896f, 54.0037f);
        pathInstancePath2.lineTo(15.4207f, 43.6959f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(56.5793f, 43.6959f);
        pathInstancePath3.cubicTo(57.8522f, 42.6352f, 59.7439f, 42.8072f, 60.8046f, 44.08f);
        pathInstancePath3.cubicTo(61.8653f, 45.3528f, 61.6933f, 47.2445f, 60.4205f, 48.3052f);
        pathInstancePath3.lineTo(48.0515f, 58.613f);
        pathInstancePath3.cubicTo(46.7787f, 59.6737f, 44.887f, 59.5017f, 43.8263f, 58.2289f);
        pathInstancePath3.cubicTo(42.7656f, 56.9561f, 42.9375f, 55.0644f, 44.2104f, 54.0037f);
        pathInstancePath3.lineTo(56.5793f, 43.6959f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
