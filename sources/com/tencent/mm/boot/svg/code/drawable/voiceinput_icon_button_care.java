package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class voiceinput_icon_button_care extends c {
    private final int width = 189;
    private final int height = 189;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 189;
        }
        if (i16 != 2) {
            return 0;
        }
        Canvas canvas = (Canvas) objArr[0];
        Looper looper = (Looper) objArr[1];
        Matrix matrixInstanceMatrix = c.instanceMatrix(looper);
        float[] fArrInstanceMatrixArray = c.instanceMatrixArray(looper);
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
        paintInstancePaint3.setColor(-16676542);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(94.5f, 0.0f);
        pathInstancePath.cubicTo(146.69092f, 0.0f, 189.0f, 42.30909f, 189.0f, 94.5f);
        pathInstancePath.cubicTo(189.0f, 146.69092f, 146.69092f, 189.0f, 94.5f, 189.0f);
        pathInstancePath.cubicTo(42.30909f, 189.0f, 0.0f, 146.69092f, 0.0f, 94.5f);
        pathInstancePath.cubicTo(0.0f, 42.30909f, 42.30909f, 0.0f, 94.5f, 0.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 0.8660254f, -0.5f, 59.728077f, 0.5f, 0.8660254f, -34.824978f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(98.173996f, 132.51166f);
        pathInstancePath2.lineTo(95.49956f, 138.75635f);
        pathInstancePath2.cubicTo(95.34553f, 139.11601f, 94.92909f, 139.2827f, 94.56943f, 139.12866f);
        pathInstancePath2.cubicTo(94.40209f, 139.057f, 94.26877f, 138.92368f, 94.197105f, 138.75635f);
        pathInstancePath2.lineTo(91.52267f, 132.51166f);
        pathInstancePath2.lineTo(98.173996f, 132.51166f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(71.56867f, 82.34297f);
        pathInstancePath2.lineTo(71.56867f, 92.5091f);
        pathInstancePath2.cubicTo(71.56867f, 105.366104f, 81.99133f, 115.788765f, 94.848335f, 115.788765f);
        pathInstancePath2.cubicTo(107.70533f, 115.788765f, 118.12799f, 105.366104f, 118.12799f, 92.5091f);
        pathInstancePath2.lineTo(118.12799f, 82.34297f);
        pathInstancePath2.lineTo(124.77932f, 82.34297f);
        pathInstancePath2.lineTo(124.77932f, 92.546936f);
        pathInstancePath2.cubicTo(124.77932f, 107.953156f, 113.13948f, 120.64075f, 98.17429f, 122.29521f);
        pathInstancePath2.lineTo(98.173996f, 129.16708f);
        pathInstancePath2.lineTo(91.52267f, 129.16708f);
        pathInstancePath2.lineTo(91.52237f, 122.29521f);
        pathInstancePath2.cubicTo(76.55718f, 120.64075f, 64.91734f, 107.953156f, 64.91734f, 92.546936f);
        pathInstancePath2.lineTo(64.91734f, 82.34297f);
        pathInstancePath2.lineTo(71.56867f, 82.34297f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(94.848335f, 48.89718f);
        pathInstancePath2.cubicTo(104.031906f, 48.89718f, 111.47666f, 56.341934f, 111.47666f, 65.525505f);
        pathInstancePath2.lineTo(111.47666f, 92.471275f);
        pathInstancePath2.cubicTo(111.47666f, 101.65485f, 104.031906f, 109.09961f, 94.848335f, 109.09961f);
        pathInstancePath2.cubicTo(85.66476f, 109.09961f, 78.22f, 101.65485f, 78.22f, 92.471275f);
        pathInstancePath2.lineTo(78.22f, 65.525505f);
        pathInstancePath2.cubicTo(78.22f, 56.341934f, 85.66476f, 48.89718f, 94.848335f, 48.89718f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
