package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_regular_preview_on extends c {
    private final int width = 25;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 25;
        }
        if (i16 == 1) {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(2.875f, 4.8499f);
        pathInstancePath.cubicTo(2.875f, 4.29762f, 3.32272f, 3.8499f, 3.875f, 3.8499f);
        pathInstancePath.lineTo(21.875f, 3.8499f);
        pathInstancePath.cubicTo(22.4273f, 3.8499f, 22.875f, 4.29762f, 22.875f, 4.8499f);
        pathInstancePath.lineTo(22.875f, 19.8499f);
        pathInstancePath.cubicTo(22.875f, 20.4022f, 22.4273f, 20.8499f, 21.875f, 20.8499f);
        pathInstancePath.lineTo(3.875f, 20.8499f);
        pathInstancePath.cubicTo(3.32272f, 20.8499f, 2.875f, 20.4022f, 2.875f, 19.8499f);
        pathInstancePath.lineTo(2.875f, 4.8499f);
        pathInstancePath.close();
        pathInstancePath.moveTo(4.075f, 19.6499f);
        pathInstancePath.lineTo(4.075f, 5.0499f);
        pathInstancePath.lineTo(21.675f, 5.0499f);
        pathInstancePath.lineTo(21.675f, 19.6499f);
        pathInstancePath.lineTo(4.075f, 19.6499f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(7.375f, 2.2f);
        pathInstancePath2.lineTo(8.575f, 2.2f);
        pathInstancePath2.lineTo(8.575f, 4.2f);
        pathInstancePath2.lineTo(7.375f, 4.2f);
        pathInstancePath2.lineTo(7.375f, 2.2f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(17.175f, 2.2f);
        pathInstancePath3.lineTo(18.375f, 2.2f);
        pathInstancePath3.lineTo(18.375f, 4.2f);
        pathInstancePath3.lineTo(17.175f, 4.2f);
        pathInstancePath3.lineTo(17.175f, 2.2f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-16777216);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(2.875f, 7.5999f);
        pathInstancePath4.lineTo(22.875f, 7.5999f);
        pathInstancePath4.lineTo(22.875f, 8.6999f);
        pathInstancePath4.lineTo(2.875f, 8.6999f);
        pathInstancePath4.lineTo(2.875f, 7.5999f);
        pathInstancePath4.close();
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint7.setColor(-16777216);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(17.4993f, 11.5527f);
        pathInstancePath5.lineTo(16.6222f, 10.6756f);
        pathInstancePath5.lineTo(11.792f, 15.5058f);
        pathInstancePath5.lineTo(9.52784f, 13.2417f);
        pathInstancePath5.lineTo(8.65075f, 14.1188f);
        pathInstancePath5.lineTo(11.278f, 16.746f);
        pathInstancePath5.cubicTo(11.5619f, 17.0299f, 12.0221f, 17.0299f, 12.306f, 16.746f);
        pathInstancePath5.lineTo(17.4993f, 11.5527f);
        pathInstancePath5.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 2);
        canvas.drawPath(pathInstancePath5, paintInstancePaint7);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
