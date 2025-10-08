package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class biz_profile_album extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 16;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
            if (i16 == 2) {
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
                pathInstancePath.moveTo(3.23307f, 2.00004f);
                pathInstancePath.cubicTo(3.23307f, 1.63185f, 3.53155f, 1.33337f, 3.89974f, 1.33337f);
                pathInstancePath.lineTo(12.0996f, 1.33337f);
                pathInstancePath.cubicTo(12.4678f, 1.33337f, 12.7663f, 1.63185f, 12.7663f, 2.00004f);
                pathInstancePath.lineTo(12.7663f, 2.13337f);
                pathInstancePath.lineTo(3.23307f, 2.13337f);
                pathInstancePath.lineTo(3.23307f, 2.00004f);
                pathInstancePath.close();
                pathInstancePath.moveTo(2.8f, 5.46648f);
                pathInstancePath.lineTo(2.8f, 13.4665f);
                pathInstancePath.lineTo(13.2f, 13.4665f);
                pathInstancePath.lineTo(13.2f, 5.46648f);
                pathInstancePath.lineTo(2.8f, 5.46648f);
                pathInstancePath.close();
                pathInstancePath.moveTo(2.66667f, 4.66648f);
                pathInstancePath.cubicTo(2.29848f, 4.66648f, 2.0f, 4.96496f, 2.0f, 5.33315f);
                pathInstancePath.lineTo(2.0f, 13.5998f);
                pathInstancePath.cubicTo(2.0f, 13.968f, 2.29848f, 14.2665f, 2.66667f, 14.2665f);
                pathInstancePath.lineTo(13.3333f, 14.2665f);
                pathInstancePath.cubicTo(13.7015f, 14.2665f, 14.0f, 13.968f, 14.0f, 13.5998f);
                pathInstancePath.lineTo(14.0f, 5.33315f);
                pathInstancePath.cubicTo(14.0f, 4.96496f, 13.7015f, 4.66648f, 13.3333f, 4.66648f);
                pathInstancePath.lineTo(2.66667f, 4.66648f);
                pathInstancePath.close();
                pathInstancePath.moveTo(3.36641f, 3.00004f);
                pathInstancePath.cubicTo(2.99822f, 3.00004f, 2.69974f, 3.29852f, 2.69974f, 3.66671f);
                pathInstancePath.lineTo(2.69974f, 3.80004f);
                pathInstancePath.lineTo(13.2996f, 3.80004f);
                pathInstancePath.lineTo(13.2996f, 3.66671f);
                pathInstancePath.cubicTo(13.2996f, 3.29852f, 13.0011f, 3.00004f, 12.6329f, 3.00004f);
                pathInstancePath.lineTo(3.36641f, 3.00004f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
