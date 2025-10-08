package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_link extends c {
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
        pathInstancePath.moveTo(40.910156f, 29.636719f);
        pathInstancePath.cubicTo(45.59375f, 34.32422f, 45.59375f, 41.921875f, 40.910156f, 46.60547f);
        pathInstancePath.lineTo(28.179688f, 59.335938f);
        pathInstancePath.cubicTo(23.496094f, 64.01953f, 15.898438f, 64.01953f, 11.210938f, 59.335938f);
        pathInstancePath.cubicTo(6.523438f, 54.648438f, 6.523438f, 47.05078f, 11.210938f, 42.36328f);
        pathInstancePath.lineTo(17.574219f, 36.0f);
        pathInstancePath.lineTo(21.816406f, 40.242188f);
        pathInstancePath.lineTo(15.453125f, 46.60547f);
        pathInstancePath.cubicTo(13.109375f, 48.94922f, 13.109375f, 52.75f, 15.453125f, 55.09375f);
        pathInstancePath.cubicTo(17.796875f, 57.433594f, 21.59375f, 57.433594f, 23.9375f, 55.09375f);
        pathInstancePath.lineTo(36.66797f, 42.36328f);
        pathInstancePath.cubicTo(39.007812f, 40.01953f, 39.007812f, 36.222656f, 36.66797f, 33.878906f);
        pathInstancePath.close();
        pathInstancePath.moveTo(57.878906f, 12.664062f);
        pathInstancePath.cubicTo(62.566406f, 17.351562f, 62.566406f, 24.949219f, 57.878906f, 29.636719f);
        pathInstancePath.lineTo(51.515625f, 36.0f);
        pathInstancePath.lineTo(47.273438f, 31.757812f);
        pathInstancePath.lineTo(53.63672f, 25.394531f);
        pathInstancePath.cubicTo(55.98047f, 23.050781f, 55.98047f, 19.25f, 53.63672f, 16.90625f);
        pathInstancePath.cubicTo(51.29297f, 14.566406f, 47.496094f, 14.566406f, 45.152344f, 16.90625f);
        pathInstancePath.lineTo(32.421875f, 29.636719f);
        pathInstancePath.cubicTo(30.082031f, 31.980469f, 30.082031f, 35.777344f, 32.421875f, 38.121094f);
        pathInstancePath.lineTo(28.179688f, 42.36328f);
        pathInstancePath.cubicTo(23.496094f, 37.67578f, 23.496094f, 30.078125f, 28.179688f, 25.394531f);
        pathInstancePath.lineTo(40.910156f, 12.664062f);
        pathInstancePath.cubicTo(45.59375f, 7.980469f, 53.191406f, 7.980469f, 57.878906f, 12.664062f);
        pathInstancePath.close();
        pathInstancePath.moveTo(57.878906f, 12.664062f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
