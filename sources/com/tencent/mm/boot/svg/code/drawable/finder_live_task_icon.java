package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_task_icon extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 16;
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
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(12.3332f, 12.6308f);
            pathInstancePath.cubicTo(12.2266f, 12.6582f, 12.1149f, 12.6728f, 11.9998f, 12.6728f);
            pathInstancePath.lineTo(3.6665f, 12.6728f);
            pathInstancePath.lineTo(3.6665f, 13.6666f);
            pathInstancePath.lineTo(11.9998f, 13.6666f);
            pathInstancePath.cubicTo(12.1839f, 13.6666f, 12.3332f, 13.5173f, 12.3332f, 13.3333f);
            pathInstancePath.lineTo(12.3332f, 12.6308f);
            pathInstancePath.close();
            pathInstancePath.moveTo(2.6665f, 1.33325f);
            pathInstancePath.lineTo(11.9998f, 1.33325f);
            pathInstancePath.cubicTo(12.7362f, 1.33325f, 13.3332f, 1.93021f, 13.3332f, 2.66659f);
            pathInstancePath.lineTo(13.3332f, 13.3333f);
            pathInstancePath.cubicTo(13.3332f, 14.0696f, 12.7362f, 14.6666f, 11.9998f, 14.6666f);
            pathInstancePath.lineTo(2.6665f, 14.6666f);
            pathInstancePath.lineTo(2.6665f, 1.33325f);
            pathInstancePath.close();
            pathInstancePath.moveTo(4.6665f, 2.33325f);
            pathInstancePath.lineTo(4.6665f, 11.6666f);
            pathInstancePath.lineTo(5.6665f, 11.6666f);
            pathInstancePath.lineTo(5.6665f, 2.33325f);
            pathInstancePath.lineTo(4.6665f, 2.33325f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
