package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class game_add_icon extends c {
    private final int width = 12;
    private final int height = 11;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 12;
        }
        if (i16 == 1) {
            return 11;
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
            paintInstancePaint3.setColor(Integer.MIN_VALUE);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(6.49984f, 0.166748f);
            pathInstancePath.lineTo(5.49984f, 0.166748f);
            pathInstancePath.lineTo(5.49984f, 5.00008f);
            pathInstancePath.lineTo(0.666504f, 5.00008f);
            pathInstancePath.lineTo(0.666504f, 6.00008f);
            pathInstancePath.lineTo(5.49984f, 6.00008f);
            pathInstancePath.lineTo(5.49984f, 10.8334f);
            pathInstancePath.lineTo(6.49984f, 10.8334f);
            pathInstancePath.lineTo(6.49984f, 6.00008f);
            pathInstancePath.lineTo(11.3332f, 6.00008f);
            pathInstancePath.lineTo(11.3332f, 5.00008f);
            pathInstancePath.lineTo(6.49984f, 5.00008f);
            pathInstancePath.lineTo(6.49984f, 0.166748f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
