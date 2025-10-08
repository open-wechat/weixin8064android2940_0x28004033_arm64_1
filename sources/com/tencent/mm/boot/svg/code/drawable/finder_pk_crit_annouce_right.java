package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_pk_crit_annouce_right extends c {
    private final int width = 56;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 56;
        }
        if (i16 == 1) {
            return 32;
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(26.4998f, 5.0f);
        pathInstancePath.cubicTo(28.432796f, 5.0f, 29.9998f, 6.5670033f, 29.9998f, 8.5f);
        pathInstancePath.cubicTo(29.9998f, 10.432997f, 28.432796f, 12.0f, 26.4998f, 12.0f);
        pathInstancePath.cubicTo(24.566803f, 12.0f, 22.9998f, 10.432997f, 22.9998f, 8.5f);
        pathInstancePath.cubicTo(22.9998f, 6.5670033f, 24.566803f, 5.0f, 26.4998f, 5.0f);
        pathInstancePath.close();
        Paint paintInstancePaint4 = c.instancePaint(looper);
        paintInstancePaint4.setFlags(385);
        paintInstancePaint4.setStyle(Paint.Style.FILL);
        Paint paintInstancePaint5 = c.instancePaint(looper);
        paintInstancePaint5.setFlags(385);
        paintInstancePaint5.setStyle(Paint.Style.STROKE);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint5.setStrokeWidth(1.0f);
        paintInstancePaint5.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint5.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint5.setStrokeMiter(4.0f);
        paintInstancePaint5.setPathEffect(null);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint3, 28.4088f, 5.0f, 24.9088f, 11.3636f, new int[]{-1855006805, -10437034}, new float[]{0.211955f, 0.86858f}, matrixInstanceMatrix, 0);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.saveLayerAlpha(null, 128, 31);
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-2049211);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(11.0993f, 23.3275f);
        pathInstancePath2.cubicTo(9.87854f, 23.0458f, 10.0514f, 22.8206f, 9.64452f, 22.2259f);
        pathInstancePath2.lineTo(8.51766f, 22.6015f);
        pathInstancePath2.cubicTo(8.51766f, 23.5405f, 8.42376f, 24.3857f, 9.2689f, 25.4186f);
        pathInstancePath2.cubicTo(10.114f, 26.4516f, 10.4149f, 26.775f, 11.0054f, 26.802f);
        pathInstancePath2.cubicTo(11.0054f, 26.6142f, 11.0993f, 23.5153f, 11.0993f, 23.3275f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint7.setColor(-4864);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(17.841f, 22.1591f);
        pathInstancePath3.lineTo(18.0288f, 18.7785f);
        pathInstancePath3.cubicTo(14.9302f, 17.9335f, 10.8295f, 17.8872f, 9.67154f, 19.6239f);
        pathInstancePath3.cubicTo(8.54456f, 21.3141f, 8.35659f, 23.192f, 8.54441f, 23.7554f);
        pathInstancePath3.cubicTo(8.54441f, 23.5676f, 8.82612f, 22.7225f, 9.85908f, 22.253f);
        pathInstancePath3.cubicTo(12.1879f, 21.1261f, 16.1507f, 21.7208f, 17.841f, 22.1591f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint7);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
