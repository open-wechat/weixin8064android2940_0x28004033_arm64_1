package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_thumb_filled extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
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
                pathInstancePath.moveTo(15.6659f, 6.73482f);
                pathInstancePath.lineTo(15.4772f, 9.55456f);
                pathInstancePath.lineTo(19.555f, 9.55456f);
                pathInstancePath.cubicTo(20.6759f, 9.55456f, 21.8237f, 10.766f, 21.6465f, 12.2588f);
                pathInstancePath.lineTo(21.6196f, 12.4056f);
                pathInstancePath.lineTo(20.2203f, 19.078f);
                pathInstancePath.cubicTo(19.9816f, 20.2075f, 19.1802f, 20.9227f, 18.2096f, 20.992f);
                pathInstancePath.lineTo(18.0552f, 20.9975f);
                pathInstancePath.lineTo(9.01672f, 20.9917f);
                pathInstancePath.cubicTo(8.46469f, 20.9907f, 8.01736f, 20.5431f, 8.01672f, 19.9911f);
                pathInstancePath.lineTo(8.01672f, 11.2404f);
                pathInstancePath.cubicTo(8.01671f, 10.8476f, 8.2606f, 10.501f, 8.62024f, 10.3639f);
                pathInstancePath.lineTo(8.73148f, 10.3292f);
                pathInstancePath.cubicTo(10.0018f, 10.0177f, 11.0538f, 7.92838f, 11.2466f, 6.06782f);
                pathInstancePath.lineTo(11.2571f, 5.90866f);
                pathInstancePath.lineTo(11.2791f, 5.33911f);
                pathInstancePath.lineTo(11.3016f, 5.06542f);
                pathInstancePath.cubicTo(11.3759f, 4.3611f, 11.5861f, 3.47588f, 12.3788f, 3.13466f);
                pathInstancePath.cubicTo(14.4624f, 2.23777f, 15.7802f, 4.9589f, 15.6659f, 6.73482f);
                pathInstancePath.close();
                pathInstancePath.moveTo(5.51479f, 20.9931f);
                pathInstancePath.lineTo(4.35213f, 20.9955f);
                pathInstancePath.cubicTo(3.83929f, 20.9965f, 3.41584f, 20.6113f, 3.35706f, 20.1141f);
                pathInstancePath.lineTo(3.3501f, 19.9955f);
                pathInstancePath.lineTo(3.3501f, 11.416f);
                pathInstancePath.cubicTo(3.3501f, 10.8651f, 3.79573f, 10.4179f, 4.34667f, 10.416f);
                pathInstancePath.lineTo(5.50934f, 10.412f);
                pathInstancePath.cubicTo(6.02217f, 10.4103f, 6.44616f, 10.7949f, 6.50563f, 11.292f);
                pathInstancePath.lineTo(6.51276f, 11.412f);
                pathInstancePath.lineTo(6.51276f, 19.9931f);
                pathInstancePath.cubicTo(6.51276f, 20.5446f, 6.06629f, 20.992f, 5.51479f, 20.9931f);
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
