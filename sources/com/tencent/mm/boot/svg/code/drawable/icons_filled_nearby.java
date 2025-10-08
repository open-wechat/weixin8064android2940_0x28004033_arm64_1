package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_nearby extends c {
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
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(21.0f, 18.0f);
        pathInstancePath.cubicTo(17.68629f, 18.0f, 15.0f, 15.313708f, 15.0f, 12.0f);
        pathInstancePath.cubicTo(15.0f, 8.686292f, 17.68629f, 6.0f, 21.0f, 6.0f);
        pathInstancePath.cubicTo(24.31371f, 6.0f, 27.0f, 8.686292f, 27.0f, 12.0f);
        pathInstancePath.cubicTo(27.0f, 15.313708f, 24.31371f, 18.0f, 21.0f, 18.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(16.919687f, 24.0f);
        pathInstancePath.lineTo(25.080313f, 24.0f);
        pathInstancePath.cubicTo(27.565594f, 24.0f, 29.580313f, 26.014719f, 29.580313f, 28.5f);
        pathInstancePath.cubicTo(29.580313f, 28.633596f, 29.574364f, 28.767126f, 29.562483f, 28.900194f);
        pathInstancePath.lineTo(26.494036f, 63.266796f);
        pathInstancePath.cubicTo(26.355885f, 64.8141f, 25.059385f, 66.0f, 23.505922f, 66.0f);
        pathInstancePath.lineTo(18.494078f, 66.0f);
        pathInstancePath.cubicTo(16.940615f, 66.0f, 15.644116f, 64.8141f, 15.505964f, 63.266796f);
        pathInstancePath.lineTo(12.437517f, 28.900194f);
        pathInstancePath.cubicTo(12.216496f, 26.424759f, 14.04406f, 24.238852f, 16.519493f, 24.01783f);
        pathInstancePath.cubicTo(16.652561f, 24.005949f, 16.78609f, 24.0f, 16.919687f, 24.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(51.0f, 18.0f);
        pathInstancePath.cubicTo(47.68629f, 18.0f, 45.0f, 15.313708f, 45.0f, 12.0f);
        pathInstancePath.cubicTo(45.0f, 8.686292f, 47.68629f, 6.0f, 51.0f, 6.0f);
        pathInstancePath.cubicTo(54.31371f, 6.0f, 57.0f, 8.686292f, 57.0f, 12.0f);
        pathInstancePath.cubicTo(57.0f, 15.313708f, 54.31371f, 18.0f, 51.0f, 18.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(46.919685f, 24.0f);
        pathInstancePath.lineTo(55.080315f, 24.0f);
        pathInstancePath.cubicTo(57.565594f, 24.0f, 59.580315f, 26.014719f, 59.580315f, 28.5f);
        pathInstancePath.cubicTo(59.580315f, 28.633596f, 59.574364f, 28.767126f, 59.56248f, 28.900194f);
        pathInstancePath.lineTo(56.494038f, 63.266796f);
        pathInstancePath.cubicTo(56.355885f, 64.8141f, 55.059387f, 66.0f, 53.505924f, 66.0f);
        pathInstancePath.lineTo(48.494076f, 66.0f);
        pathInstancePath.cubicTo(46.940613f, 66.0f, 45.644115f, 64.8141f, 45.505962f, 63.266796f);
        pathInstancePath.lineTo(42.43752f, 28.900194f);
        pathInstancePath.cubicTo(42.216496f, 26.424759f, 44.04406f, 24.238852f, 46.519493f, 24.01783f);
        pathInstancePath.cubicTo(46.65256f, 24.005949f, 46.78609f, 24.0f, 46.919685f, 24.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
