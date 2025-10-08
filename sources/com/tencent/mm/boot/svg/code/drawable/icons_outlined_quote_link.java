package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_quote_link extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setStrokeWidth(1.0f);
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint5.setColor(-16777216);
        paintInstancePaint5.setStrokeWidth(1.5f);
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint4, looper);
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint5, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(54.401455f, 36.016678f);
        pathInstancePath.lineTo(51.643738f, 33.258965f);
        pathInstancePath.lineTo(58.53803f, 26.364672f);
        pathInstancePath.cubicTo(62.0918f, 22.810902f, 62.0918f, 17.049099f, 58.53803f, 13.495328f);
        pathInstancePath.cubicTo(54.98426f, 9.941557f, 49.222458f, 9.941557f, 45.668686f, 13.495328f);
        pathInstancePath.lineTo(33.029152f, 26.134863f);
        pathInstancePath.cubicTo(29.475382f, 29.688633f, 29.475382f, 35.450436f, 33.029152f, 39.004204f);
        pathInstancePath.lineTo(30.271437f, 41.76192f);
        pathInstancePath.cubicTo(25.19462f, 36.685104f, 25.19462f, 28.453962f, 30.271437f, 23.377146f);
        pathInstancePath.lineTo(42.91097f, 10.737612f);
        pathInstancePath.cubicTo(47.987785f, 5.660796f, 56.21893f, 5.660796f, 61.295746f, 10.737612f);
        pathInstancePath.cubicTo(66.37257f, 15.814427f, 66.37257f, 24.045572f, 61.295746f, 29.122389f);
        pathInstancePath.lineTo(54.401455f, 36.016678f);
        pathInstancePath.close();
        pathInstancePath.moveTo(17.631903f, 36.016678f);
        pathInstancePath.lineTo(20.38962f, 38.774395f);
        pathInstancePath.lineTo(13.495328f, 45.668686f);
        pathInstancePath.cubicTo(9.941557f, 49.222458f, 9.941557f, 54.98426f, 13.495328f, 58.53803f);
        pathInstancePath.cubicTo(17.049099f, 62.0918f, 22.810902f, 62.0918f, 26.364672f, 58.53803f);
        pathInstancePath.lineTo(39.004204f, 45.898495f);
        pathInstancePath.cubicTo(42.557976f, 42.344727f, 42.557976f, 36.582924f, 39.004204f, 33.029152f);
        pathInstancePath.lineTo(41.76192f, 30.271437f);
        pathInstancePath.cubicTo(46.838737f, 35.34825f, 46.838737f, 43.579395f, 41.76192f, 48.65621f);
        pathInstancePath.lineTo(29.122389f, 61.295746f);
        pathInstancePath.cubicTo(24.045572f, 66.37257f, 15.814427f, 66.37257f, 10.737612f, 61.295746f);
        pathInstancePath.cubicTo(5.660796f, 56.21893f, 5.660796f, 47.987785f, 10.737612f, 42.91097f);
        pathInstancePath.lineTo(17.631903f, 36.016678f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint6);
        canvas.drawPath(pathInstancePath, paintInstancePaint7);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
