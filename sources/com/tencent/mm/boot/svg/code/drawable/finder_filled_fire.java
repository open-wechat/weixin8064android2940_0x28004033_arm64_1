package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_filled_fire extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(11.875f, 21.5f);
            pathInstancePath.cubicTo(16.224243f, 21.5f, 19.75f, 18.477922f, 19.75f, 14.75f);
            pathInstancePath.cubicTo(19.75f, 12.579542f, 18.554852f, 10.648348f, 16.69787f, 9.413545f);
            pathInstancePath.cubicTo(16.3116f, 11.465161f, 15.224228f, 12.390485f, 14.618286f, 12.736572f);
            pathInstancePath.cubicTo(17.311035f, 5.655957f, 11.27872f, 2.0f, 10.050639f, 2.0f);
            pathInstancePath.cubicTo(11.5f, 5.9606447f, 7.5165544f, 8.84056f, 6.077288f, 10.181915f);
            pathInstancePath.cubicTo(4.7875156f, 11.383947f, 4.0f, 12.988145f, 4.0f, 14.75f);
            pathInstancePath.cubicTo(4.0f, 18.477922f, 7.525758f, 21.5f, 11.875f, 21.5f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-2565928);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(0.0f, 0.0f);
            pathInstancePath2.lineTo(24.0f, 0.0f);
            pathInstancePath2.lineTo(24.0f, 24.0f);
            pathInstancePath2.lineTo(0.0f, 24.0f);
            pathInstancePath2.lineTo(0.0f, 0.0f);
            pathInstancePath2.close();
            canvas.saveLayerAlpha(null, 0, 31);
            canvas.drawPath(pathInstancePath2, c.instancePaint(paintInstancePaint4, looper));
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
