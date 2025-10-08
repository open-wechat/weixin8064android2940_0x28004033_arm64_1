package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_volume_up extends c {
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
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(11.3f, 4.7f);
                pathInstancePath.cubicTo(11.7f, 4.3f, 12.3f, 4.3f, 12.7f, 4.7f);
                pathInstancePath.cubicTo(12.9f, 4.9f, 13.0f, 5.1f, 13.0f, 5.4f);
                pathInstancePath.lineTo(13.0f, 18.6f);
                pathInstancePath.cubicTo(13.0f, 19.2f, 12.6f, 19.6f, 12.0f, 19.6f);
                pathInstancePath.cubicTo(11.7f, 19.6f, 11.5f, 19.5f, 11.3f, 19.3f);
                pathInstancePath.lineTo(7.5f, 15.5f);
                pathInstancePath.lineTo(3.0f, 15.5f);
                pathInstancePath.cubicTo(2.4f, 15.5f, 2.0f, 15.1f, 2.0f, 14.5f);
                pathInstancePath.lineTo(2.0f, 9.5f);
                pathInstancePath.cubicTo(2.0f, 8.9f, 2.4f, 8.5f, 3.0f, 8.5f);
                pathInstancePath.lineTo(7.5f, 8.5f);
                pathInstancePath.lineTo(11.3f, 4.7f);
                pathInstancePath.close();
                pathInstancePath.moveTo(18.2f, 17.9f);
                pathInstancePath.lineTo(17.1f, 16.8f);
                pathInstancePath.lineTo(17.2f, 16.7f);
                pathInstancePath.cubicTo(18.5f, 15.4f, 19.1f, 13.8f, 19.1f, 12.0f);
                pathInstancePath.cubicTo(19.1f, 10.2f, 18.4f, 8.6f, 17.2f, 7.3f);
                pathInstancePath.lineTo(17.1f, 7.2f);
                pathInstancePath.lineTo(18.2f, 6.1f);
                pathInstancePath.lineTo(18.3f, 6.2f);
                pathInstancePath.cubicTo(19.8f, 7.7f, 20.7f, 9.8f, 20.7f, 12.0f);
                pathInstancePath.cubicTo(20.7f, 14.2f, 19.9f, 16.2f, 18.3f, 17.8f);
                pathInstancePath.lineTo(18.2f, 17.9f);
                pathInstancePath.close();
                pathInstancePath.moveTo(16.2f, 15.9f);
                pathInstancePath.lineTo(15.1f, 14.8f);
                pathInstancePath.lineTo(15.2f, 14.7f);
                pathInstancePath.cubicTo(15.9f, 14.0f, 16.3f, 13.0f, 16.3f, 12.0f);
                pathInstancePath.cubicTo(16.3f, 11.0f, 15.9f, 10.0f, 15.2f, 9.3f);
                pathInstancePath.lineTo(15.1f, 9.2f);
                pathInstancePath.lineTo(16.2f, 8.1f);
                pathInstancePath.lineTo(16.3f, 8.2f);
                pathInstancePath.cubicTo(17.3f, 9.2f, 17.9f, 10.6f, 17.9f, 12.0f);
                pathInstancePath.cubicTo(17.9f, 13.4f, 17.3f, 14.8f, 16.3f, 15.8f);
                pathInstancePath.lineTo(16.2f, 15.9f);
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
