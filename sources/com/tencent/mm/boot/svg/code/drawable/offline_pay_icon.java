package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;
import x61.a1;

/* loaded from: classes12.dex */
public class offline_pay_icon extends c {
    private final int width = 68;
    private final int height = 73;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 68;
        }
        if (i16 == 1) {
            return 73;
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
        canvas.saveLayerAlpha(null, a1.CTRL_INDEX, 31);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-12414890);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(19.8f, 13.5f);
        pathInstancePath.lineTo(7.014761f, 13.5f);
        pathInstancePath.cubicTo(5.1207285f, 13.5f, 3.6f, 15.027811f, 3.6f, 16.91246f);
        pathInstancePath.lineTo(3.6f, 29.7f);
        pathInstancePath.lineTo(7.2f, 29.7f);
        pathInstancePath.lineTo(7.2f, 20.517391f);
        pathInstancePath.cubicTo(7.2f, 18.630018f, 8.731914f, 17.1f, 10.622746f, 17.1f);
        pathInstancePath.lineTo(19.8f, 17.1f);
        pathInstancePath.lineTo(19.8f, 13.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(47.7f, 13.5f);
        pathInstancePath.lineTo(60.485237f, 13.5f);
        pathInstancePath.cubicTo(62.37116f, 13.5f, 63.9f, 15.027175f, 63.9f, 16.91246f);
        pathInstancePath.lineTo(63.9f, 29.7f);
        pathInstancePath.lineTo(60.3f, 29.7f);
        pathInstancePath.lineTo(60.3f, 20.517391f);
        pathInstancePath.cubicTo(60.3f, 18.629005f, 58.767586f, 17.1f, 56.877254f, 17.1f);
        pathInstancePath.lineTo(47.7f, 17.1f);
        pathInstancePath.lineTo(47.7f, 13.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(63.9f, 43.2f);
        pathInstancePath.lineTo(63.9f, 55.987537f);
        pathInstancePath.cubicTo(63.9f, 57.87219f, 62.379272f, 59.4f, 60.485237f, 59.4f);
        pathInstancePath.lineTo(47.7f, 59.4f);
        pathInstancePath.lineTo(47.7f, 55.8f);
        pathInstancePath.lineTo(56.877254f, 55.8f);
        pathInstancePath.cubicTo(58.768085f, 55.8f, 60.3f, 54.26998f, 60.3f, 52.38261f);
        pathInstancePath.lineTo(60.3f, 43.2f);
        pathInstancePath.lineTo(63.9f, 43.2f);
        pathInstancePath.close();
        pathInstancePath.moveTo(19.8f, 59.4f);
        pathInstancePath.lineTo(7.014761f, 59.4f);
        pathInstancePath.cubicTo(5.1288404f, 59.4f, 3.6f, 57.872826f, 3.6f, 55.987537f);
        pathInstancePath.lineTo(3.6f, 43.2f);
        pathInstancePath.lineTo(7.2f, 43.2f);
        pathInstancePath.lineTo(7.2f, 52.38261f);
        pathInstancePath.cubicTo(7.2f, 54.270996f, 8.732416f, 55.8f, 10.622746f, 55.8f);
        pathInstancePath.lineTo(19.8f, 55.8f);
        pathInstancePath.lineTo(19.8f, 59.4f);
        pathInstancePath.close();
        pathInstancePath.moveTo(20.108116f, 36.142143f);
        pathInstancePath.cubicTo(19.937948f, 35.946686f, 19.946568f, 35.64093f, 20.131533f, 35.45503f);
        pathInstancePath.lineTo(20.838032f, 34.74497f);
        pathInstancePath.cubicTo(21.021133f, 34.560947f, 21.341198f, 34.526764f, 21.565907f, 34.677326f);
        pathInstancePath.lineTo(28.990614f, 39.65209f);
        pathInstancePath.cubicTo(29.209509f, 39.79875f, 29.55232f, 39.78469f, 29.761065f, 39.61685f);
        pathInstancePath.lineTo(49.556328f, 23.700794f);
        pathInstancePath.cubicTo(49.76294f, 23.53467f, 50.077003f, 23.547306f, 50.261967f, 23.733206f);
        pathInstancePath.lineTo(50.968468f, 24.443266f);
        pathInstancePath.cubicTo(51.151566f, 24.627289f, 51.159294f, 24.928797f, 50.980556f, 25.12167f);
        pathInstancePath.cubicTo(50.980556f, 25.12167f, 44.03342f, 32.66838f, 40.34348f, 35.788235f);
        pathInstancePath.cubicTo(37.325737f, 39.566574f, 29.73397f, 46.481808f, 29.73397f, 46.481808f);
        pathInstancePath.cubicTo(29.54232f, 46.65754f, 29.251432f, 46.644333f, 29.07884f, 46.44609f);
        pathInstancePath.lineTo(20.108116f, 36.142143f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
