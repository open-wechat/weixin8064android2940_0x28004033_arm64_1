package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_album extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
        }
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
            c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(61.5f, 42.408176f);
            pathInstancePath.lineTo(61.5f, 16.5f);
            pathInstancePath.lineTo(10.5f, 16.5f);
            pathInstancePath.lineTo(10.5f, 41.548817f);
            pathInstancePath.lineTo(24.597736f, 30.147776f);
            pathInstancePath.cubicTo(25.985397f, 29.025555f, 28.213877f, 29.07998f, 29.551487f, 30.25525f);
            pathInstancePath.lineTo(42.98077f, 42.05468f);
            pathInstancePath.lineTo(49.82731f, 36.232494f);
            pathInstancePath.cubicTo(51.21395f, 35.053314f, 53.42017f, 35.077267f, 54.766293f, 36.28525f);
            pathInstancePath.lineTo(61.5f, 42.408176f);
            pathInstancePath.close();
            pathInstancePath.moveTo(8.9754095f, 12.0f);
            pathInstancePath.lineTo(63.02459f, 12.0f);
            pathInstancePath.cubicTo(64.63409f, 12.0f, 66.0f, 13.443411f, 66.0f, 15.2239485f);
            pathInstancePath.lineTo(66.0f, 56.77605f);
            pathInstancePath.cubicTo(66.0f, 58.563454f, 64.66786f, 60.0f, 63.02459f, 60.0f);
            pathInstancePath.lineTo(8.9754095f, 60.0f);
            pathInstancePath.cubicTo(7.3659167f, 60.0f, 6.0f, 58.556587f, 6.0f, 56.77605f);
            pathInstancePath.lineTo(6.0f, 15.2239485f);
            pathInstancePath.cubicTo(6.0f, 13.436544f, 7.332136f, 12.0f, 8.9754095f, 12.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
