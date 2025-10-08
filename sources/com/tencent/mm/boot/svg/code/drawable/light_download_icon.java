package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class light_download_icon extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 16;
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
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(8.49935f, 8.16997f);
        pathInstancePath.lineTo(8.49935f, 1.33337f);
        pathInstancePath.lineTo(7.49935f, 1.33337f);
        pathInstancePath.lineTo(7.49935f, 8.16994f);
        pathInstancePath.lineTo(6.27732f, 6.94785f);
        pathInstancePath.lineTo(5.57019f, 7.65495f);
        pathInstancePath.lineTo(7.45725f, 9.54209f);
        pathInstancePath.cubicTo(7.75665f, 9.84151f, 8.24211f, 9.84151f, 8.54151f, 9.54208f);
        pathInstancePath.lineTo(10.4287f, 7.65478f);
        pathInstancePath.lineTo(9.72153f, 6.9477f);
        pathInstancePath.lineTo(8.49935f, 8.16997f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(3.66602f, 13.6667f);
        pathInstancePath2.lineTo(3.66602f, 5.66671f);
        pathInstancePath2.lineTo(5.33268f, 5.66671f);
        pathInstancePath2.lineTo(5.33268f, 4.66671f);
        pathInstancePath2.lineTo(3.33268f, 4.66671f);
        pathInstancePath2.cubicTo(2.96449f, 4.66671f, 2.66602f, 4.96518f, 2.66602f, 5.33337f);
        pathInstancePath2.lineTo(2.66602f, 14.0f);
        pathInstancePath2.cubicTo(2.66602f, 14.3682f, 2.96449f, 14.6667f, 3.33268f, 14.6667f);
        pathInstancePath2.lineTo(12.666f, 14.6667f);
        pathInstancePath2.cubicTo(13.0342f, 14.6667f, 13.3327f, 14.3682f, 13.3327f, 14.0f);
        pathInstancePath2.lineTo(13.3327f, 5.33337f);
        pathInstancePath2.cubicTo(13.3327f, 4.96518f, 13.0342f, 4.66671f, 12.666f, 4.66671f);
        pathInstancePath2.lineTo(10.666f, 4.66671f);
        pathInstancePath2.lineTo(10.666f, 5.66671f);
        pathInstancePath2.lineTo(12.3327f, 5.66671f);
        pathInstancePath2.lineTo(12.3327f, 13.6667f);
        pathInstancePath2.lineTo(3.66602f, 13.6667f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
