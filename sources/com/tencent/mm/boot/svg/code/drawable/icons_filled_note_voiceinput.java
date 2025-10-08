package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_note_voiceinput extends c {
    private final int width = 36;
    private final int height = 36;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 36;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
            if (i16 == 2) {
                Canvas canvas = (Canvas) objArr[0];
                Looper looper = (Looper) objArr[1];
                Matrix matrixInstanceMatrix = c.instanceMatrix(looper);
                float[] fArrInstanceMatrixArray = c.instanceMatrixArray(looper);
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-1);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 2.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 0.8660254f, -0.5f, 14.9359455f, 0.5f, 0.8660254f, 0.10608125f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray2);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(9.891014f, 0.13735998f);
                pathInstancePath.cubicTo(12.829758f, 0.13735998f, 15.212079f, 2.519682f, 15.212079f, 5.4584246f);
                pathInstancePath.lineTo(15.212079f, 14.341406f);
                pathInstancePath.cubicTo(15.212079f, 17.28015f, 12.829758f, 19.662472f, 9.891014f, 19.662472f);
                pathInstancePath.cubicTo(6.9522715f, 19.662472f, 4.5699496f, 17.28015f, 4.5699496f, 14.341406f);
                pathInstancePath.lineTo(4.5699496f, 5.4584246f);
                pathInstancePath.cubicTo(4.5699496f, 2.519682f, 6.9522715f, 0.13735998f, 9.891014f, 0.13735998f);
                pathInstancePath.close();
                pathInstancePath.moveTo(10.955227f, 23.942928f);
                pathInstancePath.lineTo(10.955227f, 26.170841f);
                pathInstancePath.lineTo(8.826801f, 26.170841f);
                pathInstancePath.lineTo(8.826801f, 23.942928f);
                pathInstancePath.cubicTo(4.0378957f, 23.413542f, 0.31309772f, 19.35349f, 0.31309772f, 14.423468f);
                pathInstancePath.lineTo(0.31309772f, 10.984644f);
                pathInstancePath.lineTo(2.4415236f, 10.984644f);
                pathInstancePath.lineTo(2.4415236f, 14.382437f);
                pathInstancePath.cubicTo(2.4415236f, 18.496677f, 5.7767744f, 21.831928f, 9.891014f, 21.831928f);
                pathInstancePath.cubicTo(14.005255f, 21.831928f, 17.340506f, 18.496677f, 17.340506f, 14.382437f);
                pathInstancePath.lineTo(17.340506f, 10.984644f);
                pathInstancePath.lineTo(19.468931f, 10.984644f);
                pathInstancePath.lineTo(19.468931f, 14.423468f);
                pathInstancePath.cubicTo(19.468931f, 19.35349f, 15.744133f, 23.413542f, 10.955227f, 23.942928f);
                pathInstancePath.close();
                pathInstancePath.moveTo(8.826801f, 27.25557f);
                pathInstancePath.lineTo(10.955227f, 27.25557f);
                pathInstancePath.lineTo(10.192827f, 29.059793f);
                pathInstancePath.cubicTo(10.122392f, 29.22648f, 9.930165f, 29.304506f, 9.763479f, 29.234072f);
                pathInstancePath.cubicTo(9.684918f, 29.200874f, 9.622398f, 29.138353f, 9.589202f, 29.059793f);
                pathInstancePath.lineTo(8.826801f, 27.25557f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
