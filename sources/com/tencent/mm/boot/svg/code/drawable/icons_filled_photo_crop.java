package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_photo_crop extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(7.5f, 6.5f);
        pathInstancePath.lineTo(7.5f, 3.5f);
        pathInstancePath.lineTo(5.5f, 3.5f);
        pathInstancePath.lineTo(5.5f, 6.5f);
        pathInstancePath.lineTo(2.5f, 6.5f);
        pathInstancePath.lineTo(2.5f, 8.5f);
        pathInstancePath.lineTo(5.5f, 8.5f);
        pathInstancePath.lineTo(5.5f, 17.5f);
        pathInstancePath.cubicTo(5.5f, 18.0523f, 5.94772f, 18.5f, 6.5f, 18.5f);
        pathInstancePath.lineTo(15.5f, 18.5f);
        pathInstancePath.lineTo(15.5f, 21.5f);
        pathInstancePath.lineTo(17.5f, 21.5f);
        pathInstancePath.lineTo(17.5f, 18.5f);
        pathInstancePath.lineTo(20.5f, 18.5f);
        pathInstancePath.lineTo(20.5f, 16.5f);
        pathInstancePath.lineTo(17.5f, 16.5f);
        pathInstancePath.lineTo(17.5f, 7.5f);
        pathInstancePath.cubicTo(17.5f, 6.94772f, 17.0523f, 6.5f, 16.5f, 6.5f);
        pathInstancePath.lineTo(7.5f, 6.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(7.5f, 8.5f);
        pathInstancePath.lineTo(7.5f, 16.5f);
        pathInstancePath.lineTo(15.5f, 16.5f);
        pathInstancePath.lineTo(15.5f, 8.5f);
        pathInstancePath.lineTo(7.5f, 8.5f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-436207616);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(12.9757f, 3.42432f);
        pathInstancePath2.lineTo(14.9757f, 5.42432f);
        pathInstancePath2.lineTo(15.8242f, 4.57579f);
        pathInstancePath2.lineTo(14.8484f, 3.6f);
        pathInstancePath2.lineTo(15.4f, 3.6f);
        pathInstancePath2.cubicTo(18.3823f, 3.6f, 20.8f, 6.01766f, 20.8f, 9.0f);
        pathInstancePath2.lineTo(22.0f, 9.0f);
        pathInstancePath2.cubicTo(22.0f, 5.35492f, 19.0451f, 2.4f, 15.4f, 2.4f);
        pathInstancePath2.lineTo(14.8485f, 2.4f);
        pathInstancePath2.lineTo(15.8242f, 1.42432f);
        pathInstancePath2.lineTo(14.9757f, 0.575788f);
        pathInstancePath2.lineTo(12.9757f, 2.57579f);
        pathInstancePath2.cubicTo(12.7414f, 2.8101f, 12.7414f, 3.19f, 12.9757f, 3.42432f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
