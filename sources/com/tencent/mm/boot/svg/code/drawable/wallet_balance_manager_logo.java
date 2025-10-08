package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class wallet_balance_manager_logo extends c {
    private final int width = 240;
    private final int height = 240;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 240;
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
        paintInstancePaint3.setColor(-407039);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(120.0f, 0.0f);
        pathInstancePath.cubicTo(186.27417f, 0.0f, 240.0f, 53.72583f, 240.0f, 120.0f);
        pathInstancePath.cubicTo(240.0f, 186.27417f, 186.27417f, 240.0f, 120.0f, 240.0f);
        pathInstancePath.cubicTo(53.72583f, 240.0f, 0.0f, 186.27417f, 0.0f, 120.0f);
        pathInstancePath.cubicTo(0.0f, 53.72583f, 53.72583f, 0.0f, 120.0f, 0.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(120.0f, 21.0f);
        pathInstancePath2.cubicTo(174.6762f, 21.0f, 219.0f, 65.32381f, 219.0f, 120.0f);
        pathInstancePath2.cubicTo(219.0f, 174.6762f, 174.6762f, 219.0f, 120.0f, 219.0f);
        pathInstancePath2.cubicTo(65.32381f, 219.0f, 21.0f, 174.6762f, 21.0f, 120.0f);
        pathInstancePath2.cubicTo(21.0f, 65.32381f, 65.32381f, 21.0f, 120.0f, 21.0f);
        pathInstancePath2.close();
        canvas.saveLayerAlpha(null, 102, 31);
        canvas.drawPath(pathInstancePath2, c.instancePaint(paintInstancePaint4, looper));
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-407039);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(125.57143f, 108.0f);
        pathInstancePath3.lineTo(142.28572f, 72.0f);
        pathInstancePath3.lineTo(159.0f, 72.0f);
        pathInstancePath3.lineTo(142.28572f, 108.0f);
        pathInstancePath3.lineTo(159.0f, 108.0f);
        pathInstancePath3.lineTo(159.0f, 123.0f);
        pathInstancePath3.lineTo(126.0f, 123.0f);
        pathInstancePath3.lineTo(126.0f, 135.0f);
        pathInstancePath3.lineTo(159.0f, 135.0f);
        pathInstancePath3.lineTo(159.0f, 150.0f);
        pathInstancePath3.lineTo(126.0f, 150.0f);
        pathInstancePath3.lineTo(126.0f, 171.0f);
        pathInstancePath3.lineTo(114.0f, 171.0f);
        pathInstancePath3.lineTo(114.0f, 150.0f);
        pathInstancePath3.lineTo(81.0f, 150.0f);
        pathInstancePath3.lineTo(81.0f, 135.0f);
        pathInstancePath3.lineTo(114.0f, 135.0f);
        pathInstancePath3.lineTo(114.0f, 123.0f);
        pathInstancePath3.lineTo(81.0f, 123.0f);
        pathInstancePath3.lineTo(81.0f, 108.0f);
        pathInstancePath3.lineTo(97.71429f, 108.0f);
        pathInstancePath3.lineTo(81.0f, 72.0f);
        pathInstancePath3.lineTo(97.71429f, 72.0f);
        pathInstancePath3.lineTo(114.42857f, 108.0f);
        pathInstancePath3.lineTo(125.57143f, 108.0f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
