package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_attach_file_icon_video_in_gird extends c {
    private final int width = 80;
    private final int height = 80;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 80;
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-1);
                canvas.save();
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 5.0f, 0.0f, 1.0f, 19.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(0.0f, 0.6294041f);
                pathInstancePath.lineTo(44.081802f, 0.6294054f);
                pathInstancePath.lineTo(44.081802f, 41.746845f);
                pathInstancePath.lineTo(0.0f, 41.74684f);
                pathInstancePath.lineTo(0.0f, 0.6294041f);
                pathInstancePath.close();
                pathInstancePath.moveTo(5.0f, 5.629404f);
                pathInstancePath.lineTo(39.0f, 5.6294045f);
                pathInstancePath.lineTo(39.0f, 36.629406f);
                pathInstancePath.lineTo(5.0f, 36.629402f);
                pathInstancePath.lineTo(5.0f, 5.629404f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.save();
                float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 47.88276f, 0.0f, 1.0f, 1.922839f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray2);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(17.238659f, 3.8456779f);
                pathInstancePath2.lineTo(21.276552f, 3.8456774f);
                pathInstancePath2.lineTo(21.276552f, 34.611103f);
                pathInstancePath2.lineTo(17.238659f, 34.611107f);
                pathInstancePath2.lineTo(17.238659f, 3.8456779f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint5);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath3 = c.instancePath(looper);
                pathInstancePath3.moveTo(0.2687733f, 13.459874f);
                pathInstancePath3.lineTo(4.221509f, 13.459874f);
                pathInstancePath3.lineTo(4.221509f, 24.99691f);
                pathInstancePath3.lineTo(0.2687733f, 24.99691f);
                pathInstancePath3.lineTo(0.2687733f, 13.459874f);
                pathInstancePath3.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
                canvas.drawPath(pathInstancePath3, paintInstancePaint6);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath4 = c.instancePath(looper);
                pathInstancePath4.moveTo(0.0f, 13.459874f);
                pathInstancePath4.lineTo(21.388449f, 0.0f);
                pathInstancePath4.lineTo(21.388449f, 5.171436f);
                pathInstancePath4.lineTo(0.0f, 18.63131f);
                pathInstancePath4.lineTo(0.0f, 13.459874f);
                pathInstancePath4.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 2);
                canvas.drawPath(pathInstancePath4, paintInstancePaint7);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath5 = c.instancePath(looper);
                pathInstancePath5.moveTo(21.388449f, 33.285347f);
                pathInstancePath5.lineTo(0.0f, 19.825474f);
                pathInstancePath5.lineTo(0.0f, 24.99691f);
                pathInstancePath5.lineTo(21.388449f, 38.456783f);
                pathInstancePath5.lineTo(21.388449f, 33.285347f);
                pathInstancePath5.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 2);
                canvas.drawPath(pathInstancePath5, paintInstancePaint8);
                canvas.restore();
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
