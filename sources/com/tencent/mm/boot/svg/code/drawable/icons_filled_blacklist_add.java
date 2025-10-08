package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_blacklist_add extends c {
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
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(22.666666f, 16.0f);
                pathInstancePath.cubicTo(26.348564f, 16.0f, 29.333334f, 18.984768f, 29.333334f, 22.666666f);
                pathInstancePath.cubicTo(29.333334f, 26.348564f, 26.348564f, 29.333334f, 22.666666f, 29.333334f);
                pathInstancePath.cubicTo(18.984768f, 29.333334f, 16.0f, 26.348564f, 16.0f, 22.666666f);
                pathInstancePath.cubicTo(16.0f, 18.984768f, 18.984768f, 16.0f, 22.666666f, 16.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(16.0f, 4.0f);
                pathInstancePath.cubicTo(18.945518f, 4.0f, 21.333334f, 6.3906403f, 21.333334f, 9.33361f);
                pathInstancePath.lineTo(21.333334f, 11.613581f);
                pathInstancePath.cubicTo(21.333334f, 12.380527f, 21.12966f, 13.315579f, 20.802193f, 14.202541f);
                pathInstancePath.cubicTo(16.911621f, 15.054211f, 14.0f, 18.520416f, 14.0f, 22.666666f);
                pathInstancePath.cubicTo(14.0f, 24.678411f, 14.685439f, 26.530062f, 15.835516f, 28.000818f);
                pathInstancePath.lineTo(4.3333335f, 28.0f);
                pathInstancePath.cubicTo(3.7810485f, 28.0f, 3.3333333f, 27.552284f, 3.3333333f, 27.0f);
                pathInstancePath.lineTo(3.3333333f, 25.753952f);
                pathInstancePath.cubicTo(3.3333333f, 24.8405f, 3.9975345f, 23.775877f, 4.8187966f, 23.37511f);
                pathInstancePath.lineTo(12.365934f, 19.69219f);
                pathInstancePath.cubicTo(13.460503f, 19.158054f, 13.715013f, 17.975018f, 12.924594f, 17.038185f);
                pathInstancePath.lineTo(12.442551f, 16.46685f);
                pathInstancePath.cubicTo(11.461757f, 15.30438f, 10.666667f, 13.132662f, 10.666667f, 11.612388f);
                pathInstancePath.lineTo(10.666667f, 9.332774f);
                pathInstancePath.cubicTo(10.666667f, 6.387564f, 13.060475f, 4.0f, 16.0f, 4.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(18.736258f, 20.14972f);
                pathInstancePath.cubicTo(18.27025f, 20.87592f, 18.0f, 21.739733f, 18.0f, 22.666666f);
                pathInstancePath.cubicTo(18.0f, 25.243996f, 20.089338f, 27.333334f, 22.666666f, 27.333334f);
                pathInstancePath.cubicTo(23.593578f, 27.333334f, 24.457373f, 27.063095f, 25.183561f, 26.597109f);
                pathInstancePath.lineTo(18.736258f, 20.14972f);
                pathInstancePath.close();
                pathInstancePath.moveTo(22.666666f, 18.0f);
                pathInstancePath.cubicTo(21.739733f, 18.0f, 20.87592f, 18.27025f, 20.14972f, 18.736258f);
                pathInstancePath.lineTo(26.597109f, 25.183561f);
                pathInstancePath.cubicTo(27.063095f, 24.457373f, 27.333334f, 23.593578f, 27.333334f, 22.666666f);
                pathInstancePath.cubicTo(27.333334f, 20.089338f, 25.243996f, 18.0f, 22.666666f, 18.0f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
