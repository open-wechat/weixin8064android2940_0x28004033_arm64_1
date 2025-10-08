package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_translate extends c {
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
        pathInstancePath.moveTo(46.423737f, 27.808594f);
        pathInstancePath.lineTo(51.36328f, 27.808594f);
        pathInstancePath.lineTo(52.652344f, 31.910156f);
        pathInstancePath.lineTo(56.414062f, 31.910156f);
        pathInstancePath.lineTo(50.53125f, 15.0f);
        pathInstancePath.lineTo(46.371094f, 15.0f);
        pathInstancePath.lineTo(42.725563f, 25.5f);
        pathInstancePath.lineTo(30.0f, 25.5f);
        pathInstancePath.lineTo(30.0f, 9.00742f);
        pathInstancePath.cubicTo(30.0f, 7.367283f, 31.346468f, 6.0f, 33.00742f, 6.0f);
        pathInstancePath.lineTo(62.99258f, 6.0f);
        pathInstancePath.cubicTo(64.63271f, 6.0f, 66.0f, 7.346468f, 66.0f, 9.00742f);
        pathInstancePath.lineTo(66.0f, 38.99258f);
        pathInstancePath.cubicTo(66.0f, 40.632717f, 64.653534f, 42.0f, 62.99258f, 42.0f);
        pathInstancePath.lineTo(46.5f, 42.0f);
        pathInstancePath.lineTo(46.5f, 28.478062f);
        pathInstancePath.cubicTo(46.5f, 28.247871f, 46.473606f, 28.023783f, 46.423737f, 27.808594f);
        pathInstancePath.close();
        pathInstancePath.moveTo(48.351562f, 18.234375f);
        pathInstancePath.lineTo(48.433594f, 18.234375f);
        pathInstancePath.lineTo(50.601562f, 25.160156f);
        pathInstancePath.lineTo(46.183594f, 25.160156f);
        pathInstancePath.lineTo(48.351562f, 18.234375f);
        pathInstancePath.close();
        pathInstancePath.moveTo(9.00742f, 30.0f);
        pathInstancePath.lineTo(38.99258f, 30.0f);
        pathInstancePath.cubicTo(40.632717f, 30.0f, 42.0f, 31.346468f, 42.0f, 33.00742f);
        pathInstancePath.lineTo(42.0f, 62.99258f);
        pathInstancePath.cubicTo(42.0f, 64.63271f, 40.653534f, 66.0f, 38.99258f, 66.0f);
        pathInstancePath.lineTo(9.00742f, 66.0f);
        pathInstancePath.cubicTo(7.367283f, 66.0f, 6.0f, 64.653534f, 6.0f, 62.99258f);
        pathInstancePath.lineTo(6.0f, 33.00742f);
        pathInstancePath.cubicTo(6.0f, 31.367283f, 7.346468f, 30.0f, 9.00742f, 30.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(33.675735f, 44.09066f);
        pathInstancePath.lineTo(33.675735f, 41.006893f);
        pathInstancePath.lineTo(24.55474f, 41.006893f);
        pathInstancePath.lineTo(26.31379f, 40.463978f);
        pathInstancePath.cubicTo(26.096622f, 39.55188f, 25.488558f, 38.18373f, 24.94564f, 37.163048f);
        pathInstancePath.lineTo(21.557844f, 38.162014f);
        pathInstancePath.cubicTo(21.970459f, 39.030678f, 22.361359f, 40.13823f, 22.578526f, 41.006893f);
        pathInstancePath.lineTo(13.631267f, 41.006893f);
        pathInstancePath.lineTo(13.631267f, 44.09066f);
        pathInstancePath.lineTo(17.062496f, 44.09066f);
        pathInstancePath.cubicTo(18.191763f, 47.022408f, 19.581629f, 49.51982f, 21.38411f, 51.604618f);
        pathInstancePath.cubicTo(19.19073f, 53.21165f, 16.476147f, 54.340916f, 13.1535f, 55.079285f);
        pathInstancePath.cubicTo(13.761566f, 55.81765f, 14.717099f, 57.29438f, 15.064565f, 58.054462f);
        pathInstancePath.cubicTo(18.495796f, 57.09893f, 21.362394f, 55.73078f, 23.729507f, 53.86315f);
        pathInstancePath.cubicTo(25.966324f, 55.665634f, 28.680904f, 57.012066f, 32.02527f, 57.88073f);
        pathInstancePath.cubicTo(32.503036f, 57.012066f, 33.43685f, 55.6222f, 34.1535f, 54.927265f);
        pathInstancePath.cubicTo(31.004585f, 54.232334f, 28.376871f, 53.081352f, 26.205206f, 51.517754f);
        pathInstancePath.cubicTo(27.985971f, 49.498104f, 29.375837f, 47.044125f, 30.396519f, 44.09066f);
        pathInstancePath.lineTo(33.675735f, 44.09066f);
        pathInstancePath.close();
        pathInstancePath.moveTo(26.83499f, 44.09066f);
        pathInstancePath.cubicTo(26.096622f, 46.175457f, 25.075941f, 47.934505f, 23.794659f, 49.41124f);
        pathInstancePath.cubicTo(22.339643f, 47.869354f, 21.18866f, 46.08859f, 20.341711f, 44.09066f);
        pathInstancePath.lineTo(26.83499f, 44.09066f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
