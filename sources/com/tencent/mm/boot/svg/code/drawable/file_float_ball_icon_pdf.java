package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class file_float_ball_icon_pdf extends c {
    private final int width = 48;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 48;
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-1686720);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(48.0f, 0.0f);
        pathInstancePath.lineTo(48.0f, 48.0f);
        pathInstancePath.lineTo(0.0f, 48.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(9.44873f, 18.021973f);
        pathInstancePath2.lineTo(14.105469f, 18.021973f);
        pathInstancePath2.cubicTo(16.487793f, 18.021973f, 18.139648f, 19.640625f, 18.139648f, 22.03125f);
        pathInstancePath2.cubicTo(18.139648f, 24.421875f, 16.437988f, 26.040527f, 14.01416f, 26.040527f);
        pathInstancePath2.lineTo(11.590332f, 26.040527f);
        pathInstancePath2.lineTo(11.590332f, 30.0f);
        pathInstancePath2.lineTo(9.44873f, 30.0f);
        pathInstancePath2.lineTo(9.44873f, 18.021973f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(11.590332f, 19.773438f);
        pathInstancePath2.lineTo(11.590332f, 24.313965f);
        pathInstancePath2.lineTo(13.532715f, 24.313965f);
        pathInstancePath2.cubicTo(15.068359f, 24.313965f, 15.964844f, 23.483887f, 15.964844f, 22.03125f);
        pathInstancePath2.cubicTo(15.964844f, 20.595215f, 15.07666f, 19.773438f, 13.541016f, 19.773438f);
        pathInstancePath2.lineTo(11.590332f, 19.773438f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(19.700195f, 18.021973f);
        pathInstancePath2.lineTo(24.074707f, 18.021973f);
        pathInstancePath2.cubicTo(27.652344f, 18.021973f, 29.769043f, 20.188477f, 29.769043f, 23.981934f);
        pathInstancePath2.cubicTo(29.769043f, 27.77539f, 27.660645f, 30.0f, 24.074707f, 30.0f);
        pathInstancePath2.lineTo(19.700195f, 30.0f);
        pathInstancePath2.lineTo(19.700195f, 18.021973f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(21.841797f, 19.831543f);
        pathInstancePath2.lineTo(21.841797f, 28.19043f);
        pathInstancePath2.lineTo(23.850586f, 28.19043f);
        pathInstancePath2.cubicTo(26.257812f, 28.19043f, 27.585938f, 26.721191f, 27.585938f, 23.990234f);
        pathInstancePath2.cubicTo(27.585938f, 21.309082f, 26.24121f, 19.831543f, 23.850586f, 19.831543f);
        pathInstancePath2.lineTo(21.841797f, 19.831543f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(33.612305f, 30.0f);
        pathInstancePath2.lineTo(31.470703f, 30.0f);
        pathInstancePath2.lineTo(31.470703f, 18.021973f);
        pathInstancePath2.lineTo(39.10742f, 18.021973f);
        pathInstancePath2.lineTo(39.10742f, 19.831543f);
        pathInstancePath2.lineTo(33.612305f, 19.831543f);
        pathInstancePath2.lineTo(33.612305f, 23.367676f);
        pathInstancePath2.lineTo(38.634277f, 23.367676f);
        pathInstancePath2.lineTo(38.634277f, 25.11084f);
        pathInstancePath2.lineTo(33.612305f, 25.11084f);
        pathInstancePath2.lineTo(33.612305f, 30.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
