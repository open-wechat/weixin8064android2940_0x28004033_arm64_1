package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class shortvideo_pause_btn extends c {
    private final int width = 120;
    private final int height = 120;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 120;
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
        paintInstancePaint3.setColor(637534208);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(60.0f, 0.0f);
        pathInstancePath.cubicTo(93.137085f, 0.0f, 120.0f, 26.862915f, 120.0f, 60.0f);
        pathInstancePath.cubicTo(120.0f, 93.137085f, 93.137085f, 120.0f, 60.0f, 120.0f);
        pathInstancePath.cubicTo(26.862915f, 120.0f, 0.0f, 93.137085f, 0.0f, 60.0f);
        pathInstancePath.cubicTo(0.0f, 26.862915f, 26.862915f, 0.0f, 60.0f, 0.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(60.0f, 0.0f);
        pathInstancePath2.cubicTo(93.137085f, 0.0f, 120.0f, 26.862915f, 120.0f, 60.0f);
        pathInstancePath2.cubicTo(120.0f, 93.137085f, 93.137085f, 120.0f, 60.0f, 120.0f);
        pathInstancePath2.cubicTo(26.862915f, 120.0f, 0.0f, 93.137085f, 0.0f, 60.0f);
        pathInstancePath2.cubicTo(0.0f, 26.862915f, 26.862915f, 0.0f, 60.0f, 0.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(60.0f, 3.6f);
        pathInstancePath2.cubicTo(28.851141f, 3.6f, 3.6f, 28.851141f, 3.6f, 60.0f);
        pathInstancePath2.cubicTo(3.6f, 91.14886f, 28.851141f, 116.4f, 60.0f, 116.4f);
        pathInstancePath2.cubicTo(91.14886f, 116.4f, 116.4f, 91.14886f, 116.4f, 60.0f);
        pathInstancePath2.cubicTo(116.4f, 28.851141f, 91.14886f, 3.6f, 60.0f, 3.6f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(45.615383f, 38.0f);
        pathInstancePath2.lineTo(50.846153f, 38.0f);
        pathInstancePath2.cubicTo(52.290592f, 38.0f, 53.46154f, 39.313297f, 53.46154f, 40.933334f);
        pathInstancePath2.lineTo(53.46154f, 79.066666f);
        pathInstancePath2.cubicTo(53.46154f, 80.6867f, 52.290592f, 82.0f, 50.846153f, 82.0f);
        pathInstancePath2.lineTo(45.615383f, 82.0f);
        pathInstancePath2.cubicTo(44.170948f, 82.0f, 43.0f, 80.6867f, 43.0f, 79.066666f);
        pathInstancePath2.lineTo(43.0f, 40.933334f);
        pathInstancePath2.cubicTo(43.0f, 39.313297f, 44.170948f, 38.0f, 45.615383f, 38.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(69.15385f, 38.0f);
        pathInstancePath2.lineTo(74.38461f, 38.0f);
        pathInstancePath2.cubicTo(75.829056f, 38.0f, 77.0f, 39.313297f, 77.0f, 40.933334f);
        pathInstancePath2.lineTo(77.0f, 79.066666f);
        pathInstancePath2.cubicTo(77.0f, 80.6867f, 75.829056f, 82.0f, 74.38461f, 82.0f);
        pathInstancePath2.lineTo(69.15385f, 82.0f);
        pathInstancePath2.cubicTo(67.70941f, 82.0f, 66.53846f, 80.6867f, 66.53846f, 79.066666f);
        pathInstancePath2.lineTo(66.53846f, 40.933334f);
        pathInstancePath2.cubicTo(66.53846f, 39.313297f, 67.70941f, 38.0f, 69.15385f, 38.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
