package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_music_menu extends c {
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
                paintInstancePaint3.setColor(-1);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(6.0f, 17.0f);
                pathInstancePath2.lineTo(6.0f, 18.4f);
                pathInstancePath2.lineTo(4.0f, 18.4f);
                pathInstancePath2.lineTo(4.0f, 17.0f);
                pathInstancePath2.lineTo(6.0f, 17.0f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(20.0f, 17.0f);
                pathInstancePath2.lineTo(20.0f, 18.4f);
                pathInstancePath2.lineTo(7.6f, 18.4f);
                pathInstancePath2.lineTo(7.6f, 17.0f);
                pathInstancePath2.lineTo(20.0f, 17.0f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(6.0f, 11.0f);
                pathInstancePath2.lineTo(6.0f, 12.4f);
                pathInstancePath2.lineTo(4.0f, 12.4f);
                pathInstancePath2.lineTo(4.0f, 11.0f);
                pathInstancePath2.lineTo(6.0f, 11.0f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(20.0f, 11.0f);
                pathInstancePath2.lineTo(20.0f, 12.4f);
                pathInstancePath2.lineTo(7.6f, 12.4f);
                pathInstancePath2.lineTo(7.6f, 11.0f);
                pathInstancePath2.lineTo(20.0f, 11.0f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(20.0f, 5.0f);
                pathInstancePath2.lineTo(20.0f, 6.4f);
                pathInstancePath2.lineTo(7.6f, 6.399f);
                pathInstancePath2.lineTo(7.6f, 5.0f);
                pathInstancePath2.lineTo(20.0f, 5.0f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(6.0f, 6.399f);
                pathInstancePath2.lineTo(4.0f, 6.4f);
                pathInstancePath2.lineTo(4.0f, 5.0f);
                pathInstancePath2.lineTo(6.0f, 5.0f);
                pathInstancePath2.lineTo(6.0f, 6.399f);
                pathInstancePath2.close();
                canvas.saveLayerAlpha(null, 205, 31);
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
