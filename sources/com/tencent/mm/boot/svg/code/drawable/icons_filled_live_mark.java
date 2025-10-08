package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_live_mark extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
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
                pathInstancePath.moveTo(63.0f, 12.0f);
                pathInstancePath.cubicTo(64.65685f, 12.0f, 66.0f, 13.343145f, 66.0f, 15.0f);
                pathInstancePath.lineTo(66.0f, 57.0f);
                pathInstancePath.cubicTo(66.0f, 58.656853f, 64.65685f, 60.0f, 63.0f, 60.0f);
                pathInstancePath.lineTo(9.0f, 60.0f);
                pathInstancePath.cubicTo(7.343146f, 60.0f, 6.0f, 58.656853f, 6.0f, 57.0f);
                pathInstancePath.lineTo(6.0f, 15.0f);
                pathInstancePath.cubicTo(6.0f, 13.343145f, 7.343146f, 12.0f, 9.0f, 12.0f);
                pathInstancePath.lineTo(63.0f, 12.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(17.736328f, 28.089844f);
                pathInstancePath.lineTo(14.197266f, 28.089844f);
                pathInstancePath.lineTo(14.197266f, 45.0f);
                pathInstancePath.lineTo(25.13086f, 45.0f);
                pathInstancePath.lineTo(25.13086f, 42.070312f);
                pathInstancePath.lineTo(17.736328f, 42.070312f);
                pathInstancePath.lineTo(17.736328f, 28.089844f);
                pathInstancePath.close();
                pathInstancePath.moveTo(30.767578f, 28.089844f);
                pathInstancePath.lineTo(27.228516f, 28.089844f);
                pathInstancePath.lineTo(27.228516f, 45.0f);
                pathInstancePath.lineTo(30.767578f, 45.0f);
                pathInstancePath.lineTo(30.767578f, 28.089844f);
                pathInstancePath.close();
                pathInstancePath.moveTo(36.46289f, 28.089844f);
                pathInstancePath.lineTo(32.501953f, 28.089844f);
                pathInstancePath.lineTo(38.185547f, 45.0f);
                pathInstancePath.lineTo(42.45117f, 45.0f);
                pathInstancePath.lineTo(48.134766f, 28.089844f);
                pathInstancePath.lineTo(44.279297f, 28.089844f);
                pathInstancePath.lineTo(40.41211f, 41.35547f);
                pathInstancePath.lineTo(40.33008f, 41.35547f);
                pathInstancePath.lineTo(36.46289f, 28.089844f);
                pathInstancePath.close();
                pathInstancePath.moveTo(61.060547f, 28.089844f);
                pathInstancePath.lineTo(49.85742f, 28.089844f);
                pathInstancePath.lineTo(49.85742f, 45.0f);
                pathInstancePath.lineTo(61.060547f, 45.0f);
                pathInstancePath.lineTo(61.060547f, 42.070312f);
                pathInstancePath.lineTo(53.396484f, 42.070312f);
                pathInstancePath.lineTo(53.396484f, 37.804688f);
                pathInstancePath.lineTo(60.626953f, 37.804688f);
                pathInstancePath.lineTo(60.626953f, 35.085938f);
                pathInstancePath.lineTo(53.396484f, 35.085938f);
                pathInstancePath.lineTo(53.396484f, 31.007812f);
                pathInstancePath.lineTo(61.060547f, 31.007812f);
                pathInstancePath.lineTo(61.060547f, 28.089844f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
