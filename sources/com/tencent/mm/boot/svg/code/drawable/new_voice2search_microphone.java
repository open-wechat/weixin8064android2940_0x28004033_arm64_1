package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class new_voice2search_microphone extends c {
    private final int width = 20;
    private final int height = 20;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 20;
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
        paintInstancePaint3.setColor(-1);
        paintInstancePaint3.setColor(-1);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(10.0f, 1.6665f);
        pathInstancePath.cubicTo(7.92893f, 1.6665f, 6.25f, 3.34544f, 6.25f, 5.4165f);
        pathInstancePath.lineTo(6.25f, 10.4165f);
        pathInstancePath.cubicTo(6.25f, 12.4876f, 7.92893f, 14.1665f, 10.0f, 14.1665f);
        pathInstancePath.cubicTo(12.0711f, 14.1665f, 13.75f, 12.4876f, 13.75f, 10.4165f);
        pathInstancePath.lineTo(13.75f, 5.4165f);
        pathInstancePath.cubicTo(13.75f, 3.34544f, 12.0711f, 1.6665f, 10.0f, 1.6665f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.5f, 10.4165f);
        pathInstancePath.lineTo(12.5f, 5.4165f);
        pathInstancePath.cubicTo(12.5f, 4.03579f, 11.3807f, 2.9165f, 10.0f, 2.9165f);
        pathInstancePath.cubicTo(8.61929f, 2.9165f, 7.5f, 4.03579f, 7.5f, 5.4165f);
        pathInstancePath.lineTo(7.5f, 10.4165f);
        pathInstancePath.cubicTo(7.5f, 11.7972f, 8.61929f, 12.9165f, 10.0f, 12.9165f);
        pathInstancePath.cubicTo(11.3807f, 12.9165f, 12.5f, 11.7972f, 12.5f, 10.4165f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        paintInstancePaint4.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(10.625f, 16.6356f);
        pathInstancePath2.cubicTo(13.7833f, 16.3221f, 16.25f, 13.6573f, 16.25f, 10.4165f);
        pathInstancePath2.lineTo(16.25f, 9.1665f);
        pathInstancePath2.lineTo(15.0f, 9.1665f);
        pathInstancePath2.lineTo(15.0f, 10.4165f);
        pathInstancePath2.cubicTo(15.0f, 13.1779f, 12.7614f, 15.4165f, 10.0f, 15.4165f);
        pathInstancePath2.cubicTo(7.23858f, 15.4165f, 5.0f, 13.1779f, 5.0f, 10.4165f);
        pathInstancePath2.lineTo(5.0f, 9.1665f);
        pathInstancePath2.lineTo(3.75f, 9.1665f);
        pathInstancePath2.lineTo(3.75f, 10.4165f);
        pathInstancePath2.cubicTo(3.75f, 13.6573f, 6.21667f, 16.3221f, 9.375f, 16.6356f);
        pathInstancePath2.lineTo(9.375f, 19.1665f);
        pathInstancePath2.lineTo(10.625f, 19.1665f);
        pathInstancePath2.lineTo(10.625f, 16.6356f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
