package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class bottomsheet_icon_exit extends c {
    private final int width = 96;
    private final int height = 96;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 96;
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
                paintInstancePaint3.setColor(-8617851);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(72.0f, 44.0f);
                pathInstancePath.lineTo(47.0f, 44.0f);
                pathInstancePath.lineTo(47.0f, 52.0f);
                pathInstancePath.lineTo(72.0f, 52.0f);
                pathInstancePath.lineTo(72.0f, 60.0f);
                pathInstancePath.lineTo(87.39076f, 48.0f);
                pathInstancePath.lineTo(72.0f, 36.0f);
                pathInstancePath.lineTo(72.0f, 44.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(80.0f, 26.0f);
                pathInstancePath.lineTo(80.0f, 23.990396f);
                pathInstancePath.cubicTo(80.0f, 17.382257f, 74.62726f, 12.0f, 67.99965f, 12.0f);
                pathInstancePath.lineTo(28.00035f, 12.0f);
                pathInstancePath.cubicTo(21.373957f, 12.0f, 16.0f, 17.368282f, 16.0f, 23.990396f);
                pathInstancePath.lineTo(16.0f, 72.009605f);
                pathInstancePath.cubicTo(16.0f, 78.617744f, 21.37274f, 84.0f, 28.00035f, 84.0f);
                pathInstancePath.lineTo(67.99965f, 84.0f);
                pathInstancePath.cubicTo(74.626045f, 84.0f, 80.0f, 78.631714f, 80.0f, 72.009605f);
                pathInstancePath.lineTo(80.0f, 70.0f);
                pathInstancePath.lineTo(72.0f, 70.0f);
                pathInstancePath.lineTo(72.0f, 71.995094f);
                pathInstancePath.cubicTo(72.0f, 74.20694f, 70.20595f, 76.0f, 67.990105f, 76.0f);
                pathInstancePath.lineTo(28.009893f, 76.0f);
                pathInstancePath.cubicTo(25.79529f, 76.0f, 24.0f, 74.2002f, 24.0f, 71.995094f);
                pathInstancePath.lineTo(24.0f, 24.004908f);
                pathInstancePath.cubicTo(24.0f, 21.793058f, 25.794052f, 20.0f, 28.009893f, 20.0f);
                pathInstancePath.lineTo(67.990105f, 20.0f);
                pathInstancePath.cubicTo(70.20471f, 20.0f, 72.0f, 21.799795f, 72.0f, 24.004908f);
                pathInstancePath.lineTo(72.0f, 26.0f);
                pathInstancePath.lineTo(80.0f, 26.0f);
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
