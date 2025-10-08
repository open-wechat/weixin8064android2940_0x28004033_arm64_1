package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_pay_ledger extends c {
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(60.0f, 6.0f);
            pathInstancePath.cubicTo(61.656853f, 6.0f, 63.0f, 7.343146f, 63.0f, 9.0f);
            pathInstancePath.lineTo(63.0f, 63.0f);
            pathInstancePath.cubicTo(63.0f, 64.65685f, 61.656853f, 66.0f, 60.0f, 66.0f);
            pathInstancePath.lineTo(24.0f, 66.0f);
            pathInstancePath.lineTo(24.0f, 6.0f);
            pathInstancePath.lineTo(60.0f, 6.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(18.0f, 6.0f);
            pathInstancePath.lineTo(18.0f, 66.0f);
            pathInstancePath.lineTo(12.0f, 66.0f);
            pathInstancePath.cubicTo(10.343145f, 66.0f, 9.0f, 64.65685f, 9.0f, 63.0f);
            pathInstancePath.lineTo(9.0f, 9.0f);
            pathInstancePath.cubicTo(9.0f, 7.343146f, 10.343145f, 6.0f, 12.0f, 6.0f);
            pathInstancePath.lineTo(18.0f, 6.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(39.0f, 31.5f);
            pathInstancePath.lineTo(33.0f, 31.5f);
            pathInstancePath.lineTo(37.5f, 40.5f);
            pathInstancePath.lineTo(33.0f, 40.5f);
            pathInstancePath.lineTo(33.0f, 45.0f);
            pathInstancePath.lineTo(41.25f, 45.0f);
            pathInstancePath.lineTo(41.25f, 48.0f);
            pathInstancePath.lineTo(33.0f, 48.0f);
            pathInstancePath.lineTo(33.0f, 52.5f);
            pathInstancePath.lineTo(41.25f, 52.5f);
            pathInstancePath.lineTo(41.25f, 57.0f);
            pathInstancePath.lineTo(45.75f, 57.0f);
            pathInstancePath.lineTo(45.75f, 52.5f);
            pathInstancePath.lineTo(54.0f, 52.5f);
            pathInstancePath.lineTo(54.0f, 48.0f);
            pathInstancePath.lineTo(45.75f, 48.0f);
            pathInstancePath.lineTo(45.75f, 45.0f);
            pathInstancePath.lineTo(54.0f, 45.0f);
            pathInstancePath.lineTo(54.0f, 40.5f);
            pathInstancePath.lineTo(49.5f, 40.5f);
            pathInstancePath.lineTo(54.0f, 31.5f);
            pathInstancePath.lineTo(48.0f, 31.5f);
            pathInstancePath.lineTo(43.5f, 40.5f);
            pathInstancePath.lineTo(39.0f, 31.5f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
