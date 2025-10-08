package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_commment_status extends c {
    private final int width = 60;
    private final int height = 60;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 60;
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
                paintInstancePaint3.setColor(-855638017);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(7.5f, 11.4502f);
                pathInstancePath.cubicTo(7.5f, 10.9324f, 7.91973f, 10.5127f, 8.4375f, 10.5127f);
                pathInstancePath.lineTo(51.5625f, 10.5127f);
                pathInstancePath.cubicTo(52.0803f, 10.5127f, 52.5f, 10.9324f, 52.5f, 11.4502f);
                pathInstancePath.lineTo(52.5f, 42.0752f);
                pathInstancePath.cubicTo(52.5f, 42.593f, 52.0803f, 43.0127f, 51.5625f, 43.0127f);
                pathInstancePath.lineTo(27.5f, 43.0127f);
                pathInstancePath.lineTo(18.5669f, 51.9458f);
                pathInstancePath.cubicTo(18.1732f, 52.3395f, 17.5f, 52.0606f, 17.5f, 51.5038f);
                pathInstancePath.lineTo(17.5f, 43.0127f);
                pathInstancePath.lineTo(8.4375f, 43.0127f);
                pathInstancePath.cubicTo(7.91973f, 43.0127f, 7.5f, 42.593f, 7.5f, 42.0752f);
                pathInstancePath.lineTo(7.5f, 11.4502f);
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
