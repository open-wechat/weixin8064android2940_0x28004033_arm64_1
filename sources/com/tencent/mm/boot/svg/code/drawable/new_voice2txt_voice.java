package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;
import x61.z0;

/* loaded from: classes12.dex */
public class new_voice2txt_voice extends c {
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
                canvas.saveLayerAlpha(null, z0.CTRL_INDEX, 31);
                canvas.save();
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, -1.0f, 0.0f, 24.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(0.0f, 0.0f);
                pathInstancePath.lineTo(24.0f, 0.0f);
                pathInstancePath.lineTo(24.0f, 24.0f);
                pathInstancePath.lineTo(0.0f, 24.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.close();
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(19.333334f, 12.0f);
                pathInstancePath2.cubicTo(19.333334f, 16.165592f, 17.691711f, 19.936829f, 15.037566f, 22.666666f);
                pathInstancePath2.lineTo(13.481931f, 21.066668f);
                pathInstancePath2.cubicTo(15.737954f, 18.746304f, 17.133333f, 15.540753f, 17.133333f, 12.0f);
                pathInstancePath2.cubicTo(17.133333f, 8.459247f, 15.737954f, 5.2536955f, 13.481931f, 2.9333334f);
                pathInstancePath2.lineTo(15.037566f, 1.3333334f);
                pathInstancePath2.cubicTo(17.691711f, 4.0631714f, 19.333334f, 7.8344073f, 19.333334f, 12.0f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(14.2f, 12.0f);
                pathInstancePath2.cubicTo(14.2f, 14.707635f, 13.132945f, 17.15894f, 11.407751f, 18.933332f);
                pathInstancePath2.lineTo(9.852117f, 17.333334f);
                pathInstancePath2.cubicTo(11.179189f, 15.968414f, 12.0f, 14.082796f, 12.0f, 12.0f);
                pathInstancePath2.cubicTo(12.0f, 9.917204f, 11.179189f, 8.031586f, 9.852117f, 6.6666665f);
                pathInstancePath2.lineTo(11.407751f, 5.0666666f);
                pathInstancePath2.cubicTo(13.132945f, 6.8410616f, 14.2f, 9.292365f, 14.2f, 12.0f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(7.7779365f, 8.8f);
                pathInstancePath2.cubicTo(8.57418f, 9.618952f, 9.066667f, 10.750322f, 9.066667f, 12.0f);
                pathInstancePath2.cubicTo(9.066667f, 13.249425f, 8.57438f, 14.38059f, 7.7784204f, 15.199502f);
                pathInstancePath2.lineTo(4.6666665f, 12.0f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint3);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
