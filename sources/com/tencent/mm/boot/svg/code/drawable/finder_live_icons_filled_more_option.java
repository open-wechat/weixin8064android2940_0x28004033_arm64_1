package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_icons_filled_more_option extends c {
    private final int width = 28;
    private final int height = 28;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 28;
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
                paintInstancePaint3.setColor(-855638017);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(2.33331f, 13.9999f);
                pathInstancePath.cubicTo(2.33331f, 20.4432f, 7.55666f, 25.6666f, 14.0f, 25.6666f);
                pathInstancePath.cubicTo(20.4433f, 25.6666f, 25.6666f, 20.4432f, 25.6666f, 13.9999f);
                pathInstancePath.cubicTo(25.6666f, 7.5566f, 20.4433f, 2.33325f, 14.0f, 2.33325f);
                pathInstancePath.cubicTo(7.55666f, 2.33325f, 2.33331f, 7.5566f, 2.33331f, 13.9999f);
                pathInstancePath.close();
                pathInstancePath.moveTo(14.0f, 15.75f);
                pathInstancePath.cubicTo(14.9665f, 15.75f, 15.75f, 14.9665f, 15.75f, 14.0f);
                pathInstancePath.cubicTo(15.75f, 13.0335f, 14.9665f, 12.25f, 14.0f, 12.25f);
                pathInstancePath.cubicTo(13.0335f, 12.25f, 12.25f, 13.0335f, 12.25f, 14.0f);
                pathInstancePath.cubicTo(12.25f, 14.9665f, 13.0335f, 15.75f, 14.0f, 15.75f);
                pathInstancePath.close();
                pathInstancePath.moveTo(21.0f, 14.0f);
                pathInstancePath.cubicTo(21.0f, 14.9665f, 20.2165f, 15.75f, 19.25f, 15.75f);
                pathInstancePath.cubicTo(18.2835f, 15.75f, 17.5f, 14.9665f, 17.5f, 14.0f);
                pathInstancePath.cubicTo(17.5f, 13.0335f, 18.2835f, 12.25f, 19.25f, 12.25f);
                pathInstancePath.cubicTo(20.2165f, 12.25f, 21.0f, 13.0335f, 21.0f, 14.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(8.75f, 15.75f);
                pathInstancePath.cubicTo(9.7165f, 15.75f, 10.5f, 14.9665f, 10.5f, 14.0f);
                pathInstancePath.cubicTo(10.5f, 13.0335f, 9.7165f, 12.25f, 8.75f, 12.25f);
                pathInstancePath.cubicTo(7.7835f, 12.25f, 7.0f, 13.0335f, 7.0f, 14.0f);
                pathInstancePath.cubicTo(7.0f, 14.9665f, 7.7835f, 15.75f, 8.75f, 15.75f);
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
