package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_black_profile extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
            canvas.saveLayerAlpha(null, 204, 31);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-1);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(16.0f, 3.1f);
            pathInstancePath.cubicTo(23.124474f, 3.1f, 28.9f, 8.875526f, 28.9f, 16.0f);
            pathInstancePath.cubicTo(28.9f, 23.124474f, 23.124474f, 28.9f, 16.0f, 28.9f);
            pathInstancePath.cubicTo(8.875526f, 28.9f, 3.1f, 23.124474f, 3.1f, 16.0f);
            pathInstancePath.cubicTo(3.1f, 8.875526f, 8.875526f, 3.1f, 16.0f, 3.1f);
            pathInstancePath.close();
            pathInstancePath.moveTo(7.3629313f, 9.02724f);
            pathInstancePath.cubicTo(5.822522f, 10.932937f, 4.9f, 13.358735f, 4.9f, 16.0f);
            pathInstancePath.cubicTo(4.9f, 22.130362f, 9.869639f, 27.1f, 16.0f, 27.1f);
            pathInstancePath.cubicTo(18.641266f, 27.1f, 21.067064f, 26.177479f, 22.972761f, 24.637068f);
            pathInstancePath.close();
            pathInstancePath.moveTo(16.0f, 4.9f);
            pathInstancePath.cubicTo(13.231251f, 4.9f, 10.69927f, 5.9137244f, 8.754966f, 7.5902653f);
            pathInstancePath.lineTo(24.409735f, 23.245033f);
            pathInstancePath.cubicTo(26.086275f, 21.30073f, 27.1f, 18.76875f, 27.1f, 16.0f);
            pathInstancePath.cubicTo(27.1f, 9.869639f, 22.130362f, 4.9f, 16.0f, 4.9f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
