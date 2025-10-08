package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class sns_icons_filled_top_off extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
        pathInstancePath.moveTo(7.267f, 9.388f);
        pathInstancePath.lineTo(16.071068f, 18.192f);
        pathInstancePath.lineTo(16.071068f, 21.071068f);
        pathInstancePath.cubicTo(16.071068f, 21.623352f, 15.623353f, 22.071068f, 15.071068f, 22.071068f);
        pathInstancePath.lineTo(9.071068f, 22.071068f);
        pathInstancePath.cubicTo(8.518783f, 22.071068f, 8.071068f, 21.623352f, 8.071068f, 21.071068f);
        pathInstancePath.lineTo(8.071068f, 13.071068f);
        pathInstancePath.lineTo(6.0f, 13.071068f);
        pathInstancePath.cubicTo(5.4477153f, 13.071068f, 5.0f, 12.623353f, 5.0f, 12.071068f);
        pathInstancePath.cubicTo(5.0f, 11.805851f, 5.1053567f, 11.551497f, 5.2928934f, 11.363961f);
        pathInstancePath.lineTo(7.267f, 9.388f);
        pathInstancePath.close();
        pathInstancePath.moveTo(5.1213202f, 3.0f);
        pathInstancePath.lineTo(9.38766f, 7.267f);
        pathInstancePath.lineTo(11.363961f, 5.2928934f);
        pathInstancePath.cubicTo(11.754485f, 4.902369f, 12.3876505f, 4.902369f, 12.778174f, 5.2928934f);
        pathInstancePath.lineTo(18.849243f, 11.363961f);
        pathInstancePath.cubicTo(19.239767f, 11.754485f, 19.239767f, 12.3876505f, 18.849243f, 12.778174f);
        pathInstancePath.cubicTo(18.661707f, 12.965711f, 18.407352f, 13.071068f, 18.142136f, 13.071068f);
        pathInstancePath.lineTo(16.071068f, 13.071068f);
        pathInstancePath.lineTo(16.07066f, 13.949f);
        pathInstancePath.lineTo(22.091883f, 19.970562f);
        pathInstancePath.lineTo(21.031223f, 21.031223f);
        pathInstancePath.lineTo(4.0606604f, 4.0606604f);
        pathInstancePath.lineTo(5.1213202f, 3.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
