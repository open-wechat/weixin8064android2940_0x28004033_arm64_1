package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class mall_index_balance_icon_normal extends c {
    private final int width = 93;
    private final int height = 93;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 93;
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
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 31.0f, 0.0f, 1.0f, 31.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.restore();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-1);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(78.991554f, 14.00827f);
                pathInstancePath.cubicTo(97.66948f, 31.740889f, 97.66948f, 61.25771f, 78.991554f, 78.99145f);
                pathInstancePath.cubicTo(61.258163f, 97.66952f, 31.741741f, 97.66952f, 14.008727f, 78.99145f);
                pathInstancePath.cubicTo(-4.6695757f, 61.25771f, -4.6695757f, 31.740889f, 14.008727f, 14.00827f);
                pathInstancePath.cubicTo(31.740246f, -4.669423f, 61.258163f, -4.669423f, 78.991554f, 14.00827f);
                pathInstancePath.close();
                pathInstancePath.moveTo(86.38453f, 48.423794f);
                pathInstancePath.cubicTo(86.38453f, 25.27637f, 68.759476f, 7.65122f, 48.42406f, 7.65122f);
                pathInstancePath.cubicTo(25.275711f, 7.65122f, 7.6517115f, 25.27637f, 7.6517115f, 48.423794f);
                pathInstancePath.cubicTo(7.6517115f, 68.759315f, 25.276764f, 86.38446f, 45.612175f, 86.38446f);
                pathInstancePath.cubicTo(68.759476f, 86.38446f, 86.38453f, 68.759315f, 86.38453f, 48.423794f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(48.44434f, 43.142254f);
                pathInstancePath2.lineTo(55.190773f, 29.0f);
                pathInstancePath2.lineTo(61.51553f, 29.0f);
                pathInstancePath2.lineTo(54.769096f, 43.142254f);
                pathInstancePath2.lineTo(61.51553f, 43.142254f);
                pathInstancePath2.lineTo(61.51553f, 48.44558f);
                pathInstancePath2.lineTo(49.28777f, 48.44558f);
                pathInstancePath2.lineTo(49.28777f, 53.306904f);
                pathInstancePath2.lineTo(61.51553f, 53.306904f);
                pathInstancePath2.lineTo(61.51553f, 58.61023f);
                pathInstancePath2.lineTo(49.28777f, 58.61023f);
                pathInstancePath2.lineTo(49.28777f, 66.565216f);
                pathInstancePath2.lineTo(44.227966f, 66.565216f);
                pathInstancePath2.lineTo(44.227966f, 58.61023f);
                pathInstancePath2.lineTo(32.0f, 58.61023f);
                pathInstancePath2.lineTo(32.0f, 53.306904f);
                pathInstancePath2.lineTo(44.227966f, 53.306904f);
                pathInstancePath2.lineTo(44.227966f, 48.44558f);
                pathInstancePath2.lineTo(32.0f, 48.44558f);
                pathInstancePath2.lineTo(32.0f, 43.142254f);
                pathInstancePath2.lineTo(38.746433f, 43.142254f);
                pathInstancePath2.lineTo(32.0f, 29.0f);
                pathInstancePath2.lineTo(38.324757f, 29.0f);
                pathInstancePath2.lineTo(45.07119f, 43.142254f);
                pathInstancePath2.lineTo(48.44434f, 43.142254f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint5);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
