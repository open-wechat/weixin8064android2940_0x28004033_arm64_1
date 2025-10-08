package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_pay_faceid extends c {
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
        paintInstancePaint3.setColor(-16777216);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 5.0f, 0.0f, 1.0f, 5.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(59.5f, 42.154545f);
        pathInstancePath.cubicTo(60.494114f, 42.154545f, 61.3f, 42.960434f, 61.3f, 43.954544f);
        pathInstancePath.lineTo(61.3f, 51.727272f);
        pathInstancePath.cubicTo(61.3f, 57.014145f, 57.014145f, 61.3f, 51.727272f, 61.3f);
        pathInstancePath.lineTo(43.954544f, 61.3f);
        pathInstancePath.cubicTo(42.960434f, 61.3f, 42.154545f, 60.494114f, 42.154545f, 59.5f);
        pathInstancePath.cubicTo(42.154545f, 58.505886f, 42.960434f, 57.7f, 43.954544f, 57.7f);
        pathInstancePath.lineTo(51.727272f, 57.7f);
        pathInstancePath.cubicTo(55.025917f, 57.7f, 57.7f, 55.025917f, 57.7f, 51.727272f);
        pathInstancePath.lineTo(57.7f, 43.954544f);
        pathInstancePath.cubicTo(57.7f, 42.960434f, 58.505886f, 42.154545f, 59.5f, 42.154545f);
        pathInstancePath.close();
        pathInstancePath.moveTo(2.5f, 42.154545f);
        pathInstancePath.cubicTo(3.4941125f, 42.154545f, 4.3f, 42.960434f, 4.3f, 43.954544f);
        pathInstancePath.lineTo(4.3f, 51.727272f);
        pathInstancePath.cubicTo(4.3f, 55.025917f, 6.974081f, 57.7f, 10.272727f, 57.7f);
        pathInstancePath.lineTo(18.045454f, 57.7f);
        pathInstancePath.cubicTo(19.039568f, 57.7f, 19.845455f, 58.505886f, 19.845455f, 59.5f);
        pathInstancePath.cubicTo(19.845455f, 60.494114f, 19.039568f, 61.3f, 18.045454f, 61.3f);
        pathInstancePath.lineTo(10.272727f, 61.3f);
        pathInstancePath.cubicTo(4.985856f, 61.3f, 0.7f, 57.014145f, 0.7f, 51.727272f);
        pathInstancePath.lineTo(0.7f, 43.954544f);
        pathInstancePath.cubicTo(0.7f, 42.960434f, 1.5058875f, 42.154545f, 2.5f, 42.154545f);
        pathInstancePath.close();
        pathInstancePath.moveTo(41.331837f, 38.789127f);
        pathInstancePath.cubicTo(42.000584f, 39.52468f, 41.946426f, 40.66309f, 41.210873f, 41.331837f);
        pathInstancePath.cubicTo(38.66823f, 43.643543f, 35.235554f, 44.780224f, 31.0f, 44.780224f);
        pathInstancePath.cubicTo(26.764444f, 44.780224f, 23.33177f, 43.643543f, 20.789127f, 41.331837f);
        pathInstancePath.cubicTo(20.053576f, 40.66309f, 19.999416f, 39.52468f, 20.668163f, 38.789127f);
        pathInstancePath.cubicTo(21.33691f, 38.053574f, 22.475319f, 37.999416f, 23.210873f, 38.668163f);
        pathInstancePath.cubicTo(25.038824f, 40.33009f, 27.60615f, 41.180225f, 31.0f, 41.180225f);
        pathInstancePath.cubicTo(34.39385f, 41.180225f, 36.961178f, 40.33009f, 38.789127f, 38.668163f);
        pathInstancePath.cubicTo(39.52468f, 37.999416f, 40.66309f, 38.053574f, 41.331837f, 38.789127f);
        pathInstancePath.close();
        pathInstancePath.moveTo(31.0f, 23.2f);
        pathInstancePath.cubicTo(31.994112f, 23.2f, 32.8f, 24.005888f, 32.8f, 25.0f);
        pathInstancePath.lineTo(32.8f, 34.0f);
        pathInstancePath.cubicTo(32.8f, 34.994114f, 31.994112f, 35.8f, 31.0f, 35.8f);
        pathInstancePath.cubicTo(30.005888f, 35.8f, 29.2f, 34.994114f, 29.2f, 34.0f);
        pathInstancePath.lineTo(29.2f, 25.0f);
        pathInstancePath.cubicTo(29.2f, 24.005888f, 30.005888f, 23.2f, 31.0f, 23.2f);
        pathInstancePath.close();
        pathInstancePath.moveTo(19.0f, 19.0f);
        pathInstancePath.cubicTo(20.656855f, 19.0f, 22.0f, 20.343145f, 22.0f, 22.0f);
        pathInstancePath.cubicTo(22.0f, 23.656855f, 20.656855f, 25.0f, 19.0f, 25.0f);
        pathInstancePath.cubicTo(17.343145f, 25.0f, 16.0f, 23.656855f, 16.0f, 22.0f);
        pathInstancePath.cubicTo(16.0f, 20.343145f, 17.343145f, 19.0f, 19.0f, 19.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(43.0f, 19.0f);
        pathInstancePath.cubicTo(44.656853f, 19.0f, 46.0f, 20.343145f, 46.0f, 22.0f);
        pathInstancePath.cubicTo(46.0f, 23.656855f, 44.656853f, 25.0f, 43.0f, 25.0f);
        pathInstancePath.cubicTo(41.343147f, 25.0f, 40.0f, 23.656855f, 40.0f, 22.0f);
        pathInstancePath.cubicTo(40.0f, 20.343145f, 41.343147f, 19.0f, 43.0f, 19.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(18.045454f, 0.7f);
        pathInstancePath.cubicTo(19.039568f, 0.7f, 19.845455f, 1.5058875f, 19.845455f, 2.5f);
        pathInstancePath.cubicTo(19.845455f, 3.4941125f, 19.039568f, 4.3f, 18.045454f, 4.3f);
        pathInstancePath.lineTo(10.272727f, 4.3f);
        pathInstancePath.cubicTo(6.974081f, 4.3f, 4.3f, 6.974081f, 4.3f, 10.272727f);
        pathInstancePath.lineTo(4.3f, 18.045454f);
        pathInstancePath.cubicTo(4.3f, 19.039568f, 3.4941125f, 19.845455f, 2.5f, 19.845455f);
        pathInstancePath.cubicTo(1.5058875f, 19.845455f, 0.7f, 19.039568f, 0.7f, 18.045454f);
        pathInstancePath.lineTo(0.7f, 10.272727f);
        pathInstancePath.cubicTo(0.7f, 4.985856f, 4.985856f, 0.7f, 10.272727f, 0.7f);
        pathInstancePath.lineTo(18.045454f, 0.7f);
        pathInstancePath.close();
        pathInstancePath.moveTo(51.727272f, 0.7f);
        pathInstancePath.cubicTo(57.014145f, 0.7f, 61.3f, 4.985856f, 61.3f, 10.272727f);
        pathInstancePath.lineTo(61.3f, 18.045454f);
        pathInstancePath.cubicTo(61.3f, 19.039568f, 60.494114f, 19.845455f, 59.5f, 19.845455f);
        pathInstancePath.cubicTo(58.505886f, 19.845455f, 57.7f, 19.039568f, 57.7f, 18.045454f);
        pathInstancePath.lineTo(57.7f, 10.272727f);
        pathInstancePath.cubicTo(57.7f, 6.974081f, 55.025917f, 4.3f, 51.727272f, 4.3f);
        pathInstancePath.lineTo(43.954544f, 4.3f);
        pathInstancePath.cubicTo(42.960434f, 4.3f, 42.154545f, 3.4941125f, 42.154545f, 2.5f);
        pathInstancePath.cubicTo(42.154545f, 1.5058875f, 42.960434f, 0.7f, 43.954544f, 0.7f);
        pathInstancePath.lineTo(51.727272f, 0.7f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
