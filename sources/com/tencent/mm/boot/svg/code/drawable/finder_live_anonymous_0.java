package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_anonymous_0 extends c {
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(24.0f, 0.0f);
        pathInstancePath.lineTo(24.0f, 24.0f);
        pathInstancePath.lineTo(0.0f, 24.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(17.0f, 12.0f);
        pathInstancePath2.cubicTo(19.761423f, 12.0f, 22.0f, 14.238576f, 22.0f, 17.0f);
        pathInstancePath2.cubicTo(22.0f, 19.761423f, 19.761423f, 22.0f, 17.0f, 22.0f);
        pathInstancePath2.cubicTo(14.238576f, 22.0f, 12.0f, 19.761423f, 12.0f, 17.0f);
        pathInstancePath2.cubicTo(12.0f, 14.238576f, 14.238576f, 12.0f, 17.0f, 12.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(13.9221945f, 14.770833f);
        pathInstancePath2.cubicTo(13.467889f, 15.397004f, 13.2f, 16.167217f, 13.2f, 17.0f);
        pathInstancePath2.cubicTo(13.2f, 19.098682f, 14.901318f, 20.8f, 17.0f, 20.8f);
        pathInstancePath2.cubicTo(17.832783f, 20.8f, 18.602997f, 20.53211f, 19.229166f, 20.077806f);
        pathInstancePath2.lineTo(13.9221945f, 14.770833f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(21.0f, 4.0f);
        pathInstancePath2.cubicTo(21.552284f, 4.0f, 22.0f, 4.4477153f, 22.0f, 5.0f);
        pathInstancePath2.lineTo(22.000792f, 13.334314f);
        pathInstancePath2.cubicTo(21.65948f, 12.869475f, 21.254915f, 12.453972f, 20.799784f, 12.100487f);
        pathInstancePath2.lineTo(20.8f, 5.2f);
        pathInstancePath2.lineTo(3.2f, 5.2f);
        pathInstancePath2.lineTo(3.2f, 18.8f);
        pathInstancePath2.lineTo(11.065645f, 18.801044f);
        pathInstancePath2.cubicTo(11.193127f, 19.221645f, 11.3640995f, 19.623339f, 11.573329f, 20.000893f);
        pathInstancePath2.lineTo(3.0f, 20.0f);
        pathInstancePath2.cubicTo(2.4477153f, 20.0f, 2.0f, 19.552284f, 2.0f, 19.0f);
        pathInstancePath2.lineTo(2.0f, 5.0f);
        pathInstancePath2.cubicTo(2.0f, 4.4477153f, 2.4477153f, 4.0f, 3.0f, 4.0f);
        pathInstancePath2.lineTo(21.0f, 4.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(17.0f, 13.2f);
        pathInstancePath2.cubicTo(16.167217f, 13.2f, 15.397004f, 13.467889f, 14.770833f, 13.9221945f);
        pathInstancePath2.lineTo(20.077806f, 19.229166f);
        pathInstancePath2.cubicTo(20.53211f, 18.602997f, 20.8f, 17.832783f, 20.8f, 17.0f);
        pathInstancePath2.cubicTo(20.8f, 14.901318f, 19.098682f, 13.2f, 17.0f, 13.2f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(9.0f, 7.4f);
        pathInstancePath2.cubicTo(10.268768f, 7.4f, 11.28421f, 8.472286f, 11.28421f, 9.77787f);
        pathInstancePath2.lineTo(11.28421f, 10.53786f);
        pathInstancePath2.cubicTo(11.28421f, 11.231911f, 11.062039f, 12.056151f, 10.682667f, 12.530843f);
        pathInstancePath2.lineTo(10.538f, 12.711f);
        pathInstancePath2.lineTo(11.916993f, 13.44899f);
        pathInstancePath2.cubicTo(11.688365f, 13.775646f, 11.490423f, 14.125358f, 11.327351f, 14.493942f);
        pathInstancePath2.lineTo(9.963494f, 13.76478f);
        pathInstancePath2.cubicTo(9.27614f, 13.410871f, 9.1104765f, 12.575939f, 9.593034f, 11.972137f);
        pathInstancePath2.lineTo(9.745258f, 11.781667f);
        pathInstancePath2.cubicTo(9.93169f, 11.548393f, 10.08421f, 10.982551f, 10.08421f, 10.53786f);
        pathInstancePath2.lineTo(10.08421f, 9.77787f);
        pathInstancePath2.cubicTo(10.08421f, 9.120852f, 9.59097f, 8.6f, 9.0f, 8.6f);
        pathInstancePath2.cubicTo(8.409793f, 8.6f, 7.9157896f, 9.120989f, 7.9157896f, 9.777592f);
        pathInstancePath2.lineTo(7.9157896f, 10.537462f);
        pathInstancePath2.cubicTo(7.9157896f, 10.969663f, 8.076574f, 11.540281f, 8.269466f, 11.781605f);
        pathInstancePath2.lineTo(8.421691f, 11.97205f);
        pathInstancePath2.cubicTo(8.90522f, 12.576984f, 8.737739f, 13.411173f, 8.058296f, 13.761096f);
        pathInstancePath2.lineTo(5.743846f, 14.991766f);
        pathInstancePath2.cubicTo(5.687162f, 15.020964f, 5.6f, 15.168342f, 5.6f, 15.251317f);
        pathInstancePath2.lineTo(5.6f, 15.4f);
        pathInstancePath2.lineTo(11.008459f, 15.399856f);
        pathInstancePath2.cubicTo(10.905475f, 15.786457f, 10.838913f, 16.187918f, 10.8126745f, 16.600336f);
        pathInstancePath2.lineTo(5.4210525f, 16.6f);
        pathInstancePath2.cubicTo(4.857141f, 16.6f, 4.4f, 16.142859f, 4.4f, 15.578947f);
        pathInstancePath2.lineTo(4.4f, 15.251317f);
        pathInstancePath2.cubicTo(4.4f, 14.725102f, 4.7325215f, 14.162857f, 5.1873903f, 13.928613f);
        pathInstancePath2.lineTo(7.476f, 12.71f);
        pathInstancePath2.lineTo(7.332108f, 12.530844f);
        pathInstancePath2.cubicTo(6.9883437f, 12.100767f, 6.7641373f, 11.38406f, 6.7227335f, 10.746536f);
        pathInstancePath2.lineTo(6.7157893f, 10.537462f);
        pathInstancePath2.lineTo(6.7157893f, 9.777592f);
        pathInstancePath2.cubicTo(6.7157893f, 8.472099f, 7.732358f, 7.4f, 9.0f, 7.4f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(19.0f, 9.4f);
        pathInstancePath2.lineTo(19.0f, 10.6f);
        pathInstancePath2.lineTo(13.0f, 10.6f);
        pathInstancePath2.lineTo(13.0f, 9.4f);
        pathInstancePath2.lineTo(19.0f, 9.4f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
