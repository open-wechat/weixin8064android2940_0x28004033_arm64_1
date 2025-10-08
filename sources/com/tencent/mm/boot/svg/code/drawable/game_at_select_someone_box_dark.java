package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class game_at_select_someone_box_dark extends c {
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
                paintInstancePaint3.setColor(-14803426);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(32.0f, 24.0f);
                pathInstancePath.cubicTo(36.418278f, 24.0f, 40.0f, 27.581722f, 40.0f, 32.0f);
                pathInstancePath.cubicTo(40.0f, 36.418278f, 36.418278f, 40.0f, 32.0f, 40.0f);
                pathInstancePath.cubicTo(27.581722f, 40.0f, 24.0f, 36.418278f, 24.0f, 32.0f);
                pathInstancePath.cubicTo(24.0f, 27.581722f, 27.581722f, 24.0f, 32.0f, 24.0f);
                pathInstancePath.close();
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-16728129);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(25.3335f, 32.0002f);
                pathInstancePath2.cubicTo(25.3335f, 35.6821f, 28.3183f, 38.6668f, 32.0002f, 38.6668f);
                pathInstancePath2.cubicTo(35.6821f, 38.6668f, 38.6668f, 35.6821f, 38.6668f, 32.0002f);
                pathInstancePath2.cubicTo(38.6668f, 28.3183f, 35.6821f, 25.3335f, 32.0002f, 25.3335f);
                pathInstancePath2.cubicTo(28.3183f, 25.3335f, 25.3335f, 28.3183f, 25.3335f, 32.0002f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(34.9485f, 29.6934f);
                pathInstancePath2.lineTo(31.2156f, 33.4262f);
                pathInstancePath2.lineTo(29.3717f, 31.5823f);
                pathInstancePath2.lineTo(28.6667f, 32.2873f);
                pathInstancePath2.lineTo(30.7458f, 34.368f);
                pathInstancePath2.cubicTo(31.0061f, 34.6284f, 31.4282f, 34.6286f, 31.6887f, 34.3682f);
                pathInstancePath2.lineTo(35.6569f, 30.4017f);
                pathInstancePath2.lineTo(34.9485f, 29.6934f);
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
