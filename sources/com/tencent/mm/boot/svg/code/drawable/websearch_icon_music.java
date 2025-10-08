package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class websearch_icon_music extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 16;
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-5066062);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(14.965f, 0.623f);
            pathInstancePath.cubicTo(14.965f, 0.58000004f, 14.961f, 0.537f, 14.951f, 0.495f);
            pathInstancePath.cubicTo(14.883f, 0.18f, 14.558001f, -0.037f, 14.237f, 0.037f);
            pathInstancePath.lineTo(5.0270004f, 2.054f);
            pathInstancePath.cubicTo(4.5260005f, 2.1639998f, 4.1620007f, 2.616f, 4.1620007f, 3.129f);
            pathInstancePath.lineTo(4.1620007f, 3.407f);
            pathInstancePath.lineTo(4.1620007f, 3.407f);
            pathInstancePath.lineTo(4.1620007f, 11.347f);
            pathInstancePath.cubicTo(4.1620007f, 11.776f, 3.8560007f, 12.15f, 3.4350007f, 12.235001f);
            pathInstancePath.lineTo(2.1830006f, 12.488001f);
            pathInstancePath.cubicTo(1.4210005f, 12.640001f, 0.85900056f, 13.452001f, 0.90200055f, 14.335001f);
            pathInstancePath.cubicTo(0.941f, 15.135f, 1.579f, 16.0f, 2.541f, 16.0f);
            pathInstancePath.lineTo(2.541f, 16.0f);
            pathInstancePath.cubicTo(2.645f, 16.0f, 2.751f, 15.989f, 2.8569999f, 15.968f);
            pathInstancePath.cubicTo(2.9239998f, 15.954f, 3.774f, 15.768001f, 3.921f, 15.699f);
            pathInstancePath.cubicTo(4.6610003f, 15.353001f, 5.178f, 14.564f, 5.178f, 13.779f);
            pathInstancePath.lineTo(5.178f, 3.183f);
            pathInstancePath.lineTo(13.943001f, 1.2630001f);
            pathInstancePath.lineTo(13.943001f, 9.174f);
            pathInstancePath.cubicTo(13.943001f, 9.604f, 13.636001f, 9.978f, 13.214001f, 10.062f);
            pathInstancePath.lineTo(11.945001f, 10.315001f);
            pathInstancePath.cubicTo(11.177001f, 10.468f, 10.609001f, 11.280001f, 10.653001f, 12.162001f);
            pathInstancePath.cubicTo(10.693001f, 12.964001f, 11.337001f, 13.830001f, 12.306001f, 13.830001f);
            pathInstancePath.cubicTo(12.410001f, 13.830001f, 12.517001f, 13.819001f, 12.623001f, 13.798001f);
            pathInstancePath.cubicTo(12.691001f, 13.784001f, 13.549001f, 13.5980015f, 13.696001f, 13.529001f);
            pathInstancePath.cubicTo(14.442001f, 13.1830015f, 14.963001f, 12.393002f, 14.963001f, 11.608002f);
            pathInstancePath.lineTo(14.963f, 1.04f);
            pathInstancePath.lineTo(14.965f, 1.04f);
            pathInstancePath.lineTo(14.965f, 0.623f);
            pathInstancePath.close();
            pathInstancePath.moveTo(2.001f, 14.278f);
            pathInstancePath.cubicTo(1.9819999f, 13.894f, 2.225f, 13.599f, 2.401f, 13.564f);
            pathInstancePath.lineTo(3.6529999f, 13.311f);
            pathInstancePath.cubicTo(3.8009999f, 13.282f, 3.9439998f, 13.236f, 4.078f, 13.175f);
            pathInstancePath.lineTo(4.078f, 13.779f);
            pathInstancePath.cubicTo(4.078f, 14.134f, 3.805f, 14.54f, 3.499f, 14.684f);
            pathInstancePath.cubicTo(3.3890002f, 14.719f, 2.828f, 14.851f, 2.64f, 14.889f);
            pathInstancePath.cubicTo(2.316f, 14.954f, 2.019f, 14.647f, 2.001f, 14.278f);
            pathInstancePath.close();
            pathInstancePath.moveTo(11.753f, 12.107f);
            pathInstancePath.cubicTo(11.734f, 11.724f, 11.982f, 11.428f, 12.161f, 11.392f);
            pathInstancePath.lineTo(13.431f, 11.139f);
            pathInstancePath.cubicTo(13.582f, 11.109f, 13.728f, 11.062f, 13.866f, 10.999f);
            pathInstancePath.lineTo(13.866f, 11.606f);
            pathInstancePath.cubicTo(13.866f, 11.96f, 13.59f, 12.365f, 13.28f, 12.511f);
            pathInstancePath.cubicTo(13.17f, 12.545f, 12.601999f, 12.6779995f, 12.410999f, 12.717f);
            pathInstancePath.cubicTo(12.075f, 12.779f, 11.771f, 12.477f, 11.753f, 12.107f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
