package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_saneeffects extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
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
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(31.1368f, 34.7774f);
                pathInstancePath.lineTo(20.8546f, 30.6763f);
                pathInstancePath.cubicTo(20.7132f, 30.6199f, 20.5594f, 30.6013f, 20.4086f, 30.6225f);
                pathInstancePath.cubicTo(19.9301f, 30.6898f, 19.5967f, 31.1322f, 19.6639f, 31.6108f);
                pathInstancePath.lineTo(21.1927f, 42.4883f);
                pathInstancePath.cubicTo(21.2139f, 42.6391f, 21.2741f, 42.7818f, 21.3673f, 42.9022f);
                pathInstancePath.cubicTo(21.6631f, 43.2843f, 22.2127f, 43.3543f, 22.5948f, 43.0584f);
                pathInstancePath.lineTo(31.3483f, 36.282f);
                pathInstancePath.cubicTo(31.4718f, 36.1864f, 31.5675f, 36.0594f, 31.6254f, 35.9143f);
                pathInstancePath.cubicTo(31.8044f, 35.4654f, 31.5857f, 34.9564f, 31.1368f, 34.7774f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-16777216);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(44.7561f, 53.8706f);
                pathInstancePath2.lineTo(45.1089f, 56.3811f);
                pathInstancePath2.cubicTo(45.3335f, 57.9791f, 44.2228f, 59.4562f, 42.6282f, 59.6803f);
                pathInstancePath2.lineTo(15.724f, 63.4614f);
                pathInstancePath2.cubicTo(14.1294f, 63.6856f, 12.6546f, 62.5718f, 12.43f, 60.9738f);
                pathInstancePath2.lineTo(6.1455f, 16.257f);
                pathInstancePath2.cubicTo(5.92091f, 14.659f, 7.03153f, 13.1819f, 8.62614f, 12.9578f);
                pathInstancePath2.lineTo(35.5304f, 9.17663f);
                pathInstancePath2.cubicTo(37.125f, 8.95252f, 38.5998f, 10.0663f, 38.8243f, 11.6643f);
                pathInstancePath2.lineTo(39.2386f, 14.6122f);
                pathInstancePath2.lineTo(39.7367f, 13.3794f);
                pathInstancePath2.cubicTo(40.1851f, 12.2696f, 41.5816f, 11.7872f, 42.8557f, 12.302f);
                pathInstancePath2.lineTo(64.3539f, 20.9879f);
                pathInstancePath2.cubicTo(65.6281f, 21.5027f, 66.2975f, 22.8197f, 65.8491f, 23.9295f);
                pathInstancePath2.lineTo(53.3016f, 54.9857f);
                pathInstancePath2.cubicTo(52.8532f, 56.0955f, 51.4567f, 56.5779f, 50.1826f, 56.0631f);
                pathInstancePath2.lineTo(44.7561f, 53.8706f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(9.80484f, 16.4275f);
                pathInstancePath2.lineTo(35.3538f, 12.8368f);
                pathInstancePath2.lineTo(41.4495f, 56.2106f);
                pathInstancePath2.lineTo(15.9006f, 59.8014f);
                pathInstancePath2.lineTo(9.80484f, 16.4275f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(42.5379f, 16.0564f);
                pathInstancePath2.lineTo(61.9745f, 23.9093f);
                pathInstancePath2.lineTo(50.5004f, 52.3088f);
                pathInstancePath2.lineTo(44.1775f, 49.7542f);
                pathInstancePath2.lineTo(40.2407f, 21.7421f);
                pathInstancePath2.lineTo(42.5379f, 16.0564f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
