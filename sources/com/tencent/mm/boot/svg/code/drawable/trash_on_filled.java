package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class trash_on_filled extends c {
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
                pathInstancePath.moveTo(18.4118f, 6.5f);
                pathInstancePath.lineTo(17.6107f, 20.1174f);
                pathInstancePath.cubicTo(17.5486f, 21.1746f, 16.6731f, 22.0f, 15.6142f, 22.0f);
                pathInstancePath.lineTo(8.38581f, 22.0f);
                pathInstancePath.cubicTo(7.32686f, 22.0f, 6.45145f, 21.1746f, 6.38926f, 20.1174f);
                pathInstancePath.lineTo(5.58824f, 6.5f);
                pathInstancePath.lineTo(3.5f, 6.5f);
                pathInstancePath.lineTo(3.5f, 5.5f);
                pathInstancePath.cubicTo(3.5f, 5.22385f, 3.72386f, 5.0f, 4.0f, 5.0f);
                pathInstancePath.lineTo(20.0f, 5.0f);
                pathInstancePath.cubicTo(20.2761f, 5.0f, 20.5f, 5.22385f, 20.5f, 5.5f);
                pathInstancePath.lineTo(20.5f, 6.5f);
                pathInstancePath.lineTo(18.4118f, 6.5f);
                pathInstancePath.close();
                pathInstancePath.moveTo(10.0f, 2.50003f);
                pathInstancePath.lineTo(14.0f, 2.50003f);
                pathInstancePath.cubicTo(14.2761f, 2.50003f, 14.5f, 2.72389f, 14.5f, 3.00003f);
                pathInstancePath.lineTo(14.5f, 4.0f);
                pathInstancePath.lineTo(9.5f, 4.0f);
                pathInstancePath.lineTo(9.5f, 3.00003f);
                pathInstancePath.cubicTo(9.5f, 2.72389f, 9.72386f, 2.50003f, 10.0f, 2.50003f);
                pathInstancePath.close();
                pathInstancePath.moveTo(9.0f, 8.99998f);
                pathInstancePath.lineTo(9.5f, 18.0f);
                pathInstancePath.lineTo(11.0f, 18.0f);
                pathInstancePath.lineTo(10.6f, 8.99998f);
                pathInstancePath.lineTo(9.0f, 8.99998f);
                pathInstancePath.close();
                pathInstancePath.moveTo(13.5f, 8.99998f);
                pathInstancePath.lineTo(13.0f, 18.0f);
                pathInstancePath.lineTo(14.5f, 18.0f);
                pathInstancePath.lineTo(15.0f, 8.99998f);
                pathInstancePath.lineTo(13.5f, 8.99998f);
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
