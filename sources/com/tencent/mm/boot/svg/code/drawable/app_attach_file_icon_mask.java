package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_attach_file_icon_mask extends c {
    private final int width = 90;
    private final int height = 90;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 90;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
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
                paintInstancePaint3.setColor(-1);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(14.0f, 0.0f);
                pathInstancePath.cubicTo(12.343145f, 3.043592E-16f, 11.0f, 1.3431457f, 11.0f, 3.0f);
                pathInstancePath.lineTo(11.0f, 87.0f);
                pathInstancePath.cubicTo(11.0f, 88.65685f, 12.343145f, 90.0f, 14.0f, 90.0f);
                pathInstancePath.lineTo(0.0f, 90.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.lineTo(14.0f, 0.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(57.0f, 0.0f);
                pathInstancePath.lineTo(90.0f, 0.0f);
                pathInstancePath.lineTo(90.0f, 90.0f);
                pathInstancePath.lineTo(76.0f, 90.0f);
                pathInstancePath.cubicTo(77.65685f, 90.0f, 79.0f, 88.65685f, 79.0f, 87.0f);
                pathInstancePath.lineTo(79.0f, 22.0f);
                pathInstancePath.lineTo(57.0f, 0.0f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
