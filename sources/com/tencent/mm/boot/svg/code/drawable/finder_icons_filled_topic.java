package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_icons_filled_topic extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-15132391);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(36.0f, 6.0f);
        pathInstancePath.cubicTo(52.568542f, 6.0f, 66.0f, 19.431458f, 66.0f, 36.0f);
        pathInstancePath.cubicTo(66.0f, 52.568542f, 52.568542f, 66.0f, 36.0f, 66.0f);
        pathInstancePath.cubicTo(19.431458f, 66.0f, 6.0f, 52.568542f, 6.0f, 36.0f);
        pathInstancePath.cubicTo(6.0f, 19.431458f, 19.431458f, 6.0f, 36.0f, 6.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(33.3f, 21.0f);
        pathInstancePath.lineTo(28.8f, 21.0f);
        pathInstancePath.lineTo(28.08f, 26.999f);
        pathInstancePath.lineTo(21.0f, 27.0f);
        pathInstancePath.lineTo(21.0f, 31.5f);
        pathInstancePath.lineTo(27.54f, 31.499f);
        pathInstancePath.lineTo(26.46f, 40.499f);
        pathInstancePath.lineTo(21.0f, 40.5f);
        pathInstancePath.lineTo(21.0f, 45.0f);
        pathInstancePath.lineTo(25.92f, 44.999f);
        pathInstancePath.lineTo(25.2f, 51.0f);
        pathInstancePath.lineTo(29.7f, 51.0f);
        pathInstancePath.lineTo(30.42f, 44.999f);
        pathInstancePath.lineTo(39.42f, 44.999f);
        pathInstancePath.lineTo(38.7f, 51.0f);
        pathInstancePath.lineTo(43.2f, 51.0f);
        pathInstancePath.lineTo(43.92f, 44.999f);
        pathInstancePath.lineTo(51.0f, 45.0f);
        pathInstancePath.lineTo(51.0f, 40.5f);
        pathInstancePath.lineTo(44.46f, 40.499f);
        pathInstancePath.lineTo(45.54f, 31.499f);
        pathInstancePath.lineTo(51.0f, 31.5f);
        pathInstancePath.lineTo(51.0f, 27.0f);
        pathInstancePath.lineTo(46.08f, 26.999f);
        pathInstancePath.lineTo(46.8f, 21.0f);
        pathInstancePath.lineTo(42.3f, 21.0f);
        pathInstancePath.lineTo(41.58f, 26.999f);
        pathInstancePath.lineTo(32.58f, 26.999f);
        pathInstancePath.lineTo(33.3f, 21.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(41.04f, 31.499f);
        pathInstancePath.lineTo(39.96f, 40.499f);
        pathInstancePath.lineTo(30.96f, 40.499f);
        pathInstancePath.lineTo(32.04f, 31.499f);
        pathInstancePath.lineTo(41.04f, 31.499f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
