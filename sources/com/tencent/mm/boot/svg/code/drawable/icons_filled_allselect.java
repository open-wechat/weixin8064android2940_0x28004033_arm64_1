package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_allselect extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        pathInstancePath.moveTo(65.435585f, 40.122665f);
        pathInstancePath.lineTo(70.37511f, 45.062183f);
        pathInstancePath.lineTo(50.637524f, 64.79977f);
        pathInstancePath.lineTo(38.28873f, 52.45097f);
        pathInstancePath.lineTo(43.223125f, 47.516575f);
        pathInstancePath.lineTo(50.6324f, 54.92585f);
        pathInstancePath.lineTo(65.435585f, 40.122665f);
        pathInstancePath.close();
        pathInstancePath.moveTo(51.758507f, 7.5f);
        pathInstancePath.cubicTo(53.433002f, 7.5f, 54.801384f, 8.81064f, 54.893764f, 10.462035f);
        pathInstancePath.lineTo(54.898735f, 10.640229f);
        pathInstancePath.lineTo(54.898f, 43.446f);
        pathInstancePath.lineTo(50.854694f, 47.49073f);
        pathInstancePath.lineTo(43.431087f, 40.06637f);
        pathInstancePath.lineTo(30.703167f, 52.79429f);
        pathInstancePath.lineTo(41.235f, 63.326f);
        pathInstancePath.lineTo(9.14023f, 63.326305f);
        pathInstancePath.cubicTo(7.465732f, 63.326305f, 6.097351f, 62.015667f, 6.004971f, 60.364273f);
        pathInstancePath.lineTo(6.0f, 60.186077f);
        pathInstancePath.lineTo(6.0f, 10.640229f);
        pathInstancePath.cubicTo(6.0f, 8.965733f, 7.31064f, 7.597351f, 8.962035f, 7.504971f);
        pathInstancePath.lineTo(9.14023f, 7.5f);
        pathInstancePath.lineTo(51.758507f, 7.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(30.449368f, 36.80881f);
        pathInstancePath.lineTo(15.168513f, 36.80881f);
        pathInstancePath.lineTo(15.168513f, 41.519154f);
        pathInstancePath.lineTo(30.449368f, 41.519154f);
        pathInstancePath.lineTo(30.449368f, 36.80881f);
        pathInstancePath.close();
        pathInstancePath.moveTo(45.73022f, 27.38812f);
        pathInstancePath.lineTo(15.168513f, 27.38812f);
        pathInstancePath.lineTo(15.168513f, 32.098465f);
        pathInstancePath.lineTo(45.73022f, 32.098465f);
        pathInstancePath.lineTo(45.73022f, 27.38812f);
        pathInstancePath.close();
        pathInstancePath.moveTo(45.73022f, 17.967432f);
        pathInstancePath.lineTo(15.168513f, 17.967432f);
        pathInstancePath.lineTo(15.168513f, 22.677776f);
        pathInstancePath.lineTo(45.73022f, 22.677776f);
        pathInstancePath.lineTo(45.73022f, 17.967432f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
