package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_multi_task_star_line_regular extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(16.1479f, 14.1107f);
        pathInstancePath.lineTo(20.2955f, 10.0677f);
        pathInstancePath.lineTo(14.5636f, 9.23482f);
        pathInstancePath.lineTo(12.0002f, 4.04081f);
        pathInstancePath.lineTo(9.43679f, 9.23482f);
        pathInstancePath.lineTo(3.70486f, 10.0677f);
        pathInstancePath.lineTo(7.85252f, 14.1107f);
        pathInstancePath.lineTo(6.87339f, 19.8195f);
        pathInstancePath.lineTo(12.0002f, 17.1241f);
        pathInstancePath.lineTo(17.127f, 19.8195f);
        pathInstancePath.lineTo(16.1479f, 14.1107f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.0002f, 18.5508f);
        pathInstancePath.lineTo(7.08356f, 21.1356f);
        pathInstancePath.cubicTo(6.56914f, 21.4061f, 5.93287f, 21.2083f, 5.66242f, 20.6939f);
        pathInstancePath.cubicTo(5.55473f, 20.489f, 5.51757f, 20.2544f, 5.55669f, 20.0263f);
        pathInstancePath.lineTo(6.49568f, 14.5516f);
        pathInstancePath.lineTo(2.51805f, 10.6743f);
        pathInstancePath.cubicTo(2.10187f, 10.2686f, 2.09335f, 9.6024f, 2.49903f, 9.18623f);
        pathInstancePath.cubicTo(2.66057f, 9.0205f, 2.87223f, 8.91265f, 3.10126f, 8.87937f);
        pathInstancePath.lineTo(8.59822f, 8.08062f);
        pathInstancePath.lineTo(11.0565f, 3.09953f);
        pathInstancePath.cubicTo(11.3137f, 2.57836f, 11.9447f, 2.36439f, 12.4659f, 2.6216f);
        pathInstancePath.cubicTo(12.6734f, 2.72402f, 12.8414f, 2.892f, 12.9438f, 3.09953f);
        pathInstancePath.lineTo(15.4022f, 8.08062f);
        pathInstancePath.lineTo(20.8991f, 8.87937f);
        pathInstancePath.cubicTo(21.4743f, 8.96295f, 21.8728f, 9.49694f, 21.7892f, 10.0721f);
        pathInstancePath.cubicTo(21.7559f, 10.3011f, 21.6481f, 10.5128f, 21.4823f, 10.6743f);
        pathInstancePath.lineTo(17.5047f, 14.5516f);
        pathInstancePath.lineTo(18.4437f, 20.0263f);
        pathInstancePath.cubicTo(18.5419f, 20.5991f, 18.1572f, 21.1431f, 17.5844f, 21.2414f);
        pathInstancePath.cubicTo(17.3563f, 21.2805f, 17.1217f, 21.2433f, 16.9168f, 21.1356f);
        pathInstancePath.lineTo(12.0002f, 18.5508f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
