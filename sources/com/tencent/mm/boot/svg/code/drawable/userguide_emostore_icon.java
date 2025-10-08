package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class userguide_emostore_icon extends c {
    private final int width = 96;
    private final int height = 96;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 96;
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
                paintInstancePaint3.setColor(-9318371);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(47.999f, 15.0f);
                pathInstancePath.cubicTo(29.773f, 15.0f, 15.0f, 29.774f, 15.0f, 48.0f);
                pathInstancePath.cubicTo(15.0f, 66.226f, 29.773f, 81.0f, 47.999f, 81.0f);
                pathInstancePath.cubicTo(66.225f, 81.0f, 81.0f, 66.226f, 81.0f, 48.0f);
                pathInstancePath.cubicTo(81.0f, 29.774f, 66.225f, 15.0f, 47.999f, 15.0f);
                pathInstancePath.lineTo(47.999f, 15.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(62.0f, 31.0f);
                pathInstancePath.cubicTo(64.762f, 31.0f, 67.0f, 33.462f, 67.0f, 36.5f);
                pathInstancePath.cubicTo(67.0f, 39.538f, 64.762f, 42.0f, 62.0f, 42.0f);
                pathInstancePath.cubicTo(59.238f, 42.0f, 57.0f, 39.538f, 57.0f, 36.5f);
                pathInstancePath.cubicTo(57.0f, 33.462f, 59.238f, 31.0f, 62.0f, 31.0f);
                pathInstancePath.lineTo(62.0f, 31.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(35.0f, 31.0f);
                pathInstancePath.cubicTo(37.762f, 31.0f, 40.0f, 33.462f, 40.0f, 36.5f);
                pathInstancePath.cubicTo(40.0f, 39.538f, 37.762f, 42.0f, 35.0f, 42.0f);
                pathInstancePath.cubicTo(32.238f, 42.0f, 30.0f, 39.538f, 30.0f, 36.5f);
                pathInstancePath.cubicTo(30.0f, 33.462f, 32.238f, 31.0f, 35.0f, 31.0f);
                pathInstancePath.lineTo(35.0f, 31.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(48.0f, 71.0f);
                pathInstancePath.cubicTo(28.667f, 71.0f, 26.0f, 53.0f, 26.0f, 53.0f);
                pathInstancePath.cubicTo(26.0f, 53.0f, 40.361f, 51.0f, 48.0f, 51.0f);
                pathInstancePath.cubicTo(55.639f, 51.0f, 70.0f, 53.0f, 70.0f, 53.0f);
                pathInstancePath.cubicTo(70.0f, 53.0f, 67.333f, 71.0f, 48.0f, 71.0f);
                pathInstancePath.lineTo(48.0f, 71.0f);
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
