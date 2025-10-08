package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_mini_program extends c {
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
            pathInstancePath.moveTo(51.012886f, 38.97225f);
            pathInstancePath.lineTo(50.30511f, 38.983707f);
            pathInstancePath.cubicTo(48.16505f, 38.983707f, 46.91978f, 37.41382f, 47.724277f, 35.603878f);
            pathInstancePath.cubicTo(48.275196f, 34.3184f, 49.518124f, 33.325638f, 50.986015f, 32.999577f);
            pathInstancePath.cubicTo(54.913383f, 32.05159f, 57.58179f, 28.98215f, 57.58179f, 25.413738f);
            pathInstancePath.cubicTo(57.58179f, 21.087517f, 53.451355f, 17.561981f, 48.29233f, 17.561981f);
            pathInstancePath.cubicTo(43.13331f, 17.561981f, 39.002876f, 21.087517f, 39.002876f, 25.413738f);
            pathInstancePath.lineTo(39.002876f, 46.979233f);
            pathInstancePath.cubicTo(39.002876f, 54.57499f, 32.21369f, 60.69297f, 23.851439f, 60.69297f);
            pathInstancePath.cubicTo(15.489182f, 60.69297f, 8.7f, 54.57499f, 8.7f, 46.979233f);
            pathInstancePath.cubicTo(8.7f, 40.318993f, 13.957028f, 34.633987f, 21.119808f, 33.553036f);
            pathInstancePath.lineTo(21.69489f, 33.553036f);
            pathInstancePath.cubicTo(23.315079f, 33.553036f, 24.48211f, 34.522938f, 24.482107f, 35.908073f);
            pathInstancePath.cubicTo(24.482798f, 36.145412f, 24.477034f, 36.25509f, 24.4536f, 36.395687f);
            pathInstancePath.cubicTo(24.42201f, 36.58522f, 24.360502f, 36.766632f, 24.27572f, 36.93286f);
            pathInstancePath.cubicTo(23.759354f, 38.137722f, 22.439314f, 39.18086f, 21.013983f, 39.537167f);
            pathInstancePath.cubicTo(17.11499f, 40.478302f, 14.418211f, 43.529003f, 14.418211f, 46.979233f);
            pathInstancePath.cubicTo(14.418211f, 51.305454f, 18.548643f, 54.83099f, 23.707668f, 54.83099f);
            pathInstancePath.cubicTo(28.866692f, 54.83099f, 32.997124f, 51.305454f, 32.997124f, 46.979233f);
            pathInstancePath.lineTo(32.997124f, 25.413738f);
            pathInstancePath.cubicTo(32.997124f, 17.817982f, 39.78631f, 11.7f, 48.148563f, 11.7f);
            pathInstancePath.cubicTo(56.51082f, 11.7f, 63.3f, 17.817982f, 63.3f, 25.413738f);
            pathInstancePath.cubicTo(63.3f, 32.109337f, 58.16663f, 37.728123f, 51.012886f, 38.97225f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
