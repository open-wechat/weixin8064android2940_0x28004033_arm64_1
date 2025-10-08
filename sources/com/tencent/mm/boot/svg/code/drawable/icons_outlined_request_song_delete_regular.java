package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_request_song_delete_regular extends c {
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
        pathInstancePath.moveTo(6.77355f, 6.4f);
        pathInstancePath.lineTo(7.58591f, 20.0475f);
        pathInstancePath.cubicTo(7.61106f, 20.4702f, 7.96113f, 20.8f, 8.38449f, 20.8f);
        pathInstancePath.lineTo(15.6155f, 20.8f);
        pathInstancePath.cubicTo(16.0389f, 20.8f, 16.3889f, 20.4702f, 16.4141f, 20.0475f);
        pathInstancePath.lineTo(17.2264f, 6.4f);
        pathInstancePath.lineTo(6.77355f, 6.4f);
        pathInstancePath.close();
        pathInstancePath.moveTo(18.4286f, 6.4f);
        pathInstancePath.lineTo(17.612f, 20.1188f);
        pathInstancePath.cubicTo(17.5491f, 21.1754f, 16.6739f, 22.0f, 15.6155f, 22.0f);
        pathInstancePath.lineTo(8.38449f, 22.0f);
        pathInstancePath.cubicTo(7.32608f, 22.0f, 6.45092f, 21.1754f, 6.38803f, 20.1188f);
        pathInstancePath.lineTo(5.57143f, 6.4f);
        pathInstancePath.lineTo(3.5f, 6.4f);
        pathInstancePath.lineTo(3.5f, 5.7f);
        pathInstancePath.cubicTo(3.5f, 5.42386f, 3.72386f, 5.2f, 4.0f, 5.2f);
        pathInstancePath.lineTo(20.0f, 5.2f);
        pathInstancePath.cubicTo(20.2761f, 5.2f, 20.5f, 5.42386f, 20.5f, 5.7f);
        pathInstancePath.lineTo(20.5f, 6.4f);
        pathInstancePath.lineTo(18.4286f, 6.4f);
        pathInstancePath.close();
        pathInstancePath.moveTo(14.0f, 3.00003f);
        pathInstancePath.cubicTo(14.2761f, 3.00003f, 14.5f, 3.22389f, 14.5f, 3.50003f);
        pathInstancePath.lineTo(14.5f, 4.20003f);
        pathInstancePath.lineTo(9.5f, 4.20003f);
        pathInstancePath.lineTo(9.5f, 3.50003f);
        pathInstancePath.cubicTo(9.5f, 3.22389f, 9.72386f, 3.00003f, 10.0f, 3.00003f);
        pathInstancePath.lineTo(14.0f, 3.00003f);
        pathInstancePath.close();
        pathInstancePath.moveTo(9.5f, 9.0f);
        pathInstancePath.lineTo(10.7f, 9.0f);
        pathInstancePath.lineTo(11.2f, 18.0f);
        pathInstancePath.lineTo(10.0f, 18.0f);
        pathInstancePath.lineTo(9.5f, 9.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(13.3f, 9.0f);
        pathInstancePath.lineTo(14.5f, 9.0f);
        pathInstancePath.lineTo(14.0f, 18.0f);
        pathInstancePath.lineTo(12.8f, 18.0f);
        pathInstancePath.lineTo(13.3f, 9.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
