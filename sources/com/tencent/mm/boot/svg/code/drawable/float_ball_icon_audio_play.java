package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class float_ball_icon_audio_play extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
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
                pathInstancePath.moveTo(19.860521f, 9.206012f);
                pathInstancePath.lineTo(61.052155f, 32.744087f);
                pathInstancePath.cubicTo(62.850346f, 33.771626f, 63.475082f, 36.062332f, 62.447544f, 37.86052f);
                pathInstancePath.cubicTo(62.115334f, 38.441887f, 61.633522f, 38.923702f, 61.052155f, 39.255913f);
                pathInstancePath.lineTo(19.860521f, 62.793987f);
                pathInstancePath.cubicTo(18.06233f, 63.821526f, 15.7716255f, 63.19679f, 14.744088f, 61.398598f);
                pathInstancePath.cubicTo(14.420307f, 60.83198f, 14.25f, 60.190678f, 14.25f, 59.538074f);
                pathInstancePath.lineTo(14.25f, 12.461924f);
                pathInstancePath.cubicTo(14.25f, 10.390856f, 15.928932f, 8.711924f, 18.0f, 8.711924f);
                pathInstancePath.cubicTo(18.652601f, 8.711924f, 19.293905f, 8.882231f, 19.860521f, 9.206012f);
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
