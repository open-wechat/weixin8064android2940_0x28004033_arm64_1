package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_game_no_favour_menu extends c {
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
                paintInstancePaint3.setColor(-855638017);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(3.65329f, 2.28073f);
                pathInstancePath.cubicTo(3.58691f, 2.15935f, 3.41259f, 2.15935f, 3.34621f, 2.28073f);
                pathInstancePath.lineTo(2.28691f, 4.21759f);
                pathInstancePath.cubicTo(2.27085f, 4.24695f, 2.24671f, 4.27109f, 2.21734f, 4.28715f);
                pathInstancePath.lineTo(0.280481f, 5.34646f);
                pathInstancePath.cubicTo(0.15911f, 5.41284f, 0.159111f, 5.58715f, 0.280481f, 5.65353f);
                pathInstancePath.lineTo(2.21734f, 6.71284f);
                pathInstancePath.cubicTo(2.24671f, 6.72889f, 2.27085f, 6.75304f, 2.28691f, 6.7824f);
                pathInstancePath.lineTo(3.34621f, 8.71926f);
                pathInstancePath.cubicTo(3.41259f, 8.84063f, 3.58691f, 8.84063f, 3.65329f, 8.71926f);
                pathInstancePath.lineTo(4.71259f, 6.7824f);
                pathInstancePath.cubicTo(4.72865f, 6.75304f, 4.75279f, 6.72889f, 4.78216f, 6.71284f);
                pathInstancePath.lineTo(6.71902f, 5.65353f);
                pathInstancePath.cubicTo(6.84039f, 5.58715f, 6.84039f, 5.41284f, 6.71902f, 5.34646f);
                pathInstancePath.lineTo(4.78216f, 4.28715f);
                pathInstancePath.cubicTo(4.75279f, 4.27109f, 4.72865f, 4.24695f, 4.71259f, 4.21759f);
                pathInstancePath.lineTo(3.65329f, 2.28073f);
                pathInstancePath.close();
                pathInstancePath.moveTo(14.4735f, 2.95069f);
                pathInstancePath.cubicTo(14.3433f, 2.61442f, 13.8675f, 2.61442f, 13.7373f, 2.95069f);
                pathInstancePath.lineTo(11.3663f, 9.07422f);
                pathInstancePath.cubicTo(11.3327f, 9.16112f, 11.2694f, 9.23331f, 11.1876f, 9.27802f);
                pathInstancePath.lineTo(6.84392f, 11.6537f);
                pathInstancePath.cubicTo(6.57015f, 11.8034f, 6.57015f, 12.1966f, 6.84392f, 12.3463f);
                pathInstancePath.lineTo(11.1876f, 14.722f);
                pathInstancePath.cubicTo(11.2694f, 14.7667f, 11.3327f, 14.8389f, 11.3663f, 14.9258f);
                pathInstancePath.lineTo(13.7373f, 21.0493f);
                pathInstancePath.cubicTo(13.8675f, 21.3856f, 14.3433f, 21.3856f, 14.4735f, 21.0493f);
                pathInstancePath.lineTo(16.8445f, 14.9258f);
                pathInstancePath.cubicTo(16.8782f, 14.8389f, 16.9415f, 14.7667f, 17.0232f, 14.722f);
                pathInstancePath.lineTo(21.3669f, 12.3463f);
                pathInstancePath.cubicTo(21.6407f, 12.1966f, 21.6407f, 11.8034f, 21.3669f, 11.6537f);
                pathInstancePath.lineTo(17.0232f, 9.27802f);
                pathInstancePath.cubicTo(16.9415f, 9.23331f, 16.8782f, 9.16112f, 16.8445f, 9.07422f);
                pathInstancePath.lineTo(14.4735f, 2.95069f);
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
