package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class ic_filled_thumbs_dark extends c {
    private final int width = 48;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 48;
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
        paintInstancePaint3.setColor(-14671840);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 4.0f);
        pathInstancePath.cubicTo(0.0f, 1.7908609f, 1.7908609f, 0.0f, 4.0f, 0.0f);
        pathInstancePath.lineTo(44.0f, 0.0f);
        pathInstancePath.cubicTo(46.20914f, 0.0f, 48.0f, 1.7908609f, 48.0f, 4.0f);
        pathInstancePath.lineTo(48.0f, 44.0f);
        pathInstancePath.cubicTo(48.0f, 46.20914f, 46.20914f, 48.0f, 44.0f, 48.0f);
        pathInstancePath.lineTo(4.0f, 48.0f);
        pathInstancePath.cubicTo(1.7908609f, 48.0f, 0.0f, 46.20914f, 0.0f, 44.0f);
        pathInstancePath.lineTo(0.0f, 4.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-15616);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 13.0f, 0.0f, 1.0f, 12.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.saveLayerAlpha(null, 204, 31);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(15.361448f, 1.9526451f);
        pathInstancePath2.cubicTo(16.126657f, 3.079886f, 16.332129f, 4.269144f, 16.332129f, 6.769299f);
        pathInstancePath2.cubicTo(16.332129f, 7.451479f, 16.149721f, 7.621433f, 16.3936f, 8.051712f);
        pathInstancePath2.cubicTo(16.906f, 8.060102f, 19.500208f, 8.234269f, 20.209095f, 8.490161f);
        pathInstancePath2.cubicTo(21.089422f, 8.807939f, 21.764603f, 9.31892f, 22.107843f, 10.083771f);
        pathInstancePath2.cubicTo(23.332994f, 12.813801f, 21.794872f, 20.18185f, 18.91739f, 22.550528f);
        pathInstancePath2.cubicTo(18.054035f, 23.261503f, 16.303766f, 23.174044f, 14.963611f, 23.283785f);
        pathInstancePath2.cubicTo(14.332603f, 23.33533f, 11.736202f, 23.342722f, 7.2074957f, 23.322222f);
        pathInstancePath2.lineTo(7.2070985f, 9.847586f);
        pathInstancePath2.cubicTo(7.4057093f, 9.748565f, 7.629142f, 9.6238365f, 7.9003778f, 9.464798f);
        pathInstancePath2.cubicTo(8.686465f, 9.003915f, 9.149695f, 8.480839f, 9.49743f, 7.561347f);
        pathInstancePath2.cubicTo(9.694043f, 7.0406475f, 9.760807f, 6.529837f, 9.832299f, 5.018408f);
        pathInstancePath2.cubicTo(9.841782f, 4.818275f, 9.8441515f, 4.7553024f, 9.860264f, 4.3009973f);
        pathInstancePath2.cubicTo(9.933334f, 2.240632f, 10.151803f, 1.5065356f, 11.292878f, 0.9766398f);
        pathInstancePath2.cubicTo(12.817902f, 0.26835197f, 14.639641f, 0.88911533f, 15.361448f, 1.9526451f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(5.707109f, 10.278362f);
        pathInstancePath2.lineTo(5.707365f, 23.314808f);
        pathInstancePath2.cubicTo(4.6354866f, 23.309116f, 3.4726768f, 23.30219f, 2.2192743f, 23.294199f);
        pathInstancePath2.cubicTo(1.1555816f, 23.287859f, 0.29411766f, 22.433678f, 0.29411766f, 21.375988f);
        pathInstancePath2.lineTo(0.29411766f, 12.275348f);
        pathInstancePath2.cubicTo(0.29411766f, 11.213089f, 1.1652066f, 10.357124f, 2.2337618f, 10.357124f);
        pathInstancePath2.lineTo(4.577087f, 10.357124f);
        pathInstancePath2.cubicTo(4.9566307f, 10.357124f, 5.3201804f, 10.333967f, 5.707109f, 10.278362f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
