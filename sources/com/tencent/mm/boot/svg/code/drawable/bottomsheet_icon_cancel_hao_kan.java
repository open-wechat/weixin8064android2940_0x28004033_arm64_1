package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class bottomsheet_icon_cancel_hao_kan extends c {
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -102.0f, 0.0f, 1.0f, -1105.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.restore();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-8683388);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(27.860264f, 42.224224f);
        pathInstancePath.lineTo(16.244278f, 48.80972f);
        pathInstancePath.lineTo(11.775919f, 32.292778f);
        pathInstancePath.cubicTo(11.293263f, 30.495869f, 11.832553f, 28.662212f, 13.041141f, 27.405102f);
        pathInstancePath.lineTo(27.860264f, 42.224224f);
        pathInstancePath.close();
        pathInstancePath.moveTo(22.487175f, 24.123215f);
        pathInstancePath.lineTo(32.12214f, 21.56749f);
        pathInstancePath.lineTo(32.157063f, 33.793102f);
        pathInstancePath.lineTo(22.487175f, 24.123215f);
        pathInstancePath.close();
        pathInstancePath.moveTo(58.56243f, 72.92639f);
        pathInstancePath.lineTo(62.774803f, 77.13876f);
        pathInstancePath.lineTo(51.687485f, 88.06427f);
        pathInstancePath.cubicTo(49.64852f, 90.08063f, 46.351482f, 90.08063f, 44.31252f, 88.06427f);
        pathInstancePath.lineTo(32.12214f, 76.00905f);
        pathInstancePath.lineTo(45.397076f, 68.37264f);
        pathInstancePath.cubicTo(47.002213f, 67.42882f, 48.99779f, 67.42882f, 50.646313f, 68.37264f);
        pathInstancePath.lineTo(58.56243f, 72.92639f);
        pathInstancePath.close();
        pathInstancePath.moveTo(72.13884f, 73.77488f);
        pathInstancePath.lineTo(63.84792f, 65.48396f);
        pathInstancePath.lineTo(63.83448f, 60.77914f);
        pathInstancePath.cubicTo(63.83448f, 58.97729f, 64.83227f, 57.261246f, 66.43741f, 56.31742f);
        pathInstancePath.lineTo(79.75572f, 48.76682f);
        pathInstancePath.lineTo(84.22408f, 65.24086f);
        pathInstancePath.cubicTo(84.96158f, 67.986534f, 83.31306f, 70.81801f, 80.536606f, 71.54733f);
        pathInstancePath.lineTo(72.13884f, 73.77488f);
        pathInstancePath.close();
        pathInstancePath.moveTo(32.165524f, 60.82204f);
        pathInstancePath.lineTo(32.12214f, 76.00905f);
        pathInstancePath.lineTo(15.4634f, 71.59023f);
        pathInstancePath.cubicTo(12.686943f, 70.86091f, 11.038423f, 68.029434f, 11.775919f, 65.28376f);
        pathInstancePath.lineTo(16.244278f, 48.80972f);
        pathInstancePath.lineTo(29.562593f, 56.36032f);
        pathInstancePath.cubicTo(31.167734f, 57.261246f, 32.165524f, 58.97729f, 32.165524f, 60.82204f);
        pathInstancePath.close();
        pathInstancePath.moveTo(63.83448f, 36.754498f);
        pathInstancePath.lineTo(63.877865f, 21.56749f);
        pathInstancePath.lineTo(80.536606f, 25.986307f);
        pathInstancePath.cubicTo(83.31306f, 26.715628f, 84.96158f, 29.547104f, 84.22408f, 32.292778f);
        pathInstancePath.lineTo(79.75572f, 48.76682f);
        pathInstancePath.lineTo(66.43741f, 41.216217f);
        pathInstancePath.cubicTo(64.83227f, 40.315292f, 63.83448f, 38.599247f, 63.83448f, 36.754498f);
        pathInstancePath.close();
        pathInstancePath.moveTo(45.397076f, 29.203894f);
        pathInstancePath.lineTo(32.12214f, 21.56749f);
        pathInstancePath.lineTo(44.31252f, 9.512265f);
        pathInstancePath.cubicTo(46.351482f, 7.4959116f, 49.64852f, 7.4959116f, 51.687485f, 9.512265f);
        pathInstancePath.lineTo(63.877865f, 21.56749f);
        pathInstancePath.lineTo(50.60293f, 29.203894f);
        pathInstancePath.cubicTo(48.99779f, 30.147718f, 47.002213f, 30.147718f, 45.397076f, 29.203894f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-8683388);
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 0.70710677f, -0.70710677f, 48.001785f, 0.70710677f, 0.70710677f, -19.882988f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(2.0017858f, 45.401787f);
        pathInstancePath2.cubicTo(2.0017858f, 44.90473f, 2.4047296f, 44.501785f, 2.9017859f, 44.501785f);
        pathInstancePath2.lineTo(93.10178f, 44.501785f);
        pathInstancePath2.cubicTo(93.59884f, 44.501785f, 94.001785f, 44.90473f, 94.001785f, 45.401787f);
        pathInstancePath2.lineTo(94.001785f, 50.601784f);
        pathInstancePath2.cubicTo(94.001785f, 51.09884f, 93.59884f, 51.501785f, 93.10178f, 51.501785f);
        pathInstancePath2.lineTo(2.9017859f, 51.501785f);
        pathInstancePath2.cubicTo(2.4047296f, 51.501785f, 2.0017858f, 51.09884f, 2.0017858f, 50.601784f);
        pathInstancePath2.lineTo(2.0017858f, 45.401787f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
