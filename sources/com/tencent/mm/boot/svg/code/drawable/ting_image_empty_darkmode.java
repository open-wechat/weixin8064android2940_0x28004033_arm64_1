package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class ting_image_empty_darkmode extends c {
    private final int width = 400;
    private final int height = 400;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 400;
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
            paintInstancePaint3.setColor(-14803426);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 0.0f);
            pathInstancePath.lineTo(400.0f, 0.0f);
            pathInstancePath.lineTo(400.0f, 400.0f);
            pathInstancePath.lineTo(0.0f, 400.0f);
            pathInstancePath.lineTo(0.0f, 0.0f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(436207615);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(248.343f, 163.025f);
            pathInstancePath2.cubicTo(235.729f, 152.744f, 223.114f, 154.129f, 213.708f, 144.285f);
            pathInstancePath2.cubicTo(211.01f, 141.369f, 209.552f, 137.942f, 209.114f, 134.296f);
            pathInstancePath2.cubicTo(208.312f, 129.848f, 203.645f, 128.973f, 200.656f, 130.796f);
            pathInstancePath2.cubicTo(200.437f, 130.942f, 200.291f, 131.088f, 200.072f, 131.233f);
            pathInstancePath2.cubicTo(199.635f, 131.598f, 199.27f, 132.035f, 198.979f, 132.473f);
            pathInstancePath2.cubicTo(197.447f, 134.588f, 196.427f, 137.723f, 196.427f, 142.098f);
            pathInstancePath2.lineTo(196.427f, 200.285f);
            pathInstancePath2.cubicTo(196.062f, 218.806f, 192.927f, 218.296f, 176.812f, 222.379f);
            pathInstancePath2.cubicTo(164.197f, 225.588f, 153.697f, 234.046f, 153.77f, 247.025f);
            pathInstancePath2.cubicTo(153.843f, 260.004f, 165.291f, 270.796f, 178.562f, 270.431f);
            pathInstancePath2.cubicTo(211.447f, 269.556f, 211.01f, 235.358f, 210.937f, 221.213f);
            pathInstancePath2.lineTo(210.937f, 169.515f);
            pathInstancePath2.cubicTo(210.937f, 162.223f, 215.895f, 164.046f, 225.229f, 167.473f);
            pathInstancePath2.lineTo(225.156f, 167.473f);
            pathInstancePath2.cubicTo(226.541f, 167.91f, 227.927f, 168.421f, 229.312f, 168.785f);
            pathInstancePath2.cubicTo(235.875f, 171.41f, 243.385f, 174.546f, 245.791f, 180.963f);
            pathInstancePath2.cubicTo(248.854f, 190.66f, 242.364f, 199.483f, 232.885f, 203.931f);
            pathInstancePath2.cubicTo(231.5f, 204.588f, 232.01f, 206.702f, 233.541f, 206.702f);
            pathInstancePath2.cubicTo(254.833f, 206.629f, 268.031f, 178.338f, 248.27f, 163.025f);
            pathInstancePath2.lineTo(248.343f, 163.025f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
