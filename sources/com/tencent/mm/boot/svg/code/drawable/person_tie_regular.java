package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class person_tie_regular extends c {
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
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(12.0f, 15.0f);
                pathInstancePath.lineTo(11.0f, 18.0f);
                pathInstancePath.lineTo(12.0f, 19.0f);
                pathInstancePath.lineTo(13.0f, 18.0f);
                pathInstancePath.lineTo(12.0f, 15.0f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-16777216);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(2.5f, 20.0f);
                pathInstancePath2.lineTo(2.5f, 19.3155f);
                pathInstancePath2.cubicTo(2.5f, 18.6304f, 2.99815f, 17.8319f, 3.6141f, 17.5313f);
                pathInstancePath2.lineTo(9.27445f, 14.7691f);
                pathInstancePath2.cubicTo(10.0954f, 14.3685f, 10.2863f, 13.4813f, 9.69345f, 12.7786f);
                pathInstancePath2.lineTo(9.33191f, 12.3501f);
                pathInstancePath2.cubicTo(8.59632f, 11.4783f, 8.0f, 9.8495f, 8.0f, 8.70929f);
                pathInstancePath2.lineTo(8.0f, 6.99958f);
                pathInstancePath2.cubicTo(8.0f, 4.79067f, 9.79536f, 3.0f, 12.0f, 3.0f);
                pathInstancePath2.cubicTo(14.2091f, 3.0f, 16.0f, 4.79298f, 16.0f, 7.00021f);
                pathInstancePath2.lineTo(16.0f, 8.71019f);
                pathInstancePath2.cubicTo(16.0f, 9.8493f, 15.4009f, 11.4829f, 14.6681f, 12.3516f);
                pathInstancePath2.lineTo(14.3066f, 12.7801f);
                pathInstancePath2.cubicTo(13.717f, 13.479f, 13.9012f, 14.3684f, 14.7255f, 14.7705f);
                pathInstancePath2.lineTo(20.3859f, 17.5316f);
                pathInstancePath2.cubicTo(21.0012f, 17.8317f, 21.5f, 18.6252f, 21.5f, 19.3155f);
                pathInstancePath2.lineTo(21.5f, 20.0f);
                pathInstancePath2.cubicTo(21.5f, 20.5523f, 21.0523f, 21.0f, 20.5f, 21.0f);
                pathInstancePath2.lineTo(3.5f, 21.0f);
                pathInstancePath2.cubicTo(2.94772f, 21.0f, 2.5f, 20.5523f, 2.5f, 20.0f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(20.3f, 19.8f);
                pathInstancePath2.lineTo(20.3f, 19.3155f);
                pathInstancePath2.cubicTo(20.3f, 19.0861f, 20.0647f, 18.71f, 19.8598f, 18.6101f);
                pathInstancePath2.lineTo(14.1995f, 15.849f);
                pathInstancePath2.cubicTo(12.6729f, 15.1044f, 12.2956f, 13.3029f, 13.3893f, 12.0064f);
                pathInstancePath2.lineTo(13.7509f, 11.5778f);
                pathInstancePath2.cubicTo(14.3022f, 10.9243f, 14.8f, 9.56439f, 14.8f, 8.71019f);
                pathInstancePath2.lineTo(14.8f, 7.00021f);
                pathInstancePath2.cubicTo(14.8f, 5.45491f, 13.5456f, 4.2f, 12.0f, 4.2f);
                pathInstancePath2.cubicTo(10.4563f, 4.2f, 9.2f, 5.4552f, 9.2f, 6.99958f);
                pathInstancePath2.lineTo(9.2f, 8.70929f);
                pathInstancePath2.cubicTo(9.2f, 9.56566f, 9.69575f, 10.9205f, 10.2491f, 11.5763f);
                pathInstancePath2.lineTo(10.6106f, 12.0048f);
                pathInstancePath2.cubicTo(11.7066f, 13.3039f, 11.3252f, 15.1037f, 9.80072f, 15.8476f);
                pathInstancePath2.lineTo(4.14037f, 18.6098f);
                pathInstancePath2.cubicTo(3.93702f, 18.709f, 3.7f, 19.0887f, 3.7f, 19.3155f);
                pathInstancePath2.lineTo(3.7f, 19.8f);
                pathInstancePath2.lineTo(20.3f, 19.8f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
