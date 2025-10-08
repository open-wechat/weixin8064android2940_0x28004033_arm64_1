package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class sns_shoot_addphoto_button_pressed extends c {
    private final int width = 186;
    private final int height = 186;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 186;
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
                paintInstancePaint3.setColor(-5065805);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(0.0f, 0.0f);
                pathInstancePath.lineTo(186.0f, 0.0f);
                pathInstancePath.lineTo(186.0f, 186.0f);
                pathInstancePath.lineTo(0.0f, 186.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(3.0f, 3.0f);
                pathInstancePath.lineTo(3.0f, 183.0f);
                pathInstancePath.lineTo(183.0f, 183.0f);
                pathInstancePath.lineTo(183.0f, 3.0f);
                pathInstancePath.lineTo(3.0f, 3.0f);
                pathInstancePath.lineTo(3.0f, 3.0f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(90.0f, 33.0f);
                pathInstancePath2.lineTo(96.0f, 33.0f);
                pathInstancePath2.lineTo(96.0f, 90.0f);
                pathInstancePath2.lineTo(153.0f, 90.0f);
                pathInstancePath2.lineTo(153.0f, 96.0f);
                pathInstancePath2.lineTo(96.0f, 96.0f);
                pathInstancePath2.lineTo(96.0f, 153.0f);
                pathInstancePath2.lineTo(90.0f, 153.0f);
                pathInstancePath2.lineTo(90.0f, 96.0f);
                pathInstancePath2.lineTo(33.0f, 96.0f);
                pathInstancePath2.lineTo(33.0f, 90.0f);
                pathInstancePath2.lineTo(90.0f, 90.0f);
                pathInstancePath2.lineTo(90.0f, 33.0f);
                pathInstancePath2.lineTo(90.0f, 33.0f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint5);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
