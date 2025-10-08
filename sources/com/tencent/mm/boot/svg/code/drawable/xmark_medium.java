package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class xmark_medium extends c {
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
                pathInstancePath.moveTo(11.9988f, 13.2726f);
                pathInstancePath.lineTo(5.77408f, 19.4961f);
                pathInstancePath.lineTo(4.50141f, 18.2232f);
                pathInstancePath.lineTo(10.7259f, 11.9999f);
                pathInstancePath.lineTo(4.50049f, 5.77564f);
                pathInstancePath.lineTo(5.77316f, 4.50274f);
                pathInstancePath.lineTo(11.9988f, 10.7272f);
                pathInstancePath.lineTo(18.227f, 4.50024f);
                pathInstancePath.lineTo(19.4997f, 5.77316f);
                pathInstancePath.lineTo(13.2717f, 11.9999f);
                pathInstancePath.lineTo(19.4997f, 18.2268f);
                pathInstancePath.lineTo(18.2271f, 19.4997f);
                pathInstancePath.lineTo(11.9988f, 13.2726f);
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
