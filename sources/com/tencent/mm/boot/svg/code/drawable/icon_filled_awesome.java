package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_filled_awesome extends c {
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
            pathInstancePath.moveTo(12.664062f, 19.394531f);
            pathInstancePath.cubicTo(18.523438f, 13.535156f, 28.019531f, 13.535156f, 33.878906f, 19.394531f);
            pathInstancePath.cubicTo(34.42578f, 19.941406f, 35.132812f, 20.625f, 36.0f, 21.441406f);
            pathInstancePath.cubicTo(36.867188f, 20.625f, 37.57422f, 19.941406f, 38.121094f, 19.394531f);
            pathInstancePath.cubicTo(43.98047f, 13.535156f, 53.476562f, 13.535156f, 59.335938f, 19.394531f);
            pathInstancePath.cubicTo(65.13672f, 25.195312f, 65.19141f, 34.57422f, 59.496094f, 40.441406f);
            pathInstancePath.lineTo(38.121094f, 61.820312f);
            pathInstancePath.cubicTo(36.94922f, 62.992188f, 35.05078f, 62.992188f, 33.878906f, 61.820312f);
            pathInstancePath.lineTo(12.503906f, 40.445312f);
            pathInstancePath.cubicTo(6.808594f, 34.57422f, 6.863281f, 25.195312f, 12.664062f, 19.394531f);
            pathInstancePath.close();
            pathInstancePath.moveTo(12.664062f, 19.394531f);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
