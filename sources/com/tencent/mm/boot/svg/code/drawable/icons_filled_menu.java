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
public class icons_filled_menu extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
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
                canvas.saveLayerAlpha(null, a1.CTRL_INDEX, 31);
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 2.0f, 0.0f, 1.0f, 2.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(10.0f, 0.0f);
                pathInstancePath.cubicTo(15.522847f, 0.0f, 20.0f, 4.4771523f, 20.0f, 10.0f);
                pathInstancePath.cubicTo(20.0f, 15.522847f, 15.522847f, 20.0f, 10.0f, 20.0f);
                pathInstancePath.cubicTo(4.4771523f, 20.0f, 0.0f, 15.522847f, 0.0f, 10.0f);
                pathInstancePath.cubicTo(0.0f, 4.4771523f, 4.4771523f, 0.0f, 10.0f, 0.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(6.199f, 12.799f);
                pathInstancePath.lineTo(5.0f, 12.8f);
                pathInstancePath.lineTo(5.0f, 14.0f);
                pathInstancePath.lineTo(6.199f, 13.999f);
                pathInstancePath.lineTo(6.199f, 12.799f);
                pathInstancePath.close();
                pathInstancePath.moveTo(15.0f, 12.8f);
                pathInstancePath.lineTo(7.199f, 12.799f);
                pathInstancePath.lineTo(7.199f, 13.999f);
                pathInstancePath.lineTo(15.0f, 14.0f);
                pathInstancePath.lineTo(15.0f, 12.8f);
                pathInstancePath.close();
                pathInstancePath.moveTo(6.199f, 9.4f);
                pathInstancePath.lineTo(5.0f, 9.4f);
                pathInstancePath.lineTo(5.0f, 10.6f);
                pathInstancePath.lineTo(6.199f, 10.6f);
                pathInstancePath.lineTo(6.199f, 9.4f);
                pathInstancePath.close();
                pathInstancePath.moveTo(15.0f, 9.4f);
                pathInstancePath.lineTo(7.199f, 9.4f);
                pathInstancePath.lineTo(7.199f, 10.6f);
                pathInstancePath.lineTo(15.0f, 10.6f);
                pathInstancePath.lineTo(15.0f, 9.4f);
                pathInstancePath.close();
                pathInstancePath.moveTo(15.0f, 6.0f);
                pathInstancePath.lineTo(7.2f, 6.0f);
                pathInstancePath.lineTo(7.199f, 7.199f);
                pathInstancePath.lineTo(15.0f, 7.2f);
                pathInstancePath.lineTo(15.0f, 6.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(5.0f, 6.0f);
                pathInstancePath.lineTo(5.0f, 7.2f);
                pathInstancePath.lineTo(6.199f, 7.199f);
                pathInstancePath.lineTo(6.2f, 6.0f);
                pathInstancePath.lineTo(5.0f, 6.0f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
