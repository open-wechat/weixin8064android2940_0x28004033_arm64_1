package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class bottomsheet_facebook extends c {
    private final int width = 144;
    private final int height = 144;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 144;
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
        paintInstancePaint3.setColor(-9276814);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(15.052474f, 8.0f);
        pathInstancePath.cubicTo(11.166417f, 8.0f, 8.0f, 11.165231f, 8.0f, 15.049831f);
        pathInstancePath.lineTo(8.0f, 128.9022f);
        pathInstancePath.cubicTo(8.0f, 132.78682f, 11.166417f, 135.95204f, 15.052474f, 135.95204f);
        pathInstancePath.lineTo(76.365814f, 135.95204f);
        pathInstancePath.lineTo(76.365814f, 86.41139f);
        pathInstancePath.lineTo(59.670166f, 86.41139f);
        pathInstancePath.lineTo(59.670166f, 67.084305f);
        pathInstancePath.lineTo(76.365814f, 67.084305f);
        pathInstancePath.lineTo(76.365814f, 52.840763f);
        pathInstancePath.cubicTo(76.365814f, 36.295242f, 86.488754f, 27.32709f, 101.21739f, 27.32709f);
        pathInstancePath.cubicTo(108.26987f, 27.32709f, 114.362816f, 27.854628f, 116.13793f, 28.094418f);
        pathInstancePath.lineTo(116.13793f, 45.35931f);
        pathInstancePath.lineTo(105.91904f, 45.35931f);
        pathInstancePath.cubicTo(97.90704f, 45.35931f, 96.32384f, 49.147995f, 96.32384f, 54.759087f);
        pathInstancePath.lineTo(96.32384f, 67.084305f);
        pathInstancePath.lineTo(115.46627f, 67.084305f);
        pathInstancePath.lineTo(112.97151f, 86.41139f);
        pathInstancePath.lineTo(96.32384f, 86.41139f);
        pathInstancePath.lineTo(96.32384f, 136.0f);
        pathInstancePath.lineTo(128.94753f, 136.0f);
        pathInstancePath.cubicTo(132.83359f, 136.0f, 136.0f, 132.83476f, 136.0f, 128.95016f);
        pathInstancePath.lineTo(136.0f, 15.049831f);
        pathInstancePath.cubicTo(136.0f, 11.117272f, 132.88156f, 8.0f, 128.94753f, 8.0f);
        pathInstancePath.lineTo(15.052474f, 8.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
