package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class magnifying_glass_regular extends c {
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
                pathInstancePath.moveTo(15.4529f, 16.4014f);
                pathInstancePath.cubicTo(14.2428f, 17.4001f, 12.6915f, 18.0f, 11.0f, 18.0f);
                pathInstancePath.cubicTo(7.134f, 18.0f, 4.0f, 14.866f, 4.0f, 11.0f);
                pathInstancePath.cubicTo(4.0f, 7.134f, 7.134f, 4.0f, 11.0f, 4.0f);
                pathInstancePath.cubicTo(14.866f, 4.0f, 18.0f, 7.134f, 18.0f, 11.0f);
                pathInstancePath.cubicTo(18.0f, 12.7425f, 17.3633f, 14.3363f, 16.3099f, 15.5614f);
                pathInstancePath.lineTo(20.4243f, 19.6757f);
                pathInstancePath.lineTo(19.5757f, 20.5243f);
                pathInstancePath.lineTo(15.4529f, 16.4014f);
                pathInstancePath.close();
                pathInstancePath.moveTo(16.8f, 11.0f);
                pathInstancePath.cubicTo(16.8f, 14.2033f, 14.2033f, 16.8f, 11.0f, 16.8f);
                pathInstancePath.cubicTo(7.79674f, 16.8f, 5.2f, 14.2033f, 5.2f, 11.0f);
                pathInstancePath.cubicTo(5.2f, 7.79676f, 7.79674f, 5.20001f, 11.0f, 5.20001f);
                pathInstancePath.cubicTo(14.2033f, 5.20001f, 16.8f, 7.79676f, 16.8f, 11.0f);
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
