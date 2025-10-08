package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;
import x61.a1;

/* loaded from: classes12.dex */
public class finder_topic_icon_filled extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
        }
        if (i16 != 2) {
            return 0;
        }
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
        canvas.saveLayerAlpha(null, a1.CTRL_INDEX, 31);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(9.104428f, 2.0731251f);
        pathInstancePath.lineTo(10.529613f, 2.074452f);
        pathInstancePath.lineTo(9.848f, 7.916f);
        pathInstancePath.lineTo(15.096f, 7.916f);
        pathInstancePath.lineTo(15.784979f, 2.0793445f);
        pathInstancePath.lineTo(17.210163f, 2.0806713f);
        pathInstancePath.lineTo(16.529f, 7.916f);
        pathInstancePath.lineTo(21.5f, 7.9162297f);
        pathInstancePath.lineTo(21.5f, 9.352281f);
        pathInstancePath.lineTo(16.362f, 9.352f);
        pathInstancePath.lineTo(15.744f, 14.647f);
        pathInstancePath.lineTo(21.5f, 14.647719f);
        pathInstancePath.lineTo(21.5f, 16.08377f);
        pathInstancePath.lineTo(15.577f, 16.083f);
        pathInstancePath.lineTo(14.895572f, 21.926874f);
        pathInstancePath.lineTo(13.445195f, 21.925524f);
        pathInstancePath.lineTo(14.134f, 16.083f);
        pathInstancePath.lineTo(8.896f, 16.083f);
        pathInstancePath.lineTo(8.215021f, 21.920656f);
        pathInstancePath.lineTo(6.7898374f, 21.919329f);
        pathInstancePath.lineTo(7.47f, 16.083f);
        pathInstancePath.lineTo(2.5f, 16.08377f);
        pathInstancePath.lineTo(2.5f, 14.647719f);
        pathInstancePath.lineTo(7.637f, 14.647f);
        pathInstancePath.lineTo(8.255f, 9.352f);
        pathInstancePath.lineTo(2.5f, 9.352281f);
        pathInstancePath.lineTo(2.5f, 7.9162297f);
        pathInstancePath.lineTo(8.422f, 7.916f);
        pathInstancePath.lineTo(9.104428f, 2.0731251f);
        pathInstancePath.close();
        pathInstancePath.moveTo(14.927f, 9.352f);
        pathInstancePath.lineTo(9.68f, 9.352f);
        pathInstancePath.lineTo(9.063f, 14.647f);
        pathInstancePath.lineTo(14.303f, 14.647f);
        pathInstancePath.lineTo(14.927f, 9.352f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
