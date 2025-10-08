package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class toolbar_icon_dark_download_normal extends c {
    private final int width = 96;
    private final int height = 96;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 96;
        }
        if (i16 != 2) {
            return 0;
        }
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-14046139);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(96.0f, 0.0f);
        pathInstancePath.lineTo(96.0f, 96.0f);
        pathInstancePath.lineTo(0.0f, 96.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.saveLayerAlpha(null, 0, 31);
        canvas.drawPath(pathInstancePath, c.instancePaint(paintInstancePaint3, looper));
        canvas.restore();
        canvas.saveLayerAlpha(null, 204, 31);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 12.0f, 0.0f, 1.0f, 12.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.saveLayerAlpha(null, 204, 31);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 53.63604f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(37.79998f, 15.784549f);
        pathInstancePath2.lineTo(37.79998f, 43.5f);
        pathInstancePath2.lineTo(34.19998f, 43.5f);
        pathInstancePath2.lineTo(34.19998f, 15.784586f);
        pathInstancePath2.lineTo(27.938982f, 22.045584f);
        pathInstancePath2.lineTo(25.393398f, 19.5f);
        pathInstancePath2.lineTo(33.87868f, 11.014719f);
        pathInstancePath2.cubicTo(35.05025f, 9.843145f, 36.94975f, 9.843145f, 38.12132f, 11.014719f);
        pathInstancePath2.lineTo(38.545586f, 11.438983f);
        pathInstancePath2.lineTo(46.6066f, 19.5f);
        pathInstancePath2.lineTo(44.061016f, 22.045584f);
        pathInstancePath2.lineTo(37.79998f, 15.784549f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(56.4f, 24.6f);
        pathInstancePath3.lineTo(48.0f, 24.6f);
        pathInstancePath3.lineTo(48.0f, 21.0f);
        pathInstancePath3.lineTo(57.00313f, 21.0f);
        pathInstancePath3.cubicTo(58.65261f, 21.0f, 60.0f, 22.337517f, 60.0f, 23.987425f);
        pathInstancePath3.lineTo(60.0f, 63.012573f);
        pathInstancePath3.cubicTo(60.0f, 64.65324f, 58.662483f, 66.0f, 57.012573f, 66.0f);
        pathInstancePath3.lineTo(14.987426f, 66.0f);
        pathInstancePath3.cubicTo(13.346761f, 66.0f, 12.0f, 64.66248f, 12.0f, 63.012573f);
        pathInstancePath3.lineTo(12.0f, 23.987425f);
        pathInstancePath3.cubicTo(12.0f, 22.34676f, 13.341744f, 21.0f, 14.99687f, 21.0f);
        pathInstancePath3.lineTo(24.0f, 21.0f);
        pathInstancePath3.lineTo(24.0f, 24.6f);
        pathInstancePath3.lineTo(15.6f, 24.6f);
        pathInstancePath3.lineTo(15.6f, 62.4f);
        pathInstancePath3.lineTo(56.4f, 62.4f);
        pathInstancePath3.lineTo(56.4f, 24.6f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
