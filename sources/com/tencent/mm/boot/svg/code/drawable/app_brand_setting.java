package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_brand_setting extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-1);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -1592.0f, 0.0f, 1.0f, -216.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 1592.0f, 0.0f, 1.0f, 216.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(43.0f, 71.37524f);
        pathInstancePath.cubicTo(40.38898f, 70.74798f, 37.94752f, 69.685074f, 35.756817f, 68.267685f);
        pathInstancePath.lineTo(33.071095f, 70.953415f);
        pathInstancePath.cubicTo(32.744633f, 71.280716f, 32.349525f, 71.44395f, 31.887455f, 71.44395f);
        pathInstancePath.cubicTo(31.425385f, 71.44395f, 31.03028f, 71.280716f, 30.703815f, 70.953415f);
        pathInstancePath.lineTo(25.968422f, 66.21802f);
        pathInstancePath.cubicTo(25.64112f, 65.891556f, 25.47789f, 65.49645f, 25.47789f, 65.03438f);
        pathInstancePath.cubicTo(25.47789f, 64.5723f, 25.64112f, 64.1772f, 25.968422f, 63.85074f);
        pathInstancePath.lineTo(28.676521f, 61.14264f);
        pathInstancePath.cubicTo(27.294926f, 58.977337f, 26.258167f, 56.570663f, 25.643635f, 54.0f);
        pathInstancePath.lineTo(21.67647f, 54.0f);
        pathInstancePath.cubicTo(21.213764f, 54.0f, 20.818117f, 53.8375f, 20.491205f, 53.511665f);
        pathInstancePath.cubicTo(20.163456f, 53.18667f, 20.0f, 52.793335f, 20.0f, 52.333332f);
        pathInstancePath.lineTo(20.0f, 45.666668f);
        pathInstancePath.cubicTo(20.0f, 45.206665f, 20.163456f, 44.81333f, 20.491205f, 44.488335f);
        pathInstancePath.cubicTo(20.818117f, 44.1625f, 21.213764f, 44.0f, 21.67647f, 44.0f);
        pathInstancePath.lineTo(25.432756f, 44.0f);
        pathInstancePath.cubicTo(25.968296f, 41.245472f, 26.984692f, 38.662666f, 28.391035f, 36.342514f);
        pathInstancePath.lineTo(25.513884f, 33.465363f);
        pathInstancePath.cubicTo(25.186583f, 33.137226f, 25.022514f, 32.742958f, 25.022514f, 32.279213f);
        pathInstancePath.cubicTo(25.022514f, 31.816303f, 25.186583f, 31.421198f, 25.513884f, 31.093899f);
        pathInstancePath.lineTo(30.256813f, 26.35097f);
        pathInstancePath.cubicTo(30.584112f, 26.02367f, 30.979218f, 25.8596f, 31.442125f, 25.8596f);
        pathInstancePath.cubicTo(31.905033f, 25.8596f, 32.30014f, 26.02367f, 32.628277f, 26.35097f);
        pathInstancePath.lineTo(35.322765f, 29.045517f);
        pathInstancePath.cubicTo(37.62329f, 27.483685f, 40.215202f, 26.318954f, 43.0f, 25.649855f);
        pathInstancePath.lineTo(43.0f, 21.67647f);
        pathInstancePath.cubicTo(43.0f, 21.213764f, 43.1625f, 20.818117f, 43.488335f, 20.491205f);
        pathInstancePath.cubicTo(43.81333f, 20.164293f, 44.206665f, 20.0f, 44.666668f, 20.0f);
        pathInstancePath.lineTo(51.333332f, 20.0f);
        pathInstancePath.cubicTo(51.793335f, 20.0f, 52.18667f, 20.164293f, 52.511665f, 20.491205f);
        pathInstancePath.cubicTo(52.8375f, 20.818117f, 53.0f, 21.213764f, 53.0f, 21.67647f);
        pathInstancePath.lineTo(53.0f, 25.427748f);
        pathInstancePath.cubicTo(55.947445f, 25.99736f, 58.698654f, 27.117449f, 61.14241f, 28.676748f);
        pathInstancePath.lineTo(63.85074f, 25.968422f);
        pathInstancePath.cubicTo(64.1772f, 25.64112f, 64.5723f, 25.47789f, 65.03438f, 25.47789f);
        pathInstancePath.cubicTo(65.49645f, 25.47789f, 65.891556f, 25.64112f, 66.21802f, 25.968422f);
        pathInstancePath.lineTo(70.953415f, 30.703815f);
        pathInstancePath.cubicTo(71.280716f, 31.031116f, 71.44395f, 31.425385f, 71.44395f, 31.887455f);
        pathInstancePath.cubicTo(71.44395f, 32.350365f, 71.280716f, 32.744633f, 70.953415f, 33.071095f);
        pathInstancePath.lineTo(68.26744f, 35.757065f);
        pathInstancePath.cubicTo(69.86432f, 38.225166f, 71.011284f, 41.011517f, 71.59228f, 44.0f);
        pathInstancePath.lineTo(75.32353f, 44.0f);
        pathInstancePath.cubicTo(75.78623f, 44.0f, 76.181885f, 44.1625f, 76.5088f, 44.488335f);
        pathInstancePath.cubicTo(76.83655f, 44.81333f, 77.0f, 45.206665f, 77.0f, 45.666668f);
        pathInstancePath.lineTo(77.0f, 52.333332f);
        pathInstancePath.cubicTo(77.0f, 52.793335f, 76.83655f, 53.18667f, 76.5088f, 53.511665f);
        pathInstancePath.cubicTo(76.181885f, 53.8375f, 75.78623f, 54.0f, 75.32353f, 54.0f);
        pathInstancePath.lineTo(71.38141f, 54.0f);
        pathInstancePath.cubicTo(70.71336f, 56.79468f, 69.546326f, 59.395546f, 67.9797f, 61.70317f);
        pathInstancePath.lineTo(70.57086f, 64.294395f);
        pathInstancePath.cubicTo(70.89816f, 64.62086f, 71.06223f, 65.0168f, 71.06223f, 65.479706f);
        pathInstancePath.cubicTo(71.06223f, 65.94262f, 70.89816f, 66.338554f, 70.57086f, 66.66502f);
        pathInstancePath.lineTo(65.827934f, 71.40795f);
        pathInstancePath.cubicTo(65.50063f, 71.736084f, 65.10553f, 71.89932f, 64.642624f, 71.89932f);
        pathInstancePath.cubicTo(64.17971f, 71.89932f, 63.78461f, 71.736084f, 63.45647f, 71.40795f);
        pathInstancePath.lineTo(60.682983f, 68.63446f);
        pathInstancePath.cubicTo(58.355732f, 70.045006f, 55.764164f, 71.0632f, 53.0f, 71.59731f);
        pathInstancePath.lineTo(53.0f, 75.32353f);
        pathInstancePath.cubicTo(53.0f, 75.78707f, 52.8375f, 76.181885f, 52.511665f, 76.5088f);
        pathInstancePath.cubicTo(52.18667f, 76.83655f, 51.793335f, 77.0f, 51.333332f, 77.0f);
        pathInstancePath.lineTo(44.666668f, 77.0f);
        pathInstancePath.cubicTo(44.206665f, 77.0f, 43.81333f, 76.83655f, 43.488335f, 76.5088f);
        pathInstancePath.cubicTo(43.1625f, 76.181885f, 43.0f, 75.78707f, 43.0f, 75.32353f);
        pathInstancePath.lineTo(43.0f, 71.37524f);
        pathInstancePath.close();
        pathInstancePath.moveTo(48.41505f, 30.0f);
        pathInstancePath.cubicTo(58.58648f, 30.0f, 66.83177f, 38.244457f, 66.83177f, 48.415886f);
        pathInstancePath.cubicTo(66.83177f, 58.58648f, 58.58648f, 66.83177f, 48.41505f, 66.83177f);
        pathInstancePath.cubicTo(38.245296f, 66.83177f, 30.0f, 58.58648f, 30.0f, 48.415886f);
        pathInstancePath.cubicTo(30.0f, 38.244457f, 38.245296f, 30.0f, 48.41505f, 30.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
