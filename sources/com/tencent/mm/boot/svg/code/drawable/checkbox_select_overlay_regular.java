package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class checkbox_select_overlay_regular extends c {
    private final int width = 26;
    private final int height = 26;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 26;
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
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(13.0f, 1.0f);
            pathInstancePath.cubicTo(19.6274f, 1.0f, 25.0f, 6.37258f, 25.0f, 13.0f);
            pathInstancePath.cubicTo(25.0f, 19.6274f, 19.6274f, 25.0f, 13.0f, 25.0f);
            pathInstancePath.cubicTo(6.37258f, 25.0f, 1.0f, 19.6274f, 1.0f, 13.0f);
            pathInstancePath.cubicTo(1.0f, 6.37258f, 6.37258f, 1.0f, 13.0f, 1.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(11.2422f, 15.876f);
            pathInstancePath.lineTo(7.94238f, 12.5762f);
            pathInstancePath.lineTo(7.0f, 13.5186f);
            pathInstancePath.lineTo(10.7715f, 17.29f);
            pathInstancePath.cubicTo(11.0318f, 17.5502f, 11.4536f, 17.5502f, 11.7139f, 17.29f);
            pathInstancePath.lineTo(19.7275f, 9.27637f);
            pathInstancePath.lineTo(18.7852f, 8.33301f);
            pathInstancePath.lineTo(11.2422f, 15.876f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
