package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class vip_filled_new extends c {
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
                paintInstancePaint3.setColor(-436207616);
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(11.137f, 2.20425f);
                pathInstancePath.cubicTo(11.6136f, 1.93182f, 12.3867f, 1.93202f, 12.863f, 2.20425f);
                pathInstancePath.lineTo(20.137f, 6.36221f);
                pathInstancePath.cubicTo(20.6136f, 6.63464f, 21.0f, 7.29759f, 21.0f, 7.83273f);
                pathInstancePath.lineTo(21.0f, 16.1673f);
                pathInstancePath.cubicTo(21.0f, 16.707f, 20.6133f, 17.3656f, 20.137f, 17.6378f);
                pathInstancePath.lineTo(12.863f, 21.7958f);
                pathInstancePath.cubicTo(12.3864f, 22.0682f, 11.6133f, 22.068f, 11.137f, 21.7958f);
                pathInstancePath.lineTo(3.86296f, 17.6378f);
                pathInstancePath.cubicTo(3.38636f, 17.3654f, 3.0f, 16.7024f, 3.0f, 16.1673f);
                pathInstancePath.lineTo(3.0f, 7.83273f);
                pathInstancePath.cubicTo(3.0f, 7.29301f, 3.38672f, 6.63443f, 3.86296f, 6.36221f);
                pathInstancePath.lineTo(11.137f, 2.20425f);
                pathInstancePath.close();
                pathInstancePath.moveTo(14.2241f, 8.96858f);
                pathInstancePath.cubicTo(14.2241f, 10.3319f, 13.2283f, 11.4372f, 12.0f, 11.4372f);
                pathInstancePath.cubicTo(10.7716f, 11.4372f, 9.7758f, 10.3319f, 9.7758f, 8.96858f);
                pathInstancePath.cubicTo(9.7758f, 7.60522f, 10.7716f, 6.5f, 12.0f, 6.5f);
                pathInstancePath.cubicTo(13.2283f, 6.5f, 14.2241f, 7.60522f, 14.2241f, 8.96858f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.0f, 16.4292f);
                pathInstancePath.cubicTo(16.4108f, 16.4292f, 16.8f, 16.2746f, 16.8f, 15.1496f);
                pathInstancePath.cubicTo(16.8f, 14.0245f, 15.1135f, 12.26f, 12.0f, 12.26f);
                pathInstancePath.cubicTo(8.88644f, 12.26f, 7.19995f, 14.0096f, 7.19995f, 15.1496f);
                pathInstancePath.cubicTo(7.19995f, 16.2895f, 7.58914f, 16.4292f, 12.0f, 16.4292f);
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
