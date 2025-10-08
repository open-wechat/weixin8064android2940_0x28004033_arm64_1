package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_mike_medium extends c {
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
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(12.0f, 2.0f);
        pathInstancePath.cubicTo(9.51472f, 2.0f, 7.5f, 4.01472f, 7.5f, 6.5f);
        pathInstancePath.lineTo(7.5f, 12.5f);
        pathInstancePath.cubicTo(7.5f, 14.9853f, 9.51472f, 17.0f, 12.0f, 17.0f);
        pathInstancePath.cubicTo(14.4853f, 17.0f, 16.5f, 14.9853f, 16.5f, 12.5f);
        pathInstancePath.lineTo(16.5f, 6.5f);
        pathInstancePath.cubicTo(16.5f, 4.01472f, 14.4853f, 2.0f, 12.0f, 2.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(15.0f, 12.5f);
        pathInstancePath.lineTo(15.0f, 6.5f);
        pathInstancePath.cubicTo(15.0f, 4.84315f, 13.6569f, 3.5f, 12.0f, 3.5f);
        pathInstancePath.cubicTo(10.3431f, 3.5f, 9.0f, 4.84315f, 9.0f, 6.5f);
        pathInstancePath.lineTo(9.0f, 12.5f);
        pathInstancePath.cubicTo(9.0f, 14.1569f, 10.3431f, 15.5f, 12.0f, 15.5f);
        pathInstancePath.cubicTo(13.6569f, 15.5f, 15.0f, 14.1569f, 15.0f, 12.5f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(12.75f, 19.963f);
        pathInstancePath2.cubicTo(16.54f, 19.5867f, 19.5f, 16.389f, 19.5f, 12.5f);
        pathInstancePath2.lineTo(19.5f, 11.0f);
        pathInstancePath2.lineTo(18.0f, 11.0f);
        pathInstancePath2.lineTo(18.0f, 12.5f);
        pathInstancePath2.cubicTo(18.0f, 15.8137f, 15.3137f, 18.5f, 12.0f, 18.5f);
        pathInstancePath2.cubicTo(8.68629f, 18.5f, 6.0f, 15.8137f, 6.0f, 12.5f);
        pathInstancePath2.lineTo(6.0f, 11.0f);
        pathInstancePath2.lineTo(4.5f, 11.0f);
        pathInstancePath2.lineTo(4.5f, 12.5f);
        pathInstancePath2.cubicTo(4.5f, 16.389f, 7.46001f, 19.5867f, 11.25f, 19.963f);
        pathInstancePath2.lineTo(11.25f, 23.0f);
        pathInstancePath2.lineTo(12.75f, 23.0f);
        pathInstancePath2.lineTo(12.75f, 19.963f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
