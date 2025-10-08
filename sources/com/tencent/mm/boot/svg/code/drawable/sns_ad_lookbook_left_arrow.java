package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class sns_ad_lookbook_left_arrow extends c {
    private final int width = 12;
    private final int height = 12;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 12;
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-1946157056);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(4.6464f, 2.14645f);
                pathInstancePath.lineTo(1.1464f, 5.64645f);
                pathInstancePath.lineTo(0.792847f, 6.0f);
                pathInstancePath.lineTo(1.1464f, 6.35355f);
                pathInstancePath.lineTo(4.6464f, 9.85355f);
                pathInstancePath.lineTo(5.35351f, 9.14645f);
                pathInstancePath.lineTo(2.70706f, 6.5f);
                pathInstancePath.lineTo(11.5f, 6.5f);
                pathInstancePath.lineTo(11.5f, 5.5f);
                pathInstancePath.lineTo(2.70706f, 5.5f);
                pathInstancePath.lineTo(5.35351f, 2.85355f);
                pathInstancePath.lineTo(4.6464f, 2.14645f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
