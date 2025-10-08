package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_continued_form extends c {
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(56.7125f, 42.025f);
                pathInstancePath.cubicTo(64.82418f, 42.025f, 71.4f, 48.60082f, 71.4f, 56.7125f);
                pathInstancePath.cubicTo(71.4f, 64.82418f, 64.82418f, 71.4f, 56.7125f, 71.4f);
                pathInstancePath.cubicTo(48.60082f, 71.4f, 42.025f, 64.82418f, 42.025f, 56.7125f);
                pathInstancePath.cubicTo(42.025f, 48.60082f, 48.60082f, 42.025f, 56.7125f, 42.025f);
                pathInstancePath.close();
                pathInstancePath.moveTo(56.798977f, 50.03636f);
                pathInstancePath.cubicTo(54.374115f, 50.03636f, 52.75483f, 51.530823f, 52.640907f, 53.834778f);
                pathInstancePath.lineTo(54.59382f, 53.834778f);
                pathInstancePath.cubicTo(54.67519f, 52.633873f, 55.4889f, 51.85996f, 56.701332f, 51.85996f);
                pathInstancePath.cubicTo(58.019543f, 51.85996f, 58.73561f, 52.60719f, 58.73561f, 53.72803f);
                pathInstancePath.cubicTo(58.73561f, 54.87556f, 57.91376f, 55.68506f, 56.70947f, 55.68506f);
                pathInstancePath.lineTo(55.29361f, 55.68506f);
                pathInstancePath.lineTo(55.29361f, 57.410805f);
                pathInstancePath.lineTo(56.742016f, 57.410805f);
                pathInstancePath.cubicTo(58.198563f, 57.410805f, 59.093643f, 58.20251f, 59.093643f, 59.501266f);
                pathInstancePath.cubicTo(59.093643f, 60.68438f, 58.1416f, 61.51167f, 56.79084f, 61.51167f);
                pathInstancePath.cubicTo(55.391254f, 61.51167f, 54.512447f, 60.72886f, 54.4148f, 59.55464f);
                pathInstancePath.lineTo(52.41307f, 59.55464f);
                pathInstancePath.cubicTo(52.518852f, 61.840805f, 54.1951f, 63.388638f, 56.774567f, 63.388638f);
                pathInstancePath.cubicTo(59.337757f, 63.388638f, 61.22557f, 61.858597f, 61.22557f, 59.59022f);
                pathInstancePath.cubicTo(61.22557f, 57.80221f, 60.086372f, 56.62799f, 58.328754f, 56.485664f);
                pathInstancePath.lineTo(58.328754f, 56.43229f);
                pathInstancePath.cubicTo(59.77716f, 56.15653f, 60.753616f, 55.008995f, 60.753616f, 53.416687f);
                pathInstancePath.cubicTo(60.753616f, 51.41518f, 59.109917f, 50.03636f, 56.798977f, 50.03636f);
                pathInstancePath.close();
                pathInstancePath.moveTo(36.15f, 21.4625f);
                pathInstancePath.cubicTo(44.26168f, 21.4625f, 50.8375f, 28.038319f, 50.8375f, 36.15f);
                pathInstancePath.cubicTo(50.8375f, 37.289238f, 50.707794f, 38.398182f, 50.46235f, 39.462868f);
                pathInstancePath.cubicTo(45.010643f, 40.719414f, 40.719414f, 45.010643f, 39.462654f, 50.46213f);
                pathInstancePath.cubicTo(38.398182f, 50.707794f, 37.289238f, 50.8375f, 36.15f, 50.8375f);
                pathInstancePath.cubicTo(28.038319f, 50.8375f, 21.4625f, 44.26168f, 21.4625f, 36.15f);
                pathInstancePath.cubicTo(21.4625f, 28.038319f, 28.038319f, 21.4625f, 36.15f, 21.4625f);
                pathInstancePath.close();
                pathInstancePath.moveTo(36.15f, 29.1f);
                pathInstancePath.cubicTo(33.57682f, 29.1f, 31.74375f, 30.743738f, 31.74375f, 33.03292f);
                pathInstancePath.lineTo(31.74375f, 33.05874f);
                pathInstancePath.lineTo(33.826393f, 33.05874f);
                pathInstancePath.lineTo(33.826393f, 33.024315f);
                pathInstancePath.cubicTo(33.826393f, 31.793665f, 34.79026f, 30.881433f, 36.081154f, 30.881433f);
                pathInstancePath.cubicTo(37.311806f, 30.881433f, 38.232643f, 31.699f, 38.232643f, 32.723106f);
                pathInstancePath.cubicTo(38.232643f, 33.65255f, 37.845375f, 34.28939f, 36.434f, 35.726585f);
                pathInstancePath.lineTo(31.864233f, 40.27053f);
                pathInstancePath.lineTo(31.864233f, 41.767967f);
                pathInstancePath.lineTo(40.590675f, 41.767967f);
                pathInstancePath.lineTo(40.590675f, 39.95211f);
                pathInstancePath.lineTo(34.824684f, 39.95211f);
                pathInstancePath.lineTo(34.824684f, 39.90908f);
                pathInstancePath.lineTo(37.89701f, 36.871178f);
                pathInstancePath.cubicTo(39.523537f, 35.22744f, 40.401344f, 34.108665f, 40.401344f, 32.62844f);
                pathInstancePath.cubicTo(40.401344f, 30.614649f, 38.628517f, 29.1f, 36.15f, 29.1f);
                pathInstancePath.close();
                pathInstancePath.moveTo(15.5875f, 0.9f);
                pathInstancePath.cubicTo(23.699183f, 0.9f, 30.275f, 7.4758177f, 30.275f, 15.5875f);
                pathInstancePath.cubicTo(30.275f, 16.726738f, 30.145294f, 17.83568f, 29.899847f, 18.900368f);
                pathInstancePath.cubicTo(24.448141f, 20.156914f, 20.156914f, 24.448141f, 18.900152f, 29.899633f);
                pathInstancePath.cubicTo(17.83568f, 30.145294f, 16.726738f, 30.275f, 15.5875f, 30.275f);
                pathInstancePath.cubicTo(7.4758177f, 30.275f, 0.9f, 23.699183f, 0.9f, 15.5875f);
                pathInstancePath.cubicTo(0.9f, 7.4758177f, 7.4758177f, 0.9f, 15.5875f, 0.9f);
                pathInstancePath.close();
                pathInstancePath.moveTo(17.501465f, 8.83125f);
                pathInstancePath.lineTo(15.306946f, 8.83125f);
                pathInstancePath.lineTo(12.0625f, 11.111829f);
                pathInstancePath.lineTo(12.0625f, 13.203076f);
                pathInstancePath.lineTo(15.272522f, 10.948316f);
                pathInstancePath.lineTo(15.324158f, 10.948316f);
                pathInstancePath.lineTo(15.324158f, 21.249645f);
                pathInstancePath.lineTo(17.501465f, 21.249645f);
                pathInstancePath.lineTo(17.501465f, 8.83125f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
