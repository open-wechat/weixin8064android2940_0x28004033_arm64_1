package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class game_download_tip_cancel extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 16;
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
                pathInstancePath.moveTo(8.16634f, 7.12879f);
                pathInstancePath.lineTo(4.03755f, 3.0f);
                pathInstancePath.lineTo(3.33301f, 3.70455f);
                pathInstancePath.lineTo(7.4618f, 7.83333f);
                pathInstancePath.lineTo(3.33301f, 11.9621f);
                pathInstancePath.lineTo(4.03755f, 12.6667f);
                pathInstancePath.lineTo(8.16634f, 8.53788f);
                pathInstancePath.lineTo(12.2951f, 12.6667f);
                pathInstancePath.lineTo(12.9997f, 11.9621f);
                pathInstancePath.lineTo(8.87089f, 7.83333f);
                pathInstancePath.lineTo(12.9997f, 3.70455f);
                pathInstancePath.lineTo(12.2951f, 3.0f);
                pathInstancePath.lineTo(8.16634f, 7.12879f);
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
