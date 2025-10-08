package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class game_play extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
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
                paintInstancePaint3.setColor(-1);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(6.8563f, 4.5f);
                pathInstancePath.lineTo(17.1435f, 4.5f);
                pathInstancePath.cubicTo(19.1519f, 4.5f, 20.8392f, 6.0964f, 21.061f, 8.20654f);
                pathInstancePath.lineTo(21.9869f, 17.0153f);
                pathInstancePath.cubicTo(22.116f, 18.2435f, 21.2787f, 19.3498f, 20.1168f, 19.4863f);
                pathInstancePath.cubicTo(20.0392f, 19.4954f, 19.9612f, 19.5f, 19.8831f, 19.5f);
                pathInstancePath.lineTo(19.4773f, 19.5f);
                pathInstancePath.cubicTo(18.2229f, 19.5f, 17.0198f, 18.9732f, 16.1328f, 18.0355f);
                pathInstancePath.lineTo(14.6914f, 16.5118f);
                pathInstancePath.cubicTo(13.9776f, 15.7573f, 13.0094f, 15.3333f, 11.9999f, 15.3333f);
                pathInstancePath.cubicTo(10.9904f, 15.3333f, 10.0222f, 15.7573f, 9.30842f, 16.5118f);
                pathInstancePath.lineTo(7.86704f, 18.0355f);
                pathInstancePath.cubicTo(6.98001f, 18.9732f, 5.77694f, 19.5f, 4.52249f, 19.5f);
                pathInstancePath.lineTo(4.11673f, 19.5f);
                pathInstancePath.cubicTo(2.94769f, 19.5f, 2.0f, 18.4982f, 2.0f, 17.2624f);
                pathInstancePath.cubicTo(2.0f, 17.1798f, 2.00432f, 17.0973f, 2.01295f, 17.0153f);
                pathInstancePath.lineTo(2.93883f, 8.20654f);
                pathInstancePath.cubicTo(3.16062f, 6.0964f, 4.84787f, 4.5f, 6.8563f, 4.5f);
                pathInstancePath.close();
                pathInstancePath.moveTo(7.0f, 9.3f);
                pathInstancePath.lineTo(7.0f, 7.5f);
                pathInstancePath.lineTo(8.2f, 7.5f);
                pathInstancePath.lineTo(8.2f, 9.3f);
                pathInstancePath.lineTo(9.99999f, 9.3f);
                pathInstancePath.lineTo(9.99999f, 10.5f);
                pathInstancePath.lineTo(8.2f, 10.5f);
                pathInstancePath.lineTo(8.2f, 12.3f);
                pathInstancePath.lineTo(7.0f, 12.3f);
                pathInstancePath.lineTo(7.0f, 10.5f);
                pathInstancePath.lineTo(5.19999f, 10.5f);
                pathInstancePath.lineTo(5.19999f, 9.3f);
                pathInstancePath.lineTo(7.0f, 9.3f);
                pathInstancePath.close();
                pathInstancePath.moveTo(16.4f, 12.3f);
                pathInstancePath.cubicTo(17.7255f, 12.3f, 18.8f, 11.2255f, 18.8f, 9.9f);
                pathInstancePath.cubicTo(18.8f, 8.57452f, 17.7255f, 7.5f, 16.4f, 7.5f);
                pathInstancePath.cubicTo(15.0745f, 7.5f, 14.0f, 8.57452f, 14.0f, 9.9f);
                pathInstancePath.cubicTo(14.0f, 11.2255f, 15.0745f, 12.3f, 16.4f, 12.3f);
                pathInstancePath.close();
                pathInstancePath.moveTo(16.4f, 11.0965f);
                pathInstancePath.cubicTo(15.7373f, 11.0965f, 15.2f, 10.5593f, 15.2f, 9.89655f);
                pathInstancePath.cubicTo(15.2f, 9.23381f, 15.7373f, 8.69655f, 16.4f, 8.69655f);
                pathInstancePath.cubicTo(17.0627f, 8.69655f, 17.6f, 9.23381f, 17.6f, 9.89655f);
                pathInstancePath.cubicTo(17.6f, 10.5593f, 17.0627f, 11.0965f, 16.4f, 11.0965f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
