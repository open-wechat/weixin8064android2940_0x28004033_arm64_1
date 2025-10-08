package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class addfriend_icon_invite extends c {
    private final int width = 108;
    private final int height = 108;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 108;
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
        paintInstancePaint3.setColor(-14187817);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(108.07031f, 0.0f);
        pathInstancePath.lineTo(108.07031f, 108.07031f);
        pathInstancePath.lineTo(0.0f, 108.07031f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(17.448853f, 35.66546f);
        pathInstancePath2.lineTo(17.448853f, 75.79919f);
        pathInstancePath2.cubicTo(17.448853f, 77.45719f, 18.7972f, 78.80127f, 20.453722f, 78.80127f);
        pathInstancePath2.lineTo(87.61659f, 78.80127f);
        pathInstancePath2.cubicTo(89.27613f, 78.80127f, 90.62146f, 77.452194f, 90.62146f, 75.79919f);
        pathInstancePath2.lineTo(90.62146f, 35.66546f);
        pathInstancePath2.lineTo(58.135864f, 60.45544f);
        pathInstancePath2.cubicTo(55.81595f, 62.361008f, 52.25586f, 62.362236f, 49.93445f, 60.45544f);
        pathInstancePath2.lineTo(17.448853f, 35.66546f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-1);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(19.689577f, 29.269043f);
        pathInstancePath3.cubicTo(18.03435f, 29.269043f, 17.749979f, 30.091743f, 19.05684f, 31.10848f);
        pathInstancePath3.lineTo(51.671455f, 56.482616f);
        pathInstancePath3.cubicTo(52.977234f, 57.49851f, 55.09323f, 57.49935f, 56.400093f, 56.482616f);
        pathInstancePath3.lineTo(89.01471f, 31.10848f);
        pathInstancePath3.cubicTo(90.32048f, 30.092587f, 90.03502f, 29.269043f, 88.38197f, 29.269043f);
        pathInstancePath3.lineTo(19.689577f, 29.269043f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-14187817);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(0.0f, 0.0f);
        pathInstancePath4.lineTo(108.07031f, 0.0f);
        pathInstancePath4.lineTo(108.07031f, 108.07031f);
        pathInstancePath4.lineTo(0.0f, 108.07031f);
        pathInstancePath4.lineTo(0.0f, 0.0f);
        pathInstancePath4.close();
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint7.setColor(-1);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(17.448853f, 35.66546f);
        pathInstancePath5.lineTo(17.448853f, 75.79919f);
        pathInstancePath5.cubicTo(17.448853f, 77.45719f, 18.7972f, 78.80127f, 20.453722f, 78.80127f);
        pathInstancePath5.lineTo(87.61659f, 78.80127f);
        pathInstancePath5.cubicTo(89.27613f, 78.80127f, 90.62146f, 77.452194f, 90.62146f, 75.79919f);
        pathInstancePath5.lineTo(90.62146f, 35.66546f);
        pathInstancePath5.lineTo(58.135864f, 60.45544f);
        pathInstancePath5.cubicTo(55.81595f, 62.361008f, 52.25586f, 62.362236f, 49.93445f, 60.45544f);
        pathInstancePath5.lineTo(17.448853f, 35.66546f);
        pathInstancePath5.lineTo(17.448853f, 35.66546f);
        pathInstancePath5.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 2);
        canvas.drawPath(pathInstancePath5, paintInstancePaint7);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint8.setColor(-1);
        Path pathInstancePath6 = c.instancePath(looper);
        pathInstancePath6.moveTo(19.689577f, 29.269043f);
        pathInstancePath6.cubicTo(18.03435f, 29.269043f, 17.749979f, 30.091743f, 19.05684f, 31.10848f);
        pathInstancePath6.lineTo(51.671455f, 56.482616f);
        pathInstancePath6.cubicTo(52.977234f, 57.49851f, 55.09323f, 57.49935f, 56.400093f, 56.482616f);
        pathInstancePath6.lineTo(89.01471f, 31.10848f);
        pathInstancePath6.cubicTo(90.32048f, 30.092587f, 90.03502f, 29.269043f, 88.38197f, 29.269043f);
        pathInstancePath6.lineTo(19.689577f, 29.269043f);
        pathInstancePath6.lineTo(19.689577f, 29.269043f);
        pathInstancePath6.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath6, 2);
        canvas.drawPath(pathInstancePath6, paintInstancePaint8);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
