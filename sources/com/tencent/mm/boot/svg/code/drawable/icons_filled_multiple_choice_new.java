package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_multiple_choice_new extends c {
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(4.0f, 6.0f);
                pathInstancePath.lineTo(6.0f, 6.0f);
                pathInstancePath.lineTo(6.0f, 8.0f);
                pathInstancePath.lineTo(4.0f, 8.0f);
                pathInstancePath.lineTo(4.0f, 6.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(9.33333f, 6.0f);
                pathInstancePath.lineTo(26.6667f, 6.0f);
                pathInstancePath.lineTo(26.6667f, 8.0f);
                pathInstancePath.lineTo(9.33333f, 8.0f);
                pathInstancePath.lineTo(9.33333f, 6.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(22.6667f, 16.6667f);
                pathInstancePath.lineTo(22.6667f, 14.6667f);
                pathInstancePath.lineTo(9.33333f, 14.6667f);
                pathInstancePath.lineTo(9.33333f, 16.6667f);
                pathInstancePath.lineTo(22.6667f, 16.6667f);
                pathInstancePath.close();
                pathInstancePath.moveTo(22.0474f, 27.2328f);
                pathInstancePath.lineTo(29.1185f, 20.1617f);
                pathInstancePath.lineTo(27.7041f, 18.7474f);
                pathInstancePath.lineTo(22.0466f, 24.4034f);
                pathInstancePath.lineTo(20.1618f, 22.5187f);
                pathInstancePath.lineTo(18.7476f, 23.9329f);
                pathInstancePath.lineTo(22.0474f, 27.2328f);
                pathInstancePath.close();
                pathInstancePath.moveTo(16.0f, 23.3333f);
                pathInstancePath.lineTo(16.0f, 25.3333f);
                pathInstancePath.lineTo(9.33333f, 25.3333f);
                pathInstancePath.lineTo(9.33333f, 23.3333f);
                pathInstancePath.lineTo(16.0f, 23.3333f);
                pathInstancePath.close();
                pathInstancePath.moveTo(6.0f, 14.6667f);
                pathInstancePath.lineTo(4.0f, 14.6667f);
                pathInstancePath.lineTo(4.0f, 16.6667f);
                pathInstancePath.lineTo(6.0f, 16.6667f);
                pathInstancePath.lineTo(6.0f, 14.6667f);
                pathInstancePath.close();
                pathInstancePath.moveTo(4.0f, 23.3333f);
                pathInstancePath.lineTo(6.0f, 23.3333f);
                pathInstancePath.lineTo(6.0f, 25.3333f);
                pathInstancePath.lineTo(4.0f, 25.3333f);
                pathInstancePath.lineTo(4.0f, 23.3333f);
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
