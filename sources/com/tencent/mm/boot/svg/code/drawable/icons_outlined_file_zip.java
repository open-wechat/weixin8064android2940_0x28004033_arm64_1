package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_file_zip extends c {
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
            pathInstancePath.moveTo(57.0f, 6.0f);
            pathInstancePath.cubicTo(58.656853f, 6.0f, 60.0f, 7.343146f, 60.0f, 9.0f);
            pathInstancePath.lineTo(60.0f, 63.0f);
            pathInstancePath.cubicTo(60.0f, 64.65685f, 58.656853f, 66.0f, 57.0f, 66.0f);
            pathInstancePath.lineTo(15.0f, 66.0f);
            pathInstancePath.cubicTo(13.343145f, 66.0f, 12.0f, 64.65685f, 12.0f, 63.0f);
            pathInstancePath.lineTo(12.0f, 9.0f);
            pathInstancePath.cubicTo(12.0f, 7.343146f, 13.343145f, 6.0f, 15.0f, 6.0f);
            pathInstancePath.lineTo(57.0f, 6.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(56.4f, 9.6f);
            pathInstancePath.lineTo(39.6f, 9.599f);
            pathInstancePath.lineTo(39.6f, 15.0f);
            pathInstancePath.lineTo(36.0f, 15.0f);
            pathInstancePath.lineTo(36.0f, 9.599f);
            pathInstancePath.lineTo(15.6f, 9.6f);
            pathInstancePath.lineTo(15.6f, 62.4f);
            pathInstancePath.lineTo(56.4f, 62.4f);
            pathInstancePath.lineTo(56.4f, 9.6f);
            pathInstancePath.close();
            pathInstancePath.moveTo(39.6f, 33.0f);
            pathInstancePath.lineTo(39.6f, 46.2f);
            pathInstancePath.lineTo(32.4f, 46.2f);
            pathInstancePath.lineTo(32.4f, 39.0f);
            pathInstancePath.lineTo(36.0f, 39.0f);
            pathInstancePath.lineTo(36.0f, 33.0f);
            pathInstancePath.lineTo(39.6f, 33.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(36.0f, 27.0f);
            pathInstancePath.lineTo(36.0f, 33.0f);
            pathInstancePath.lineTo(32.4f, 33.0f);
            pathInstancePath.lineTo(32.4f, 27.0f);
            pathInstancePath.lineTo(36.0f, 27.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(39.6f, 21.0f);
            pathInstancePath.lineTo(39.6f, 27.0f);
            pathInstancePath.lineTo(36.0f, 27.0f);
            pathInstancePath.lineTo(36.0f, 21.0f);
            pathInstancePath.lineTo(39.6f, 21.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(36.0f, 15.0f);
            pathInstancePath.lineTo(36.0f, 21.0f);
            pathInstancePath.lineTo(32.4f, 21.0f);
            pathInstancePath.lineTo(32.4f, 15.0f);
            pathInstancePath.lineTo(36.0f, 15.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
