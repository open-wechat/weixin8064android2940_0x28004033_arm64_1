package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class fav_delete_disable extends c {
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
        canvas.saveLayerAlpha(null, 76, 31);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 3.0f, 0.0f, 1.0f, 3.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(3.7735524f, 3.399997f);
        pathInstancePath.lineTo(4.585906f, 17.047535f);
        pathInstancePath.cubicTo(4.6110616f, 17.470152f, 4.961127f, 17.8f, 5.3844924f, 17.8f);
        pathInstancePath.lineTo(12.615507f, 17.8f);
        pathInstancePath.cubicTo(13.038874f, 17.8f, 13.388938f, 17.470152f, 13.414094f, 17.047535f);
        pathInstancePath.lineTo(14.226447f, 3.399997f);
        pathInstancePath.lineTo(3.7735524f, 3.399997f);
        pathInstancePath.close();
        pathInstancePath.moveTo(15.428572f, 3.399997f);
        pathInstancePath.lineTo(14.611974f, 17.118837f);
        pathInstancePath.cubicTo(14.549085f, 18.17538f, 13.673922f, 19.0f, 12.615507f, 19.0f);
        pathInstancePath.lineTo(5.3844924f, 19.0f);
        pathInstancePath.cubicTo(4.3260784f, 19.0f, 3.4509156f, 18.17538f, 3.388026f, 17.118837f);
        pathInstancePath.lineTo(2.5714285f, 3.399997f);
        pathInstancePath.lineTo(0.5f, 3.399997f);
        pathInstancePath.lineTo(0.5f, 2.699997f);
        pathInstancePath.cubicTo(0.5f, 2.4238546f, 0.72385764f, 2.199997f, 1.0f, 2.199997f);
        pathInstancePath.lineTo(17.0f, 2.199997f);
        pathInstancePath.cubicTo(17.276142f, 2.199997f, 17.5f, 2.4238546f, 17.5f, 2.699997f);
        pathInstancePath.lineTo(17.5f, 3.399997f);
        pathInstancePath.lineTo(15.428572f, 3.399997f);
        pathInstancePath.close();
        pathInstancePath.moveTo(11.0f, 2.7285569E-5f);
        pathInstancePath.cubicTo(11.276142f, 2.7285569E-5f, 11.5f, 0.22388491f, 11.5f, 0.5000273f);
        pathInstancePath.lineTo(11.5f, 1.2000242f);
        pathInstancePath.lineTo(6.5f, 1.2000242f);
        pathInstancePath.lineTo(6.5f, 0.5000273f);
        pathInstancePath.cubicTo(6.5f, 0.22388491f, 6.7238574f, 2.7285569E-5f, 7.0f, 2.7285569E-5f);
        pathInstancePath.lineTo(11.0f, 2.7285569E-5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(6.5f, 6.0f);
        pathInstancePath.lineTo(7.700012f, 6.0f);
        pathInstancePath.lineTo(8.200012f, 15.0f);
        pathInstancePath.lineTo(7.0f, 15.0f);
        pathInstancePath.lineTo(6.5f, 6.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(10.299988f, 6.0f);
        pathInstancePath.lineTo(11.5f, 6.0f);
        pathInstancePath.lineTo(11.0f, 15.0f);
        pathInstancePath.lineTo(9.799988f, 15.0f);
        pathInstancePath.lineTo(10.299988f, 6.0f);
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
