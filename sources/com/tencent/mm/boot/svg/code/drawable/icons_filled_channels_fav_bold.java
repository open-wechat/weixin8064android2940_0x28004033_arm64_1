package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_channels_fav_bold extends c {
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
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(38.0492f, 65.8942f);
        pathInstancePath.cubicTo(36.6569f, 66.6981f, 34.9415f, 66.6981f, 33.5492f, 65.8942f);
        pathInstancePath.lineTo(11.2502f, 53.0199f);
        pathInstancePath.cubicTo(9.85794f, 52.2161f, 9.00024f, 50.7305f, 9.00024f, 49.1228f);
        pathInstancePath.lineTo(9.00024f, 23.3742f);
        pathInstancePath.cubicTo(9.00024f, 21.7665f, 9.85794f, 20.2809f, 11.2502f, 19.4771f);
        pathInstancePath.lineTo(33.5492f, 6.60276f);
        pathInstancePath.cubicTo(34.9415f, 5.79892f, 36.6569f, 5.79892f, 38.0492f, 6.60276f);
        pathInstancePath.lineTo(60.3481f, 19.4771f);
        pathInstancePath.cubicTo(61.7404f, 20.2809f, 62.5981f, 21.7665f, 62.5981f, 23.3742f);
        pathInstancePath.lineTo(62.5981f, 49.1228f);
        pathInstancePath.cubicTo(62.5981f, 50.7305f, 61.7404f, 52.2161f, 60.3481f, 53.0199f);
        pathInstancePath.lineTo(38.0492f, 65.8942f);
        pathInstancePath.close();
        pathInstancePath.moveTo(33.5492f, 60.6981f);
        pathInstancePath.lineTo(13.5002f, 49.1228f);
        pathInstancePath.lineTo(13.5002f, 25.4925f);
        pathInstancePath.lineTo(33.5492f, 37.5219f);
        pathInstancePath.lineTo(33.5492f, 60.6981f);
        pathInstancePath.close();
        pathInstancePath.moveTo(38.0492f, 60.698f);
        pathInstancePath.lineTo(58.0981f, 49.1228f);
        pathInstancePath.lineTo(58.0981f, 25.4927f);
        pathInstancePath.lineTo(38.0492f, 37.522f);
        pathInstancePath.lineTo(38.0492f, 60.698f);
        pathInstancePath.close();
        pathInstancePath.moveTo(55.4402f, 21.8396f);
        pathInstancePath.lineTo(35.7994f, 33.6241f);
        pathInstancePath.lineTo(16.1584f, 21.8395f);
        pathInstancePath.lineTo(35.7992f, 10.4999f);
        pathInstancePath.lineTo(55.4402f, 21.8396f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
