package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class favorites_filled extends c {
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
                pathInstancePath.moveTo(20.1991f, 6.40021f);
                pathInstancePath.lineTo(12.0f, 11.134f);
                pathInstancePath.lineTo(3.80086f, 6.4002f);
                pathInstancePath.cubicTo(3.80086f, 6.4002f, 8.85382f, 3.50937f, 11.137f, 2.20425f);
                pathInstancePath.cubicTo(11.6136f, 1.93182f, 12.3867f, 1.93202f, 12.863f, 2.20425f);
                pathInstancePath.cubicTo(15.0845f, 3.4741f, 20.1991f, 6.40021f, 20.1991f, 6.40021f);
                pathInstancePath.close();
                pathInstancePath.moveTo(20.9896f, 7.67586f);
                pathInstancePath.cubicTo(20.9896f, 7.67586f, 20.9896f, 13.5f, 21.0f, 16.1673f);
                pathInstancePath.cubicTo(21.0f, 16.707f, 20.6133f, 17.3656f, 20.137f, 17.6378f);
                pathInstancePath.cubicTo(17.7706f, 18.9905f, 12.75f, 21.8529f, 12.75f, 21.8529f);
                pathInstancePath.lineTo(12.75f, 12.433f);
                pathInstancePath.lineTo(20.9896f, 7.67586f);
                pathInstancePath.close();
                pathInstancePath.moveTo(11.25f, 21.8529f);
                pathInstancePath.cubicTo(11.25f, 21.8529f, 6.27728f, 18.9727f, 3.86296f, 17.6378f);
                pathInstancePath.cubicTo(3.38636f, 17.3654f, 3.0f, 16.7024f, 3.0f, 16.1673f);
                pathInstancePath.cubicTo(3.0f, 13.4078f, 3.01026f, 7.6758f, 3.01026f, 7.6758f);
                pathInstancePath.lineTo(11.25f, 12.433f);
                pathInstancePath.lineTo(11.25f, 21.8529f);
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
