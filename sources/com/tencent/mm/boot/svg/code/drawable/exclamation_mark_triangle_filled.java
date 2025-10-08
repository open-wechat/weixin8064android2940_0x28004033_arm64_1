package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class exclamation_mark_triangle_filled extends c {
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
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(21.268f, 21.0526f);
                pathInstancePath.cubicTo(22.0378f, 21.0526f, 22.5189f, 20.2192f, 22.1339f, 19.5526f);
                pathInstancePath.lineTo(12.8644f, 3.49994f);
                pathInstancePath.cubicTo(12.4794f, 2.83328f, 11.5171f, 2.83337f, 11.1323f, 3.5001f);
                pathInstancePath.lineTo(1.86588f, 19.5543f);
                pathInstancePath.cubicTo(1.48106f, 20.221f, 1.96226f, 21.0543f, 2.73204f, 21.0542f);
                pathInstancePath.lineTo(21.268f, 21.0526f);
                pathInstancePath.close();
                pathInstancePath.moveTo(13.0082f, 9.0f);
                pathInstancePath.lineTo(10.9918f, 9.0f);
                pathInstancePath.lineTo(11.1194f, 15.166f);
                pathInstancePath.lineTo(12.8806f, 15.166f);
                pathInstancePath.lineTo(13.0082f, 9.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(10.8975f, 17.7051f);
                pathInstancePath.cubicTo(10.8975f, 18.3106f, 11.389f, 18.7871f, 11.9971f, 18.7871f);
                pathInstancePath.cubicTo(12.6099f, 18.7871f, 13.1025f, 18.3117f, 13.1025f, 17.7051f);
                pathInstancePath.cubicTo(13.1025f, 17.0962f, 12.6076f, 16.6289f, 11.9971f, 16.6289f);
                pathInstancePath.cubicTo(11.3913f, 16.6289f, 10.8975f, 17.0973f, 10.8975f, 17.7051f);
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
