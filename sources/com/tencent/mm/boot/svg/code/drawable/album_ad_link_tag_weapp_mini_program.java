package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class album_ad_link_tag_weapp_mini_program extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 16;
        }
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
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(10.7126f, 3.79338f);
            pathInstancePath.cubicTo(9.47935f, 3.79338f, 8.59914f, 4.67132f, 8.59914f, 5.61504f);
            pathInstancePath.lineTo(8.5995f, 10.38f);
            pathInstancePath.cubicTo(8.5995f, 12.1112f, 7.05003f, 13.4017f, 5.28608f, 13.4017f);
            pathInstancePath.cubicTo(3.52213f, 13.4017f, 1.97266f, 12.1112f, 1.97266f, 10.38f);
            pathInstancePath.cubicTo(1.97266f, 8.85635f, 3.1729f, 7.67407f, 4.66325f, 7.41251f);
            pathInstancePath.cubicTo(5.23172f, 7.31274f, 5.53314f, 7.70339f, 5.35077f, 8.12887f);
            pathInstancePath.cubicTo(5.23264f, 8.40448f, 4.98836f, 8.57614f, 4.62105f, 8.68068f);
            pathInstancePath.cubicTo(3.75486f, 8.92723f, 3.17266f, 9.62353f, 3.17266f, 10.38f);
            pathInstancePath.cubicTo(3.17266f, 11.3237f, 4.05287f, 12.2017f, 5.28608f, 12.2017f);
            pathInstancePath.cubicTo(6.51929f, 12.2017f, 7.3995f, 11.3237f, 7.3995f, 10.38f);
            pathInstancePath.lineTo(7.39914f, 5.61504f);
            pathInstancePath.cubicTo(7.39914f, 3.88387f, 8.94861f, 2.59338f, 10.7126f, 2.59338f);
            pathInstancePath.cubicTo(12.4765f, 2.59338f, 14.026f, 3.88387f, 14.026f, 5.61504f);
            pathInstancePath.cubicTo(14.026f, 7.13868f, 12.8257f, 8.32096f, 11.3354f, 8.58253f);
            pathInstancePath.cubicTo(10.7669f, 8.6823f, 10.4655f, 8.29165f, 10.6479f, 7.86617f);
            pathInstancePath.cubicTo(10.766f, 7.59056f, 11.0103f, 7.4189f, 11.3776f, 7.31435f);
            pathInstancePath.cubicTo(12.2438f, 7.06781f, 12.826f, 6.3715f, 12.826f, 5.61504f);
            pathInstancePath.cubicTo(12.826f, 4.67132f, 11.9458f, 3.79338f, 10.7126f, 3.79338f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
