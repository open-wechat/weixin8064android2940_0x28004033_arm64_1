package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class game_download_tip extends c {
    private final int width = 166;
    private final int height = 36;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 166;
        }
        if (i16 == 1) {
            return 36;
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
        paintInstancePaint3.setColor(-11776948);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 4.0f);
        pathInstancePath.cubicTo(0.0f, 1.7908609f, 1.7908609f, 0.0f, 4.0f, 0.0f);
        pathInstancePath.lineTo(162.0f, 0.0f);
        pathInstancePath.cubicTo(164.20914f, 0.0f, 166.0f, 1.7908609f, 166.0f, 4.0f);
        pathInstancePath.lineTo(166.0f, 28.0f);
        pathInstancePath.cubicTo(166.0f, 30.209139f, 164.20914f, 32.0f, 162.0f, 32.0f);
        pathInstancePath.lineTo(4.0f, 32.0f);
        pathInstancePath.cubicTo(1.7908609f, 32.0f, 0.0f, 30.209139f, 0.0f, 28.0f);
        pathInstancePath.lineTo(0.0f, 4.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-11776948);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(74.5149f, 31.9851f);
        pathInstancePath2.lineTo(91.4853f, 31.9853f);
        pathInstancePath2.lineTo(88.3713f, 31.9848f);
        pathInstancePath2.cubicTo(87.8408f, 31.9847f, 87.3319f, 32.1955f, 86.9568f, 32.5706f);
        pathInstancePath2.lineTo(84.0759f, 35.4515f);
        pathInstancePath2.cubicTo(83.6854f, 35.842f, 83.0522f, 35.842f, 82.6617f, 35.4515f);
        pathInstancePath2.lineTo(79.7808f, 32.5706f);
        pathInstancePath2.cubicTo(79.4057f, 32.1955f, 78.8969f, 31.9848f, 78.3665f, 31.9848f);
        pathInstancePath2.lineTo(74.5149f, 31.9851f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
