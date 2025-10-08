package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_pay_safe extends c {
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
        pathInstancePath.moveTo(36.0f, 7.5f);
        pathInstancePath.lineTo(60.0f, 16.5f);
        pathInstancePath.lineTo(60.0f, 33.761368f);
        pathInstancePath.cubicTo(60.0f, 48.30043f, 50.104965f, 60.97376f, 36.0f, 64.5f);
        pathInstancePath.cubicTo(21.895035f, 60.97376f, 12.0f, 48.30043f, 12.0f, 33.761368f);
        pathInstancePath.lineTo(12.0f, 16.5f);
        pathInstancePath.lineTo(36.0f, 7.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(36.0f, 11.210795f);
        pathInstancePath.lineTo(15.6f, 19.310795f);
        pathInstancePath.lineTo(15.6f, 33.761368f);
        pathInstancePath.cubicTo(15.6f, 46.34637f, 23.964329f, 57.35426f, 36.0f, 60.774364f);
        pathInstancePath.cubicTo(48.03567f, 57.35426f, 56.4f, 46.34637f, 56.4f, 33.761368f);
        pathInstancePath.lineTo(56.400734f, 30.980385f);
        pathInstancePath.cubicTo(46.56331f, 36.305576f, 30.986734f, 44.73748f, 30.986734f, 44.73748f);
        pathInstancePath.lineTo(30.8075f, 44.83497f);
        pathInstancePath.cubicTo(30.586174f, 44.93883f, 30.337011f, 45.0f, 30.072912f, 45.0f);
        pathInstancePath.cubicTo(29.45985f, 45.0f, 28.9269f, 44.68332f, 28.647186f, 44.21563f);
        pathInstancePath.lineTo(28.540596f, 43.996437f);
        pathInstancePath.lineTo(24.078075f, 34.806988f);
        pathInstancePath.cubicTo(24.029873f, 34.706947f, 24.0f, 34.59353f, 24.0f, 34.483295f);
        pathInstancePath.cubicTo(24.0f, 34.060207f, 24.365936f, 33.717403f, 24.816736f, 33.717403f);
        pathInstancePath.cubicTo(25.001402f, 33.717403f, 25.169094f, 33.774113f, 25.306236f, 33.86969f);
        pathInstancePath.lineTo(30.571238f, 37.387577f);
        pathInstancePath.cubicTo(30.954824f, 37.623333f, 31.41581f, 37.76224f, 31.91006f, 37.76224f);
        pathInstancePath.cubicTo(32.204033f, 37.76224f, 32.485783f, 37.711266f, 32.747166f, 37.62142f);
        pathInstancePath.cubicTo(32.747166f, 37.62142f, 49.806355f, 30.513344f, 56.40019f, 27.771275f);
        pathInstancePath.lineTo(56.4f, 19.310795f);
        pathInstancePath.lineTo(36.0f, 11.210795f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
