package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_ocr extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
        }
        if (i16 != 2) {
            return 0;
        }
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
        paintInstancePaint4.setColor(-436207616);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(12.6f, 48.0f);
        pathInstancePath2.lineTo(12.6f, 59.4f);
        pathInstancePath2.lineTo(24.0f, 59.4f);
        pathInstancePath2.lineTo(24.0f, 63.0f);
        pathInstancePath2.lineTo(12.0f, 63.0f);
        pathInstancePath2.cubicTo(10.461493f, 63.0f, 9.193479f, 61.84188f, 9.020184f, 60.349865f);
        pathInstancePath2.lineTo(9.0f, 60.0f);
        pathInstancePath2.lineTo(9.0f, 48.0f);
        pathInstancePath2.lineTo(12.6f, 48.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(63.0f, 48.0f);
        pathInstancePath2.lineTo(63.0f, 60.0f);
        pathInstancePath2.cubicTo(63.0f, 61.656853f, 61.656853f, 63.0f, 60.0f, 63.0f);
        pathInstancePath2.lineTo(48.0f, 63.0f);
        pathInstancePath2.lineTo(48.0f, 59.4f);
        pathInstancePath2.lineTo(59.4f, 59.4f);
        pathInstancePath2.lineTo(59.4f, 48.0f);
        pathInstancePath2.lineTo(63.0f, 48.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(38.55f, 21.0f);
        pathInstancePath2.lineTo(48.9f, 49.5f);
        pathInstancePath2.lineTo(44.544f, 49.5f);
        pathInstancePath2.lineTo(42.033f, 42.6f);
        pathInstancePath2.lineTo(29.982f, 42.6f);
        pathInstancePath2.lineTo(27.471f, 49.5f);
        pathInstancePath2.lineTo(23.1f, 49.5f);
        pathInstancePath2.lineTo(33.48f, 21.0f);
        pathInstancePath2.lineTo(38.55f, 21.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(36.009f, 26.042032f);
        pathInstancePath2.lineTo(31.29f, 39.0f);
        pathInstancePath2.lineTo(40.722f, 39.0f);
        pathInstancePath2.lineTo(36.009f, 26.042032f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(24.0f, 9.0f);
        pathInstancePath2.lineTo(24.0f, 12.6f);
        pathInstancePath2.lineTo(12.6f, 12.6f);
        pathInstancePath2.lineTo(12.6f, 24.0f);
        pathInstancePath2.lineTo(9.0f, 24.0f);
        pathInstancePath2.lineTo(9.0f, 12.0f);
        pathInstancePath2.cubicTo(9.0f, 10.343145f, 10.343145f, 9.0f, 12.0f, 9.0f);
        pathInstancePath2.lineTo(24.0f, 9.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(60.0f, 9.0f);
        pathInstancePath2.cubicTo(61.53851f, 9.0f, 62.806522f, 10.15812f, 62.979816f, 11.650137f);
        pathInstancePath2.lineTo(63.0f, 12.0f);
        pathInstancePath2.lineTo(63.0f, 24.0f);
        pathInstancePath2.lineTo(59.4f, 24.0f);
        pathInstancePath2.lineTo(59.4f, 12.6f);
        pathInstancePath2.lineTo(48.0f, 12.6f);
        pathInstancePath2.lineTo(48.0f, 9.0f);
        pathInstancePath2.lineTo(60.0f, 9.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
