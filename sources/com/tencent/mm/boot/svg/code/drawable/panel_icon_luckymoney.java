package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class panel_icon_luckymoney extends c {
    private final int width = 192;
    private final int height = 192;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 192;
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-13421773);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(96.0f, 96.249916f);
                pathInstancePath.cubicTo(92.54822f, 96.249916f, 89.75f, 93.4517f, 89.75f, 89.999916f);
                pathInstancePath.cubicTo(89.75f, 86.54813f, 92.54822f, 83.749916f, 96.0f, 83.749916f);
                pathInstancePath.cubicTo(99.45178f, 83.749916f, 102.25f, 86.54813f, 102.25f, 89.999916f);
                pathInstancePath.cubicTo(102.25f, 93.4517f, 99.45178f, 96.249916f, 96.0f, 96.249916f);
                pathInstancePath.moveTo(126.0f, 63.005955f);
                pathInstancePath.cubicTo(126.0f, 61.345814f, 124.66269f, 60.0f, 123.00407f, 60.0f);
                pathInstancePath.lineTo(68.99594f, 60.0f);
                pathInstancePath.cubicTo(67.341324f, 60.0f, 66.0f, 61.347015f, 66.0f, 63.005955f);
                pathInstancePath.lineTo(66.0f, 65.80777f);
                pathInstancePath.cubicTo(66.0f, 76.38241f, 75.167145f, 85.296455f, 87.69257f, 88.081665f);
                pathInstancePath.cubicTo(87.52628f, 88.75229f, 87.42857f, 89.44967f, 87.42857f, 90.17208f);
                pathInstancePath.cubicTo(87.42857f, 90.45863f, 87.444f, 90.74173f, 87.47143f, 91.02137f);
                pathInstancePath.cubicTo(79.20257f, 89.72672f, 71.797714f, 86.58592f, 66.0f, 82.178955f);
                pathInstancePath.lineTo(66.0f, 132.00877f);
                pathInstancePath.cubicTo(66.0f, 133.66078f, 67.33731f, 135.0f, 68.99594f, 135.0f);
                pathInstancePath.lineTo(123.00407f, 135.0f);
                pathInstancePath.cubicTo(124.658676f, 135.0f, 126.0f, 133.65459f, 126.0f, 132.00877f);
                pathInstancePath.lineTo(126.0f, 82.178955f);
                pathInstancePath.cubicTo(120.202286f, 86.58592f, 112.79743f, 89.72672f, 104.52857f, 91.02137f);
                pathInstancePath.cubicTo(104.556f, 90.74173f, 104.57143f, 90.45863f, 104.57143f, 90.17208f);
                pathInstancePath.cubicTo(104.57143f, 89.44967f, 104.47372f, 88.75229f, 104.30743f, 88.081665f);
                pathInstancePath.cubicTo(116.832855f, 85.296455f, 126.0f, 76.38241f, 126.0f, 65.80777f);
                pathInstancePath.lineTo(126.0f, 63.005955f);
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
