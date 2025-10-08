package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_post_mode_change extends c {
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
                pathInstancePath.moveTo(4.49905f, 10.4997f);
                pathInstancePath.cubicTo(4.03757f, 10.4997f, 3.82244f, 9.92785f, 4.16949f, 9.62368f);
                pathInstancePath.lineTo(9.10225f, 5.30037f);
                pathInstancePath.cubicTo(9.4557f, 4.99059f, 9.96124f, 5.43851f, 9.69627f, 5.82669f);
                pathInstancePath.lineTo(7.53017f, 8.99995f);
                pathInstancePath.lineTo(20.0003f, 8.99995f);
                pathInstancePath.lineTo(20.0003f, 10.4999f);
                pathInstancePath.lineTo(6.00028f, 10.4999f);
                pathInstancePath.lineTo(6.00028f, 10.4997f);
                pathInstancePath.lineTo(4.49905f, 10.4997f);
                pathInstancePath.close();
                pathInstancePath.moveTo(19.5001f, 13.5021f);
                pathInstancePath.cubicTo(19.9616f, 13.5021f, 20.1767f, 14.0739f, 19.8296f, 14.3781f);
                pathInstancePath.lineTo(14.8969f, 18.7014f);
                pathInstancePath.cubicTo(14.5434f, 19.0112f, 14.0379f, 18.5632f, 14.3029f, 18.1751f);
                pathInstancePath.lineTo(16.469f, 15.0018f);
                pathInstancePath.lineTo(3.99881f, 15.0018f);
                pathInstancePath.lineTo(3.99881f, 13.5018f);
                pathInstancePath.lineTo(17.9989f, 13.5018f);
                pathInstancePath.lineTo(17.9989f, 13.5021f);
                pathInstancePath.lineTo(19.5001f, 13.5021f);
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
