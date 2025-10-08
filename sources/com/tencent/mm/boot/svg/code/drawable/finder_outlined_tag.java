package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_outlined_tag extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
        }
        if (i16 != 2) {
            return 0;
        }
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(30.6f, 10.5f);
        pathInstancePath.lineTo(28.835f, 25.499f);
        pathInstancePath.lineTo(42.635f, 25.499f);
        pathInstancePath.lineTo(44.4f, 10.5f);
        pathInstancePath.lineTo(48.0f, 10.5f);
        pathInstancePath.lineTo(46.235f, 25.499f);
        pathInstancePath.lineTo(60.0f, 25.5f);
        pathInstancePath.lineTo(60.0f, 29.1f);
        pathInstancePath.lineTo(45.812f, 29.099f);
        pathInstancePath.lineTo(44.188f, 42.899f);
        pathInstancePath.lineTo(60.0f, 42.9f);
        pathInstancePath.lineTo(60.0f, 46.5f);
        pathInstancePath.lineTo(43.765f, 46.499f);
        pathInstancePath.lineTo(42.0f, 61.5f);
        pathInstancePath.lineTo(38.4f, 61.5f);
        pathInstancePath.lineTo(40.165f, 46.499f);
        pathInstancePath.lineTo(26.365f, 46.499f);
        pathInstancePath.lineTo(24.6f, 61.5f);
        pathInstancePath.lineTo(21.0f, 61.5f);
        pathInstancePath.lineTo(22.765f, 46.499f);
        pathInstancePath.lineTo(9.0f, 46.5f);
        pathInstancePath.lineTo(9.0f, 42.9f);
        pathInstancePath.lineTo(23.188f, 42.899f);
        pathInstancePath.lineTo(24.812f, 29.099f);
        pathInstancePath.lineTo(9.0f, 29.1f);
        pathInstancePath.lineTo(9.0f, 25.5f);
        pathInstancePath.lineTo(25.235f, 25.499f);
        pathInstancePath.lineTo(27.0f, 10.5f);
        pathInstancePath.lineTo(30.6f, 10.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(40.588f, 42.899f);
        pathInstancePath.lineTo(42.212f, 29.099f);
        pathInstancePath.lineTo(28.412f, 29.099f);
        pathInstancePath.lineTo(26.788f, 42.899f);
        pathInstancePath.lineTo(40.588f, 42.899f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
