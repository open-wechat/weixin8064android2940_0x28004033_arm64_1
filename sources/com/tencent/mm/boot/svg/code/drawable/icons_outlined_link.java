package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_link extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(52.96875f, 36.0f);
        pathInstancePath.lineTo(50.42578f, 33.453125f);
        pathInstancePath.lineTo(56.789062f, 27.089844f);
        pathInstancePath.cubicTo(60.070312f, 23.808594f, 60.070312f, 18.492188f, 56.789062f, 15.210938f);
        pathInstancePath.cubicTo(53.507812f, 11.929688f, 48.191406f, 11.929688f, 44.910156f, 15.210938f);
        pathInstancePath.lineTo(33.242188f, 26.878906f);
        pathInstancePath.cubicTo(29.960938f, 30.160156f, 29.960938f, 35.476562f, 33.242188f, 38.757812f);
        pathInstancePath.lineTo(30.695312f, 41.304688f);
        pathInstancePath.cubicTo(26.011719f, 36.617188f, 26.011719f, 29.019531f, 30.695312f, 24.332031f);
        pathInstancePath.lineTo(42.36328f, 12.664062f);
        pathInstancePath.cubicTo(47.05078f, 7.980469f, 54.648438f, 7.980469f, 59.335938f, 12.664062f);
        pathInstancePath.cubicTo(64.01953f, 17.351562f, 64.01953f, 24.949219f, 59.335938f, 29.636719f);
        pathInstancePath.close();
        pathInstancePath.moveTo(19.03125f, 36.0f);
        pathInstancePath.lineTo(21.574219f, 38.546875f);
        pathInstancePath.lineTo(15.210938f, 44.910156f);
        pathInstancePath.cubicTo(11.929688f, 48.191406f, 11.929688f, 53.507812f, 15.210938f, 56.789062f);
        pathInstancePath.cubicTo(18.492188f, 60.070312f, 23.808594f, 60.070312f, 27.089844f, 56.789062f);
        pathInstancePath.lineTo(38.757812f, 45.121094f);
        pathInstancePath.cubicTo(42.039062f, 41.839844f, 42.039062f, 36.523438f, 38.757812f, 33.242188f);
        pathInstancePath.lineTo(41.304688f, 30.695312f);
        pathInstancePath.cubicTo(45.98828f, 35.382812f, 45.98828f, 42.98047f, 41.304688f, 47.66797f);
        pathInstancePath.lineTo(29.636719f, 59.335938f);
        pathInstancePath.cubicTo(24.949219f, 64.01953f, 17.351562f, 64.01953f, 12.664062f, 59.335938f);
        pathInstancePath.cubicTo(7.980469f, 54.648438f, 7.980469f, 47.05078f, 12.664062f, 42.36328f);
        pathInstancePath.close();
        pathInstancePath.moveTo(19.03125f, 36.0f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
