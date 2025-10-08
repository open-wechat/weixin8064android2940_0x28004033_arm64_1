package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_tool extends c {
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-2565928);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(24.0f, 0.0f);
        pathInstancePath.lineTo(24.0f, 24.0f);
        pathInstancePath.lineTo(0.0f, 24.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.saveLayerAlpha(null, 0, 31);
        canvas.drawPath(pathInstancePath, c.instancePaint(paintInstancePaint3, looper));
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-436207616);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(4.6f, 3.4f);
        pathInstancePath2.lineTo(9.4f, 3.4f);
        pathInstancePath2.cubicTo(10.283655f, 3.4f, 11.0f, 4.1163445f, 11.0f, 5.0f);
        pathInstancePath2.lineTo(11.0f, 9.8f);
        pathInstancePath2.cubicTo(11.0f, 10.683656f, 10.283655f, 11.4f, 9.4f, 11.4f);
        pathInstancePath2.lineTo(4.6f, 11.4f);
        pathInstancePath2.cubicTo(3.7163444f, 11.4f, 3.0f, 10.683656f, 3.0f, 9.8f);
        pathInstancePath2.lineTo(3.0f, 5.0f);
        pathInstancePath2.cubicTo(3.0f, 4.1163445f, 3.7163444f, 3.4f, 4.6f, 3.4f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(14.2f, 13.0f);
        pathInstancePath2.lineTo(19.0f, 13.0f);
        pathInstancePath2.cubicTo(19.883656f, 13.0f, 20.6f, 13.716345f, 20.6f, 14.6f);
        pathInstancePath2.lineTo(20.6f, 19.4f);
        pathInstancePath2.cubicTo(20.6f, 20.283655f, 19.883656f, 21.0f, 19.0f, 21.0f);
        pathInstancePath2.lineTo(14.2f, 21.0f);
        pathInstancePath2.cubicTo(13.316344f, 21.0f, 12.6f, 20.283655f, 12.6f, 19.4f);
        pathInstancePath2.lineTo(12.6f, 14.6f);
        pathInstancePath2.cubicTo(12.6f, 13.716345f, 13.316344f, 13.0f, 14.2f, 13.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(4.6f, 13.0f);
        pathInstancePath2.lineTo(9.4f, 13.0f);
        pathInstancePath2.cubicTo(10.283655f, 13.0f, 11.0f, 13.716345f, 11.0f, 14.6f);
        pathInstancePath2.lineTo(11.0f, 19.4f);
        pathInstancePath2.cubicTo(11.0f, 20.283655f, 10.283655f, 21.0f, 9.4f, 21.0f);
        pathInstancePath2.lineTo(4.6f, 21.0f);
        pathInstancePath2.cubicTo(3.7163444f, 21.0f, 3.0f, 20.283655f, 3.0f, 19.4f);
        pathInstancePath2.lineTo(3.0f, 14.6f);
        pathInstancePath2.cubicTo(3.0f, 13.716345f, 3.7163444f, 13.0f, 4.6f, 13.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(17.70292f, 3.2699792f);
        pathInstancePath2.lineTo(20.67277f, 6.2398276f);
        pathInstancePath2.cubicTo(21.219503f, 6.786562f, 21.219503f, 7.6729927f, 20.67277f, 8.219727f);
        pathInstancePath2.lineTo(17.70292f, 11.189575f);
        pathInstancePath2.cubicTo(17.156187f, 11.736309f, 16.269756f, 11.736309f, 15.723022f, 11.189575f);
        pathInstancePath2.lineTo(12.753174f, 8.219727f);
        pathInstancePath2.cubicTo(12.20644f, 7.6729927f, 12.20644f, 6.786562f, 12.753174f, 6.2398276f);
        pathInstancePath2.lineTo(15.723022f, 3.2699792f);
        pathInstancePath2.cubicTo(16.269756f, 2.7232454f, 17.156187f, 2.7232454f, 17.70292f, 3.2699792f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
