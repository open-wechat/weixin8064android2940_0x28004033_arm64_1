package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class photo_edit_mark_sub extends c {
    private final int width = 30;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 30;
        }
        if (i16 == 1) {
            return 24;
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-1);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 0.0f);
            pathInstancePath.lineTo(26.0f, 0.0f);
            pathInstancePath.lineTo(26.0f, 20.0f);
            pathInstancePath.lineTo(0.0f, 20.0f);
            pathInstancePath.lineTo(0.0f, 0.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(24.0f, 2.0f);
            pathInstancePath.lineTo(2.0f, 2.0f);
            pathInstancePath.lineTo(2.0f, 17.0f);
            pathInstancePath.lineTo(24.0f, 17.0f);
            pathInstancePath.lineTo(24.0f, 2.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(28.0f, 23.0f);
            pathInstancePath2.lineTo(29.0f, 23.0f);
            pathInstancePath2.lineTo(29.0f, 3.0f);
            pathInstancePath2.lineTo(27.0f, 3.0f);
            pathInstancePath2.lineTo(27.0f, 21.0f);
            pathInstancePath2.lineTo(3.0f, 21.0f);
            pathInstancePath2.lineTo(3.0f, 23.0f);
            pathInstancePath2.lineTo(28.0f, 23.0f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
            canvas.drawPath(pathInstancePath2, paintInstancePaint5);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath3 = c.instancePath(looper);
            pathInstancePath3.moveTo(19.784946f, 8.898396f);
            pathInstancePath3.lineTo(15.462585f, 11.916007f);
            pathInstancePath3.lineTo(8.518518f, 6.5454545f);
            pathInstancePath3.lineTo(0.0f, 13.368984f);
            pathInstancePath3.lineTo(0.0f, 18.545454f);
            pathInstancePath3.lineTo(25.555555f, 18.545454f);
            pathInstancePath3.lineTo(25.555555f, 13.368984f);
            pathInstancePath3.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
            canvas.drawPath(pathInstancePath3, paintInstancePaint6);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
