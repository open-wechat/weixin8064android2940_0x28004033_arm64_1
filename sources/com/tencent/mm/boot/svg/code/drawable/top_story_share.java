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
public class top_story_share extends c {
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
        paintInstancePaint3.setColor(-1);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 4.0f, 0.0f, 1.0f, 2.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(14.8f, 6.2f);
        pathInstancePath.lineTo(12.0f, 6.2f);
        pathInstancePath.lineTo(12.0f, 5.0f);
        pathInstancePath.lineTo(15.001043f, 5.0f);
        pathInstancePath.cubicTo(15.55087f, 5.0f, 16.0f, 5.4458385f, 16.0f, 5.9958086f);
        pathInstancePath.lineTo(16.0f, 19.004192f);
        pathInstancePath.cubicTo(16.0f, 19.55108f, 15.554161f, 20.0f, 15.004191f, 20.0f);
        pathInstancePath.lineTo(0.99580854f, 20.0f);
        pathInstancePath.cubicTo(0.4489202f, 20.0f, 8.881784E-16f, 19.554161f, 8.881784E-16f, 19.004192f);
        pathInstancePath.lineTo(0.0f, 5.9958086f);
        pathInstancePath.cubicTo(0.0f, 5.4489202f, 0.4472481f, 5.0f, 0.99895656f, 5.0f);
        pathInstancePath.lineTo(4.0f, 5.0f);
        pathInstancePath.lineTo(4.0f, 6.2f);
        pathInstancePath.lineTo(1.2f, 6.2f);
        pathInstancePath.lineTo(1.2f, 18.8f);
        pathInstancePath.lineTo(14.8f, 18.8f);
        pathInstancePath.lineTo(14.8f, 6.2f);
        pathInstancePath.close();
        pathInstancePath.moveTo(8.599994f, 2.2615163f);
        pathInstancePath.lineTo(8.599994f, 11.5f);
        pathInstancePath.lineTo(7.399994f, 11.5f);
        pathInstancePath.lineTo(7.399994f, 2.2615285f);
        pathInstancePath.lineTo(5.3129945f, 4.3485284f);
        pathInstancePath.lineTo(4.464466f, 3.5f);
        pathInstancePath.lineTo(7.2928934f, 0.67157286f);
        pathInstancePath.cubicTo(7.6834173f, 0.2810486f, 8.316583f, 0.2810486f, 8.707107f, 0.67157286f);
        pathInstancePath.lineTo(11.535534f, 3.5f);
        pathInstancePath.lineTo(10.687006f, 4.3485284f);
        pathInstancePath.lineTo(8.599994f, 2.2615163f);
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
