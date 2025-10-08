package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class volume_on_filled extends c {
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
                pathInstancePath.moveTo(8.5f, 8.4999f);
                pathInstancePath.lineTo(12.3f, 4.6999f);
                pathInstancePath.cubicTo(12.7f, 4.2999f, 13.3f, 4.2999f, 13.7f, 4.6999f);
                pathInstancePath.cubicTo(13.9f, 4.8999f, 14.0f, 5.0999f, 14.0f, 5.3999f);
                pathInstancePath.lineTo(14.0f, 18.5999f);
                pathInstancePath.cubicTo(14.0f, 19.1999f, 13.6f, 19.5999f, 13.0f, 19.5999f);
                pathInstancePath.cubicTo(12.7f, 19.5999f, 12.5f, 19.4999f, 12.3f, 19.2999f);
                pathInstancePath.lineTo(8.5f, 15.4999f);
                pathInstancePath.lineTo(4.0f, 15.4999f);
                pathInstancePath.cubicTo(3.4f, 15.4999f, 3.0f, 15.0999f, 3.0f, 14.4999f);
                pathInstancePath.lineTo(3.0f, 9.4999f);
                pathInstancePath.cubicTo(3.0f, 8.8999f, 3.4f, 8.4999f, 4.0f, 8.4999f);
                pathInstancePath.lineTo(8.5f, 8.4999f);
                pathInstancePath.close();
                pathInstancePath.moveTo(18.1001f, 16.7999f);
                pathInstancePath.lineTo(19.2001f, 17.8999f);
                pathInstancePath.lineTo(19.3001f, 17.7999f);
                pathInstancePath.cubicTo(20.9001f, 16.1999f, 21.7001f, 14.1999f, 21.7001f, 11.9999f);
                pathInstancePath.cubicTo(21.7001f, 9.79985f, 20.8001f, 7.69985f, 19.3001f, 6.19985f);
                pathInstancePath.lineTo(19.2001f, 6.09985f);
                pathInstancePath.lineTo(18.1001f, 7.19985f);
                pathInstancePath.lineTo(18.2001f, 7.29985f);
                pathInstancePath.cubicTo(19.4001f, 8.59985f, 20.1001f, 10.1999f, 20.1001f, 11.9999f);
                pathInstancePath.cubicTo(20.1001f, 13.7999f, 19.5001f, 15.3999f, 18.2001f, 16.6999f);
                pathInstancePath.lineTo(18.1001f, 16.7999f);
                pathInstancePath.close();
                pathInstancePath.moveTo(16.1001f, 14.7999f);
                pathInstancePath.lineTo(17.2001f, 15.8999f);
                pathInstancePath.lineTo(17.3001f, 15.7999f);
                pathInstancePath.cubicTo(18.3001f, 14.7999f, 18.9001f, 13.3999f, 18.9001f, 11.9999f);
                pathInstancePath.cubicTo(18.9001f, 10.5999f, 18.3001f, 9.19985f, 17.3001f, 8.19985f);
                pathInstancePath.lineTo(17.2001f, 8.09985f);
                pathInstancePath.lineTo(16.1001f, 9.19985f);
                pathInstancePath.lineTo(16.2001f, 9.29985f);
                pathInstancePath.cubicTo(16.9001f, 9.99985f, 17.3001f, 10.9999f, 17.3001f, 11.9999f);
                pathInstancePath.cubicTo(17.3001f, 12.9999f, 16.9001f, 13.9999f, 16.2001f, 14.6999f);
                pathInstancePath.lineTo(16.1001f, 14.7999f);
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
