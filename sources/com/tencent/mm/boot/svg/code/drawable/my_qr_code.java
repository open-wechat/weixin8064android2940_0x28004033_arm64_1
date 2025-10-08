package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class my_qr_code extends c {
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
        paintInstancePaint3.setColor(-1);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(18.0f, 17.0f);
        pathInstancePath.lineTo(18.0f, 21.0f);
        pathInstancePath.lineTo(14.0f, 21.0f);
        pathInstancePath.lineTo(14.0f, 17.0f);
        pathInstancePath.lineTo(18.0f, 17.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(23.0f, 19.0f);
        pathInstancePath.lineTo(23.0f, 21.0f);
        pathInstancePath.lineTo(21.0f, 21.0f);
        pathInstancePath.lineTo(21.0f, 19.0f);
        pathInstancePath.lineTo(23.0f, 19.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(17.0f, 18.0f);
        pathInstancePath.lineTo(15.0f, 18.0f);
        pathInstancePath.lineTo(15.0f, 20.0f);
        pathInstancePath.lineTo(17.0f, 20.0f);
        pathInstancePath.lineTo(17.0f, 18.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(10.5f, 2.0f);
        pathInstancePath.cubicTo(12.709139f, 2.0f, 14.5f, 3.7929802f, 14.5f, 6.0002074f);
        pathInstancePath.lineTo(14.5f, 7.7101855f);
        pathInstancePath.cubicTo(14.5f, 8.849296f, 13.900932f, 10.482861f, 13.168087f, 11.351573f);
        pathInstancePath.lineTo(12.806555f, 11.780132f);
        pathInstancePath.cubicTo(12.480202f, 12.16699f, 12.5f, 12.736298f, 12.5f, 13.451569f);
        pathInstancePath.lineTo(12.5f, 20.0f);
        pathInstancePath.lineTo(2.0f, 20.0f);
        pathInstancePath.cubicTo(1.4477153f, 20.0f, 1.0f, 19.552284f, 1.0f, 19.0f);
        pathInstancePath.lineTo(1.0f, 18.315464f);
        pathInstancePath.cubicTo(1.0f, 17.630375f, 1.498151f, 16.831907f, 2.1140976f, 16.531332f);
        pathInstancePath.lineTo(7.774451f, 13.769143f);
        pathInstancePath.cubicTo(8.595377f, 13.36854f, 8.786259f, 12.481262f, 8.193445f, 11.778639f);
        pathInstancePath.lineTo(7.8319125f, 11.350138f);
        pathInstancePath.cubicTo(7.096318f, 10.478285f, 6.5f, 8.849497f, 6.5f, 7.7092905f);
        pathInstancePath.lineTo(6.5f, 5.9995804f);
        pathInstancePath.cubicTo(6.5f, 3.790673f, 8.295356f, 2.0f, 10.5f, 2.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(21.0f, 17.0f);
        pathInstancePath.lineTo(21.0f, 19.0f);
        pathInstancePath.lineTo(19.0f, 19.0f);
        pathInstancePath.lineTo(19.0f, 17.0f);
        pathInstancePath.lineTo(21.0f, 17.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(18.0f, 12.0f);
        pathInstancePath.lineTo(18.0f, 16.0f);
        pathInstancePath.lineTo(14.0f, 16.0f);
        pathInstancePath.lineTo(14.0f, 12.0f);
        pathInstancePath.lineTo(18.0f, 12.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(23.0f, 12.0f);
        pathInstancePath.lineTo(23.0f, 16.0f);
        pathInstancePath.lineTo(19.0f, 16.0f);
        pathInstancePath.lineTo(19.0f, 12.0f);
        pathInstancePath.lineTo(23.0f, 12.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(17.0f, 13.0f);
        pathInstancePath.lineTo(15.0f, 13.0f);
        pathInstancePath.lineTo(15.0f, 15.0f);
        pathInstancePath.lineTo(17.0f, 15.0f);
        pathInstancePath.lineTo(17.0f, 13.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(22.0f, 13.0f);
        pathInstancePath.lineTo(20.0f, 13.0f);
        pathInstancePath.lineTo(20.0f, 15.0f);
        pathInstancePath.lineTo(22.0f, 15.0f);
        pathInstancePath.lineTo(22.0f, 13.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
