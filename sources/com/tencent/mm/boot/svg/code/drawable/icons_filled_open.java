package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_open extends c {
    private final int width = 70;
    private final int height = 70;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 70;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 3.5f, 0.0f, 0.0f, 0.0f, 3.5f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-2565928);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(20.0f, 0.0f);
        pathInstancePath.lineTo(20.0f, 20.0f);
        pathInstancePath.lineTo(0.0f, 20.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.saveLayerAlpha(null, 0, 31);
        canvas.drawPath(pathInstancePath, c.instancePaint(paintInstancePaint3, looper));
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(9.833333f, 17.666666f);
        pathInstancePath2.cubicTo(5.2309604f, 17.666666f, 1.5f, 13.935706f, 1.5f, 9.333333f);
        pathInstancePath2.cubicTo(1.5f, 4.7309604f, 5.2309604f, 1.0f, 9.833333f, 1.0f);
        pathInstancePath2.cubicTo(14.435706f, 1.0f, 18.166666f, 4.7309604f, 18.166666f, 9.333333f);
        pathInstancePath2.cubicTo(18.166666f, 13.935706f, 14.435706f, 17.666666f, 9.833333f, 17.666666f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(13.514844f, 11.364062f);
        pathInstancePath2.lineTo(13.514844f, 6.6742187f);
        pathInstancePath2.cubicTo(13.514844f, 6.463281f, 13.45f, 6.2921877f, 13.3203125f, 6.1609373f);
        pathInstancePath2.cubicTo(13.190625f, 6.0296874f, 13.017969f, 5.9640627f, 12.802343f, 5.9640627f);
        pathInstancePath2.lineTo(8.110156f, 5.9640627f);
        pathInstancePath2.cubicTo(7.9101562f, 5.9640627f, 7.74375f, 6.0296874f, 7.6109376f, 6.1609373f);
        pathInstancePath2.cubicTo(7.478125f, 6.2921877f, 7.411719f, 6.4484377f, 7.411719f, 6.6296873f);
        pathInstancePath2.cubicTo(7.411719f, 6.809375f, 7.4792967f, 6.9617186f, 7.6144533f, 7.0867186f);
        pathInstancePath2.cubicTo(7.7496095f, 7.2117186f, 7.9125f, 7.2742186f, 8.103125f, 7.2742186f);
        pathInstancePath2.lineTo(11.384375f, 7.2742186f);
        pathInstancePath2.lineTo(6.422656f, 12.092969f);
        pathInstancePath2.cubicTo(6.271094f, 12.247656f, 6.1953125f, 12.414844f, 6.1953125f, 12.594531f);
        pathInstancePath2.cubicTo(6.1953125f, 12.711719f, 6.2277346f, 12.823047f, 6.292578f, 12.928515f);
        pathInstancePath2.cubicTo(6.357422f, 13.033984f, 6.441797f, 13.119141f, 6.545703f, 13.183985f);
        pathInstancePath2.cubicTo(6.6496096f, 13.248828f, 6.7617188f, 13.28125f, 6.8820314f, 13.28125f);
        pathInstancePath2.cubicTo(7.063281f, 13.28125f, 7.2304688f, 13.205469f, 7.3835936f, 13.053906f);
        pathInstancePath2.lineTo(12.202344f, 8.089844f);
        pathInstancePath2.lineTo(12.202344f, 11.371094f);
        pathInstancePath2.cubicTo(12.202344f, 11.563281f, 12.264063f, 11.7269535f, 12.3875f, 11.862109f);
        pathInstancePath2.cubicTo(12.510938f, 11.997266f, 12.6640625f, 12.064844f, 12.846875f, 12.064844f);
        pathInstancePath2.cubicTo(13.029688f, 12.064844f, 13.186719f, 11.997266f, 13.317968f, 11.862109f);
        pathInstancePath2.cubicTo(13.449219f, 11.7269535f, 13.514844f, 11.560938f, 13.514844f, 11.364062f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
