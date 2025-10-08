package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_edit_photo_eraser extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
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
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(7.2569f, 12.2506f);
                pathInstancePath.lineTo(14.0449f, 5.46262f);
                pathInstancePath.lineTo(19.7017f, 11.1195f);
                pathInstancePath.lineTo(12.9138f, 17.9074f);
                pathInstancePath.lineTo(7.2569f, 12.2506f);
                pathInstancePath.close();
                pathInstancePath.moveTo(6.12553f, 11.1192f);
                pathInstancePath.lineTo(13.4792f, 3.76556f);
                pathInstancePath.cubicTo(13.7916f, 3.45315f, 14.2981f, 3.45315f, 14.6105f, 3.76556f);
                pathInstancePath.lineTo(21.3988f, 10.5538f);
                pathInstancePath.cubicTo(21.7112f, 10.8662f, 21.7112f, 11.3727f, 21.3988f, 11.6852f);
                pathInstancePath.lineTo(12.2841f, 20.7998f);
                pathInstancePath.lineTo(12.284f, 20.7998f);
                pathInstancePath.lineTo(6.75476f, 20.7998f);
                pathInstancePath.lineTo(6.75463f, 20.7998f);
                pathInstancePath.lineTo(2.16547f, 16.2106f);
                pathInstancePath.cubicTo(1.85305f, 15.8982f, 1.85305f, 15.3917f, 2.16547f, 15.0793f);
                pathInstancePath.lineTo(2.29732f, 14.9474f);
                pathInstancePath.cubicTo(2.30049f, 14.9442f, 2.30367f, 14.9409f, 2.30689f, 14.9377f);
                pathInstancePath.lineTo(6.12547f, 11.1191f);
                pathInstancePath.lineTo(6.12553f, 11.1192f);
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
