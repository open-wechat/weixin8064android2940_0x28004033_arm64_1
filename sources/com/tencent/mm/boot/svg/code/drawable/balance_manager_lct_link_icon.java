package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class balance_manager_lct_link_icon extends c {
    private final int width = 17;
    private final int height = 17;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 17;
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
        paintInstancePaint3.setColor(-11048043);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 2.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.37097725f, 3.9374971f);
        pathInstancePath.lineTo(3.945679f, 3.9374971f);
        pathInstancePath.lineTo(8.5f, 15.0f);
        pathInstancePath.lineTo(0.22602811f, 4.231666f);
        pathInstancePath.cubicTo(0.16451833f, 4.1516128f, 0.17955074f, 4.0368533f, 0.25960392f, 3.9753437f);
        pathInstancePath.cubicTo(0.2915445f, 3.9508018f, 0.33069694f, 3.9374971f, 0.37097725f, 3.9374971f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(16.629023f, 3.9374971f);
        pathInstancePath2.lineTo(13.138271f, 3.9374971f);
        pathInstancePath2.lineTo(8.5f, 15.0f);
        pathInstancePath2.lineTo(16.773972f, 4.231666f);
        pathInstancePath2.cubicTo(16.835482f, 4.1516128f, 16.82045f, 4.0368533f, 16.740396f, 3.9753437f);
        pathInstancePath2.cubicTo(16.708456f, 3.9508018f, 16.669304f, 3.9374971f, 16.629023f, 3.9374971f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(5.1944447f, 3.9374971f);
        pathInstancePath3.lineTo(11.805555f, 3.9374971f);
        pathInstancePath3.lineTo(8.5f, 15.0f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(4.0353537f, 2.8125f);
        pathInstancePath4.lineTo(6.611111f, 0.0f);
        pathInstancePath4.lineTo(3.9231226f, 5.828671E-16f);
        pathInstancePath4.cubicTo(3.8844628f, 6.929792E-16f, 3.8467984f, 0.012256962f, 3.815543f, 0.035009228f);
        pathInstancePath4.lineTo(0.4541331f, 2.4819179f);
        pathInstancePath4.cubicTo(0.37251288f, 2.5413325f, 0.35451177f, 2.655664f, 0.41392648f, 2.7372842f);
        pathInstancePath4.cubicTo(0.4483286f, 2.7845438f, 0.50325805f, 2.8125f, 0.5617129f, 2.8125f);
        pathInstancePath4.lineTo(4.0353537f, 2.8125f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 2);
        canvas.drawPath(pathInstancePath4, paintInstancePaint7);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(7.5555553f, 0.0f);
        pathInstancePath5.lineTo(9.444445f, 0.0f);
        pathInstancePath5.lineTo(11.805555f, 2.8125f);
        pathInstancePath5.lineTo(5.1944447f, 2.8125f);
        pathInstancePath5.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 1);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 2);
        canvas.drawPath(pathInstancePath5, paintInstancePaint8);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint9 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath6 = c.instancePath(looper);
        pathInstancePath6.moveTo(13.150493f, 2.8125f);
        pathInstancePath6.lineTo(10.388889f, 0.0f);
        pathInstancePath6.lineTo(13.17345f, -2.7755576E-17f);
        pathInstancePath6.cubicTo(13.212875f, -2.0513277E-17f, 13.251245f, 0.012746517f, 13.282832f, 0.036337905f);
        pathInstancePath6.lineTo(16.559143f, 2.4832466f);
        pathInstancePath6.cubicTo(16.64003f, 2.5436563f, 16.65663f, 2.6581998f, 16.596218f, 2.7390862f);
        pathInstancePath6.cubicTo(16.561712f, 2.7852888f, 16.507427f, 2.8125f, 16.44976f, 2.8125f);
        pathInstancePath6.lineTo(13.150493f, 2.8125f);
        pathInstancePath6.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath6, 2);
        canvas.drawPath(pathInstancePath6, paintInstancePaint9);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
