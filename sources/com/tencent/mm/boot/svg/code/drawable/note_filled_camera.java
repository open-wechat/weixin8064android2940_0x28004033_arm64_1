package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class note_filled_camera extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(14.732409f, 4.0f);
        pathInstancePath.cubicTo(14.899585f, 4.0f, 15.0557f, 4.0835505f, 15.148434f, 4.22265f);
        pathInstancePath.lineTo(17.0f, 7.0f);
        pathInstancePath.lineTo(21.0f, 7.0f);
        pathInstancePath.cubicTo(21.552284f, 7.0f, 22.0f, 7.4477153f, 22.0f, 8.0f);
        pathInstancePath.lineTo(22.0f, 19.0f);
        pathInstancePath.cubicTo(22.0f, 19.552284f, 21.552284f, 20.0f, 21.0f, 20.0f);
        pathInstancePath.lineTo(3.0f, 20.0f);
        pathInstancePath.cubicTo(2.4477153f, 20.0f, 2.0f, 19.552284f, 2.0f, 19.0f);
        pathInstancePath.lineTo(2.0f, 8.0f);
        pathInstancePath.cubicTo(2.0f, 7.4477153f, 2.4477153f, 7.0f, 3.0f, 7.0f);
        pathInstancePath.lineTo(7.0f, 7.0f);
        pathInstancePath.lineTo(8.851566f, 4.22265f);
        pathInstancePath.cubicTo(8.9443f, 4.0835505f, 9.100415f, 4.0f, 9.267591f, 4.0f);
        pathInstancePath.lineTo(14.732409f, 4.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.0f, 16.5f);
        pathInstancePath.cubicTo(13.932997f, 16.5f, 15.5f, 14.932997f, 15.5f, 13.0f);
        pathInstancePath.cubicTo(15.5f, 11.067003f, 13.932997f, 9.5f, 12.0f, 9.5f);
        pathInstancePath.cubicTo(10.067003f, 9.5f, 8.5f, 11.067003f, 8.5f, 13.0f);
        pathInstancePath.cubicTo(8.5f, 14.932997f, 10.067003f, 16.5f, 12.0f, 16.5f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
