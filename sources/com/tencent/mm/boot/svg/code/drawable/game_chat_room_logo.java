package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class game_chat_room_logo extends c {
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
                paintInstancePaint3.setColor(-15683857);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(20.0001f, 12.6667f);
                pathInstancePath.cubicTo(20.0001f, 16.7168f, 16.7168f, 20.0f, 12.6667f, 20.0f);
                pathInstancePath.cubicTo(12.4514f, 20.0f, 12.2382f, 19.9907f, 12.0276f, 19.9725f);
                pathInstancePath.cubicTo(12.0094f, 19.7619f, 12.0001f, 19.5487f, 12.0001f, 19.3333f);
                pathInstancePath.cubicTo(12.0001f, 15.2832f, 15.2833f, 12.0f, 19.3334f, 12.0f);
                pathInstancePath.cubicTo(19.5488f, 12.0f, 19.762f, 12.0093f, 19.9726f, 12.0275f);
                pathInstancePath.cubicTo(19.9908f, 12.2381f, 20.0001f, 12.4513f, 20.0001f, 12.6667f);
                pathInstancePath.close();
                pathInstancePath.moveTo(19.2009f, 9.33419f);
                pathInstancePath.cubicTo(13.7832f, 9.40455f, 9.40463f, 13.7832f, 9.33428f, 19.2008f);
                pathInstancePath.cubicTo(6.95936f, 17.9872f, 5.33341f, 15.5168f, 5.33341f, 12.6667f);
                pathInstancePath.cubicTo(5.33341f, 8.61658f, 8.61666f, 5.33333f, 12.6667f, 5.33333f);
                pathInstancePath.cubicTo(15.5169f, 5.33333f, 17.9873f, 6.95927f, 19.2009f, 9.33419f);
                pathInstancePath.close();
                pathInstancePath.moveTo(22.2383f, 9.76178f);
                pathInstancePath.cubicTo(20.9938f, 5.65564f, 17.1793f, 2.66666f, 12.6667f, 2.66666f);
                pathInstancePath.cubicTo(7.1439f, 2.66666f, 2.66675f, 7.14382f, 2.66675f, 12.6667f);
                pathInstancePath.cubicTo(2.66675f, 17.1792f, 5.65572f, 20.9937f, 9.76187f, 22.2382f);
                pathInstancePath.cubicTo(11.0064f, 26.3444f, 14.8209f, 29.3333f, 19.3334f, 29.3333f);
                pathInstancePath.cubicTo(24.8563f, 29.3333f, 29.3334f, 24.8562f, 29.3334f, 19.3333f);
                pathInstancePath.cubicTo(29.3334f, 14.8208f, 26.3444f, 11.0063f, 22.2383f, 9.76178f);
                pathInstancePath.close();
                pathInstancePath.moveTo(22.6659f, 12.7992f);
                pathInstancePath.cubicTo(22.5955f, 18.2168f, 18.2169f, 22.5954f, 12.7993f, 22.6658f);
                pathInstancePath.cubicTo(14.0129f, 25.0407f, 16.4833f, 26.6667f, 19.3334f, 26.6667f);
                pathInstancePath.cubicTo(23.3835f, 26.6667f, 26.6667f, 23.3834f, 26.6667f, 19.3333f);
                pathInstancePath.cubicTo(26.6667f, 16.4832f, 25.0408f, 14.0128f, 22.6659f, 12.7992f);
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
