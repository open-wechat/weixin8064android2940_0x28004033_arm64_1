package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class sns_icons_filled_top extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(38.335938f, 21.878906f);
            pathInstancePath.lineTo(56.546875f, 40.09375f);
            pathInstancePath.cubicTo(57.71875f, 41.26172f, 57.71875f, 43.164062f, 56.546875f, 44.335938f);
            pathInstancePath.cubicTo(55.984375f, 44.898438f, 55.222656f, 45.214844f, 54.42578f, 45.214844f);
            pathInstancePath.lineTo(48.214844f, 45.214844f);
            pathInstancePath.lineTo(48.214844f, 63.0f);
            pathInstancePath.cubicTo(48.214844f, 64.65625f, 46.871094f, 66.0f, 45.214844f, 66.0f);
            pathInstancePath.lineTo(27.214844f, 66.0f);
            pathInstancePath.cubicTo(25.554688f, 66.0f, 24.214844f, 64.65625f, 24.214844f, 63.0f);
            pathInstancePath.lineTo(24.214844f, 45.214844f);
            pathInstancePath.lineTo(18.0f, 45.214844f);
            pathInstancePath.cubicTo(16.34375f, 45.214844f, 15.0f, 43.871094f, 15.0f, 42.214844f);
            pathInstancePath.cubicTo(15.0f, 41.41797f, 15.316406f, 40.65625f, 15.878906f, 40.09375f);
            pathInstancePath.lineTo(34.09375f, 21.878906f);
            pathInstancePath.cubicTo(35.26172f, 20.707031f, 37.164062f, 20.707031f, 38.335938f, 21.878906f);
            pathInstancePath.close();
            pathInstancePath.moveTo(60.0f, 9.0f);
            pathInstancePath.lineTo(60.0f, 15.0f);
            pathInstancePath.lineTo(12.0f, 15.0f);
            pathInstancePath.lineTo(12.0f, 9.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(60.0f, 9.0f);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
