package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class bubble_3_dot extends c {
    private final int width = 17;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 17;
        }
        if (i16 == 1) {
            return 16;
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
            paintInstancePaint3.setColor(-1946157056);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(8.77458f, 2.0f);
            pathInstancePath.cubicTo(12.4565f, 2.0f, 15.4412f, 4.53705f, 15.4412f, 7.66667f);
            pathInstancePath.cubicTo(15.4412f, 10.7963f, 12.4565f, 13.3333f, 8.77458f, 13.3333f);
            pathInstancePath.cubicTo(8.02192f, 13.3333f, 7.2984f, 13.2273f, 6.62355f, 13.0319f);
            pathInstancePath.lineTo(4.63491f, 13.9855f);
            pathInstancePath.cubicTo(4.57815f, 14.0127f, 4.51483f, 14.0233f, 4.4523f, 14.016f);
            pathInstancePath.cubicTo(4.26944f, 13.9947f, 4.13843f, 13.8293f, 4.15968f, 13.6464f);
            pathInstancePath.lineTo(4.36108f, 11.9138f);
            pathInstancePath.cubicTo(2.97924f, 10.8756f, 2.10791f, 9.3576f, 2.10791f, 7.66667f);
            pathInstancePath.cubicTo(2.10791f, 4.53705f, 5.09268f, 2.0f, 8.77458f, 2.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(8.77458f, 2.8f);
            pathInstancePath.cubicTo(5.50829f, 2.8f, 2.90791f, 5.01032f, 2.90791f, 7.66667f);
            pathInstancePath.cubicTo(2.90791f, 9.05062f, 3.61253f, 10.3507f, 4.84164f, 11.2742f);
            pathInstancePath.lineTo(5.20875f, 11.5501f);
            pathInstancePath.lineTo(5.05204f, 12.8982f);
            pathInstancePath.lineTo(6.55288f, 12.1786f);
            pathInstancePath.lineTo(6.84607f, 12.2635f);
            pathInstancePath.cubicTo(7.46027f, 12.4413f, 8.10938f, 12.5333f, 8.77458f, 12.5333f);
            pathInstancePath.cubicTo(12.0409f, 12.5333f, 14.6412f, 10.323f, 14.6412f, 7.66667f);
            pathInstancePath.cubicTo(14.6412f, 5.01032f, 12.0409f, 2.8f, 8.77458f, 2.8f);
            pathInstancePath.close();
            pathInstancePath.moveTo(6.10791f, 7.0f);
            pathInstancePath.cubicTo(6.4761f, 7.0f, 6.77458f, 7.29848f, 6.77458f, 7.66667f);
            pathInstancePath.cubicTo(6.77458f, 8.03486f, 6.4761f, 8.33333f, 6.10791f, 8.33333f);
            pathInstancePath.cubicTo(5.73972f, 8.33333f, 5.44124f, 8.03486f, 5.44124f, 7.66667f);
            pathInstancePath.cubicTo(5.44124f, 7.29848f, 5.73972f, 7.0f, 6.10791f, 7.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(8.77458f, 7.0f);
            pathInstancePath.cubicTo(9.14277f, 7.0f, 9.44124f, 7.29848f, 9.44124f, 7.66667f);
            pathInstancePath.cubicTo(9.44124f, 8.03486f, 9.14277f, 8.33333f, 8.77458f, 8.33333f);
            pathInstancePath.cubicTo(8.40639f, 8.33333f, 8.10791f, 8.03486f, 8.10791f, 7.66667f);
            pathInstancePath.cubicTo(8.10791f, 7.29848f, 8.40639f, 7.0f, 8.77458f, 7.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(11.4412f, 7.0f);
            pathInstancePath.cubicTo(11.8094f, 7.0f, 12.1079f, 7.29848f, 12.1079f, 7.66667f);
            pathInstancePath.cubicTo(12.1079f, 8.03486f, 11.8094f, 8.33333f, 11.4412f, 8.33333f);
            pathInstancePath.cubicTo(11.0731f, 8.33333f, 10.7746f, 8.03486f, 10.7746f, 7.66667f);
            pathInstancePath.cubicTo(10.7746f, 7.29848f, 11.0731f, 7.0f, 11.4412f, 7.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
