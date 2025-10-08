package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class file_float_ball_icon_excel extends c {
    private final int width = 48;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 48;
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
            c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-14650554);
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
            pathInstancePath2.moveTo(16.511719f, 33.0f);
            pathInstancePath2.lineTo(22.019531f, 24.527344f);
            pathInstancePath2.lineTo(22.019531f, 24.445312f);
            pathInstancePath2.lineTo(16.558594f, 16.089844f);
            pathInstancePath2.lineTo(20.132812f, 16.089844f);
            pathInstancePath2.lineTo(24.046875f, 22.441406f);
            pathInstancePath2.lineTo(24.140625f, 22.441406f);
            pathInstancePath2.lineTo(28.101562f, 16.089844f);
            pathInstancePath2.lineTo(31.488281f, 16.089844f);
            pathInstancePath2.lineTo(25.851562f, 24.515625f);
            pathInstancePath2.lineTo(25.851562f, 24.597656f);
            pathInstancePath2.lineTo(31.394531f, 33.0f);
            pathInstancePath2.lineTo(27.914062f, 33.0f);
            pathInstancePath2.lineTo(23.929688f, 26.789062f);
            pathInstancePath2.lineTo(23.835938f, 26.789062f);
            pathInstancePath2.lineTo(19.804688f, 33.0f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
