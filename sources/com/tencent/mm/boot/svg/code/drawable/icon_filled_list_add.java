package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_filled_list_add extends c {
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
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(0.0f, 0.0f);
                pathInstancePath.lineTo(24.0f, 0.0f);
                pathInstancePath.lineTo(24.0f, 24.0f);
                pathInstancePath.lineTo(0.0f, 24.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.close();
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(3.2f, 10.5f);
                pathInstancePath2.lineTo(10.2f, 10.5f);
                pathInstancePath2.lineTo(10.2f, 13.5f);
                pathInstancePath2.lineTo(3.2f, 13.5f);
                pathInstancePath2.lineTo(3.2f, 10.5f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(15.7f, 10.25f);
                pathInstancePath2.lineTo(18.7f, 10.25f);
                pathInstancePath2.lineTo(18.7f, 13.75f);
                pathInstancePath2.lineTo(22.2f, 13.75f);
                pathInstancePath2.lineTo(22.2f, 16.75f);
                pathInstancePath2.lineTo(18.7f, 16.75f);
                pathInstancePath2.lineTo(18.7f, 20.25f);
                pathInstancePath2.lineTo(15.7f, 20.25f);
                pathInstancePath2.lineTo(15.7f, 16.75f);
                pathInstancePath2.lineTo(12.2f, 16.75f);
                pathInstancePath2.lineTo(12.2f, 13.75f);
                pathInstancePath2.lineTo(15.7f, 13.75f);
                pathInstancePath2.lineTo(15.7f, 10.25f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(3.2f, 4.0f);
                pathInstancePath2.lineTo(19.2f, 4.0f);
                pathInstancePath2.lineTo(19.2f, 7.0f);
                pathInstancePath2.lineTo(3.2f, 7.0f);
                pathInstancePath2.lineTo(3.2f, 4.0f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(3.2f, 17.0f);
                pathInstancePath2.lineTo(10.2f, 17.0f);
                pathInstancePath2.lineTo(10.2f, 20.0f);
                pathInstancePath2.lineTo(3.2f, 20.0f);
                pathInstancePath2.lineTo(3.2f, 17.0f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
