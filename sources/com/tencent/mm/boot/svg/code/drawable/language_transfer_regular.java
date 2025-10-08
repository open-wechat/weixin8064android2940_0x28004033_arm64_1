package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class language_transfer_regular extends c {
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
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(4.2f, 19.8f);
        pathInstancePath.lineTo(4.2f, 4.2f);
        pathInstancePath.lineTo(19.8f, 4.2f);
        pathInstancePath.lineTo(19.8f, 19.8f);
        pathInstancePath.lineTo(4.2f, 19.8f);
        pathInstancePath.close();
        pathInstancePath.moveTo(3.0f, 4.0f);
        pathInstancePath.cubicTo(3.0f, 3.44772f, 3.44772f, 3.0f, 4.0f, 3.0f);
        pathInstancePath.lineTo(20.0f, 3.0f);
        pathInstancePath.cubicTo(20.5523f, 3.0f, 21.0f, 3.44772f, 21.0f, 4.0f);
        pathInstancePath.lineTo(21.0f, 20.0f);
        pathInstancePath.cubicTo(21.0f, 20.5523f, 20.5523f, 21.0f, 20.0f, 21.0f);
        pathInstancePath.lineTo(4.0f, 21.0f);
        pathInstancePath.cubicTo(3.44772f, 21.0f, 3.0f, 20.5523f, 3.0f, 20.0f);
        pathInstancePath.lineTo(3.0f, 4.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(8.46342f, 12.0f);
        pathInstancePath.cubicTo(8.46342f, 10.0468f, 10.0468f, 8.46342f, 12.0f, 8.46342f);
        pathInstancePath.cubicTo(12.8132f, 8.46342f, 13.5626f, 8.73768f, 14.1604f, 9.19965f);
        pathInstancePath.lineTo(13.0998f, 9.19965f);
        pathInstancePath.lineTo(13.0998f, 10.6631f);
        pathInstancePath.lineTo(15.8437f, 10.6631f);
        pathInstancePath.cubicTo(16.2478f, 10.6631f, 16.5754f, 10.3355f, 16.5754f, 9.93135f);
        pathInstancePath.lineTo(16.5754f, 7.18745f);
        pathInstancePath.lineTo(15.112f, 7.18745f);
        pathInstancePath.lineTo(15.112f, 8.08642f);
        pathInstancePath.cubicTo(14.2584f, 7.40676f, 13.1768f, 7.0f, 12.0f, 7.0f);
        pathInstancePath.cubicTo(9.23858f, 7.0f, 7.0f, 9.23858f, 7.0f, 12.0f);
        pathInstancePath.lineTo(8.46342f, 12.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(15.5367f, 12.0f);
        pathInstancePath.cubicTo(15.5367f, 13.9532f, 13.9533f, 15.5366f, 12.0001f, 15.5366f);
        pathInstancePath.cubicTo(11.1192f, 15.5366f, 10.3134f, 15.2149f, 9.69375f, 14.6813f);
        pathInstancePath.lineTo(10.9073f, 14.6813f);
        pathInstancePath.lineTo(10.9073f, 13.2178f);
        pathInstancePath.lineTo(8.16342f, 13.2178f);
        pathInstancePath.cubicTo(7.75931f, 13.2178f, 7.43171f, 13.5454f, 7.43171f, 13.9496f);
        pathInstancePath.lineTo(7.43171f, 16.6935f);
        pathInstancePath.lineTo(8.89513f, 16.6935f);
        pathInstancePath.lineTo(8.89513f, 15.9192f);
        pathInstancePath.cubicTo(9.74766f, 16.5954f, 10.8266f, 17.0f, 12.0001f, 17.0f);
        pathInstancePath.cubicTo(14.7615f, 17.0f, 17.0001f, 14.7614f, 17.0001f, 12.0f);
        pathInstancePath.lineTo(15.5367f, 12.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
