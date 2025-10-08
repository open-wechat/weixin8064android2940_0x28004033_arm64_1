package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_attach_file_icon_unknow_in_gird extends c {
    private final int width = 80;
    private final int height = 80;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 80;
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
                pathInstancePath.moveTo(61.0f, 33.0f);
                pathInstancePath.lineTo(61.0f, 64.0f);
                pathInstancePath.lineTo(19.0f, 64.0f);
                pathInstancePath.lineTo(19.0f, 17.0f);
                pathInstancePath.lineTo(47.0f, 17.0f);
                pathInstancePath.lineTo(47.0f, 33.0f);
                pathInstancePath.lineTo(49.0f, 33.0f);
                pathInstancePath.lineTo(61.0f, 33.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(60.989494f, 29.0f);
                pathInstancePath.lineTo(51.0f, 18.140165f);
                pathInstancePath.lineTo(51.0f, 29.0f);
                pathInstancePath.lineTo(60.989494f, 29.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(63.0f, 68.0f);
                pathInstancePath.lineTo(15.0f, 68.0f);
                pathInstancePath.lineTo(15.0f, 66.0f);
                pathInstancePath.lineTo(15.0f, 15.0f);
                pathInstancePath.lineTo(15.0f, 13.0f);
                pathInstancePath.lineTo(51.0f, 13.0f);
                pathInstancePath.lineTo(51.0f, 13.028122f);
                pathInstancePath.lineTo(65.04203f, 28.0f);
                pathInstancePath.lineTo(65.0f, 28.010773f);
                pathInstancePath.lineTo(65.0f, 68.0f);
                pathInstancePath.lineTo(63.0f, 68.0f);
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
