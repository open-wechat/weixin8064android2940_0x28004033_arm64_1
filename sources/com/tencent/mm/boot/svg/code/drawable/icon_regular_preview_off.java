package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_regular_preview_off extends c {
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
        pathInstancePath.moveTo(6.50002f, 2.2002f);
        pathInstancePath.lineTo(7.70002f, 2.2002f);
        pathInstancePath.lineTo(7.70002f, 3.84998f);
        pathInstancePath.lineTo(16.3f, 3.84998f);
        pathInstancePath.lineTo(16.3f, 2.2002f);
        pathInstancePath.lineTo(17.5f, 2.2002f);
        pathInstancePath.lineTo(17.5f, 3.84998f);
        pathInstancePath.lineTo(21.0f, 3.84998f);
        pathInstancePath.cubicTo(21.5523f, 3.84998f, 22.0f, 4.29769f, 22.0f, 4.84998f);
        pathInstancePath.lineTo(22.0f, 7.59998f);
        pathInstancePath.lineTo(22.0f, 8.69998f);
        pathInstancePath.lineTo(22.0f, 12.375f);
        pathInstancePath.lineTo(20.8f, 12.375f);
        pathInstancePath.lineTo(20.8f, 8.69998f);
        pathInstancePath.lineTo(3.20002f, 8.69998f);
        pathInstancePath.lineTo(3.20002f, 19.65f);
        pathInstancePath.lineTo(15.0f, 19.65f);
        pathInstancePath.lineTo(15.0f, 20.85f);
        pathInstancePath.lineTo(3.00002f, 20.85f);
        pathInstancePath.cubicTo(2.44773f, 20.85f, 2.00002f, 20.4023f, 2.00002f, 19.85f);
        pathInstancePath.lineTo(2.00002f, 8.69998f);
        pathInstancePath.lineTo(2.00002f, 7.59998f);
        pathInstancePath.lineTo(2.00002f, 4.84998f);
        pathInstancePath.cubicTo(2.00002f, 4.29769f, 2.44773f, 3.84998f, 3.00002f, 3.84998f);
        pathInstancePath.lineTo(6.50002f, 3.84998f);
        pathInstancePath.lineTo(6.50002f, 2.2002f);
        pathInstancePath.close();
        pathInstancePath.moveTo(20.8f, 5.04998f);
        pathInstancePath.lineTo(20.8f, 7.59998f);
        pathInstancePath.lineTo(3.20002f, 7.59998f);
        pathInstancePath.lineTo(3.20002f, 5.04998f);
        pathInstancePath.lineTo(20.8f, 5.04998f);
        pathInstancePath.close();
        pathInstancePath.moveTo(15.7472f, 10.6758f);
        pathInstancePath.lineTo(16.6243f, 11.5529f);
        pathInstancePath.lineTo(11.431f, 16.7461f);
        pathInstancePath.cubicTo(11.1471f, 17.03f, 10.6869f, 17.03f, 10.403f, 16.7461f);
        pathInstancePath.lineTo(7.77576f, 14.1189f);
        pathInstancePath.lineTo(8.65285f, 13.2418f);
        pathInstancePath.lineTo(10.917f, 15.506f);
        pathInstancePath.lineTo(15.7472f, 10.6758f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(22.5f, 16.0762f);
        pathInstancePath2.cubicTo(22.5f, 14.6955f, 21.3807f, 13.5762f, 20.0f, 13.5762f);
        pathInstancePath2.cubicTo(18.6193f, 13.5762f, 17.5f, 14.6955f, 17.5f, 16.0762f);
        pathInstancePath2.lineTo(17.5f, 16.3757f);
        pathInstancePath2.cubicTo(16.9477f, 16.3757f, 16.5f, 16.8234f, 16.5f, 17.3757f);
        pathInstancePath2.lineTo(16.5f, 21.0021f);
        pathInstancePath2.cubicTo(16.5f, 21.5544f, 16.9477f, 22.0021f, 17.5f, 22.0021f);
        pathInstancePath2.lineTo(22.5f, 22.0021f);
        pathInstancePath2.cubicTo(23.0523f, 22.0021f, 23.5f, 21.5544f, 23.5f, 21.0021f);
        pathInstancePath2.lineTo(23.5f, 17.3757f);
        pathInstancePath2.cubicTo(23.5f, 16.8234f, 23.0523f, 16.3757f, 22.5f, 16.3757f);
        pathInstancePath2.lineTo(22.5f, 16.0762f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(17.7f, 20.802f);
        pathInstancePath2.lineTo(17.7f, 17.5749f);
        pathInstancePath2.lineTo(22.3f, 17.5749f);
        pathInstancePath2.lineTo(22.3f, 20.802f);
        pathInstancePath2.lineTo(17.7f, 20.802f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(18.7067f, 15.9433f);
        pathInstancePath2.cubicTo(18.7733f, 15.2877f, 19.3269f, 14.7762f, 20.0f, 14.7762f);
        pathInstancePath2.lineTo(20.1329f, 14.7829f);
        pathInstancePath2.cubicTo(20.7884f, 14.8495f, 21.3f, 15.4031f, 21.3f, 16.0762f);
        pathInstancePath2.lineTo(21.3f, 16.3752f);
        pathInstancePath2.lineTo(18.699f, 16.3752f);
        pathInstancePath2.lineTo(18.7f, 16.0762f);
        pathInstancePath2.lineTo(18.7067f, 15.9433f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
