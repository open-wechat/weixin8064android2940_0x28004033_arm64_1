package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class progress_cancel_btn_pressed extends c {
    private final int width = 66;
    private final int height = 66;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 66;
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
                paintInstancePaint3.setColor(-2800572);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(29.81802f, 33.0f);
                pathInstancePath.lineTo(17.90901f, 21.09099f);
                pathInstancePath.lineTo(21.09099f, 17.90901f);
                pathInstancePath.lineTo(33.0f, 29.81802f);
                pathInstancePath.lineTo(44.909008f, 17.90901f);
                pathInstancePath.lineTo(48.090992f, 21.09099f);
                pathInstancePath.lineTo(36.18198f, 33.0f);
                pathInstancePath.lineTo(48.090992f, 44.909008f);
                pathInstancePath.lineTo(44.909008f, 48.090992f);
                pathInstancePath.lineTo(33.0f, 36.18198f);
                pathInstancePath.lineTo(21.09099f, 48.090992f);
                pathInstancePath.lineTo(17.90901f, 44.909008f);
                pathInstancePath.lineTo(29.81802f, 33.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(33.0f, 66.0f);
                pathInstancePath.cubicTo(51.225395f, 66.0f, 66.0f, 51.225395f, 66.0f, 33.0f);
                pathInstancePath.cubicTo(66.0f, 14.774603f, 51.225395f, 0.0f, 33.0f, 0.0f);
                pathInstancePath.cubicTo(14.774603f, 0.0f, 0.0f, 14.774603f, 0.0f, 33.0f);
                pathInstancePath.cubicTo(0.0f, 51.225395f, 14.774603f, 66.0f, 33.0f, 66.0f);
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
