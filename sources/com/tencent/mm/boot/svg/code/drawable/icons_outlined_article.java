package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_article extends c {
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
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(35.991314f, 65.99143f);
                pathInstancePath.cubicTo(19.422773f, 65.99143f, 5.9913154f, 52.559975f, 5.9913154f, 35.991432f);
                pathInstancePath.cubicTo(5.9913154f, 19.422892f, 19.422773f, 5.991433f, 35.991314f, 5.991433f);
                pathInstancePath.cubicTo(52.559856f, 5.991433f, 65.99132f, 19.422892f, 65.99132f, 35.991432f);
                pathInstancePath.cubicTo(65.99132f, 52.559975f, 52.559856f, 65.99143f, 35.991314f, 65.99143f);
                pathInstancePath.close();
                pathInstancePath.moveTo(35.991314f, 62.391434f);
                pathInstancePath.cubicTo(50.571632f, 62.391434f, 62.391315f, 50.57175f, 62.391315f, 35.991432f);
                pathInstancePath.cubicTo(62.391315f, 21.411116f, 50.571632f, 9.591434f, 35.991314f, 9.591434f);
                pathInstancePath.cubicTo(21.410997f, 9.591434f, 9.591315f, 21.411116f, 9.591315f, 35.991432f);
                pathInstancePath.cubicTo(9.591315f, 50.57175f, 21.410997f, 62.391434f, 35.991314f, 62.391434f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(20.84846f, 23.342865f);
                pathInstancePath2.lineTo(25.84846f, 23.342865f);
                pathInstancePath2.lineTo(25.84846f, 28.342865f);
                pathInstancePath2.lineTo(20.84846f, 28.342865f);
                pathInstancePath2.lineTo(20.84846f, 23.342865f);
                pathInstancePath2.close();
                canvas.drawPath(pathInstancePath2, paintInstancePaint5);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath3 = c.instancePath(looper);
                pathInstancePath3.moveTo(20.84846f, 33.342865f);
                pathInstancePath3.lineTo(25.84846f, 33.342865f);
                pathInstancePath3.lineTo(25.84846f, 38.342865f);
                pathInstancePath3.lineTo(20.84846f, 38.342865f);
                pathInstancePath3.lineTo(20.84846f, 33.342865f);
                pathInstancePath3.close();
                canvas.drawPath(pathInstancePath3, paintInstancePaint6);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath4 = c.instancePath(looper);
                pathInstancePath4.moveTo(20.84846f, 43.342865f);
                pathInstancePath4.lineTo(25.84846f, 43.342865f);
                pathInstancePath4.lineTo(25.84846f, 48.342865f);
                pathInstancePath4.lineTo(20.84846f, 48.342865f);
                pathInstancePath4.lineTo(20.84846f, 43.342865f);
                pathInstancePath4.close();
                canvas.drawPath(pathInstancePath4, paintInstancePaint7);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath5 = c.instancePath(looper);
                pathInstancePath5.moveTo(29.0f, 24.0f);
                pathInstancePath5.lineTo(51.0f, 24.0f);
                pathInstancePath5.lineTo(51.0f, 27.6f);
                pathInstancePath5.lineTo(29.0f, 27.6f);
                pathInstancePath5.lineTo(29.0f, 24.0f);
                pathInstancePath5.close();
                canvas.drawPath(pathInstancePath5, paintInstancePaint8);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint9 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath6 = c.instancePath(looper);
                pathInstancePath6.moveTo(29.0f, 34.0f);
                pathInstancePath6.lineTo(51.0f, 34.0f);
                pathInstancePath6.lineTo(51.0f, 37.6f);
                pathInstancePath6.lineTo(29.0f, 37.6f);
                pathInstancePath6.lineTo(29.0f, 34.0f);
                pathInstancePath6.close();
                canvas.drawPath(pathInstancePath6, paintInstancePaint9);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint10 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath7 = c.instancePath(looper);
                pathInstancePath7.moveTo(29.0f, 44.0f);
                pathInstancePath7.lineTo(51.0f, 44.0f);
                pathInstancePath7.lineTo(51.0f, 47.6f);
                pathInstancePath7.lineTo(29.0f, 47.6f);
                pathInstancePath7.lineTo(29.0f, 44.0f);
                pathInstancePath7.close();
                canvas.drawPath(pathInstancePath7, paintInstancePaint10);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
