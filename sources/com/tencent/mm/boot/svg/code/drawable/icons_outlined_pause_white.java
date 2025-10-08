package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_pause_white extends c {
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
        paintInstancePaint3.setColor(-419430401);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(12.0f, 0.0f);
        pathInstancePath.cubicTo(18.627417f, 0.0f, 24.0f, 5.372583f, 24.0f, 12.0f);
        pathInstancePath.cubicTo(24.0f, 18.627417f, 18.627417f, 24.0f, 12.0f, 24.0f);
        pathInstancePath.cubicTo(5.372583f, 24.0f, 0.0f, 18.627417f, 0.0f, 12.0f);
        pathInstancePath.cubicTo(0.0f, 5.372583f, 5.372583f, 0.0f, 12.0f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.0f, 0.72f);
        pathInstancePath.cubicTo(5.770228f, 0.72f, 0.72f, 5.770228f, 0.72f, 12.0f);
        pathInstancePath.cubicTo(0.72f, 18.229773f, 5.770228f, 23.28f, 12.0f, 23.28f);
        pathInstancePath.cubicTo(18.229773f, 23.28f, 23.28f, 18.229773f, 23.28f, 12.0f);
        pathInstancePath.cubicTo(23.28f, 5.770228f, 18.229773f, 0.72f, 12.0f, 0.72f);
        pathInstancePath.close();
        pathInstancePath.moveTo(10.2f, 7.8f);
        pathInstancePath.cubicTo(10.531371f, 7.8f, 10.8f, 8.05072f, 10.8f, 8.36f);
        pathInstancePath.lineTo(10.8f, 15.64f);
        pathInstancePath.cubicTo(10.8f, 15.94928f, 10.531371f, 16.2f, 10.2f, 16.2f);
        pathInstancePath.lineTo(9.0f, 16.2f);
        pathInstancePath.cubicTo(8.668629f, 16.2f, 8.4f, 15.94928f, 8.4f, 15.64f);
        pathInstancePath.lineTo(8.4f, 8.36f);
        pathInstancePath.cubicTo(8.4f, 8.05072f, 8.668629f, 7.8f, 9.0f, 7.8f);
        pathInstancePath.lineTo(10.2f, 7.8f);
        pathInstancePath.close();
        pathInstancePath.moveTo(15.0f, 7.8f);
        pathInstancePath.cubicTo(15.33137f, 7.8f, 15.6f, 8.05072f, 15.6f, 8.36f);
        pathInstancePath.lineTo(15.6f, 15.64f);
        pathInstancePath.cubicTo(15.6f, 15.94928f, 15.33137f, 16.2f, 15.0f, 16.2f);
        pathInstancePath.lineTo(13.8f, 16.2f);
        pathInstancePath.cubicTo(13.468629f, 16.2f, 13.2f, 15.94928f, 13.2f, 15.64f);
        pathInstancePath.lineTo(13.2f, 8.36f);
        pathInstancePath.cubicTo(13.2f, 8.05072f, 13.468629f, 7.8f, 13.8f, 7.8f);
        pathInstancePath.lineTo(15.0f, 7.8f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
