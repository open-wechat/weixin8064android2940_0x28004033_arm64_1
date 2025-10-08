package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;
import x61.a1;

/* loaded from: classes12.dex */
public class icons_outlined_manage extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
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
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(0.0f, 0.0f);
                pathInstancePath.lineTo(24.0f, 0.0f);
                pathInstancePath.lineTo(24.0f, 24.0f);
                pathInstancePath.lineTo(0.0f, 24.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.close();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(5.999f, 17.641f);
                pathInstancePath2.lineTo(5.999f, 19.0f);
                pathInstancePath2.lineTo(4.0f, 19.0f);
                pathInstancePath2.lineTo(4.0f, 17.64179f);
                pathInstancePath2.lineTo(5.999f, 17.641f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(20.0f, 17.64179f);
                pathInstancePath2.lineTo(20.0f, 19.0f);
                pathInstancePath2.lineTo(7.599f, 19.0f);
                pathInstancePath2.lineTo(7.599f, 17.641f);
                pathInstancePath2.lineTo(20.0f, 17.64179f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(5.999f, 11.82f);
                pathInstancePath2.lineTo(5.999f, 13.179f);
                pathInstancePath2.lineTo(4.0f, 13.179105f);
                pathInstancePath2.lineTo(4.0f, 11.820895f);
                pathInstancePath2.lineTo(5.999f, 11.82f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(20.0f, 11.820895f);
                pathInstancePath2.lineTo(20.0f, 13.179105f);
                pathInstancePath2.lineTo(7.599f, 13.179f);
                pathInstancePath2.lineTo(7.599f, 11.82f);
                pathInstancePath2.lineTo(20.0f, 11.820895f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(20.0f, 6.0f);
                pathInstancePath2.lineTo(20.0f, 7.358209f);
                pathInstancePath2.lineTo(7.599f, 7.358f);
                pathInstancePath2.lineTo(7.6f, 6.0f);
                pathInstancePath2.lineTo(20.0f, 6.0f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(5.999f, 7.358f);
                pathInstancePath2.lineTo(4.0f, 7.358209f);
                pathInstancePath2.lineTo(4.0f, 6.0f);
                pathInstancePath2.lineTo(6.0f, 6.0f);
                pathInstancePath2.lineTo(5.999f, 7.358f);
                pathInstancePath2.close();
                canvas.saveLayerAlpha(null, a1.CTRL_INDEX, 31);
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
