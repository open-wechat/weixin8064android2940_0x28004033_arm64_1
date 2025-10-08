package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class wallet_security_pay_guard extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 32;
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
                paintInstancePaint3.setStrokeWidth(1.0f);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                paintInstancePaint4.setColor(-15432210);
                paintInstancePaint4.setStrokeWidth(1.7333333f);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(15.999968f, 4.866667f);
                pathInstancePath.cubicTo(20.150236f, 4.866667f, 23.993862f, 6.177216f, 27.13068f, 8.403519f);
                pathInstancePath.cubicTo(27.133333f, 12.910462f, 26.011505f, 16.810717f, 24.051256f, 20.172611f);
                pathInstancePath.cubicTo(22.102459f, 23.51487f, 19.32558f, 26.325237f, 15.999294f, 28.327726f);
                pathInstancePath.cubicTo(12.673649f, 26.32453f, 9.897253f, 23.514467f, 7.948724f, 20.172653f);
                pathInstancePath.cubicTo(5.9884806f, 16.810747f, 4.866667f, 12.910479f, 4.866667f, 8.75285f);
                pathInstancePath.cubicTo(8.006618f, 6.1770535f, 11.850019f, 4.866667f, 15.999968f, 4.866667f);
                pathInstancePath.close();
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint5.setColor(-15432210);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(16.007088f, 19.410448f);
                pathInstancePath2.lineTo(5.032304f, 8.867483f);
                pathInstancePath2.lineTo(5.032304f, 7.8929935f);
                pathInstancePath2.lineTo(16.007088f, 15.516818f);
                pathInstancePath2.lineTo(26.98192f, 7.8929935f);
                pathInstancePath2.lineTo(26.98192f, 8.867483f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint5);
                canvas.restore();
                Path pathInstancePath3 = c.instancePath(looper);
                pathInstancePath3.moveTo(0.0f, 0.0f);
                pathInstancePath3.lineTo(32.0f, 0.0f);
                pathInstancePath3.lineTo(32.0f, 32.0f);
                pathInstancePath3.lineTo(0.0f, 32.0f);
                pathInstancePath3.lineTo(0.0f, 0.0f);
                pathInstancePath3.close();
                Path pathInstancePath4 = c.instancePath(looper);
                pathInstancePath4.moveTo(0.0f, 0.0f);
                pathInstancePath4.lineTo(32.0f, 0.0f);
                pathInstancePath4.lineTo(32.0f, 32.0f);
                pathInstancePath4.lineTo(0.0f, 32.0f);
                pathInstancePath4.lineTo(0.0f, 0.0f);
                pathInstancePath4.close();
                c.done(looper);
            }
        }
        return i17;
    }
}
