package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_bullet_follow_post extends c {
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
            c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-2565928);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 0.0f);
            pathInstancePath.lineTo(72.0f, 0.0f);
            pathInstancePath.lineTo(72.0f, 72.0f);
            pathInstancePath.lineTo(0.0f, 72.0f);
            pathInstancePath.lineTo(0.0f, 0.0f);
            pathInstancePath.close();
            canvas.saveLayerAlpha(null, 0, 31);
            canvas.drawPath(pathInstancePath, c.instancePaint(paintInstancePaint3, looper));
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-16777216);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(34.89f, 43.794f);
            pathInstancePath2.lineTo(24.9f, 43.794f);
            pathInstancePath2.lineTo(24.9f, 53.784f);
            pathInstancePath2.lineTo(18.042f, 53.784f);
            pathInstancePath2.lineTo(18.042f, 43.794f);
            pathInstancePath2.lineTo(8.052f, 43.794f);
            pathInstancePath2.lineTo(8.052f, 36.99f);
            pathInstancePath2.lineTo(18.042f, 36.99f);
            pathInstancePath2.lineTo(18.042f, 27.0f);
            pathInstancePath2.lineTo(24.9f, 27.0f);
            pathInstancePath2.lineTo(24.9f, 36.99f);
            pathInstancePath2.lineTo(34.89f, 36.99f);
            pathInstancePath2.lineTo(34.89f, 43.794f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(50.94f, 24.48f);
            pathInstancePath2.lineTo(43.26f, 29.94f);
            pathInstancePath2.lineTo(39.0f, 23.7f);
            pathInstancePath2.lineTo(51.66f, 14.28f);
            pathInstancePath2.lineTo(58.8f, 14.28f);
            pathInstancePath2.lineTo(58.8f, 57.0f);
            pathInstancePath2.lineTo(50.94f, 57.0f);
            pathInstancePath2.lineTo(50.94f, 24.48f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
