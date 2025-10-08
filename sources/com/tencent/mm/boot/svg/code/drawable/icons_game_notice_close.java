package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_game_notice_close extends c {
    private final int width = 20;
    private final int height = 20;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 20;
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
                paintInstancePaint3.setColor(Integer.MIN_VALUE);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(10.2084f, 8.91099f);
                pathInstancePath.lineTo(5.04737f, 3.75f);
                pathInstancePath.lineTo(4.16669f, 4.63068f);
                pathInstancePath.lineTo(9.32767f, 9.79167f);
                pathInstancePath.lineTo(4.16669f, 14.9527f);
                pathInstancePath.lineTo(5.04737f, 15.8333f);
                pathInstancePath.lineTo(10.2084f, 10.6723f);
                pathInstancePath.lineTo(15.3693f, 15.8333f);
                pathInstancePath.lineTo(16.25f, 14.9527f);
                pathInstancePath.lineTo(11.089f, 9.79167f);
                pathInstancePath.lineTo(16.25f, 4.63068f);
                pathInstancePath.lineTo(15.3693f, 3.75f);
                pathInstancePath.lineTo(10.2084f, 8.91099f);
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
