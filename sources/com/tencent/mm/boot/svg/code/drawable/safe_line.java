package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class safe_line extends c {
    private final int width = 48;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 48;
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
                paintInstancePaint3.setColor(1275068416);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(40.0f, 18.72917f);
                pathInstancePath.cubicTo(40.0f, 18.72917f, 40.0f, 18.72917f, 40.0f, 18.72917f);
                pathInstancePath.lineTo(40.0f, 22.507578f);
                pathInstancePath.cubicTo(40.0f, 32.200287f, 33.40331f, 40.649174f, 24.0f, 43.0f);
                pathInstancePath.cubicTo(14.59669f, 40.649174f, 8.0f, 32.200287f, 8.0f, 22.507578f);
                pathInstancePath.lineTo(8.0f, 11.0f);
                pathInstancePath.lineTo(24.0f, 5.0f);
                pathInstancePath.lineTo(40.0f, 11.0f);
                pathInstancePath.lineTo(40.0f, 18.729168f);
                pathInstancePath.close();
                pathInstancePath.moveTo(37.6f, 18.514235f);
                pathInstancePath.lineTo(37.6f, 12.873863f);
                pathInstancePath.lineTo(24.0f, 7.4738636f);
                pathInstancePath.lineTo(10.4f, 12.873863f);
                pathInstancePath.lineTo(10.4f, 22.507578f);
                pathInstancePath.cubicTo(10.4f, 30.897581f, 15.976219f, 38.23617f, 24.0f, 40.516243f);
                pathInstancePath.cubicTo(32.02378f, 38.23617f, 37.6f, 30.897581f, 37.6f, 22.507578f);
                pathInstancePath.lineTo(37.6f, 20.653854f);
                pathInstancePath.lineTo(20.657824f, 29.824987f);
                pathInstancePath.lineTo(20.538334f, 29.88998f);
                pathInstancePath.cubicTo(20.390781f, 29.95922f, 20.224674f, 30.0f, 20.048609f, 30.0f);
                pathInstancePath.cubicTo(19.6399f, 30.0f, 19.2846f, 29.78888f, 19.098124f, 29.477085f);
                pathInstancePath.lineTo(19.027065f, 29.330957f);
                pathInstancePath.lineTo(16.05205f, 23.204657f);
                pathInstancePath.cubicTo(16.019915f, 23.137966f, 16.0f, 23.062353f, 16.0f, 22.988865f);
                pathInstancePath.cubicTo(16.0f, 22.706804f, 16.243958f, 22.47827f, 16.54449f, 22.47827f);
                pathInstancePath.cubicTo(16.667603f, 22.47827f, 16.779396f, 22.516075f, 16.870825f, 22.579794f);
                pathInstancePath.lineTo(20.380825f, 24.92505f);
                pathInstancePath.cubicTo(20.63655f, 25.082222f, 20.943872f, 25.174828f, 21.273375f, 25.174828f);
                pathInstancePath.cubicTo(21.469355f, 25.174828f, 21.657188f, 25.140844f, 21.831444f, 25.080948f);
                pathInstancePath.cubicTo(21.831444f, 25.080948f, 33.20402f, 20.342318f, 37.6f, 18.514235f);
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
