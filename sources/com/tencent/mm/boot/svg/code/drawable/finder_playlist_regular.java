package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_playlist_regular extends c {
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
        pathInstancePath.moveTo(4.84961f, 3.6001f);
        pathInstancePath.cubicTo(4.84961f, 3.04781f, 5.29732f, 2.6001f, 5.84961f, 2.6001f);
        pathInstancePath.lineTo(18.1494f, 2.6001f);
        pathInstancePath.cubicTo(18.7017f, 2.6001f, 19.1494f, 3.04781f, 19.1494f, 3.6001f);
        pathInstancePath.lineTo(19.1494f, 3.8001f);
        pathInstancePath.lineTo(4.84961f, 3.8001f);
        pathInstancePath.lineTo(4.84961f, 3.6001f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(10.8602f, 9.64335f);
        pathInstancePath2.cubicTo(10.7534f, 9.57216f, 10.6279f, 9.53418f, 10.4996f, 9.53418f);
        pathInstancePath2.cubicTo(10.1406f, 9.53418f, 9.84961f, 9.82519f, 9.84961f, 10.1842f);
        pathInstancePath2.lineTo(9.84961f, 16.3157f);
        pathInstancePath2.cubicTo(9.84961f, 16.444f, 9.88759f, 16.5694f, 9.95878f, 16.6762f);
        pathInstancePath2.cubicTo(10.1579f, 16.9749f, 10.5615f, 17.0556f, 10.8602f, 16.8565f);
        pathInstancePath2.lineTo(15.4588f, 13.7908f);
        pathInstancePath2.cubicTo(15.5302f, 13.7432f, 15.5915f, 13.6819f, 15.6391f, 13.6105f);
        pathInstancePath2.cubicTo(15.8382f, 13.3118f, 15.7575f, 12.9082f, 15.4588f, 12.7091f);
        pathInstancePath2.lineTo(10.8602f, 9.64335f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(4.0f, 4.99609f);
        pathInstancePath3.cubicTo(3.44772f, 4.99609f, 3.0f, 5.44381f, 3.0f, 5.99609f);
        pathInstancePath3.lineTo(3.0f, 20.9961f);
        pathInstancePath3.cubicTo(3.0f, 21.5484f, 3.44772f, 21.9961f, 4.0f, 21.9961f);
        pathInstancePath3.lineTo(20.0f, 21.9961f);
        pathInstancePath3.cubicTo(20.5523f, 21.9961f, 21.0f, 21.5484f, 21.0f, 20.9961f);
        pathInstancePath3.lineTo(21.0f, 5.99609f);
        pathInstancePath3.cubicTo(21.0f, 5.44381f, 20.5523f, 4.99609f, 20.0f, 4.99609f);
        pathInstancePath3.lineTo(4.0f, 4.99609f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(4.2f, 6.19609f);
        pathInstancePath3.lineTo(4.2f, 20.7961f);
        pathInstancePath3.lineTo(19.8f, 20.7961f);
        pathInstancePath3.lineTo(19.8f, 6.19609f);
        pathInstancePath3.lineTo(4.2f, 6.19609f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
