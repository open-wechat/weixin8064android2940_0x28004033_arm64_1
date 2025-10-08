package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_mike_off extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(50.409134f, 44.045174f);
        pathInstancePath.cubicTo(51.740875f, 41.665092f, 52.5f, 38.921196f, 52.5f, 36.0f);
        pathInstancePath.lineTo(52.5f, 30.0f);
        pathInstancePath.lineTo(57.0f, 30.0f);
        pathInstancePath.lineTo(57.0f, 36.0f);
        pathInstancePath.cubicTo(57.0f, 40.170326f, 55.78438f, 44.056732f, 53.688164f, 47.3242f);
        pathInstancePath.lineTo(66.27565f, 59.91169f);
        pathInstancePath.lineTo(63.09367f, 63.09367f);
        pathInstancePath.lineTo(12.18198f, 12.18198f);
        pathInstancePath.lineTo(15.363961f, 9.0f);
        pathInstancePath.lineTo(24.005259f, 17.641298f);
        pathInstancePath.cubicTo(24.194948f, 11.179807f, 29.492569f, 6.0f, 36.0f, 6.0f);
        pathInstancePath.cubicTo(42.62742f, 6.0f, 48.0f, 11.372583f, 48.0f, 18.0f);
        pathInstancePath.lineTo(48.0f, 36.0f);
        pathInstancePath.cubicTo(48.0f, 37.662823f, 47.66179f, 39.24665f, 47.050407f, 40.686447f);
        pathInstancePath.lineTo(50.409134f, 44.045174f);
        pathInstancePath.lineTo(50.409134f, 44.045174f);
        pathInstancePath.close();
        pathInstancePath.moveTo(44.045174f, 50.409134f);
        pathInstancePath.lineTo(47.3242f, 53.688164f);
        pathInstancePath.cubicTo(44.65228f, 55.402313f, 41.566483f, 56.527615f, 38.25f, 56.88088f);
        pathInstancePath.lineTo(38.25f, 66.0f);
        pathInstancePath.lineTo(33.75f, 66.0f);
        pathInstancePath.lineTo(33.75f, 56.88088f);
        pathInstancePath.cubicTo(23.210026f, 55.75819f, 15.0f, 46.83787f, 15.0f, 36.0f);
        pathInstancePath.lineTo(15.0f, 30.0f);
        pathInstancePath.lineTo(19.5f, 30.0f);
        pathInstancePath.lineTo(19.5f, 36.0f);
        pathInstancePath.cubicTo(19.5f, 45.112698f, 26.887302f, 52.5f, 36.0f, 52.5f);
        pathInstancePath.cubicTo(38.921196f, 52.5f, 41.665092f, 51.740875f, 44.045174f, 50.409134f);
        pathInstancePath.lineTo(44.045174f, 50.409134f);
        pathInstancePath.close();
        pathInstancePath.moveTo(40.686447f, 47.050407f);
        pathInstancePath.cubicTo(39.24665f, 47.66179f, 37.662823f, 48.0f, 36.0f, 48.0f);
        pathInstancePath.cubicTo(29.372583f, 48.0f, 24.0f, 42.62742f, 24.0f, 36.0f);
        pathInstancePath.lineTo(24.0f, 30.36396f);
        pathInstancePath.lineTo(40.686447f, 47.050407f);
        pathInstancePath.lineTo(40.686447f, 47.050407f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 0.70710677f, 0.70710677f, 11.121322f, -0.70710677f, 0.70710677f, 13.242639f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
