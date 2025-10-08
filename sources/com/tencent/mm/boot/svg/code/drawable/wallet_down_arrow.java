package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class wallet_down_arrow extends c {
    private final int width = 8;
    private final int height = 6;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 8;
        }
        if (i16 == 1) {
            return 6;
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.649878f, 1.31235f);
            pathInstancePath.cubicTo(0.387973f, 0.984966f, 0.621059f, 0.5f, 1.04031f, 0.5f);
            pathInstancePath.lineTo(6.95969f, 0.5f);
            pathInstancePath.cubicTo(7.37894f, 0.5f, 7.61203f, 0.984966f, 7.35012f, 1.31235f);
            pathInstancePath.lineTo(4.39043f, 5.01196f);
            pathInstancePath.cubicTo(4.19027f, 5.26216f, 3.80973f, 5.26216f, 3.60957f, 5.01196f);
            pathInstancePath.lineTo(0.649878f, 1.31235f);
            pathInstancePath.close();
            canvas.saveLayerAlpha(null, 128, 31);
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
