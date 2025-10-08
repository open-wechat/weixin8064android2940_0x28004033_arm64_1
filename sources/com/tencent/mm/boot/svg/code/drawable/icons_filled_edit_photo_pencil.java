package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_edit_photo_pencil extends c {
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
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(14.0768f, 5.46615f);
                pathInstancePath.lineTo(16.1981f, 3.34483f);
                pathInstancePath.cubicTo(16.5886f, 2.95431f, 17.2218f, 2.95431f, 17.6123f, 3.34483f);
                pathInstancePath.lineTo(20.1579f, 5.89042f);
                pathInstancePath.cubicTo(20.5484f, 6.28094f, 20.5484f, 6.91411f, 20.1579f, 7.30463f);
                pathInstancePath.lineTo(18.0366f, 9.42595f);
                pathInstancePath.lineTo(14.0768f, 5.46615f);
                pathInstancePath.close();
                pathInstancePath.moveTo(3.32881f, 16.2142f);
                pathInstancePath.lineTo(12.9454f, 6.59753f);
                pathInstancePath.lineTo(16.9052f, 10.5573f);
                pathInstancePath.lineTo(7.28859f, 20.1739f);
                pathInstancePath.lineTo(7.28858f, 20.174f);
                pathInstancePath.lineTo(7.28855f, 20.1739f);
                pathInstancePath.lineTo(3.8871f, 20.7742f);
                pathInstancePath.cubicTo(3.20345f, 20.8948f, 2.60789f, 20.2993f, 2.72853f, 19.6156f);
                pathInstancePath.lineTo(3.32878f, 16.2142f);
                pathInstancePath.lineTo(3.32879f, 16.2141f);
                pathInstancePath.lineTo(3.32881f, 16.2142f);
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
