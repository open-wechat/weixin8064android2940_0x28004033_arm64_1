package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_mic_off extends c {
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(10.0f, 8.66675f);
                pathInstancePath.cubicTo(10.0f, 5.35304f, 12.6863f, 2.66675f, 16.0f, 2.66675f);
                pathInstancePath.cubicTo(19.3137f, 2.66675f, 22.0f, 5.35304f, 22.0f, 8.66675f);
                pathInstancePath.lineTo(22.0f, 14.4266f);
                pathInstancePath.cubicTo(21.4497f, 14.4705f, 20.9146f, 14.5683f, 20.4f, 14.7147f);
                pathInstancePath.lineTo(20.4f, 8.66675f);
                pathInstancePath.cubicTo(20.4f, 6.2367f, 18.4301f, 4.26675f, 16.0f, 4.26675f);
                pathInstancePath.cubicTo(13.5699f, 4.26675f, 11.6f, 6.2367f, 11.6f, 8.66675f);
                pathInstancePath.lineTo(11.6f, 16.6667f);
                pathInstancePath.cubicTo(11.6f, 18.6083f, 12.8575f, 20.2561f, 14.6025f, 20.8402f);
                pathInstancePath.cubicTo(14.4851f, 21.3605f, 14.4168f, 21.8994f, 14.4027f, 22.4518f);
                pathInstancePath.cubicTo(11.8644f, 21.7525f, 10.0f, 19.4274f, 10.0f, 16.6667f);
                pathInstancePath.lineTo(10.0f, 8.66675f);
                pathInstancePath.close();
                pathInstancePath.moveTo(16.8f, 28.4908f);
                pathInstancePath.cubicTo(15.8386f, 27.5224f, 15.1153f, 26.3173f, 14.7253f, 24.9707f);
                pathInstancePath.cubicTo(10.691f, 24.3565f, 7.6f, 20.8726f, 7.6f, 16.6667f);
                pathInstancePath.lineTo(7.6f, 14.6667f);
                pathInstancePath.lineTo(6.0f, 14.6667f);
                pathInstancePath.lineTo(6.0f, 16.6667f);
                pathInstancePath.cubicTo(6.0f, 21.9203f, 10.0512f, 26.2277f, 15.2f, 26.6352f);
                pathInstancePath.lineTo(15.2f, 30.6667f);
                pathInstancePath.lineTo(16.8f, 30.6667f);
                pathInstancePath.lineTo(16.8f, 28.4908f);
                pathInstancePath.close();
                pathInstancePath.moveTo(29.3333f, 22.6667f);
                pathInstancePath.cubicTo(29.3333f, 18.9848f, 26.3486f, 16.0001f, 22.6667f, 16.0001f);
                pathInstancePath.cubicTo(18.9848f, 16.0001f, 16.0f, 18.9848f, 16.0f, 22.6667f);
                pathInstancePath.cubicTo(16.0f, 26.3486f, 18.9848f, 29.3334f, 22.6667f, 29.3334f);
                pathInstancePath.cubicTo(26.3486f, 29.3334f, 29.3333f, 26.3486f, 29.3333f, 22.6667f);
                pathInstancePath.close();
                pathInstancePath.moveTo(17.6f, 22.6667f);
                pathInstancePath.cubicTo(17.6f, 21.5563f, 17.9572f, 20.5294f, 18.563f, 19.6944f);
                pathInstancePath.lineTo(25.639f, 26.7704f);
                pathInstancePath.cubicTo(24.8041f, 27.3762f, 23.7771f, 27.7334f, 22.6667f, 27.7334f);
                pathInstancePath.cubicTo(19.8684f, 27.7334f, 17.6f, 25.465f, 17.6f, 22.6667f);
                pathInstancePath.close();
                pathInstancePath.moveTo(26.7703f, 25.6391f);
                pathInstancePath.lineTo(19.6944f, 18.5631f);
                pathInstancePath.cubicTo(20.5293f, 17.9573f, 21.5563f, 17.6001f, 22.6667f, 17.6001f);
                pathInstancePath.cubicTo(25.4649f, 17.6001f, 27.7333f, 19.8685f, 27.7333f, 22.6667f);
                pathInstancePath.cubicTo(27.7333f, 23.7772f, 27.3761f, 24.8041f, 26.7703f, 25.6391f);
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
