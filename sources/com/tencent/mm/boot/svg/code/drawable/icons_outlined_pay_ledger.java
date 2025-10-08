package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_pay_ledger extends c {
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
            pathInstancePath.lineTo(12.0f, 66.0f);
            pathInstancePath.cubicTo(10.343145f, 66.0f, 9.0f, 64.65685f, 9.0f, 63.0f);
            pathInstancePath.lineTo(9.0f, 9.0f);
            pathInstancePath.cubicTo(9.0f, 7.343146f, 10.343145f, 6.0f, 12.0f, 6.0f);
            pathInstancePath.lineTo(60.0f, 6.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(19.799f, 9.599f);
            pathInstancePath.lineTo(12.6f, 9.6f);
            pathInstancePath.lineTo(12.6f, 62.4f);
            pathInstancePath.lineTo(19.799f, 62.4f);
            pathInstancePath.lineTo(19.799f, 9.599f);
            pathInstancePath.close();
            pathInstancePath.moveTo(59.4f, 9.6f);
            pathInstancePath.lineTo(23.4f, 9.599f);
            pathInstancePath.lineTo(23.4f, 62.4f);
            pathInstancePath.lineTo(59.4f, 62.4f);
            pathInstancePath.lineTo(59.4f, 9.6f);
            pathInstancePath.close();
            pathInstancePath.moveTo(35.7f, 29.7f);
            pathInstancePath.lineTo(40.5f, 39.3f);
            pathInstancePath.lineTo(42.9f, 39.3f);
            pathInstancePath.lineTo(47.7f, 29.7f);
            pathInstancePath.lineTo(52.2f, 29.7f);
            pathInstancePath.lineTo(47.4f, 39.3f);
            pathInstancePath.lineTo(52.2f, 39.300037f);
            pathInstancePath.lineTo(52.2f, 42.900036f);
            pathInstancePath.lineTo(43.5f, 42.9f);
            pathInstancePath.lineTo(43.5f, 46.2f);
            pathInstancePath.lineTo(52.2f, 46.2f);
            pathInstancePath.lineTo(52.2f, 49.8f);
            pathInstancePath.lineTo(43.5f, 49.8f);
            pathInstancePath.lineTo(43.500072f, 55.2f);
            pathInstancePath.lineTo(39.90007f, 55.2f);
            pathInstancePath.lineTo(39.9f, 49.8f);
            pathInstancePath.lineTo(31.2f, 49.8f);
            pathInstancePath.lineTo(31.2f, 46.2f);
            pathInstancePath.lineTo(39.9f, 46.2f);
            pathInstancePath.lineTo(39.9f, 42.9f);
            pathInstancePath.lineTo(31.2f, 42.900036f);
            pathInstancePath.lineTo(31.2f, 39.300037f);
            pathInstancePath.lineTo(36.0f, 39.3f);
            pathInstancePath.lineTo(31.2f, 29.7f);
            pathInstancePath.lineTo(35.7f, 29.7f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
