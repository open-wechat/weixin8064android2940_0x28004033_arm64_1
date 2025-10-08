package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_live_vote extends c {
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(12.748f, 2.35147f);
                pathInstancePath.cubicTo(12.2794f, 1.88284f, 11.5196f, 1.88284f, 11.051f, 2.35147f);
                pathInstancePath.lineTo(2.84854f, 10.5539f);
                pathInstancePath.cubicTo(2.37991f, 11.0225f, 2.37991f, 11.7823f, 2.84854f, 12.251f);
                pathInstancePath.lineTo(9.59759f, 19.0f);
                pathInstancePath.lineTo(3.5001f, 19.0f);
                pathInstancePath.lineTo(3.5001f, 21.0f);
                pathInstancePath.lineTo(20.5001f, 21.0f);
                pathInstancePath.lineTo(20.5001f, 19.0f);
                pathInstancePath.lineTo(14.2014f, 19.0f);
                pathInstancePath.lineTo(20.9505f, 12.251f);
                pathInstancePath.cubicTo(21.4191f, 11.7823f, 21.4191f, 11.0225f, 20.9505f, 10.5539f);
                pathInstancePath.lineTo(12.748f, 2.35147f);
                pathInstancePath.close();
                pathInstancePath.moveTo(16.0304f, 10.0333f);
                pathInstancePath.lineTo(12.2426f, 13.8211f);
                pathInstancePath.cubicTo(11.8325f, 14.2312f, 11.1677f, 14.2312f, 10.7576f, 13.8211f);
                pathInstancePath.lineTo(8.46977f, 11.5333f);
                pathInstancePath.lineTo(9.53043f, 10.4726f);
                pathInstancePath.lineTo(11.5001f, 12.4423f);
                pathInstancePath.lineTo(14.9698f, 8.97261f);
                pathInstancePath.lineTo(16.0304f, 10.0333f);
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
