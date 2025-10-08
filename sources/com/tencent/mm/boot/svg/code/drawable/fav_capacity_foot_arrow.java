package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class fav_capacity_foot_arrow extends c {
    private final int width = 24;
    private final int height = 30;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 24;
        }
        if (i16 == 1) {
            return 30;
        }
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
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(22.0f, 14.999688f);
            pathInstancePath.lineTo(7.130435f, 29.999374f);
            pathInstancePath.lineTo(3.826087f, 26.666111f);
            pathInstancePath.lineTo(15.391304f, 14.999688f);
            pathInstancePath.lineTo(3.0f, 3.3332639f);
            pathInstancePath.lineTo(6.304348f, 0.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.saveLayerAlpha(null, 51, 31);
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(0.0f, 0.0f);
            pathInstancePath2.lineTo(24.0f, 0.0f);
            pathInstancePath2.lineTo(24.0f, 30.0f);
            pathInstancePath2.lineTo(0.0f, 30.0f);
            pathInstancePath2.lineTo(0.0f, 0.0f);
            pathInstancePath2.close();
            c.done(looper);
        }
        return 0;
    }
}
