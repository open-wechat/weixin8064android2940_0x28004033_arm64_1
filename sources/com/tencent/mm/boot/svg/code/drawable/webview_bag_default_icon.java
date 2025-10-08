package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class webview_bag_default_icon extends c {
    private final int width = 48;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 48;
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
        pathInstancePath.moveTo(16.966213f, 24.12567f);
        pathInstancePath.lineTo(18.380426f, 25.539883f);
        pathInstancePath.lineTo(15.993941f, 27.926369f);
        pathInstancePath.cubicTo(14.794056f, 29.126255f, 14.782134f, 31.04559f, 15.949747f, 32.213203f);
        pathInstancePath.cubicTo(17.117361f, 33.380817f, 19.036695f, 33.368896f, 20.236582f, 32.16901f);
        pathInstancePath.lineTo(25.009554f, 27.396038f);
        pathInstancePath.cubicTo(26.20944f, 26.196152f, 26.221361f, 24.276817f, 25.053747f, 23.109203f);
        pathInstancePath.lineTo(26.46796f, 21.69499f);
        pathInstancePath.cubicTo(28.420582f, 23.647612f, 28.400795f, 26.833223f, 26.423767f, 28.810251f);
        pathInstancePath.lineTo(21.650795f, 33.58322f);
        pathInstancePath.cubicTo(19.673767f, 35.560253f, 16.488155f, 35.58004f, 14.535534f, 33.62742f);
        pathInstancePath.cubicTo(12.582912f, 31.674795f, 12.602699f, 28.489183f, 14.579728f, 26.512156f);
        pathInstancePath.lineTo(16.966213f, 24.12567f);
        pathInstancePath.close();
        pathInstancePath.moveTo(33.58322f, 21.650795f);
        pathInstancePath.lineTo(31.196737f, 24.037281f);
        pathInstancePath.lineTo(29.782524f, 22.623068f);
        pathInstancePath.lineTo(32.16901f, 20.236582f);
        pathInstancePath.cubicTo(33.368896f, 19.036695f, 33.380817f, 17.117361f, 32.213203f, 15.949747f);
        pathInstancePath.cubicTo(31.04559f, 14.782134f, 29.126255f, 14.794056f, 27.926369f, 15.993941f);
        pathInstancePath.lineTo(23.153399f, 20.766912f);
        pathInstancePath.cubicTo(21.953512f, 21.966799f, 21.94159f, 23.886133f, 23.109203f, 25.053747f);
        pathInstancePath.lineTo(21.69499f, 26.46796f);
        pathInstancePath.cubicTo(19.742369f, 24.515339f, 19.762156f, 21.329727f, 21.739183f, 19.3527f);
        pathInstancePath.lineTo(26.512156f, 14.579728f);
        pathInstancePath.cubicTo(28.489183f, 12.602699f, 31.674795f, 12.582912f, 33.62742f, 14.535534f);
        pathInstancePath.cubicTo(35.58004f, 16.488155f, 35.560253f, 19.673767f, 33.58322f, 21.650795f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
