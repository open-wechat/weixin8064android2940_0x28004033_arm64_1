package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;
import x61.a1;

/* loaded from: classes12.dex */
public class finder_live_icon_location_loading extends c {
    private final int width = 80;
    private final int height = 80;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 80;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -96.0f, 0.0f, 1.0f, -519.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 96.0f, 0.0f, 1.0f, 519.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(40.0f, 0.0f);
        pathInstancePath.cubicTo(62.09139f, 0.0f, 80.0f, 17.90861f, 80.0f, 40.0f);
        pathInstancePath.cubicTo(80.0f, 62.09139f, 62.09139f, 80.0f, 40.0f, 80.0f);
        pathInstancePath.lineTo(40.0f, 73.0f);
        pathInstancePath.cubicTo(58.225395f, 73.0f, 73.0f, 58.225395f, 73.0f, 40.0f);
        pathInstancePath.cubicTo(73.0f, 21.774603f, 58.225395f, 7.0f, 40.0f, 7.0f);
        pathInstancePath.lineTo(40.0f, 0.0f);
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
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 80.0f, 0.0f, 40.0f, 0.0f, 80.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint3, 0.94086915f, 0.0f, 0.94086915f, 0.90559083f, new int[]{15592941, 1290661357}, new float[]{0.0f, 1.0f}, matrixInstanceMatrix, 0);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(40.0f, 0.0f);
        pathInstancePath2.lineTo(40.0f, 7.0f);
        pathInstancePath2.cubicTo(21.774603f, 7.0f, 7.0f, 21.774603f, 7.0f, 40.0f);
        pathInstancePath2.cubicTo(7.0f, 58.225395f, 21.774603f, 73.0f, 40.0f, 73.0f);
        pathInstancePath2.lineTo(40.0f, 80.0f);
        pathInstancePath2.cubicTo(17.90861f, 80.0f, 0.0f, 62.09139f, 0.0f, 40.0f);
        pathInstancePath2.cubicTo(0.0f, 17.90861f, 17.90861f, 0.0f, 40.0f, 0.0f);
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
        float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, 40.0f, 0.0f, 0.0f, 0.0f, 80.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray4);
        WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint6, 1.0f, 0.08673706f, 1.0f, 0.9062866f, new int[]{-1184275, 1290661357}, new float[]{0.0f, 1.0f}, matrixInstanceMatrix, 0);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint9 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint9.setColor(-1184275);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(40.5f, 0.0f);
        pathInstancePath3.cubicTo(42.433f, 0.0f, 44.0f, 1.5670033f, 44.0f, 3.5f);
        pathInstancePath3.cubicTo(44.0f, 5.4329967f, 42.433f, 7.0f, 40.5f, 7.0f);
        pathInstancePath3.cubicTo(38.567f, 7.0f, 37.0f, 5.4329967f, 37.0f, 3.5f);
        pathInstancePath3.cubicTo(37.0f, 1.5670033f, 38.567f, 0.0f, 40.5f, 0.0f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint9);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
