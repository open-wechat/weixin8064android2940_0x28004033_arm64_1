package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class chatting_item_notify_msg_more extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setStrokeWidth(1.0f);
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-2565928);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(24.0f, 0.0f);
        pathInstancePath.lineTo(24.0f, 24.0f);
        pathInstancePath.lineTo(0.0f, 24.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.saveLayerAlpha(null, 0, 31);
        canvas.drawPath(pathInstancePath, c.instancePaint(paintInstancePaint4, looper));
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint5.setStrokeWidth(1.0f);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 1.5f, 0.0f, 1.0f, 5.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint5, looper);
        paintInstancePaint6.setColor(855638016);
        paintInstancePaint6.setStrokeWidth(0.5f);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.25f, 7.0f);
        pathInstancePath2.cubicTo(0.25f, 3.2720778f, 3.2720778f, 0.25f, 7.0f, 0.25f);
        pathInstancePath2.lineTo(14.0f, 0.25f);
        pathInstancePath2.cubicTo(17.727922f, 0.25f, 20.75f, 3.2720778f, 20.75f, 7.0f);
        pathInstancePath2.lineTo(20.75f, 7.0f);
        pathInstancePath2.cubicTo(20.75f, 10.727922f, 17.727922f, 13.75f, 14.0f, 13.75f);
        pathInstancePath2.lineTo(7.0f, 13.75f);
        pathInstancePath2.cubicTo(3.2720778f, 13.75f, 0.25f, 10.727922f, 0.25f, 7.0f);
        pathInstancePath2.lineTo(0.25f, 7.0f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint7.setColor(855638016);
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 0.70710677f, -0.70710677f, 7.9091887f, 0.70710677f, 0.70710677f, -5.2091885f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(10.7426405f, 3.9426408f);
        pathInstancePath3.lineTo(10.7426405f, 6.441641f);
        pathInstancePath3.lineTo(13.2426405f, 6.442641f);
        pathInstancePath3.lineTo(13.2426405f, 7.442641f);
        pathInstancePath3.lineTo(10.7426405f, 7.441641f);
        pathInstancePath3.lineTo(10.7426405f, 9.94264f);
        pathInstancePath3.lineTo(9.7426405f, 9.94264f);
        pathInstancePath3.lineTo(9.7426405f, 7.441641f);
        pathInstancePath3.lineTo(7.2426405f, 7.442641f);
        pathInstancePath3.lineTo(7.2426405f, 6.442641f);
        pathInstancePath3.lineTo(9.7426405f, 6.441641f);
        pathInstancePath3.lineTo(9.7426405f, 3.9426408f);
        pathInstancePath3.lineTo(10.7426405f, 3.9426408f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint7);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
