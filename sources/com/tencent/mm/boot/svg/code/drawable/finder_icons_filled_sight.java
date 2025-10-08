package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_icons_filled_sight extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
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
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(9.0f, 16.667093f);
                pathInstancePath.lineTo(36.0f, 8.25f);
                pathInstancePath.lineTo(63.0f, 16.667093f);
                pathInstancePath.lineTo(63.0f, 26.25f);
                pathInstancePath.lineTo(9.0f, 26.25f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-16777216);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(9.0f, 55.41f);
                pathInstancePath2.lineTo(63.0f, 55.41f);
                pathInstancePath2.lineTo(63.0f, 63.75f);
                pathInstancePath2.lineTo(9.0f, 63.75f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint5.setColor(-16777216);
                Path pathInstancePath3 = c.instancePath(looper);
                pathInstancePath3.moveTo(14.345581f, 30.0f);
                pathInstancePath3.lineTo(22.23816f, 30.0f);
                pathInstancePath3.lineTo(22.23816f, 51.670166f);
                pathInstancePath3.lineTo(14.345581f, 51.670166f);
                pathInstancePath3.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
                WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
                canvas.drawPath(pathInstancePath3, paintInstancePaint5);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint6.setColor(-16777216);
                Path pathInstancePath4 = c.instancePath(looper);
                pathInstancePath4.moveTo(32.05779f, 30.0f);
                pathInstancePath4.lineTo(39.950367f, 30.0f);
                pathInstancePath4.lineTo(39.950367f, 51.670166f);
                pathInstancePath4.lineTo(32.05779f, 51.670166f);
                pathInstancePath4.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
                WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 2);
                canvas.drawPath(pathInstancePath4, paintInstancePaint6);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint7.setColor(-16777216);
                Path pathInstancePath5 = c.instancePath(looper);
                pathInstancePath5.moveTo(49.77f, 30.0f);
                pathInstancePath5.lineTo(57.66258f, 30.0f);
                pathInstancePath5.lineTo(57.66258f, 51.670166f);
                pathInstancePath5.lineTo(49.77f, 51.670166f);
                pathInstancePath5.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 1);
                WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 2);
                canvas.drawPath(pathInstancePath5, paintInstancePaint7);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
