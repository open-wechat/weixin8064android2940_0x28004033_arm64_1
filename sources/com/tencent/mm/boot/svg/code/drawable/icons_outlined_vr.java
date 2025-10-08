package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_vr extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 32;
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
                pathInstancePath.moveTo(25.3333f, 3.33331f);
                pathInstancePath.cubicTo(26.0696f, 3.33331f, 26.6666f, 3.93027f, 26.6666f, 4.66665f);
                pathInstancePath.lineTo(26.6666f, 27.3333f);
                pathInstancePath.cubicTo(26.6666f, 28.0697f, 26.0696f, 28.6666f, 25.3333f, 28.6666f);
                pathInstancePath.lineTo(6.66659f, 28.6666f);
                pathInstancePath.cubicTo(5.93021f, 28.6666f, 5.33325f, 28.0697f, 5.33325f, 27.3333f);
                pathInstancePath.lineTo(5.33325f, 4.66665f);
                pathInstancePath.cubicTo(5.33325f, 3.93027f, 5.93021f, 3.33331f, 6.66659f, 3.33331f);
                pathInstancePath.lineTo(25.3333f, 3.33331f);
                pathInstancePath.close();
                pathInstancePath.moveTo(25.0666f, 4.93331f);
                pathInstancePath.lineTo(6.93325f, 4.93331f);
                pathInstancePath.lineTo(6.93325f, 27.0666f);
                pathInstancePath.lineTo(25.0666f, 27.0666f);
                pathInstancePath.lineTo(25.0666f, 4.93331f);
                pathInstancePath.close();
                pathInstancePath.moveTo(9.9344f, 11.6666f);
                pathInstancePath.lineTo(11.1575f, 16.045f);
                pathInstancePath.cubicTo(11.4445f, 17.0423f, 11.6317f, 17.9423f, 11.9313f, 18.9518f);
                pathInstancePath.lineTo(11.9937f, 18.9518f);
                pathInstancePath.cubicTo(12.2807f, 17.9423f, 12.4929f, 17.0423f, 12.7799f, 16.045f);
                pathInstancePath.lineTo(13.9781f, 11.6666f);
                pathInstancePath.lineTo(15.8502f, 11.6666f);
                pathInstancePath.lineTo(13.0171f, 20.6666f);
                pathInstancePath.lineTo(10.8205f, 20.6666f);
                pathInstancePath.lineTo(7.99992f, 11.6666f);
                pathInstancePath.lineTo(9.9344f, 11.6666f);
                pathInstancePath.close();
                pathInstancePath.moveTo(20.131f, 11.6666f);
                pathInstancePath.cubicTo(22.0654f, 11.6666f, 23.6005f, 12.3234f, 23.6005f, 14.391f);
                pathInstancePath.cubicTo(23.6005f, 15.741f, 22.9016f, 16.5802f, 21.8408f, 16.9815f);
                pathInstancePath.lineTo(23.9999f, 20.6666f);
                pathInstancePath.lineTo(21.9406f, 20.6666f);
                pathInstancePath.lineTo(20.0436f, 17.2612f);
                pathInstancePath.lineTo(18.7581f, 17.2612f);
                pathInstancePath.lineTo(18.7581f, 20.6666f);
                pathInstancePath.lineTo(16.911f, 20.6666f);
                pathInstancePath.lineTo(16.911f, 11.6666f);
                pathInstancePath.lineTo(20.131f, 11.6666f);
                pathInstancePath.close();
                pathInstancePath.moveTo(19.9562f, 13.0896f);
                pathInstancePath.lineTo(18.7581f, 13.0896f);
                pathInstancePath.lineTo(18.7581f, 15.8383f);
                pathInstancePath.lineTo(19.9562f, 15.8383f);
                pathInstancePath.cubicTo(21.1419f, 15.8383f, 21.7909f, 15.3518f, 21.7909f, 14.391f);
                pathInstancePath.cubicTo(21.7909f, 13.418f, 21.1419f, 13.0896f, 19.9562f, 13.0896f);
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
