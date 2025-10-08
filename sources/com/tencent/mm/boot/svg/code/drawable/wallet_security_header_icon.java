package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class wallet_security_header_icon extends c {
    private final int width = 64;
    private final int height = 64;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 64;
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
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 10.0f, 0.0f, 1.0f, 6.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 0.666667f, 0.0f, 1.0f, 0.333333f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16268960);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(21.333334f, 0.33333334f);
        pathInstancePath.lineTo(42.666668f, 8.333333f);
        pathInstancePath.lineTo(42.666668f, 23.67677f);
        pathInstancePath.cubicTo(42.666668f, 36.600384f, 33.87108f, 47.865562f, 21.333334f, 51.0f);
        pathInstancePath.cubicTo(8.795588f, 47.865562f, 0.0f, 36.600384f, 0.0f, 23.67677f);
        pathInstancePath.lineTo(0.0f, 8.333333f);
        pathInstancePath.lineTo(21.333334f, 0.33333334f);
        pathInstancePath.close();
        pathInstancePath.moveTo(21.333334f, 3.6318178f);
        pathInstancePath.lineTo(3.2f, 10.831818f);
        pathInstancePath.lineTo(3.2f, 23.67677f);
        pathInstancePath.cubicTo(3.2f, 34.86344f, 10.634958f, 44.648228f, 21.333334f, 47.688324f);
        pathInstancePath.cubicTo(32.031708f, 44.648228f, 39.466667f, 34.86344f, 39.466667f, 23.67677f);
        pathInstancePath.lineTo(39.467133f, 21.204887f);
        pathInstancePath.cubicTo(36.813263f, 22.641478f, 33.689526f, 24.33242f, 30.625566f, 25.991001f);
        pathInstancePath.lineTo(29.93517f, 26.364727f);
        pathInstancePath.cubicTo(23.16068f, 30.031889f, 16.877098f, 33.433315f, 16.877098f, 33.433315f);
        pathInstancePath.lineTo(16.717777f, 33.519974f);
        pathInstancePath.cubicTo(16.521044f, 33.612293f, 16.299564f, 33.666668f, 16.064812f, 33.666668f);
        pathInstancePath.cubicTo(15.519867f, 33.666668f, 15.046134f, 33.385174f, 14.797499f, 32.969448f);
        pathInstancePath.lineTo(14.702752f, 32.774612f);
        pathInstancePath.lineTo(10.736067f, 24.60621f);
        pathInstancePath.cubicTo(10.69322f, 24.517288f, 10.666667f, 24.416471f, 10.666667f, 24.318487f);
        pathInstancePath.cubicTo(10.666667f, 23.942408f, 10.991943f, 23.637691f, 11.392655f, 23.637691f);
        pathInstancePath.cubicTo(11.556802f, 23.637691f, 11.705862f, 23.6881f, 11.827765f, 23.773058f);
        pathInstancePath.lineTo(16.507767f, 26.900068f);
        pathInstancePath.cubicTo(16.848734f, 27.10963f, 17.258497f, 27.233103f, 17.697832f, 27.233103f);
        pathInstancePath.cubicTo(17.95914f, 27.233103f, 18.209585f, 27.187792f, 18.441925f, 27.107931f);
        pathInstancePath.cubicTo(18.441925f, 27.107931f, 18.463028f, 27.099138f, 18.503962f, 27.082083f);
        pathInstancePath.lineTo(18.611895f, 27.037111f);
        pathInstancePath.cubicTo(19.680883f, 26.591705f, 25.610056f, 24.121304f, 31.197025f, 21.794615f);
        pathInstancePath.lineTo(31.893238f, 21.504684f);
        pathInstancePath.cubicTo(34.83235f, 20.280748f, 37.614674f, 19.12247f, 39.467327f, 18.35204f);
        pathInstancePath.lineTo(39.466667f, 10.831818f);
        pathInstancePath.lineTo(21.333334f, 3.6318178f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.0f, 0.0f);
        pathInstancePath2.lineTo(64.0f, 0.0f);
        pathInstancePath2.lineTo(64.0f, 64.0f);
        pathInstancePath2.lineTo(0.0f, 64.0f);
        pathInstancePath2.lineTo(0.0f, 0.0f);
        pathInstancePath2.close();
        c.done(looper);
        return 0;
    }
}
