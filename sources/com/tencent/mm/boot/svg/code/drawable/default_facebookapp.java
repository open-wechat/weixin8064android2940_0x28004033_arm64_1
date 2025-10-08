package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class default_facebookapp extends c {
    private final int width = 192;
    private final int height = 192;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 192;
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
        paintInstancePaint3.setColor(-12953699);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(192.0f, 0.0f);
        pathInstancePath.lineTo(192.0f, 192.0f);
        pathInstancePath.lineTo(0.0f, 192.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(104.72727f, 192.0f);
        pathInstancePath2.lineTo(104.72727f, 117.818184f);
        pathInstancePath2.lineTo(80.0f, 117.818184f);
        pathInstancePath2.lineTo(80.0f, 87.27273f);
        pathInstancePath2.lineTo(104.72727f, 87.27273f);
        pathInstancePath2.lineTo(104.72727f, 61.090908f);
        pathInstancePath2.cubicTo(104.62603f, 44.320255f, 121.209656f, 29.09091f, 138.18182f, 29.09091f);
        pathInstancePath2.lineTo(164.36363f, 29.09091f);
        pathInstancePath2.lineTo(164.36363f, 58.18182f);
        pathInstancePath2.lineTo(148.36363f, 58.18182f);
        pathInstancePath2.cubicTo(137.98802f, 58.097572f, 133.74586f, 62.3439f, 133.81818f, 72.72727f);
        pathInstancePath2.lineTo(133.81818f, 87.27273f);
        pathInstancePath2.lineTo(164.36363f, 87.27273f);
        pathInstancePath2.lineTo(158.54546f, 117.818184f);
        pathInstancePath2.lineTo(133.81818f, 117.818184f);
        pathInstancePath2.lineTo(133.81818f, 192.0f);
        pathInstancePath2.lineTo(104.72727f, 192.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
