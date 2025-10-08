package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_icons_filled_min_window extends c {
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
        pathInstancePath.moveTo(22.091883f, 45.66f);
        pathInstancePath.lineTo(14.339999f, 45.66f);
        pathInstancePath.lineTo(14.339999f, 39.66f);
        pathInstancePath.lineTo(29.34f, 39.66f);
        pathInstancePath.cubicTo(30.996853f, 39.66f, 32.34f, 41.003147f, 32.34f, 42.66f);
        pathInstancePath.lineTo(32.34f, 57.66f);
        pathInstancePath.lineTo(26.34f, 57.66f);
        pathInstancePath.lineTo(26.34f, 49.900925f);
        pathInstancePath.lineTo(13.2426405f, 62.994526f);
        pathInstancePath.lineTo(9.0f, 58.751884f);
        pathInstancePath.lineTo(22.091883f, 45.66f);
        pathInstancePath.close();
        pathInstancePath.moveTo(49.908115f, 26.334524f);
        pathInstancePath.lineTo(57.66f, 26.334524f);
        pathInstancePath.lineTo(57.66f, 32.334522f);
        pathInstancePath.lineTo(42.66f, 32.334522f);
        pathInstancePath.cubicTo(41.003147f, 32.334522f, 39.66f, 30.991379f, 39.66f, 29.334524f);
        pathInstancePath.lineTo(39.66f, 14.334524f);
        pathInstancePath.lineTo(45.66f, 14.334524f);
        pathInstancePath.lineTo(45.66f, 22.093601f);
        pathInstancePath.lineTo(58.75736f, 9.0f);
        pathInstancePath.lineTo(63.0f, 13.2426405f);
        pathInstancePath.lineTo(49.908115f, 26.334524f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
