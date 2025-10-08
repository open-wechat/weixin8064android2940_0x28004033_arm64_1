package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_photowall_solid extends c {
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
                paintInstancePaint3.setColor(-1);
                paintInstancePaint3.setColor(-1);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(6.0f, 5.0f);
                pathInstancePath.lineTo(2.0f, 5.0f);
                pathInstancePath.lineTo(2.0f, 9.0f);
                pathInstancePath.lineTo(6.0f, 9.0f);
                pathInstancePath.lineTo(6.0f, 5.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(6.0f, 11.0f);
                pathInstancePath.lineTo(2.0f, 11.0f);
                pathInstancePath.lineTo(2.0f, 15.0f);
                pathInstancePath.lineTo(6.0f, 15.0f);
                pathInstancePath.lineTo(6.0f, 11.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(8.0f, 5.0f);
                pathInstancePath.lineTo(12.0f, 5.0f);
                pathInstancePath.lineTo(12.0f, 9.0f);
                pathInstancePath.lineTo(8.0f, 9.0f);
                pathInstancePath.lineTo(8.0f, 5.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.0f, 11.0f);
                pathInstancePath.lineTo(8.0f, 11.0f);
                pathInstancePath.lineTo(8.0f, 15.0f);
                pathInstancePath.lineTo(12.0f, 15.0f);
                pathInstancePath.lineTo(12.0f, 11.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(14.0f, 5.0f);
                pathInstancePath.lineTo(18.0f, 5.0f);
                pathInstancePath.lineTo(18.0f, 9.0f);
                pathInstancePath.lineTo(14.0f, 9.0f);
                pathInstancePath.lineTo(14.0f, 5.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(18.0f, 11.0f);
                pathInstancePath.lineTo(14.0f, 11.0f);
                pathInstancePath.lineTo(14.0f, 15.0f);
                pathInstancePath.lineTo(18.0f, 15.0f);
                pathInstancePath.lineTo(18.0f, 11.0f);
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
