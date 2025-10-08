package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class star_regular extends c {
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
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(11.9999f, 16.9533f);
                pathInstancePath.lineTo(17.4429f, 19.8148f);
                pathInstancePath.lineTo(16.4034f, 13.754f);
                pathInstancePath.lineTo(20.8068f, 9.46172f);
                pathInstancePath.lineTo(14.7214f, 8.57746f);
                pathInstancePath.lineTo(11.9999f, 3.06314f);
                pathInstancePath.lineTo(9.27843f, 8.57746f);
                pathInstancePath.lineTo(3.19301f, 9.46172f);
                pathInstancePath.lineTo(7.59646f, 13.754f);
                pathInstancePath.lineTo(6.55695f, 19.8148f);
                pathInstancePath.lineTo(11.9999f, 16.9533f);
                pathInstancePath.close();
                pathInstancePath.moveTo(6.30708f, 14.173f);
                pathInstancePath.lineTo(5.33597f, 19.835f);
                pathInstancePath.cubicTo(5.18874f, 20.6934f, 6.12562f, 21.3973f, 6.91507f, 20.9823f);
                pathInstancePath.lineTo(11.9999f, 18.309f);
                pathInstancePath.lineTo(17.0847f, 20.9823f);
                pathInstancePath.cubicTo(17.8556f, 21.3876f, 18.8146f, 20.7141f, 18.6639f, 19.835f);
                pathInstancePath.lineTo(17.6927f, 14.173f);
                pathInstancePath.lineTo(21.8065f, 10.1631f);
                pathInstancePath.cubicTo(22.4301f, 9.55517f, 22.0859f, 8.43499f, 21.2033f, 8.30673f);
                pathInstancePath.lineTo(15.5183f, 7.48065f);
                pathInstancePath.lineTo(12.9758f, 2.32915f);
                pathInstancePath.cubicTo(12.5904f, 1.54816f, 11.4187f, 1.52934f, 11.024f, 2.32915f);
                pathInstancePath.lineTo(8.48155f, 7.48065f);
                pathInstancePath.lineTo(2.79653f, 8.30673f);
                pathInstancePath.cubicTo(1.93466f, 8.43197f, 1.55468f, 9.54052f, 2.19336f, 10.1631f);
                pathInstancePath.lineTo(6.30708f, 14.173f);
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
