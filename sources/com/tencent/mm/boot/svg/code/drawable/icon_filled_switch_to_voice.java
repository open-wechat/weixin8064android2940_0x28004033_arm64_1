package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_filled_switch_to_voice extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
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
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(0.0f, 0.0f);
                pathInstancePath.lineTo(24.0f, 0.0f);
                pathInstancePath.lineTo(24.0f, 24.0f);
                pathInstancePath.lineTo(0.0f, 24.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.close();
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-1);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(10.5f, 7.2f);
                pathInstancePath2.lineTo(14.035534f, 10.735534f);
                pathInstancePath2.cubicTo(14.426058f, 11.126059f, 14.426058f, 11.759223f, 14.035534f, 12.149748f);
                pathInstancePath2.lineTo(10.5f, 15.685282f);
                pathInstancePath2.lineTo(9.085787f, 14.271068f);
                pathInstancePath2.lineTo(10.82321f, 12.532297f);
                pathInstancePath2.cubicTo(7.353332f, 12.865187f, 4.623251f, 15.7312355f, 4.504059f, 19.25935f);
                pathInstancePath2.lineTo(4.5f, 19.5f);
                pathInstancePath2.lineTo(2.5f, 19.5f);
                pathInstancePath2.cubicTo(2.5f, 14.701895f, 6.2546787f, 10.780743f, 10.986155f, 10.514423f);
                pathInstancePath2.lineTo(9.085787f, 8.614214f);
                pathInstancePath2.lineTo(10.5f, 7.2f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(18.536373f, 4.8759956f);
                pathInstancePath2.cubicTo(20.201252f, 6.5872645f, 21.226625f, 8.923888f, 21.226625f, 11.5f);
                pathInstancePath2.cubicTo(21.226625f, 14.076112f, 20.201252f, 16.412735f, 18.536373f, 18.124004f);
                pathInstancePath2.lineTo(17.476358f, 17.062435f);
                pathInstancePath2.cubicTo(18.869394f, 15.622788f, 19.726625f, 13.661503f, 19.726625f, 11.5f);
                pathInstancePath2.cubicTo(19.726625f, 9.338497f, 18.869394f, 7.3772116f, 17.476358f, 5.9375653f);
                pathInstancePath2.lineTo(18.536373f, 4.8759956f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(16.061394f, 7.351521f);
                pathInstancePath2.cubicTo(17.092913f, 8.429066f, 17.726625f, 9.890527f, 17.726625f, 11.5f);
                pathInstancePath2.cubicTo(17.726625f, 13.109473f, 17.092913f, 14.570934f, 16.061394f, 15.648479f);
                pathInstancePath2.lineTo(15.000154f, 14.587736f);
                pathInstancePath2.cubicTo(15.760526f, 13.781904f, 16.226625f, 12.695384f, 16.226625f, 11.5f);
                pathInstancePath2.cubicTo(16.226625f, 10.304616f, 15.760526f, 9.218096f, 15.000154f, 8.412264f);
                pathInstancePath2.lineTo(16.061394f, 7.351521f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
