package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_download extends c {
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
        pathInstancePath.moveTo(56.4f, 24.6f);
        pathInstancePath.lineTo(48.0f, 24.6f);
        pathInstancePath.lineTo(48.0f, 21.0f);
        pathInstancePath.lineTo(57.00313f, 21.0f);
        pathInstancePath.cubicTo(58.65261f, 21.0f, 60.0f, 22.337517f, 60.0f, 23.987425f);
        pathInstancePath.lineTo(60.0f, 63.012573f);
        pathInstancePath.cubicTo(60.0f, 64.65324f, 58.662483f, 66.0f, 57.012573f, 66.0f);
        pathInstancePath.lineTo(14.987426f, 66.0f);
        pathInstancePath.cubicTo(13.346761f, 66.0f, 12.0f, 64.66248f, 12.0f, 63.012573f);
        pathInstancePath.lineTo(12.0f, 23.987425f);
        pathInstancePath.cubicTo(12.0f, 22.34676f, 13.341744f, 21.0f, 14.99687f, 21.0f);
        pathInstancePath.lineTo(24.0f, 21.0f);
        pathInstancePath.lineTo(24.0f, 24.6f);
        pathInstancePath.lineTo(15.6f, 24.6f);
        pathInstancePath.lineTo(15.6f, 62.4f);
        pathInstancePath.lineTo(56.4f, 62.4f);
        pathInstancePath.lineTo(56.4f, 24.6f);
        pathInstancePath.close();
        pathInstancePath.moveTo(37.79998f, 37.85149f);
        pathInstancePath.lineTo(44.061016f, 31.590454f);
        pathInstancePath.lineTo(46.6066f, 34.13604f);
        pathInstancePath.lineTo(38.12132f, 42.62132f);
        pathInstancePath.cubicTo(36.94975f, 43.792892f, 35.05025f, 43.792892f, 33.87868f, 42.62132f);
        pathInstancePath.lineTo(25.393398f, 34.13604f);
        pathInstancePath.lineTo(27.938982f, 31.590454f);
        pathInstancePath.lineTo(34.19998f, 37.85145f);
        pathInstancePath.lineTo(34.19998f, 6.0f);
        pathInstancePath.lineTo(37.79998f, 6.0f);
        pathInstancePath.lineTo(37.79998f, 37.85149f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
