package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_tencentmeeting_logo extends c {
    private final int width = 40;
    private final int height = 40;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 40;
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
        paintInstancePaint3.setColor(-1);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(33.421936f, 23.540632f);
        pathInstancePath.lineTo(30.371902f, 26.590569f);
        pathInstancePath.lineTo(25.19693f, 21.415598f);
        pathInstancePath.lineTo(20.010904f, 26.60172f);
        pathInstancePath.lineTo(15.488806f, 22.079622f);
        pathInstancePath.lineTo(20.33928f, 17.229147f);
        pathInstancePath.lineTo(20.689379f, 16.886322f);
        pathInstancePath.lineTo(20.685791f, 16.882637f);
        pathInstancePath.lineTo(25.19693f, 12.371497f);
        pathInstancePath.lineTo(33.421837f, 20.596403f);
        pathInstancePath.cubicTo(34.233562f, 21.40813f, 34.233562f, 22.728907f, 33.421936f, 23.540632f);
        pathInstancePath.lineTo(33.421936f, 23.540632f);
        pathInstancePath.close();
        pathInstancePath.moveTo(6.57815f, 23.54073f);
        pathInstancePath.cubicTo(5.7664237f, 22.728907f, 5.7664237f, 21.40813f, 6.578053f, 20.596403f);
        pathInstancePath.lineTo(14.803057f, 12.371593f);
        pathInstancePath.lineTo(19.314198f, 16.882734f);
        pathInstancePath.lineTo(14.803057f, 21.393873f);
        pathInstancePath.lineTo(9.617321f, 26.579706f);
        pathInstancePath.lineTo(6.57815f, 23.54073f);
        pathInstancePath.close();
        pathInstancePath.moveTo(34.107685f, 19.910656f);
        pathInstancePath.lineTo(25.19693f, 11.0f);
        pathInstancePath.lineTo(20.000042f, 16.196888f);
        pathInstancePath.lineTo(14.803057f, 11.0f);
        pathInstancePath.lineTo(5.8923044f, 19.910656f);
        pathInstancePath.cubicTo(4.702549f, 21.100508f, 4.702549f, 23.036528f, 5.8924017f, 24.226477f);
        pathInstancePath.lineTo(9.617321f, 27.951202f);
        pathInstancePath.lineTo(14.803057f, 22.765371f);
        pathInstancePath.lineTo(20.010904f, 27.973314f);
        pathInstancePath.lineTo(25.19693f, 22.787191f);
        pathInstancePath.lineTo(30.371902f, 27.962065f);
        pathInstancePath.lineTo(34.107685f, 24.22638f);
        pathInstancePath.cubicTo(35.29744f, 23.036528f, 35.29744f, 21.100508f, 34.107685f, 19.910656f);
        pathInstancePath.lineTo(34.107685f, 19.910656f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
