package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_ticket_empty extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(28.666666f, 6.0f);
        pathInstancePath.cubicTo(29.403046f, 6.0f, 30.0f, 6.596954f, 30.0f, 7.3333335f);
        pathInstancePath.lineTo(30.0f, 24.666666f);
        pathInstancePath.cubicTo(30.0f, 25.403046f, 29.403046f, 26.0f, 28.666666f, 26.0f);
        pathInstancePath.lineTo(3.3333333f, 26.0f);
        pathInstancePath.cubicTo(2.5969536f, 26.0f, 2.0f, 25.403046f, 2.0f, 24.666666f);
        pathInstancePath.lineTo(2.0f, 7.3333335f);
        pathInstancePath.cubicTo(2.0f, 6.596954f, 2.5969536f, 6.0f, 3.3333333f, 6.0f);
        pathInstancePath.lineTo(28.666666f, 6.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(28.4f, 7.6f);
        pathInstancePath.lineTo(3.6f, 7.6f);
        pathInstancePath.lineTo(3.6f, 24.4f);
        pathInstancePath.lineTo(28.4f, 24.4f);
        pathInstancePath.lineTo(28.4f, 7.6f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(12.0f, 11.333333f);
        pathInstancePath2.cubicTo(12.73638f, 11.333333f, 13.333333f, 11.930287f, 13.333333f, 12.666667f);
        pathInstancePath2.lineTo(13.333333f, 16.666666f);
        pathInstancePath2.cubicTo(13.333333f, 17.403046f, 12.73638f, 18.0f, 12.0f, 18.0f);
        pathInstancePath2.lineTo(8.0f, 18.0f);
        pathInstancePath2.cubicTo(7.2636204f, 18.0f, 6.6666665f, 17.403046f, 6.6666665f, 16.666666f);
        pathInstancePath2.lineTo(6.6666665f, 12.666667f);
        pathInstancePath2.cubicTo(6.6666665f, 11.930287f, 7.2636204f, 11.333333f, 8.0f, 11.333333f);
        pathInstancePath2.lineTo(12.0f, 11.333333f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(11.733f, 12.933f);
        pathInstancePath2.lineTo(8.266f, 12.933f);
        pathInstancePath2.lineTo(8.266f, 16.399f);
        pathInstancePath2.lineTo(11.733f, 16.399f);
        pathInstancePath2.lineTo(11.733f, 12.933f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(16.0f, 12.133333f);
        pathInstancePath3.cubicTo(16.0f, 11.691505f, 16.358171f, 11.333333f, 16.8f, 11.333333f);
        pathInstancePath3.lineTo(24.533333f, 11.333333f);
        pathInstancePath3.cubicTo(24.97516f, 11.333333f, 25.333332f, 11.691505f, 25.333332f, 12.133333f);
        pathInstancePath3.lineTo(25.333332f, 12.133333f);
        pathInstancePath3.cubicTo(25.333332f, 12.575161f, 24.97516f, 12.933333f, 24.533333f, 12.933333f);
        pathInstancePath3.lineTo(16.8f, 12.933333f);
        pathInstancePath3.cubicTo(16.358171f, 12.933333f, 16.0f, 12.575161f, 16.0f, 12.133333f);
        pathInstancePath3.lineTo(16.0f, 12.133333f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(16.0f, 15.466667f);
        pathInstancePath4.cubicTo(16.0f, 15.024839f, 16.358171f, 14.666667f, 16.8f, 14.666667f);
        pathInstancePath4.lineTo(21.866667f, 14.666667f);
        pathInstancePath4.cubicTo(22.308495f, 14.666667f, 22.666666f, 15.024839f, 22.666666f, 15.466667f);
        pathInstancePath4.lineTo(22.666666f, 15.466666f);
        pathInstancePath4.cubicTo(22.666666f, 15.908494f, 22.308495f, 16.266666f, 21.866667f, 16.266666f);
        pathInstancePath4.lineTo(16.8f, 16.266666f);
        pathInstancePath4.cubicTo(16.358171f, 16.266666f, 16.0f, 15.908494f, 16.0f, 15.466666f);
        pathInstancePath4.lineTo(16.0f, 15.466667f);
        pathInstancePath4.close();
        canvas.drawPath(pathInstancePath4, paintInstancePaint7);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(16.0f, 18.8f);
        pathInstancePath5.cubicTo(16.0f, 18.358171f, 16.358171f, 18.0f, 16.8f, 18.0f);
        pathInstancePath5.lineTo(21.866667f, 18.0f);
        pathInstancePath5.cubicTo(22.308495f, 18.0f, 22.666666f, 18.358171f, 22.666666f, 18.8f);
        pathInstancePath5.lineTo(22.666666f, 18.800001f);
        pathInstancePath5.cubicTo(22.666666f, 19.241829f, 22.308495f, 19.6f, 21.866667f, 19.6f);
        pathInstancePath5.lineTo(16.8f, 19.6f);
        pathInstancePath5.cubicTo(16.358171f, 19.6f, 16.0f, 19.241829f, 16.0f, 18.800001f);
        pathInstancePath5.lineTo(16.0f, 18.8f);
        pathInstancePath5.close();
        canvas.drawPath(pathInstancePath5, paintInstancePaint8);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
