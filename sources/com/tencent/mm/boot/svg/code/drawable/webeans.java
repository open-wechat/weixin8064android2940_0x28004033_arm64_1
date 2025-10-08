package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class webeans extends c {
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
                paintInstancePaint3.setColor(-16268960);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(12.0f, 0.0f);
                pathInstancePath.cubicTo(18.627419f, 0.0f, 24.0f, 5.3725824f, 24.0f, 12.0f);
                pathInstancePath.cubicTo(24.0f, 18.627419f, 18.627419f, 24.0f, 12.0f, 24.0f);
                pathInstancePath.cubicTo(5.3725824f, 24.0f, 0.0f, 18.627419f, 0.0f, 12.0f);
                pathInstancePath.cubicTo(0.0f, 5.3725824f, 5.3725824f, 0.0f, 12.0f, 0.0f);
                pathInstancePath.close();
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-983041);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(16.4178f, 8.38189f);
                pathInstancePath2.cubicTo(15.7431f, 7.70723f, 14.8625f, 7.3299f, 13.8958f, 7.2299f);
                pathInstancePath2.cubicTo(13.7738f, 7.52857f, 13.5845f, 7.8659f, 13.2985f, 8.26056f);
                pathInstancePath2.cubicTo(12.4885f, 9.37922f, 11.2478f, 9.90922f, 11.2478f, 9.90922f);
                pathInstancePath2.cubicTo(11.2478f, 9.90922f, 12.5485f, 8.52456f, 12.7025f, 7.1999f);
                pathInstancePath2.cubicTo(12.7792f, 6.54057f, 12.6438f, 5.71924f, 12.3505f, 5.42258f);
                pathInstancePath2.cubicTo(12.1758f, 5.24458f, 11.8765f, 5.34858f, 11.8518f, 5.59657f);
                pathInstancePath2.cubicTo(11.8125f, 6.00324f, 11.6612f, 6.5599f, 11.2652f, 7.0879f);
                pathInstancePath2.cubicTo(10.9478f, 7.51123f, 10.2745f, 7.99923f, 10.0338f, 8.16656f);
                pathInstancePath2.cubicTo(9.45384f, 8.50723f, 8.89451f, 8.93389f, 8.38051f, 9.44789f);
                pathInstancePath2.cubicTo(5.86719f, 11.9612f, 5.38986f, 15.5599f, 7.31519f, 17.4852f);
                pathInstancePath2.cubicTo(9.23984f, 19.4098f, 12.8385f, 18.9332f, 15.3518f, 16.4192f);
                pathInstancePath2.cubicTo(17.8658f, 13.9052f, 18.3431f, 10.3072f, 16.4178f, 8.38189f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
