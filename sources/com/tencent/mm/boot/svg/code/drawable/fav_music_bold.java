package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class fav_music_bold extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(18.6302f, 6.92912f);
        pathInstancePath.cubicTo(16.9002f, 5.51912f, 15.1702f, 5.70912f, 13.8802f, 4.35912f);
        pathInstancePath.cubicTo(13.5102f, 3.95912f, 13.3102f, 3.48912f, 13.2502f, 2.98912f);
        pathInstancePath.cubicTo(13.1402f, 2.37912f, 12.5002f, 2.25912f, 12.0902f, 2.50912f);
        pathInstancePath.cubicTo(12.0602f, 2.52912f, 12.0402f, 2.54912f, 12.0102f, 2.56912f);
        pathInstancePath.cubicTo(11.9502f, 2.61912f, 11.9002f, 2.67912f, 11.8602f, 2.73912f);
        pathInstancePath.cubicTo(11.6502f, 3.02912f, 11.5102f, 3.45912f, 11.5102f, 4.05912f);
        pathInstancePath.lineTo(11.5102f, 12.0391f);
        pathInstancePath.cubicTo(11.4602f, 14.5791f, 11.0302f, 14.5091f, 8.82021f, 15.0691f);
        pathInstancePath.cubicTo(7.09021f, 15.5091f, 5.65021f, 16.6691f, 5.66021f, 18.4491f);
        pathInstancePath.cubicTo(5.67021f, 20.2291f, 7.24021f, 21.7091f, 9.06021f, 21.6591f);
        pathInstancePath.cubicTo(13.5702f, 21.5391f, 13.5102f, 16.8491f, 13.5002f, 14.9091f);
        pathInstancePath.lineTo(13.5002f, 7.81912f);
        pathInstancePath.cubicTo(13.5002f, 6.81912f, 14.1802f, 7.06912f, 15.4602f, 7.53912f);
        pathInstancePath.lineTo(15.4502f, 7.53912f);
        pathInstancePath.cubicTo(15.6402f, 7.59912f, 15.8302f, 7.66912f, 16.0202f, 7.71912f);
        pathInstancePath.cubicTo(16.9202f, 8.07912f, 17.9502f, 8.50912f, 18.2802f, 9.38912f);
        pathInstancePath.cubicTo(18.7002f, 10.7191f, 17.8102f, 11.9291f, 16.5102f, 12.5391f);
        pathInstancePath.cubicTo(16.3202f, 12.6291f, 16.3902f, 12.9191f, 16.6002f, 12.9191f);
        pathInstancePath.cubicTo(19.5202f, 12.9091f, 21.3302f, 9.02912f, 18.6202f, 6.92912f);
        pathInstancePath.lineTo(18.6302f, 6.92912f);
        pathInstancePath.close();
        Paint paintInstancePaint4 = c.instancePaint(looper);
        paintInstancePaint4.setFlags(385);
        paintInstancePaint4.setStyle(Paint.Style.FILL);
        Paint paintInstancePaint5 = c.instancePaint(looper);
        paintInstancePaint5.setFlags(385);
        paintInstancePaint5.setStyle(Paint.Style.STROKE);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint5.setStrokeWidth(1.0f);
        paintInstancePaint5.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint5.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint5.setStrokeMiter(4.0f);
        paintInstancePaint5.setPathEffect(null);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint3, 12.8056f, 2.38672f, 12.8056f, 21.6604f, new int[]{-813269, -2277876}, new float[]{0.0f, 1.0f}, matrixInstanceMatrix, 0);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
