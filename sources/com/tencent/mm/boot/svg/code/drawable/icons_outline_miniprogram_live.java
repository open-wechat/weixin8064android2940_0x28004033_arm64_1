package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outline_miniprogram_live extends c {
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
            pathInstancePath.moveTo(9.601562f, 20.101562f);
            pathInstancePath.lineTo(9.601562f, 51.898438f);
            pathInstancePath.lineTo(47.398438f, 51.898438f);
            pathInstancePath.lineTo(47.398438f, 20.101562f);
            pathInstancePath.close();
            pathInstancePath.moveTo(9.0f, 16.5f);
            pathInstancePath.lineTo(48.0f, 16.5f);
            pathInstancePath.cubicTo(49.65625f, 16.5f, 51.0f, 17.84375f, 51.0f, 19.5f);
            pathInstancePath.lineTo(51.0f, 52.5f);
            pathInstancePath.cubicTo(51.0f, 54.15625f, 49.65625f, 55.5f, 48.0f, 55.5f);
            pathInstancePath.lineTo(9.0f, 55.5f);
            pathInstancePath.cubicTo(7.34375f, 55.5f, 6.0f, 54.15625f, 6.0f, 52.5f);
            pathInstancePath.lineTo(6.0f, 19.5f);
            pathInstancePath.cubicTo(6.0f, 17.84375f, 7.34375f, 16.5f, 9.0f, 16.5f);
            pathInstancePath.close();
            pathInstancePath.moveTo(57.601562f, 40.26953f);
            pathInstancePath.lineTo(65.39844f, 46.507812f);
            pathInstancePath.lineTo(65.39844f, 25.492188f);
            pathInstancePath.lineTo(57.601562f, 31.730469f);
            pathInstancePath.close();
            pathInstancePath.moveTo(54.0f, 30.0f);
            pathInstancePath.lineTo(64.125f, 21.898438f);
            pathInstancePath.cubicTo(65.41797f, 20.863281f, 67.30859f, 21.074219f, 68.34375f, 22.367188f);
            pathInstancePath.cubicTo(68.76953f, 22.898438f, 69.0f, 23.5625f, 69.0f, 24.242188f);
            pathInstancePath.lineTo(69.0f, 47.757812f);
            pathInstancePath.cubicTo(69.0f, 49.414062f, 67.65625f, 50.757812f, 66.0f, 50.757812f);
            pathInstancePath.cubicTo(65.32031f, 50.757812f, 64.65625f, 50.527344f, 64.125f, 50.101562f);
            pathInstancePath.lineTo(54.0f, 42.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(54.0f, 30.0f);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(21.0f, 28.199219f);
            pathInstancePath2.cubicTo(21.0f, 30.023438f, 19.523438f, 31.5f, 17.699219f, 31.5f);
            pathInstancePath2.cubicTo(15.878906f, 31.5f, 14.398438f, 30.023438f, 14.398438f, 28.199219f);
            pathInstancePath2.cubicTo(14.398438f, 26.378906f, 15.878906f, 24.898438f, 17.699219f, 24.898438f);
            pathInstancePath2.cubicTo(19.523438f, 24.898438f, 21.0f, 26.378906f, 21.0f, 28.199219f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(21.0f, 28.199219f);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
