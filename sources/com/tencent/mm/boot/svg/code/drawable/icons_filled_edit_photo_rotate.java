package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_edit_photo_rotate extends c {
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
        pathInstancePath.moveTo(12.9756f, 3.42432f);
        pathInstancePath.lineTo(14.9756f, 5.42432f);
        pathInstancePath.lineTo(15.8241f, 4.57579f);
        pathInstancePath.lineTo(14.8483f, 3.6f);
        pathInstancePath.lineTo(15.3999f, 3.6f);
        pathInstancePath.cubicTo(18.3822f, 3.6f, 20.7999f, 6.01766f, 20.7999f, 9.0f);
        pathInstancePath.lineTo(21.9999f, 9.0f);
        pathInstancePath.cubicTo(21.9999f, 5.35492f, 19.045f, 2.4f, 15.3999f, 2.4f);
        pathInstancePath.lineTo(14.8484f, 2.4f);
        pathInstancePath.lineTo(15.8241f, 1.42432f);
        pathInstancePath.lineTo(14.9756f, 0.575788f);
        pathInstancePath.lineTo(12.9756f, 2.57579f);
        pathInstancePath.cubicTo(12.7413f, 2.8101f, 12.7413f, 3.19f, 12.9756f, 3.42432f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-436207616);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(7.0f, 9.0f);
        pathInstancePath2.lineTo(7.0f, 18.0f);
        pathInstancePath2.lineTo(16.0f, 18.0f);
        pathInstancePath2.lineTo(16.0f, 9.0f);
        pathInstancePath2.lineTo(7.0f, 9.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(6.0f, 7.0f);
        pathInstancePath2.cubicTo(5.44772f, 7.0f, 5.0f, 7.44772f, 5.0f, 8.0f);
        pathInstancePath2.lineTo(5.0f, 19.0f);
        pathInstancePath2.cubicTo(5.0f, 19.5523f, 5.44772f, 20.0f, 6.0f, 20.0f);
        pathInstancePath2.lineTo(17.0f, 20.0f);
        pathInstancePath2.cubicTo(17.5523f, 20.0f, 18.0f, 19.5523f, 18.0f, 19.0f);
        pathInstancePath2.lineTo(18.0f, 8.0f);
        pathInstancePath2.cubicTo(18.0f, 7.44772f, 17.5523f, 7.0f, 17.0f, 7.0f);
        pathInstancePath2.lineTo(6.0f, 7.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
