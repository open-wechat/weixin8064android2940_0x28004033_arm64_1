package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;
import x61.a1;

/* loaded from: classes12.dex */
public class appbrand_menu_enable_debug extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setStrokeWidth(1.0f);
        canvas.saveLayerAlpha(null, a1.CTRL_INDEX, 31);
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint4.setStrokeWidth(3.6f);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(6.6f, 16.2f);
        pathInstancePath.cubicTo(6.6f, 13.549034f, 8.749033f, 11.4f, 11.4f, 11.4f);
        pathInstancePath.lineTo(60.600002f, 11.4f);
        pathInstancePath.cubicTo(63.25097f, 11.4f, 65.4f, 13.549034f, 65.4f, 16.2f);
        pathInstancePath.lineTo(65.4f, 55.8f);
        pathInstancePath.cubicTo(65.4f, 58.450966f, 63.25097f, 60.6f, 60.600002f, 60.6f);
        pathInstancePath.lineTo(11.4f, 60.6f);
        pathInstancePath.cubicTo(8.749033f, 60.6f, 6.6f, 58.450966f, 6.6f, 55.8f);
        pathInstancePath.lineTo(6.6f, 16.2f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(21.45f, 27.75f);
        pathInstancePath2.lineTo(29.85f, 35.94179f);
        pathInstancePath2.lineTo(21.45f, 44.55f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(34.65f, 43.35f);
        pathInstancePath3.lineTo(51.45f, 43.35f);
        canvas.drawPath(pathInstancePath3, paintInstancePaint7);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
