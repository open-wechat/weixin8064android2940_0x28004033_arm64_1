package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class ic_filled_bell_dark extends c {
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
        paintInstancePaint4.setColor(-15683841);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 14.0f, 0.0f, 1.0f, 12.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.saveLayerAlpha(null, 204, 31);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(8.75f, 22.5f);
        pathInstancePath2.lineTo(1.4833834f, 22.5f);
        pathInstancePath2.cubicTo(1.217157f, 22.5f, 0.95788467f, 22.414997f, 0.7433345f, 22.257376f);
        pathInstancePath2.cubicTo(0.18700047f, 21.848658f, 0.06733385f, 21.06633f, 0.4760516f, 20.509995f);
        pathInstancePath2.lineTo(0.47601607f, 20.50997f);
        pathInstancePath2.cubicTo(1.8253387f, 18.673313f, 2.5f, 16.836657f, 2.5f, 15.0f);
        pathInstancePath2.lineTo(2.5f, 10.0f);
        pathInstancePath2.cubicTo(2.5f, 6.72167f, 4.60339f, 3.9346135f, 7.534246f, 2.914754f);
        pathInstancePath2.cubicTo(7.5117216f, 2.7798533f, 7.5f, 2.6412954f, 7.5f, 2.5f);
        pathInstancePath2.cubicTo(7.5f, 1.1192881f, 8.619288f, 0.0f, 10.0f, 0.0f);
        pathInstancePath2.cubicTo(11.380712f, 0.0f, 12.5f, 1.1192881f, 12.5f, 2.5f);
        pathInstancePath2.cubicTo(12.5f, 2.6412954f, 12.488278f, 2.7798533f, 12.4657545f, 2.914754f);
        pathInstancePath2.cubicTo(15.39661f, 3.9346135f, 17.5f, 6.72167f, 17.5f, 10.0f);
        pathInstancePath2.lineTo(17.5f, 15.0f);
        pathInstancePath2.cubicTo(17.5f, 16.836636f, 18.174646f, 18.673273f, 19.52394f, 20.509909f);
        pathInstancePath2.cubicTo(19.68157f, 20.724472f, 19.766575f, 20.983759f, 19.766575f, 21.25f);
        pathInstancePath2.cubicTo(19.766575f, 21.940376f, 19.206917f, 22.500036f, 18.51654f, 22.500036f);
        pathInstancePath2.lineTo(11.25f, 22.5f);
        pathInstancePath2.lineTo(11.25f, 22.75f);
        pathInstancePath2.cubicTo(11.25f, 23.440355f, 10.690356f, 24.0f, 10.0f, 24.0f);
        pathInstancePath2.cubicTo(9.309644f, 24.0f, 8.75f, 23.440355f, 8.75f, 22.75f);
        pathInstancePath2.lineTo(8.75f, 22.5f);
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
