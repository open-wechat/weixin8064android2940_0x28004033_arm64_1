package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_ear extends c {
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
        pathInstancePath.moveTo(42.756084f, 23.753653f);
        pathInstancePath.cubicTo(42.756084f, 23.753653f, 32.904655f, 22.533808f, 33.2793f, 30.323002f);
        pathInstancePath.cubicTo(33.655968f, 38.094997f, 41.06112f, 36.807858f, 46.942364f, 42.972137f);
        pathInstancePath.cubicTo(50.873383f, 47.09234f, 50.694675f, 55.362328f, 49.30796f, 58.95535f);
        pathInstancePath.cubicTo(46.944668f, 65.07873f, 40.665535f, 65.99771f, 38.941086f, 66.0f);
        pathInstancePath.cubicTo(33.958065f, 66.00661f, 30.134794f, 64.82345f, 28.11141f, 60.38087f);
        pathInstancePath.cubicTo(26.088026f, 55.938293f, 27.59972f, 49.031265f, 23.877104f, 45.04466f);
        pathInstancePath.cubicTo(20.056442f, 40.953053f, 12.17825f, 32.561337f, 16.036615f, 19.769604f);
        pathInstancePath.cubicTo(17.667137f, 14.363896f, 23.538895f, 6.0f, 38.941086f, 6.0f);
        pathInstancePath.cubicTo(52.097633f, 6.0f, 60.592396f, 14.844056f, 58.082718f, 24.757557f);
        pathInstancePath.cubicTo(55.219227f, 36.064884f, 43.393326f, 34.106762f, 43.393326f, 34.106762f);
        pathInstancePath.lineTo(43.981403f, 30.555119f);
        pathInstancePath.cubicTo(43.99767f, 30.557812f, 44.098087f, 30.57103f, 44.27062f, 30.587133f);
        pathInstancePath.cubicTo(45.954597f, 30.74432f, 47.931103f, 30.576462f, 49.707092f, 29.864014f);
        pathInstancePath.cubicTo(52.115486f, 28.897875f, 53.78163f, 27.077248f, 54.59281f, 23.874062f);
        pathInstancePath.cubicTo(56.5027f, 16.3298f, 49.76442f, 9.6f, 38.941086f, 9.6f);
        pathInstancePath.cubicTo(27.652885f, 9.6f, 21.417698f, 14.395851f, 19.48324f, 20.809208f);
        pathInstancePath.cubicTo(17.412807f, 27.673365f, 19.006674f, 33.338905f, 23.24795f, 38.84005f);
        pathInstancePath.cubicTo(24.181522f, 40.050934f, 24.950243f, 40.91912f, 26.508316f, 42.587685f);
        pathInstancePath.cubicTo(28.916208f, 45.166332f, 29.745024f, 47.971817f, 30.291613f, 52.847862f);
        pathInstancePath.cubicTo(30.320282f, 53.10362f, 30.343494f, 53.317245f, 30.392647f, 53.773994f);
        pathInstancePath.cubicTo(30.705244f, 56.67587f, 30.9238f, 57.87037f, 31.38761f, 58.888718f);
        pathInstancePath.cubicTo(32.560234f, 61.463356f, 34.5903f, 62.40577f, 38.93631f, 62.4f);
        pathInstancePath.cubicTo(39.736103f, 62.39894f, 41.10713f, 62.111256f, 42.33132f, 61.52559f);
        pathInstancePath.cubicTo(44.006718f, 60.72406f, 45.24353f, 59.48811f, 45.949417f, 57.659134f);
        pathInstancePath.cubicTo(47.251934f, 54.284264f, 46.6771f, 47.90922f, 44.337685f, 45.457222f);
        pathInstancePath.cubicTo(43.559967f, 44.64208f, 42.7071f, 43.945812f, 41.728207f, 43.304165f);
        pathInstancePath.cubicTo(41.08307f, 42.88129f, 40.39223f, 42.486404f, 39.544956f, 42.04684f);
        pathInstancePath.cubicTo(39.060635f, 41.795578f, 37.39228f, 40.966763f, 37.204113f, 40.871178f);
        pathInstancePath.cubicTo(32.272728f, 38.36617f, 29.937366f, 35.735035f, 29.683456f, 30.495955f);
        pathInstancePath.cubicTo(29.426466f, 25.152885f, 32.484676f, 21.806908f, 37.10066f, 20.598345f);
        pathInstancePath.cubicTo(38.996887f, 20.101871f, 40.901432f, 20.00654f, 42.62291f, 20.127865f);
        pathInstancePath.cubicTo(42.87304f, 20.145493f, 43.067455f, 20.164715f, 43.19847f, 20.180939f);
        pathInstancePath.lineTo(42.756084f, 23.753653f);
        pathInstancePath.close();
        pathInstancePath.moveTo(33.2793f, 30.323002f);
        pathInstancePath.cubicTo(33.655968f, 38.094997f, 41.06112f, 36.807858f, 46.942364f, 42.972137f);
        pathInstancePath.cubicTo(50.873383f, 47.09234f, 50.694675f, 55.362328f, 49.30796f, 58.95535f);
        pathInstancePath.cubicTo(46.944668f, 65.07873f, 40.665535f, 65.99771f, 38.941086f, 66.0f);
        pathInstancePath.cubicTo(33.958065f, 66.00661f, 30.134794f, 64.82345f, 28.11141f, 60.38087f);
        pathInstancePath.cubicTo(26.088026f, 55.938293f, 27.59972f, 49.031265f, 23.877104f, 45.04466f);
        pathInstancePath.cubicTo(20.056442f, 40.953053f, 12.17825f, 32.561337f, 16.036615f, 19.769604f);
        pathInstancePath.cubicTo(17.667137f, 14.363896f, 23.538895f, 6.0f, 38.941086f, 6.0f);
        pathInstancePath.cubicTo(52.097633f, 6.0f, 60.592396f, 14.844056f, 58.082718f, 24.757557f);
        pathInstancePath.cubicTo(55.219227f, 36.064884f, 43.393326f, 34.106762f, 43.393326f, 34.106762f);
        pathInstancePath.lineTo(43.981403f, 30.555119f);
        pathInstancePath.cubicTo(43.99767f, 30.557812f, 44.098087f, 30.57103f, 44.27062f, 30.587133f);
        pathInstancePath.cubicTo(45.954597f, 30.74432f, 47.931103f, 30.576462f, 49.707092f, 29.864014f);
        pathInstancePath.cubicTo(52.115486f, 28.897875f, 53.78163f, 27.077248f, 54.59281f, 23.874062f);
        pathInstancePath.cubicTo(56.5027f, 16.3298f, 49.76442f, 9.6f, 38.941086f, 9.6f);
        pathInstancePath.cubicTo(27.652885f, 9.6f, 21.417698f, 14.395851f, 19.48324f, 20.809208f);
        pathInstancePath.cubicTo(17.412807f, 27.673365f, 19.006674f, 33.338905f, 23.24795f, 38.84005f);
        pathInstancePath.cubicTo(24.181522f, 40.050934f, 24.950243f, 40.91912f, 26.508316f, 42.587685f);
        pathInstancePath.cubicTo(28.916208f, 45.166332f, 29.745024f, 47.971817f, 30.291613f, 52.847862f);
        pathInstancePath.cubicTo(30.320282f, 53.10362f, 30.343494f, 53.317245f, 30.392647f, 53.773994f);
        pathInstancePath.cubicTo(30.705244f, 56.67587f, 30.9238f, 57.87037f, 31.38761f, 58.888718f);
        pathInstancePath.cubicTo(32.560234f, 61.463356f, 34.5903f, 62.40577f, 38.93631f, 62.4f);
        pathInstancePath.cubicTo(39.736103f, 62.39894f, 41.10713f, 62.111256f, 42.33132f, 61.52559f);
        pathInstancePath.cubicTo(44.006718f, 60.72406f, 45.24353f, 59.48811f, 45.949417f, 57.659134f);
        pathInstancePath.cubicTo(47.251934f, 54.284264f, 46.6771f, 47.90922f, 44.337685f, 45.457222f);
        pathInstancePath.cubicTo(43.559967f, 44.64208f, 42.7071f, 43.945812f, 41.728207f, 43.304165f);
        pathInstancePath.cubicTo(41.08307f, 42.88129f, 40.39223f, 42.486404f, 39.544956f, 42.04684f);
        pathInstancePath.cubicTo(39.060635f, 41.795578f, 37.39228f, 40.966763f, 37.204113f, 40.871178f);
        pathInstancePath.cubicTo(32.272728f, 38.36617f, 29.937366f, 35.735035f, 29.683456f, 30.495955f);
        pathInstancePath.cubicTo(29.426466f, 25.152885f, 32.484676f, 21.806908f, 37.10066f, 20.598345f);
        pathInstancePath.cubicTo(38.996887f, 20.101871f, 40.901432f, 20.00654f, 42.62291f, 20.127865f);
        pathInstancePath.cubicTo(42.87304f, 20.145493f, 43.067455f, 20.164715f, 43.19847f, 20.180939f);
        pathInstancePath.lineTo(42.756084f, 23.753653f);
        pathInstancePath.cubicTo(42.756084f, 23.753653f, 32.904655f, 22.533808f, 33.2793f, 30.323002f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
