package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_magic extends c {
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
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(0.0f, 0.0f);
                pathInstancePath.lineTo(72.0f, 0.0f);
                pathInstancePath.lineTo(72.0f, 72.0f);
                pathInstancePath.lineTo(0.0f, 72.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.close();
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(43.920025f, 10.000783f);
                pathInstancePath2.cubicTo(44.19481f, 10.4123f, 44.32627f, 10.902925f, 44.29406f, 11.396701f);
                pathInstancePath2.lineTo(43.52095f, 23.248135f);
                pathInstancePath2.lineTo(52.845592f, 30.603762f);
                pathInstancePath2.cubicTo(53.821224f, 31.373375f, 53.98823f, 32.788174f, 53.21862f, 33.7638f);
                pathInstancePath2.cubicTo(52.912155f, 34.1523f, 52.486168f, 34.42894f, 52.006603f, 34.55089f);
                pathInstancePath2.lineTo(43.085f, 36.819f);
                pathInstancePath2.lineTo(61.36119f, 57.843174f);
                pathInstancePath2.cubicTo(61.90469f, 58.468395f, 61.83844f, 59.41583f, 61.213215f, 59.959328f);
                pathInstancePath2.lineTo(59.85474f, 61.140232f);
                pathInstancePath2.cubicTo(59.22952f, 61.68373f, 58.28208f, 61.61748f, 57.738586f, 60.99226f);
                pathInstancePath2.lineTo(39.542f, 40.06f);
                pathInstancePath2.lineTo(36.382175f, 48.619194f);
                pathInstancePath2.cubicTo(35.951714f, 49.784897f, 34.657772f, 50.380928f, 33.49207f, 49.950466f);
                pathInstancePath2.cubicTo(33.02788f, 49.779057f, 32.633144f, 49.459404f, 32.36897f, 49.040997f);
                pathInstancePath2.lineTo(26.028326f, 38.998566f);
                pathInstancePath2.lineTo(14.161004f, 38.528625f);
                pathInstancePath2.cubicTo(12.919337f, 38.479458f, 11.952626f, 37.433025f, 12.001796f, 36.19136f);
                pathInstancePath2.cubicTo(12.021375f, 35.69692f, 12.203402f, 35.222725f, 12.519695f, 34.842186f);
                pathInstancePath2.lineTo(20.11125f, 25.708593f);
                pathInstancePath2.lineTo(16.890985f, 14.27688f);
                pathInstancePath2.cubicTo(16.554052f, 13.0807905f, 17.250536f, 11.838029f, 18.446627f, 11.501096f);
                pathInstancePath2.cubicTo(18.922916f, 11.366927f, 19.430151f, 11.39351f, 19.889807f, 11.576729f);
                pathInstancePath2.lineTo(30.922287f, 15.974293f);
                pathInstancePath2.lineTo(40.799377f, 9.379045f);
                pathInstancePath2.cubicTo(41.832806f, 8.68899f, 43.22997f, 8.967351f, 43.920025f, 10.000783f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
