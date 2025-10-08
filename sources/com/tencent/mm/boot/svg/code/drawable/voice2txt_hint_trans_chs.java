package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class voice2txt_hint_trans_chs extends c {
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
        canvas.saveLayerAlpha(null, 128, 31);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-1);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 3.0f, 0.0f, 1.0f, 3.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(1.0f, 0.0f);
        pathInstancePath.lineTo(17.0f, 0.0f);
        pathInstancePath.cubicTo(17.552284f, -1.0145306E-16f, 18.0f, 0.44771525f, 18.0f, 1.0f);
        pathInstancePath.lineTo(18.0f, 17.0f);
        pathInstancePath.cubicTo(18.0f, 17.552284f, 17.552284f, 18.0f, 17.0f, 18.0f);
        pathInstancePath.lineTo(1.0f, 18.0f);
        pathInstancePath.cubicTo(0.44771525f, 18.0f, 6.7635376E-17f, 17.552284f, 0.0f, 17.0f);
        pathInstancePath.lineTo(0.0f, 1.0f);
        pathInstancePath.cubicTo(-6.7635376E-17f, 0.44771525f, 0.44771525f, 1.0145306E-16f, 1.0f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(4.198f, 5.848f);
        pathInstancePath.lineTo(4.198f, 6.992f);
        pathInstancePath.lineTo(5.87f, 6.992f);
        pathInstancePath.cubicTo(6.332f, 8.587f, 7.157f, 9.984f, 8.345f, 11.194f);
        pathInstancePath.cubicTo(7.201f, 12.162f, 5.749f, 12.866f, 4.0f, 13.317f);
        pathInstancePath.lineTo(4.616f, 14.329f);
        pathInstancePath.cubicTo(6.409f, 13.823f, 7.927f, 13.02f, 9.159f, 11.931f);
        pathInstancePath.cubicTo(10.325f, 12.899f, 11.788f, 13.713f, 13.548f, 14.373f);
        pathInstancePath.lineTo(14.186f, 13.394f);
        pathInstancePath.cubicTo(12.514f, 12.778f, 11.106f, 12.03f, 9.973f, 11.128f);
        pathInstancePath.cubicTo(10.985f, 10.017f, 11.755f, 8.642f, 12.283f, 6.992f);
        pathInstancePath.lineTo(13.944f, 6.992f);
        pathInstancePath.lineTo(13.944f, 5.848f);
        pathInstancePath.lineTo(9.786f, 5.848f);
        pathInstancePath.cubicTo(9.456f, 5.133f, 9.093f, 4.517f, 8.697f, 4.0f);
        pathInstancePath.lineTo(7.542f, 4.418f);
        pathInstancePath.cubicTo(7.938f, 4.869f, 8.279f, 5.342f, 8.554f, 5.848f);
        pathInstancePath.lineTo(4.198f, 5.848f);
        pathInstancePath.close();
        pathInstancePath.moveTo(6.97f, 6.992f);
        pathInstancePath.lineTo(11.095f, 6.992f);
        pathInstancePath.cubicTo(10.666f, 8.323f, 10.017f, 9.467f, 9.159f, 10.413f);
        pathInstancePath.cubicTo(8.147f, 9.423f, 7.421f, 8.29f, 6.97f, 6.992f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
