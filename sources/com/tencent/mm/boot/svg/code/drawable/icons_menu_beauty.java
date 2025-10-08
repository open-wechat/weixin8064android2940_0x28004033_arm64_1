package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_menu_beauty extends c {
    private final int width = 30;
    private final int height = 30;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 30;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
            if (i16 == 2) {
                Canvas canvas = (Canvas) objArr[0];
                Looper looper = (Looper) objArr[1];
                c.instanceMatrix(looper);
                c.instanceMatrixArray(looper);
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
                paintInstancePaint3.setColor(-855638017);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(13.893f, 3.75f);
                pathInstancePath.cubicTo(16.0357f, 3.75f, 18.0928f, 4.34018f, 19.877f, 5.4349f);
                pathInstancePath.lineTo(20.2301f, 5.66055f);
                pathInstancePath.lineTo(18.1452f, 6.61259f);
                pathInstancePath.cubicTo(16.8394f, 5.96509f, 15.3925f, 5.62075f, 13.893f, 5.62075f);
                pathInstancePath.cubicTo(8.59788f, 5.62075f, 4.30538f, 9.91326f, 4.30538f, 15.2083f);
                pathInstancePath.cubicTo(4.30538f, 20.5034f, 8.59788f, 24.7959f, 13.893f, 24.7959f);
                pathInstancePath.cubicTo(19.188f, 24.7959f, 23.4805f, 20.5034f, 23.4805f, 15.2083f);
                pathInstancePath.cubicTo(23.4805f, 14.9689f, 23.4718f, 14.7307f, 23.4544f, 14.494f);
                pathInstancePath.lineTo(25.0722f, 12.6845f);
                pathInstancePath.cubicTo(25.2571f, 13.5068f, 25.3513f, 14.3518f, 25.3513f, 15.2083f);
                pathInstancePath.cubicTo(25.3513f, 21.5366f, 20.2212f, 26.6667f, 13.893f, 26.6667f);
                pathInstancePath.cubicTo(7.5647f, 26.6667f, 2.43463f, 21.5366f, 2.43463f, 15.2083f);
                pathInstancePath.cubicTo(2.43463f, 8.88007f, 7.5647f, 3.75f, 13.893f, 3.75f);
                pathInstancePath.close();
                pathInstancePath.moveTo(17.359f, 17.8194f);
                pathInstancePath.cubicTo(17.0985f, 19.4994f, 15.6459f, 20.8206f, 13.893f, 20.8206f);
                pathInstancePath.cubicTo(12.1277f, 20.8206f, 10.6671f, 19.5167f, 10.4216f, 17.8194f);
                pathInstancePath.lineTo(17.359f, 17.8194f);
                pathInstancePath.close();
                pathInstancePath.moveTo(17.9852f, 11.4668f);
                pathInstancePath.cubicTo(18.9538f, 11.4668f, 19.739f, 12.2521f, 19.739f, 13.2207f);
                pathInstancePath.cubicTo(19.739f, 14.1893f, 18.9538f, 14.9745f, 17.9852f, 14.9745f);
                pathInstancePath.cubicTo(17.0166f, 14.9745f, 16.2314f, 14.1893f, 16.2314f, 13.2207f);
                pathInstancePath.cubicTo(16.2314f, 12.2521f, 17.0166f, 11.4668f, 17.9852f, 11.4668f);
                pathInstancePath.close();
                pathInstancePath.moveTo(9.8007f, 11.4668f);
                pathInstancePath.cubicTo(10.7693f, 11.4668f, 11.5545f, 12.2521f, 11.5545f, 13.2207f);
                pathInstancePath.cubicTo(11.5545f, 14.1893f, 10.7693f, 14.9745f, 9.8007f, 14.9745f);
                pathInstancePath.cubicTo(8.83209f, 14.9745f, 8.04687f, 14.1893f, 8.04687f, 13.2207f);
                pathInstancePath.cubicTo(8.04687f, 12.2521f, 8.83209f, 11.4668f, 9.8007f, 11.4668f);
                pathInstancePath.close();
                pathInstancePath.moveTo(22.8083f, 4.74974f);
                pathInstancePath.cubicTo(23.3041f, 5.97407f, 23.7718f, 6.82662f, 24.2114f, 7.30741f);
                pathInstancePath.cubicTo(24.6509f, 7.78819f, 25.4304f, 8.29972f, 26.5498f, 8.84201f);
                pathInstancePath.cubicTo(25.403f, 9.41426f, 24.6235f, 9.92579f, 24.2114f, 10.3766f);
                pathInstancePath.cubicTo(23.7992f, 10.8274f, 23.3315f, 11.68f, 22.8083f, 12.9343f);
                pathInstancePath.cubicTo(22.2783f, 11.6726f, 21.8106f, 10.82f, 21.4052f, 10.3766f);
                pathInstancePath.cubicTo(20.9998f, 9.9332f, 20.2204f, 9.42167f, 19.0668f, 8.84201f);
                pathInstancePath.cubicTo(20.2134f, 8.26997f, 20.9929f, 7.75844f, 21.4052f, 7.30741f);
                pathInstancePath.cubicTo(21.8176f, 6.85638f, 22.2853f, 6.00382f, 22.8083f, 4.74974f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
