package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_menu_ratio_1_1 extends c {
    private final int width = 30;
    private final int height = 30;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 30;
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-855638017);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(9.75f, 20.0f);
        pathInstancePath.lineTo(9.75f, 12.0293f);
        pathInstancePath.lineTo(9.70898f, 12.0293f);
        pathInstancePath.lineTo(7.19336f, 13.7383f);
        pathInstancePath.lineTo(7.19336f, 11.9062f);
        pathInstancePath.lineTo(9.74316f, 10.1357f);
        pathInstancePath.lineTo(11.7939f, 10.1357f);
        pathInstancePath.lineTo(11.7939f, 20.0f);
        pathInstancePath.lineTo(9.75f, 20.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(15.0f, 13.7383f);
        pathInstancePath.cubicTo(14.3779f, 13.7383f, 13.8926f, 13.2529f, 13.8926f, 12.6309f);
        pathInstancePath.cubicTo(13.8926f, 12.0156f, 14.3779f, 11.5234f, 15.0f, 11.5234f);
        pathInstancePath.cubicTo(15.6152f, 11.5234f, 16.1074f, 12.0156f, 16.1074f, 12.6309f);
        pathInstancePath.cubicTo(16.1074f, 13.2529f, 15.6152f, 13.7383f, 15.0f, 13.7383f);
        pathInstancePath.close();
        pathInstancePath.moveTo(15.0f, 18.6055f);
        pathInstancePath.cubicTo(14.3779f, 18.6055f, 13.8926f, 18.1133f, 13.8926f, 17.498f);
        pathInstancePath.cubicTo(13.8926f, 16.876f, 14.3779f, 16.3906f, 15.0f, 16.3906f);
        pathInstancePath.cubicTo(15.6152f, 16.3906f, 16.1074f, 16.876f, 16.1074f, 17.498f);
        pathInstancePath.cubicTo(16.1074f, 18.1133f, 15.6152f, 18.6055f, 15.0f, 18.6055f);
        pathInstancePath.close();
        pathInstancePath.moveTo(19.8535f, 20.0f);
        pathInstancePath.lineTo(19.8535f, 12.0293f);
        pathInstancePath.lineTo(19.8125f, 12.0293f);
        pathInstancePath.lineTo(17.2969f, 13.7383f);
        pathInstancePath.lineTo(17.2969f, 11.9062f);
        pathInstancePath.lineTo(19.8467f, 10.1357f);
        pathInstancePath.lineTo(21.8975f, 10.1357f);
        pathInstancePath.lineTo(21.8975f, 20.0f);
        pathInstancePath.lineTo(19.8535f, 20.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
