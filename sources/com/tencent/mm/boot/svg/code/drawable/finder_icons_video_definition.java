package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_icons_video_definition extends c {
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
            pathInstancePath.moveTo(60.0f, 12.0f);
            pathInstancePath.cubicTo(61.65625f, 12.0f, 63.0f, 13.34375f, 63.0f, 15.0f);
            pathInstancePath.lineTo(63.0f, 57.0f);
            pathInstancePath.cubicTo(63.0f, 58.65625f, 61.65625f, 60.0f, 60.0f, 60.0f);
            pathInstancePath.lineTo(12.0f, 60.0f);
            pathInstancePath.cubicTo(10.34375f, 60.0f, 9.0f, 58.65625f, 9.0f, 57.0f);
            pathInstancePath.lineTo(9.0f, 15.0f);
            pathInstancePath.cubicTo(9.0f, 13.34375f, 10.34375f, 12.0f, 12.0f, 12.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(59.398438f, 15.601562f);
            pathInstancePath.lineTo(12.601562f, 15.601562f);
            pathInstancePath.lineTo(12.601562f, 56.398438f);
            pathInstancePath.lineTo(12.613281f, 56.398438f);
            pathInstancePath.lineTo(59.398438f, 15.703125f);
            pathInstancePath.close();
            pathInstancePath.moveTo(59.398438f, 20.476562f);
            pathInstancePath.lineTo(18.097656f, 56.398438f);
            pathInstancePath.lineTo(28.613281f, 56.398438f);
            pathInstancePath.lineTo(59.398438f, 28.660156f);
            pathInstancePath.close();
            pathInstancePath.moveTo(59.398438f, 33.507812f);
            pathInstancePath.lineTo(33.98828f, 56.398438f);
            pathInstancePath.lineTo(42.535156f, 56.398438f);
            pathInstancePath.lineTo(59.398438f, 41.42578f);
            pathInstancePath.close();
            pathInstancePath.moveTo(59.398438f, 46.23828f);
            pathInstancePath.lineTo(47.95703f, 56.398438f);
            pathInstancePath.lineTo(59.398438f, 56.398438f);
            pathInstancePath.close();
            pathInstancePath.moveTo(59.398438f, 46.23828f);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
