package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class mall_index_offline_icon_normal extends c {
    private final int width = 93;
    private final int height = 93;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 93;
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
        paintInstancePaint3.setColor(-1);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f, 11.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(5.2173915f, 0.0f);
        pathInstancePath.cubicTo(2.2700827f, 0.0f, -7.1054274E-15f, 2.4263568f, -7.1054274E-15f, 5.2173915f);
        pathInstancePath.lineTo(-7.1054274E-15f, 65.21739f);
        pathInstancePath.cubicTo(-7.1054274E-15f, 68.00842f, 2.2700827f, 70.434784f, 5.2173915f, 70.434784f);
        pathInstancePath.lineTo(86.08696f, 70.434784f);
        pathInstancePath.cubicTo(89.03313f, 70.434784f, 91.304344f, 68.00842f, 91.304344f, 65.21739f);
        pathInstancePath.lineTo(91.304344f, 5.2173915f);
        pathInstancePath.cubicTo(91.304344f, 2.4263568f, 89.03313f, 0.0f, 86.08696f, 0.0f);
        pathInstancePath.lineTo(5.2173915f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(67.82609f, 6.521739f);
        pathInstancePath.lineTo(80.933716f, 6.521739f);
        pathInstancePath.cubicTo(82.835846f, 6.521739f, 84.78261f, 8.498771f, 84.78261f, 11.73913f);
        pathInstancePath.lineTo(84.78261f, 24.782608f);
        pathInstancePath.lineTo(91.304344f, 24.782608f);
        pathInstancePath.lineTo(91.304344f, 44.347828f);
        pathInstancePath.lineTo(84.78261f, 44.347828f);
        pathInstancePath.lineTo(84.78261f, 58.695652f);
        pathInstancePath.cubicTo(84.78261f, 61.936012f, 82.835846f, 63.913044f, 80.933716f, 63.913044f);
        pathInstancePath.lineTo(67.82609f, 63.913044f);
        pathInstancePath.lineTo(67.82609f, 70.434784f);
        pathInstancePath.lineTo(24.782608f, 70.434784f);
        pathInstancePath.lineTo(24.782608f, 63.913044f);
        pathInstancePath.lineTo(10.370634f, 63.913044f);
        pathInstancePath.cubicTo(8.467525f, 63.913044f, 6.521739f, 61.936012f, 6.521739f, 58.695652f);
        pathInstancePath.lineTo(6.521739f, 44.347828f);
        pathInstancePath.lineTo(7.1054274E-15f, 44.347828f);
        pathInstancePath.lineTo(8.303451E-15f, 24.782608f);
        pathInstancePath.lineTo(6.521739f, 24.782608f);
        pathInstancePath.lineTo(6.521739f, 11.73913f);
        pathInstancePath.cubicTo(6.521739f, 8.498771f, 8.467525f, 6.521739f, 10.370634f, 6.521739f);
        pathInstancePath.lineTo(24.782608f, 6.521739f);
        pathInstancePath.lineTo(24.782608f, 0.0f);
        pathInstancePath.lineTo(67.82609f, 0.0f);
        pathInstancePath.lineTo(67.82609f, 6.521739f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(29.608696f, 34.347828f);
        pathInstancePath2.lineTo(27.0f, 39.565216f);
        pathInstancePath2.lineTo(38.739132f, 53.913044f);
        pathInstancePath2.lineTo(64.82609f, 22.608696f);
        pathInstancePath2.lineTo(62.217392f, 20.0f);
        pathInstancePath2.lineTo(38.739132f, 42.173912f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
