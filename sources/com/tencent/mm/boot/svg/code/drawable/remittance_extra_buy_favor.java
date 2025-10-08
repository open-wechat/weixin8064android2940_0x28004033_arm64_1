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
public class remittance_extra_buy_favor extends c {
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        canvas.saveLayerAlpha(null, a1.CTRL_INDEX, 31);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 2.0f, 0.0f, 1.0f, 2.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(20.0f, 0.0f);
        pathInstancePath.lineTo(20.0f, 20.0f);
        pathInstancePath.lineTo(0.0f, 20.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.saveLayerAlpha(null, 0, 31);
        canvas.drawPath(pathInstancePath, c.instancePaint(paintInstancePaint4, looper));
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(16.25f, 16.25f);
        pathInstancePath2.cubicTo(16.57879f, 16.250807f, 16.851986f, 15.996735f, 16.875f, 15.66875f);
        pathInstancePath2.lineTo(16.25f, 4.375f);
        pathInstancePath2.cubicTo(16.25f, 4.029822f, 15.970178f, 3.75f, 15.625f, 3.75f);
        pathInstancePath2.lineTo(4.375f, 3.75f);
        pathInstancePath2.cubicTo(4.029822f, 3.75f, 3.75f, 4.029822f, 3.75f, 4.375f);
        pathInstancePath2.lineTo(3.125f, 15.625f);
        pathInstancePath2.cubicTo(3.125f, 15.970178f, 3.404822f, 16.25f, 3.75f, 16.25f);
        pathInstancePath2.lineTo(16.25f, 16.25f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(16.25f, 17.5f);
        pathInstancePath2.lineTo(3.75f, 17.5f);
        pathInstancePath2.cubicTo(2.714466f, 17.5f, 1.875f, 16.660534f, 1.875f, 15.625f);
        pathInstancePath2.lineTo(2.5f, 4.375f);
        pathInstancePath2.cubicTo(2.5f, 3.339466f, 3.339466f, 2.5f, 4.375f, 2.5f);
        pathInstancePath2.lineTo(15.625f, 2.5f);
        pathInstancePath2.cubicTo(16.643686f, 2.4997227f, 17.47623f, 3.312841f, 17.5f, 4.33125f);
        pathInstancePath2.lineTo(18.125f, 15.625f);
        pathInstancePath2.cubicTo(18.125f, 16.660534f, 17.285534f, 17.5f, 16.25f, 17.5f);
        pathInstancePath2.lineTo(16.25f, 17.5f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(12.5f, 6.25f);
        pathInstancePath2.cubicTo(12.5f, 5.904822f, 12.779822f, 5.625f, 13.125f, 5.625f);
        pathInstancePath2.cubicTo(13.470178f, 5.625f, 13.75f, 5.904822f, 13.75f, 6.25f);
        pathInstancePath2.cubicTo(13.75f, 8.321068f, 12.071068f, 10.0f, 10.0f, 10.0f);
        pathInstancePath2.cubicTo(7.928932f, 10.0f, 6.25f, 8.321068f, 6.25f, 6.25f);
        pathInstancePath2.cubicTo(6.25f, 5.904822f, 6.529822f, 5.625f, 6.875f, 5.625f);
        pathInstancePath2.cubicTo(7.220178f, 5.625f, 7.5f, 5.904822f, 7.5f, 6.25f);
        pathInstancePath2.cubicTo(7.5f, 7.630712f, 8.619288f, 8.75f, 10.0f, 8.75f);
        pathInstancePath2.cubicTo(11.380712f, 8.75f, 12.5f, 7.630712f, 12.5f, 6.25f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
