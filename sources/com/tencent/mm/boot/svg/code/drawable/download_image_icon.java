package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class download_image_icon extends c {
    private final int width = 480;
    private final int height = 480;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 480;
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-2565928);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(0.0f, 0.0f);
                pathInstancePath.lineTo(480.0f, 0.0f);
                pathInstancePath.lineTo(480.0f, 480.0f);
                pathInstancePath.lineTo(0.0f, 480.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.close();
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-1);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(377.6f, 272.91428f);
                pathInstancePath2.lineTo(377.6f, 137.6f);
                pathInstancePath2.lineTo(102.4f, 137.6f);
                pathInstancePath2.lineTo(102.4f, 269.6258f);
                pathInstancePath2.lineTo(188.8f, 188.8f);
                pathInstancePath2.lineTo(288.0f, 278.4f);
                pathInstancePath2.lineTo(278.4f, 252.8f);
                pathInstancePath2.lineTo(320.0f, 220.8f);
                pathInstancePath2.lineTo(377.6f, 272.91428f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(86.4f, 124.594025f);
                pathInstancePath2.cubicTo(86.4f, 122.940475f, 87.736046f, 121.6f, 89.391014f, 121.6f);
                pathInstancePath2.lineTo(390.60898f, 121.6f);
                pathInstancePath2.cubicTo(392.26086f, 121.6f, 393.6f, 122.946335f, 393.6f, 124.594025f);
                pathInstancePath2.lineTo(393.6f, 355.40598f);
                pathInstancePath2.cubicTo(393.6f, 357.05954f, 392.26395f, 358.4f, 390.60898f, 358.4f);
                pathInstancePath2.lineTo(89.391014f, 358.4f);
                pathInstancePath2.cubicTo(87.73912f, 358.4f, 86.4f, 357.05365f, 86.4f, 355.40598f);
                pathInstancePath2.lineTo(86.4f, 124.594025f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
