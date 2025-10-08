package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class float_ball_icon_appbrand_default extends c {
    private final int width = 48;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 48;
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
                paintInstancePaint3.setColor(-855310);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(0.0f, 0.0f);
                pathInstancePath.lineTo(48.0f, 0.0f);
                pathInstancePath.lineTo(48.0f, 48.0f);
                pathInstancePath.lineTo(0.0f, 48.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.close();
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-436207616);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 12.0f, 0.0f, 1.0f, 12.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(17.004295f, 12.990751f);
                pathInstancePath2.lineTo(16.76837f, 12.994569f);
                pathInstancePath2.cubicTo(16.055016f, 12.994569f, 15.639927f, 12.471272f, 15.9080925f, 11.86796f);
                pathInstancePath2.cubicTo(16.091732f, 11.439467f, 16.50604f, 11.108546f, 16.995338f, 10.999859f);
                pathInstancePath2.cubicTo(18.304462f, 10.683864f, 19.19393f, 9.660716f, 19.19393f, 8.471246f);
                pathInstancePath2.cubicTo(19.19393f, 7.0291724f, 17.81712f, 5.8539934f, 16.097445f, 5.8539934f);
                pathInstancePath2.cubicTo(14.377769f, 5.8539934f, 13.000958f, 7.0291724f, 13.000958f, 8.471246f);
                pathInstancePath2.lineTo(13.000958f, 15.659744f);
                pathInstancePath2.cubicTo(13.000958f, 18.191664f, 10.737898f, 20.23099f, 7.950479f, 20.23099f);
                pathInstancePath2.cubicTo(5.1630607f, 20.23099f, 2.9f, 18.191664f, 2.9f, 15.659744f);
                pathInstancePath2.cubicTo(2.9f, 13.439664f, 4.652343f, 11.544662f, 7.039936f, 11.184345f);
                pathInstancePath2.lineTo(7.2316294f, 11.184345f);
                pathInstancePath2.cubicTo(7.771693f, 11.184345f, 8.160703f, 11.507646f, 8.160703f, 11.9693575f);
                pathInstancePath2.cubicTo(8.160933f, 12.048471f, 8.159011f, 12.08503f, 8.1512f, 12.131896f);
                pathInstancePath2.cubicTo(8.140671f, 12.195074f, 8.120168f, 12.255544f, 8.0919075f, 12.310954f);
                pathInstancePath2.cubicTo(7.919784f, 12.712574f, 7.479771f, 13.0602865f, 7.004661f, 13.179055f);
                pathInstancePath2.cubicTo(5.7049966f, 13.492767f, 4.8060703f, 14.509667f, 4.8060703f, 15.659744f);
                pathInstancePath2.cubicTo(4.8060703f, 17.101818f, 6.1828814f, 18.276997f, 7.902556f, 18.276997f);
                pathInstancePath2.cubicTo(9.622231f, 18.276997f, 10.999042f, 17.101818f, 10.999042f, 15.659744f);
                pathInstancePath2.lineTo(10.999042f, 8.471246f);
                pathInstancePath2.cubicTo(10.999042f, 5.9393272f, 13.262102f, 3.9f, 16.04952f, 3.9f);
                pathInstancePath2.cubicTo(18.836939f, 3.9f, 21.1f, 5.9393272f, 21.1f, 8.471246f);
                pathInstancePath2.cubicTo(21.1f, 10.703113f, 19.388876f, 12.576041f, 17.004295f, 12.990751f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint5);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
