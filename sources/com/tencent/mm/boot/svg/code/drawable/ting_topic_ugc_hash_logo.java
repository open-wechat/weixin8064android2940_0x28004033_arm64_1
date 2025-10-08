package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class ting_topic_ugc_hash_logo extends c {
    private final int width = 40;
    private final int height = 40;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 40;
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-372399);
                paintInstancePaint3.setColor(-372399);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(20.0f, 0.0f);
                pathInstancePath.cubicTo(31.045696f, 0.0f, 40.0f, 8.954305f, 40.0f, 20.0f);
                pathInstancePath.cubicTo(40.0f, 31.045696f, 31.045696f, 40.0f, 20.0f, 40.0f);
                pathInstancePath.cubicTo(8.954305f, 40.0f, 0.0f, 31.045696f, 0.0f, 20.0f);
                pathInstancePath.cubicTo(0.0f, 8.954305f, 8.954305f, 0.0f, 20.0f, 0.0f);
                pathInstancePath.close();
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-201326593);
                paintInstancePaint4.setColor(-201326593);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(23.6727f, 12.5f);
                pathInstancePath2.lineTo(23.5537f, 13.6415f);
                pathInstancePath2.cubicTo(23.2477f, 16.5783f, 22.6673f, 16.6058f, 21.2476f, 16.6732f);
                pathInstancePath2.cubicTo(20.8936f, 16.69f, 20.4874f, 16.7093f, 20.0202f, 16.7768f);
                pathInstancePath2.cubicTo(18.3172f, 17.0216f, 16.8121f, 17.9945f, 16.6333f, 19.7105f);
                pathInstancePath2.cubicTo(16.4545f, 21.4265f, 17.6984f, 22.9598f, 19.4144f, 23.1386f);
                pathInstancePath2.cubicTo(20.468f, 23.2484f, 21.2995f, 23.0819f, 21.9579f, 22.7378f);
                pathInstancePath2.cubicTo(23.6312f, 21.8634f, 23.9344f, 19.7015f, 24.1982f, 17.8211f);
                pathInstancePath2.cubicTo(24.203f, 17.7869f, 24.2078f, 17.7528f, 24.2126f, 17.7187f);
                pathInstancePath2.lineTo(25.5784f, 8.0f);
                pathInstancePath2.lineTo(28.5708f, 8.0f);
                pathInstancePath2.lineTo(27.9383f, 12.5f);
                pathInstancePath2.lineTo(31.25f, 12.5f);
                pathInstancePath2.lineTo(31.25f, 15.5f);
                pathInstancePath2.lineTo(27.5167f, 15.5f);
                pathInstancePath2.lineTo(26.4627f, 23.0f);
                pathInstancePath2.lineTo(29.75f, 23.0f);
                pathInstancePath2.lineTo(29.75f, 26.0f);
                pathInstancePath2.lineTo(26.041f, 26.0f);
                pathInstancePath2.lineTo(25.3032f, 31.25f);
                pathInstancePath2.lineTo(22.2737f, 31.25f);
                pathInstancePath2.lineTo(23.0116f, 26.0f);
                pathInstancePath2.lineTo(16.291f, 26.0f);
                pathInstancePath2.lineTo(15.5532f, 31.25f);
                pathInstancePath2.lineTo(12.5237f, 31.25f);
                pathInstancePath2.lineTo(13.2616f, 26.0f);
                pathInstancePath2.lineTo(8.75f, 26.0f);
                pathInstancePath2.lineTo(8.75f, 23.0f);
                pathInstancePath2.lineTo(13.6832f, 23.0f);
                pathInstancePath2.lineTo(14.7372f, 15.5f);
                pathInstancePath2.lineTo(10.25f, 15.5f);
                pathInstancePath2.lineTo(10.25f, 12.5f);
                pathInstancePath2.lineTo(15.1589f, 12.5f);
                pathInstancePath2.lineTo(15.7913f, 8.0f);
                pathInstancePath2.lineTo(18.8208f, 8.0f);
                pathInstancePath2.lineTo(18.1883f, 12.5f);
                pathInstancePath2.lineTo(23.6727f, 12.5f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
