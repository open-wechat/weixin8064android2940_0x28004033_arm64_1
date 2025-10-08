package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_menu_portrait extends c {
    private final int width = 30;
    private final int height = 30;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 30;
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
                paintInstancePaint3.setColor(-855638017);
                paintInstancePaint3.setStrokeWidth(1.5f);
                paintInstancePaint3.setStrokeJoin(Paint.Join.MITER);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(11.25f, 3.75f);
                pathInstancePath.lineTo(7.5f, 3.75f);
                pathInstancePath.lineTo(3.75f, 3.75f);
                pathInstancePath.lineTo(3.75f, 11.25f);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint2, looper);
                paintInstancePaint4.setColor(-855638017);
                paintInstancePaint4.setStrokeWidth(1.5f);
                paintInstancePaint4.setStrokeJoin(Paint.Join.MITER);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(20.0f, 3.75f);
                pathInstancePath2.lineTo(23.125f, 3.75f);
                pathInstancePath2.lineTo(26.25f, 3.75f);
                pathInstancePath2.lineTo(26.25f, 11.25f);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint2, looper);
                paintInstancePaint5.setColor(-855638017);
                paintInstancePaint5.setStrokeWidth(1.5f);
                paintInstancePaint5.setStrokeJoin(Paint.Join.MITER);
                Path pathInstancePath3 = c.instancePath(looper);
                pathInstancePath3.moveTo(20.0f, 26.25f);
                pathInstancePath3.lineTo(23.125f, 26.25f);
                pathInstancePath3.lineTo(26.25f, 26.25f);
                pathInstancePath3.lineTo(26.25f, 18.75f);
                canvas.drawPath(pathInstancePath3, paintInstancePaint5);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint2, looper);
                paintInstancePaint6.setColor(-855638017);
                paintInstancePaint6.setStrokeWidth(1.5f);
                paintInstancePaint6.setStrokeJoin(Paint.Join.MITER);
                Path pathInstancePath4 = c.instancePath(looper);
                pathInstancePath4.moveTo(11.25f, 26.25f);
                pathInstancePath4.lineTo(7.5f, 26.25f);
                pathInstancePath4.lineTo(3.75f, 26.25f);
                pathInstancePath4.lineTo(3.75f, 18.75f);
                canvas.drawPath(pathInstancePath4, paintInstancePaint6);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint7.setColor(-855638017);
                Path pathInstancePath5 = c.instancePath(looper);
                pathInstancePath5.moveTo(7.61764f, 22.9412f);
                pathInstancePath5.cubicTo(7.06536f, 22.9412f, 6.61765f, 22.4935f, 6.61765f, 21.9412f);
                pathInstancePath5.lineTo(6.61765f, 21.4548f);
                pathInstancePath5.cubicTo(6.61765f, 20.8503f, 7.05719f, 20.1458f, 7.60067f, 19.8806f);
                pathInstancePath5.lineTo(12.5951f, 17.4434f);
                pathInstancePath5.cubicTo(13.3194f, 17.0899f, 13.4879f, 16.307f, 12.9648f, 15.687f);
                pathInstancePath5.lineTo(12.6458f, 15.309f);
                pathInstancePath5.cubicTo(11.9967f, 14.5397f, 11.4706f, 13.1025f, 11.4706f, 12.0964f);
                pathInstancePath5.lineTo(11.4706f, 10.5879f);
                pathInstancePath5.cubicTo(11.4706f, 8.63884f, 13.0547f, 7.05884f, 15.0f, 7.05884f);
                pathInstancePath5.cubicTo(16.9492f, 7.05884f, 18.5294f, 8.64088f, 18.5294f, 10.5884f);
                pathInstancePath5.lineTo(18.5294f, 12.0972f);
                pathInstancePath5.cubicTo(18.5294f, 13.1023f, 18.0008f, 14.5437f, 17.3542f, 15.3102f);
                pathInstancePath5.lineTo(17.0352f, 15.6884f);
                pathInstancePath5.cubicTo(16.515f, 16.305f, 16.6775f, 17.0898f, 17.4049f, 17.4446f);
                pathInstancePath5.lineTo(22.3993f, 19.8808f);
                pathInstancePath5.cubicTo(22.9422f, 20.1456f, 23.3823f, 20.8458f, 23.3823f, 21.4548f);
                pathInstancePath5.lineTo(23.3823f, 21.9412f);
                pathInstancePath5.cubicTo(23.3823f, 22.4935f, 22.9346f, 22.9412f, 22.3823f, 22.9412f);
                pathInstancePath5.lineTo(7.61764f, 22.9412f);
                pathInstancePath5.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 2);
                canvas.drawPath(pathInstancePath5, paintInstancePaint7);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
