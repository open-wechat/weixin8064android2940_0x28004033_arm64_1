package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class video_regular extends c {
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
        pathInstancePath.moveTo(17.5f, 14.3067f);
        pathInstancePath.lineTo(17.5f, 17.5f);
        pathInstancePath.cubicTo(17.5f, 18.0523f, 17.0523f, 18.5f, 16.5f, 18.5f);
        pathInstancePath.lineTo(3.0f, 18.5f);
        pathInstancePath.cubicTo(2.44772f, 18.5f, 2.0f, 18.0523f, 2.0f, 17.5f);
        pathInstancePath.lineTo(2.0f, 6.5f);
        pathInstancePath.cubicTo(2.0f, 5.94772f, 2.44772f, 5.5f, 3.0f, 5.5f);
        pathInstancePath.lineTo(16.5f, 5.5f);
        pathInstancePath.cubicTo(17.0523f, 5.5f, 17.5f, 5.94772f, 17.5f, 6.5f);
        pathInstancePath.lineTo(17.5f, 9.69333f);
        pathInstancePath.lineTo(21.442f, 7.04598f);
        pathInstancePath.cubicTo(22.1064f, 6.59984f, 22.9996f, 7.07591f, 22.9996f, 7.87614f);
        pathInstancePath.lineTo(22.9996f, 16.1239f);
        pathInstancePath.cubicTo(22.9996f, 16.9241f, 22.1064f, 17.4002f, 21.442f, 16.954f);
        pathInstancePath.lineTo(17.5f, 14.3067f);
        pathInstancePath.close();
        pathInstancePath.moveTo(3.2f, 17.3f);
        pathInstancePath.lineTo(3.2f, 6.7f);
        pathInstancePath.lineTo(16.3f, 6.7f);
        pathInstancePath.lineTo(16.3f, 10.9845f);
        pathInstancePath.cubicTo(16.2992f, 11.0006f, 16.2988f, 11.0168f, 16.2988f, 11.033f);
        pathInstancePath.lineTo(16.2988f, 12.967f);
        pathInstancePath.cubicTo(16.2988f, 12.9832f, 16.2992f, 12.9994f, 16.3f, 13.0155f);
        pathInstancePath.lineTo(16.3f, 17.3f);
        pathInstancePath.lineTo(3.2f, 17.3f);
        pathInstancePath.close();
        pathInstancePath.moveTo(17.5f, 12.8612f);
        pathInstancePath.lineTo(21.7996f, 15.7486f);
        pathInstancePath.lineTo(21.7996f, 8.25137f);
        pathInstancePath.lineTo(17.5f, 11.1388f);
        pathInstancePath.lineTo(17.5f, 12.8612f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
