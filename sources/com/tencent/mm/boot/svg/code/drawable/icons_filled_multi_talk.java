package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_multi_talk extends c {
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
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(15.675893f, 11.268668f);
                pathInstancePath2.cubicTo(16.465866f, 11.124417f, 17.099897f, 11.837961f, 17.645164f, 12.655303f);
                pathInstancePath2.lineTo(19.31019f, 15.183616f);
                pathInstancePath2.cubicTo(20.944593f, 17.68732f, 23.232452f, 21.304405f, 23.247145f, 22.062124f);
                pathInstancePath2.cubicTo(23.291979f, 24.374443f, 19.923523f, 29.272577f, 19.769342f, 31.23948f);
                pathInstancePath2.cubicTo(19.61807f, 33.16927f, 22.149683f, 38.32563f, 27.546892f, 43.821144f);
                pathInstancePath2.lineTo(27.86145f, 44.13855f);
                pathInstancePath2.cubicTo(33.474854f, 49.751953f, 38.79362f, 52.38484f, 40.76052f, 52.23066f);
                pathInstancePath2.cubicTo(42.727425f, 52.076477f, 47.625557f, 48.70802f, 49.937878f, 48.752857f);
                pathInstancePath2.cubicTo(50.72085f, 48.768036f, 54.556995f, 51.210457f, 57.062897f, 52.850964f);
                pathInstancePath2.lineTo(59.190414f, 54.25362f);
                pathInstancePath2.cubicTo(60.069496f, 54.821457f, 60.884598f, 55.48476f, 60.73133f, 56.32411f);
                pathInstancePath2.lineTo(60.7103f, 56.41782f);
                pathInstancePath2.cubicTo(60.388878f, 57.690575f, 57.15026f, 66.37172f, 49.238228f, 65.128555f);
                pathInstancePath2.cubicTo(41.090015f, 63.84828f, 29.730268f, 55.064373f, 23.257206f, 48.742794f);
                pathInstancePath2.lineTo(22.933697f, 48.409485f);
                pathInstancePath2.lineTo(22.275108f, 47.71854f);
                pathInstancePath2.cubicTo(16.061749f, 41.122807f, 8.086618f, 30.495668f, 6.8714447f, 22.761772f);
                pathInstancePath2.cubicTo(5.5911727f, 14.61356f, 14.836547f, 11.421935f, 15.675893f, 11.268668f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(62.092823f, 9.868788f);
                pathInstancePath2.lineTo(62.1f, 10.006461f);
                pathInstancePath2.lineTo(62.1f, 24.783524f);
                pathInstancePath2.cubicTo(62.1f, 25.505203f, 61.461605f, 25.976877f, 60.721874f, 25.736883f);
                pathInstancePath2.lineTo(60.381054f, 25.399904f);
                pathInstancePath2.cubicTo(59.51407f, 24.559996f, 57.233875f, 22.403002f, 55.327614f, 20.645962f);
                pathInstancePath2.lineTo(54.75f, 20.115414f);
                pathInstancePath2.lineTo(54.75f, 14.61777f);
                pathInstancePath2.lineTo(60.721874f, 9.0531025f);
                pathInstancePath2.lineTo(60.721874f, 9.0531025f);
                pathInstancePath2.cubicTo(61.31496f, 8.882406f, 61.93436f, 9.126265f, 62.07189f, 9.740925f);
                pathInstancePath2.lineTo(62.092823f, 9.868788f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(51.75113f, 10.05f);
                pathInstancePath2.cubicTo(52.247562f, 10.05f, 52.65f, 10.435634f, 52.65f, 10.914672f);
                pathInstancePath2.lineTo(52.65f, 23.885328f);
                pathInstancePath2.cubicTo(52.65f, 24.362873f, 52.246502f, 24.75f, 51.75113f, 24.75f);
                pathInstancePath2.lineTo(34.648872f, 24.75f);
                pathInstancePath2.cubicTo(34.15244f, 24.75f, 33.75f, 24.364367f, 33.75f, 23.885328f);
                pathInstancePath2.lineTo(33.75f, 10.914672f);
                pathInstancePath2.cubicTo(33.75f, 10.437126f, 34.153496f, 10.05f, 34.648872f, 10.05f);
                pathInstancePath2.lineTo(51.75113f, 10.05f);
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
