package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_screen_effect_regular extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(10.6666f, 18.6666f);
        pathInstancePath.cubicTo(12.6013f, 18.6666f, 14.2151f, 20.0401f, 14.5863f, 21.8651f);
        pathInstancePath.lineTo(29.3333f, 21.8666f);
        pathInstancePath.lineTo(29.3333f, 23.4666f);
        pathInstancePath.lineTo(14.5866f, 23.4667f);
        pathInstancePath.cubicTo(14.2159f, 25.2924f, 12.6017f, 26.6666f, 10.6666f, 26.6666f);
        pathInstancePath.cubicTo(8.7315f, 26.6666f, 7.11733f, 25.2924f, 6.74667f, 23.4667f);
        pathInstancePath.lineTo(2.66663f, 23.4666f);
        pathInstancePath.lineTo(2.66663f, 21.8666f);
        pathInstancePath.lineTo(6.74694f, 21.8651f);
        pathInstancePath.cubicTo(7.11812f, 20.0401f, 8.73198f, 18.6666f, 10.6666f, 18.6666f);
        pathInstancePath.close();
        pathInstancePath.moveTo(10.6666f, 20.2666f);
        pathInstancePath.cubicTo(9.34114f, 20.2666f, 8.26663f, 21.3411f, 8.26663f, 22.6666f);
        pathInstancePath.cubicTo(8.26663f, 23.9921f, 9.34114f, 25.0666f, 10.6666f, 25.0666f);
        pathInstancePath.cubicTo(11.9921f, 25.0666f, 13.0666f, 23.9921f, 13.0666f, 22.6666f);
        pathInstancePath.cubicTo(13.0666f, 21.3411f, 11.9921f, 20.2666f, 10.6666f, 20.2666f);
        pathInstancePath.close();
        pathInstancePath.moveTo(21.3333f, 5.33325f);
        pathInstancePath.cubicTo(24.0068f, 5.33325f, 26.2209f, 7.30046f, 26.607f, 9.86635f);
        pathInstancePath.lineTo(29.3333f, 9.86659f);
        pathInstancePath.lineTo(29.3333f, 11.4666f);
        pathInstancePath.lineTo(26.6072f, 11.4655f);
        pathInstancePath.cubicTo(26.2217f, 14.032f, 24.0073f, 15.9999f, 21.3333f, 15.9999f);
        pathInstancePath.cubicTo(18.6593f, 15.9999f, 16.4449f, 14.032f, 16.0594f, 11.4655f);
        pathInstancePath.lineTo(2.66663f, 11.4666f);
        pathInstancePath.lineTo(2.66663f, 9.86659f);
        pathInstancePath.lineTo(16.0596f, 9.86635f);
        pathInstancePath.cubicTo(16.4457f, 7.30046f, 18.6598f, 5.33325f, 21.3333f, 5.33325f);
        pathInstancePath.close();
        pathInstancePath.moveTo(21.3333f, 6.93325f);
        pathInstancePath.cubicTo(19.2714f, 6.93325f, 17.6f, 8.60472f, 17.6f, 10.6666f);
        pathInstancePath.cubicTo(17.6f, 12.7284f, 19.2714f, 14.3999f, 21.3333f, 14.3999f);
        pathInstancePath.cubicTo(23.3952f, 14.3999f, 25.0666f, 12.7284f, 25.0666f, 10.6666f);
        pathInstancePath.cubicTo(25.0666f, 8.60472f, 23.3952f, 6.93325f, 21.3333f, 6.93325f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
