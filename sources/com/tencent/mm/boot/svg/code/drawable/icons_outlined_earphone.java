package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_earphone extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
        }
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
            pathInstancePath.moveTo(4.76075f, 12.1602f);
            pathInstancePath.cubicTo(4.83438f, 10.423f, 5.31269f, 8.83756f, 6.1084f, 7.5555f);
            pathInstancePath.cubicTo(7.36001f, 5.53887f, 9.40429f, 4.25f, 12.0009f, 4.25f);
            pathInstancePath.cubicTo(14.623f, 4.25f, 16.6597f, 5.44162f, 17.8983f, 7.38334f);
            pathInstancePath.cubicTo(18.7133f, 8.66106f, 19.1984f, 10.2913f, 19.247f, 12.1609f);
            pathInstancePath.cubicTo(19.0625f, 12.0841f, 18.8644f, 12.0308f, 18.6558f, 12.0051f);
            pathInstancePath.cubicTo(17.4788f, 11.8606f, 16.3923f, 12.6562f, 16.1746f, 13.8219f);
            pathInstancePath.lineTo(15.5293f, 17.2777f);
            pathInstancePath.cubicTo(15.2916f, 18.5511f, 16.1775f, 19.7609f, 17.4631f, 19.9188f);
            pathInstancePath.cubicTo(18.6401f, 20.0633f, 19.7266f, 19.2678f, 19.9443f, 18.1021f);
            pathInstancePath.lineTo(20.4009f, 15.6566f);
            pathInstancePath.lineTo(20.4022f, 15.6569f);
            pathInstancePath.cubicTo(20.4669f, 15.3546f, 20.5224f, 15.0544f, 20.5689f, 14.7569f);
            pathInstancePath.lineTo(20.5896f, 14.6462f);
            pathInstancePath.cubicTo(20.6063f, 14.5566f, 20.6175f, 14.4673f, 20.6233f, 14.3786f);
            pathInstancePath.cubicTo(21.0186f, 11.3717f, 20.4835f, 8.64694f, 19.1629f, 6.57666f);
            pathInstancePath.cubicTo(17.6458f, 4.19838f, 15.1297f, 2.75f, 12.0009f, 2.75f);
            pathInstancePath.cubicTo(8.84652f, 2.75f, 6.33796f, 4.34113f, 4.83391f, 6.7645f);
            pathInstancePath.cubicTo(3.35014f, 9.15519f, 2.85188f, 12.3324f, 3.58537f, 15.5949f);
            pathInstancePath.lineTo(4.0541f, 18.1053f);
            pathInstancePath.cubicTo(4.27176f, 19.271f, 5.35825f, 20.0665f, 6.53524f, 19.922f);
            pathInstancePath.cubicTo(7.82091f, 19.7642f, 8.70679f, 18.5543f, 8.46904f, 17.281f);
            pathInstancePath.lineTo(7.82377f, 13.8251f);
            pathInstancePath.cubicTo(7.60611f, 12.6594f, 6.51961f, 11.8639f, 5.34262f, 12.0084f);
            pathInstancePath.cubicTo(5.13751f, 12.0336f, 4.94257f, 12.0855f, 4.76075f, 12.1602f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
