package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.plugin.appbrand.jsapi.la;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;
import x61.a1;

/* loaded from: classes12.dex */
public class spinner_green_76_outer_holo extends c {
    private final int width = la.CTRL_INDEX;
    private final int height = la.CTRL_INDEX;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return la.CTRL_INDEX;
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
        canvas.saveLayerAlpha(null, a1.CTRL_INDEX, 31);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(114.0f, 0.0f);
        pathInstancePath.cubicTo(176.96046f, 0.0f, 228.0f, 51.03954f, 228.0f, 114.0f);
        pathInstancePath.cubicTo(228.0f, 176.96046f, 176.96046f, 228.0f, 114.0f, 228.0f);
        pathInstancePath.lineTo(114.0f, 208.05f);
        pathInstancePath.cubicTo(165.94238f, 208.05f, 208.05f, 165.94238f, 208.05f, 114.0f);
        pathInstancePath.cubicTo(208.05f, 62.05762f, 165.94238f, 19.95f, 114.0f, 19.95f);
        pathInstancePath.lineTo(114.0f, 0.0f);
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 228.0f, 0.0f, 114.0f, 0.0f, 228.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint3, 0.94086915f, 0.0f, 0.94086915f, 0.90559083f, new int[]{508256, 1275576672}, new float[]{0.0f, 1.0f}, matrixInstanceMatrix, 0);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(114.0f, 0.0f);
        pathInstancePath2.lineTo(114.0f, 19.95f);
        pathInstancePath2.cubicTo(62.05762f, 19.95f, 19.95f, 62.05762f, 19.95f, 114.0f);
        pathInstancePath2.cubicTo(19.95f, 165.94238f, 62.05762f, 208.05f, 114.0f, 208.05f);
        pathInstancePath2.lineTo(114.0f, 228.0f);
        pathInstancePath2.cubicTo(51.03954f, 228.0f, 0.0f, 176.96046f, 0.0f, 114.0f);
        pathInstancePath2.cubicTo(0.0f, 51.03954f, 51.03954f, 0.0f, 114.0f, 0.0f);
        pathInstancePath2.close();
        Paint paintInstancePaint7 = c.instancePaint(looper);
        paintInstancePaint7.setFlags(385);
        paintInstancePaint7.setStyle(Paint.Style.FILL);
        Paint paintInstancePaint8 = c.instancePaint(looper);
        paintInstancePaint8.setFlags(385);
        paintInstancePaint8.setStyle(Paint.Style.STROKE);
        paintInstancePaint7.setColor(-16777216);
        paintInstancePaint8.setStrokeWidth(1.0f);
        paintInstancePaint8.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint8.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint8.setStrokeMiter(4.0f);
        paintInstancePaint8.setPathEffect(null);
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 114.0f, 0.0f, 0.0f, 0.0f, 228.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint6, 1.0f, 0.08673706f, 1.0f, 0.9062866f, new int[]{-16268960, 1275576672}, new float[]{0.0f, 1.0f}, matrixInstanceMatrix, 0);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint9 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint9.setColor(-16268960);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(115.425f, 0.0f);
        pathInstancePath3.cubicTo(120.934044f, 0.0f, 125.4f, 4.4659595f, 125.4f, 9.975f);
        pathInstancePath3.cubicTo(125.4f, 15.484041f, 120.934044f, 19.95f, 115.425f, 19.95f);
        pathInstancePath3.cubicTo(109.91596f, 19.95f, 105.450005f, 15.484041f, 105.450005f, 9.975f);
        pathInstancePath3.cubicTo(105.450005f, 4.4659595f, 109.91596f, 0.0f, 115.425f, 0.0f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint9);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
