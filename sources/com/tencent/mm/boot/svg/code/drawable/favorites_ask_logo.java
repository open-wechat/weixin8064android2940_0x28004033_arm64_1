package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class favorites_ask_logo extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
        }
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
            pathInstancePath.moveTo(4.50012f, 7.48024f);
            pathInstancePath.cubicTo(4.50012f, 4.19024f, 7.86012f, 1.51024f, 12.0001f, 1.51024f);
            pathInstancePath.lineTo(12.0001f, 1.50024f);
            pathInstancePath.cubicTo(16.1401f, 1.50024f, 19.5001f, 4.18024f, 19.5001f, 7.47024f);
            pathInstancePath.cubicTo(19.5001f, 9.14024f, 18.6201f, 10.6902f, 16.9401f, 11.9602f);
            pathInstancePath.cubicTo(16.9201f, 11.9602f, 15.8701f, 12.7702f, 15.1501f, 13.7702f);
            pathInstancePath.cubicTo(14.7701f, 14.2902f, 14.5001f, 15.1802f, 14.3601f, 16.0102f);
            pathInstancePath.cubicTo(14.2601f, 16.5902f, 13.7601f, 17.0002f, 13.1801f, 17.0002f);
            pathInstancePath.lineTo(10.8601f, 17.0002f);
            pathInstancePath.cubicTo(10.3901f, 17.0002f, 10.0001f, 16.6202f, 10.0001f, 16.1402f);
            pathInstancePath.cubicTo(10.0001f, 15.6602f, 10.3801f, 15.2802f, 10.8601f, 15.2802f);
            pathInstancePath.lineTo(11.6801f, 15.2802f);
            pathInstancePath.cubicTo(12.1001f, 15.2802f, 12.9101f, 15.3502f, 12.9101f, 15.3502f);
            pathInstancePath.cubicTo(13.0801f, 14.4602f, 13.3901f, 13.6102f, 13.9101f, 12.8902f);
            pathInstancePath.cubicTo(14.7325f, 11.7523f, 15.8658f, 10.8704f, 16.0071f, 10.7604f);
            pathInstancePath.cubicTo(16.0135f, 10.7554f, 16.0179f, 10.752f, 16.0201f, 10.7502f);
            pathInstancePath.cubicTo(16.9101f, 10.0802f, 17.9801f, 8.96024f, 17.9801f, 7.47024f);
            pathInstancePath.cubicTo(17.9801f, 5.33024f, 15.6901f, 3.02024f, 12.0001f, 3.02024f);
            pathInstancePath.cubicTo(8.31012f, 3.02024f, 6.02012f, 5.33024f, 6.02012f, 7.47024f);
            pathInstancePath.cubicTo(6.02012f, 8.99024f, 7.11012f, 10.4402f, 8.86012f, 11.2602f);
            pathInstancePath.cubicTo(9.24012f, 11.4402f, 9.41012f, 11.8902f, 9.23012f, 12.2702f);
            pathInstancePath.cubicTo(9.05012f, 12.6502f, 8.60012f, 12.8202f, 8.22012f, 12.6402f);
            pathInstancePath.cubicTo(5.92012f, 11.5702f, 4.50012f, 9.59024f, 4.50012f, 7.48024f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-16777216);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(14.0001f, 21.0002f);
            pathInstancePath2.cubicTo(14.0001f, 21.8287f, 13.1943f, 22.5002f, 12.2001f, 22.5002f);
            pathInstancePath2.cubicTo(11.206f, 22.5002f, 10.4001f, 21.8287f, 10.4001f, 21.0002f);
            pathInstancePath2.cubicTo(10.4001f, 20.1718f, 11.206f, 19.5002f, 12.2001f, 19.5002f);
            pathInstancePath2.cubicTo(13.1943f, 19.5002f, 14.0001f, 20.1718f, 14.0001f, 21.0002f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
