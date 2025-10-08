package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class moment_luckymoney_payment_close extends c {
    private final int width = 60;
    private final int height = 60;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 60;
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
                paintInstancePaint3.setColor(-16777216);
                canvas.saveLayerAlpha(null, 76, 31);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(32.091885f, 29.970562f);
                pathInstancePath.lineTo(46.941124f, 15.121321f);
                pathInstancePath.lineTo(44.819805f, 13.0f);
                pathInstancePath.lineTo(29.970562f, 27.849243f);
                pathInstancePath.lineTo(15.121321f, 13.0f);
                pathInstancePath.lineTo(13.0f, 15.121321f);
                pathInstancePath.lineTo(27.849243f, 29.970562f);
                pathInstancePath.lineTo(13.0f, 44.819805f);
                pathInstancePath.lineTo(15.121321f, 46.941124f);
                pathInstancePath.lineTo(29.970562f, 32.091885f);
                pathInstancePath.lineTo(44.819805f, 46.941124f);
                pathInstancePath.lineTo(46.941124f, 44.819805f);
                pathInstancePath.lineTo(32.091885f, 29.970562f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
