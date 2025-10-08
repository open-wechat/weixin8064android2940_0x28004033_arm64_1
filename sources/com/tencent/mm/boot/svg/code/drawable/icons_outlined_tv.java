package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_tv extends c {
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
            pathInstancePath.moveTo(9.6f, 15.6f);
            pathInstancePath.lineTo(9.6f, 53.4f);
            pathInstancePath.lineTo(62.4f, 53.4f);
            pathInstancePath.lineTo(62.4f, 15.6f);
            pathInstancePath.lineTo(9.6f, 15.6f);
            pathInstancePath.close();
            pathInstancePath.moveTo(6.0f, 15.0f);
            pathInstancePath.cubicTo(6.0f, 13.343145f, 7.343146f, 12.0f, 9.0f, 12.0f);
            pathInstancePath.lineTo(63.0f, 12.0f);
            pathInstancePath.cubicTo(64.65685f, 12.0f, 66.0f, 13.343145f, 66.0f, 15.0f);
            pathInstancePath.lineTo(66.0f, 54.0f);
            pathInstancePath.cubicTo(66.0f, 55.656853f, 64.65685f, 57.0f, 63.0f, 57.0f);
            pathInstancePath.lineTo(9.0f, 57.0f);
            pathInstancePath.cubicTo(7.343146f, 57.0f, 6.0f, 55.656853f, 6.0f, 54.0f);
            pathInstancePath.lineTo(6.0f, 15.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(24.0f, 62.699997f);
            pathInstancePath.cubicTo(24.0f, 61.705887f, 24.798523f, 60.899998f, 25.8039f, 60.899998f);
            pathInstancePath.lineTo(46.1961f, 60.899998f);
            pathInstancePath.cubicTo(47.192368f, 60.899998f, 48.0f, 61.698956f, 48.0f, 62.699997f);
            pathInstancePath.lineTo(48.0f, 64.5f);
            pathInstancePath.lineTo(24.0f, 64.5f);
            pathInstancePath.lineTo(24.0f, 62.699997f);
            pathInstancePath.close();
            pathInstancePath.moveTo(29.42871f, 45.0f);
            pathInstancePath.lineTo(26.14746f, 45.0f);
            pathInstancePath.lineTo(26.14746f, 26.689453f);
            pathInstancePath.lineTo(19.672852f, 26.689453f);
            pathInstancePath.lineTo(19.672852f, 23.862305f);
            pathInstancePath.lineTo(35.88867f, 23.862305f);
            pathInstancePath.lineTo(35.88867f, 26.689453f);
            pathInstancePath.lineTo(29.42871f, 26.689453f);
            pathInstancePath.lineTo(29.42871f, 45.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(45.120117f, 45.0f);
            pathInstancePath.lineTo(41.53125f, 45.0f);
            pathInstancePath.lineTo(33.987305f, 23.862305f);
            pathInstancePath.lineTo(37.546875f, 23.862305f);
            pathInstancePath.lineTo(43.30371f, 41.308594f);
            pathInstancePath.lineTo(43.3916f, 41.308594f);
            pathInstancePath.lineTo(49.163086f, 23.862305f);
            pathInstancePath.lineTo(52.664062f, 23.862305f);
            pathInstancePath.lineTo(45.120117f, 45.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
