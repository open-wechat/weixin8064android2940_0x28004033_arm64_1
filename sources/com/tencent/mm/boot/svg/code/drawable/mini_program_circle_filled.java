package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class mini_program_circle_filled extends c {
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
                pathInstancePath.moveTo(2.0f, 12.0f);
                pathInstancePath.cubicTo(2.0f, 17.5228f, 6.47715f, 22.0f, 12.0f, 22.0f);
                pathInstancePath.cubicTo(17.5228f, 22.0f, 22.0f, 17.5228f, 22.0f, 12.0f);
                pathInstancePath.cubicTo(22.0f, 6.47715f, 17.5228f, 2.0f, 12.0f, 2.0f);
                pathInstancePath.cubicTo(6.47715f, 2.0f, 2.0f, 6.47715f, 2.0f, 12.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(15.0061f, 12.7242f);
                pathInstancePath.lineTo(15.1787f, 12.7198f);
                pathInstancePath.cubicTo(16.7498f, 12.4466f, 17.8818f, 11.2075f, 17.8818f, 9.72727f);
                pathInstancePath.cubicTo(17.8818f, 8.04739f, 16.3866f, 6.7f, 14.5515f, 6.7f);
                pathInstancePath.cubicTo(12.7164f, 6.7f, 11.2212f, 8.04739f, 11.2212f, 9.72727f);
                pathInstancePath.lineTo(11.2212f, 14.2727f);
                pathInstancePath.cubicTo(11.2212f, 15.1038f, 10.4162f, 15.7909f, 9.4f, 15.7909f);
                pathInstancePath.cubicTo(8.38376f, 15.7909f, 7.57879f, 15.1038f, 7.57879f, 14.2727f);
                pathInstancePath.cubicTo(7.57879f, 13.6121f, 8.10106f, 13.0213f, 8.86433f, 12.8371f);
                pathInstancePath.cubicTo(9.20564f, 12.7518f, 9.51898f, 12.5042f, 9.64544f, 12.2091f);
                pathInstancePath.cubicTo(9.66569f, 12.1699f, 9.68311f, 12.1186f, 9.69213f, 12.0645f);
                pathInstancePath.cubicTo(9.6986f, 12.0257f, 9.70016f, 11.9959f, 9.7f, 11.9388f);
                pathInstancePath.cubicTo(9.7f, 11.5655f, 9.38777f, 11.3061f, 8.97576f, 11.3061f);
                pathInstancePath.lineTo(8.85454f, 11.3061f);
                pathInstancePath.cubicTo(7.25945f, 11.5453f, 6.1f, 12.7991f, 6.1f, 14.2727f);
                pathInstancePath.cubicTo(6.1f, 15.9526f, 7.59521f, 17.3f, 9.4303f, 17.3f);
                pathInstancePath.cubicTo(11.2654f, 17.3f, 12.7606f, 15.9526f, 12.7606f, 14.2727f);
                pathInstancePath.lineTo(12.7606f, 9.72727f);
                pathInstancePath.cubicTo(12.7606f, 8.89618f, 13.5656f, 8.20909f, 14.5818f, 8.20909f);
                pathInstancePath.cubicTo(15.5981f, 8.20909f, 16.403f, 8.89618f, 16.403f, 9.72727f);
                pathInstancePath.cubicTo(16.403f, 10.4133f, 15.8864f, 11.0076f, 15.1175f, 11.1932f);
                pathInstancePath.cubicTo(14.7684f, 11.2707f, 14.4702f, 11.5089f, 14.3364f, 11.8212f);
                pathInstancePath.cubicTo(14.1243f, 12.2982f, 14.4623f, 12.7242f, 15.0061f, 12.7242f);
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
