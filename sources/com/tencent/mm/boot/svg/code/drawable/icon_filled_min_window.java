package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_filled_min_window extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(7.363961f, 15.22f);
        pathInstancePath.lineTo(4.7799997f, 15.22f);
        pathInstancePath.lineTo(4.7799997f, 13.22f);
        pathInstancePath.lineTo(9.78f, 13.22f);
        pathInstancePath.cubicTo(10.332285f, 13.22f, 10.78f, 13.667715f, 10.78f, 14.22f);
        pathInstancePath.lineTo(10.78f, 19.220001f);
        pathInstancePath.lineTo(8.78f, 19.220001f);
        pathInstancePath.lineTo(8.78f, 16.63364f);
        pathInstancePath.lineTo(4.4142137f, 20.998175f);
        pathInstancePath.lineTo(3.0f, 19.583961f);
        pathInstancePath.lineTo(7.363961f, 15.22f);
        pathInstancePath.close();
        pathInstancePath.moveTo(16.63604f, 8.778174f);
        pathInstancePath.lineTo(19.220001f, 8.778174f);
        pathInstancePath.lineTo(19.220001f, 10.778174f);
        pathInstancePath.lineTo(14.22f, 10.778174f);
        pathInstancePath.cubicTo(13.667715f, 10.778174f, 13.22f, 10.33046f, 13.22f, 9.778174f);
        pathInstancePath.lineTo(13.22f, 4.7781744f);
        pathInstancePath.lineTo(15.22f, 4.7781744f);
        pathInstancePath.lineTo(15.22f, 7.364534f);
        pathInstancePath.lineTo(19.585787f, 3.0f);
        pathInstancePath.lineTo(21.0f, 4.4142137f);
        pathInstancePath.lineTo(16.63604f, 8.778174f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
