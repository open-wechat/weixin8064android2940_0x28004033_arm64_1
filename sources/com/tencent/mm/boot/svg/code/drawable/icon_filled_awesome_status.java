package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_filled_awesome_status extends c {
    private final int width = 60;
    private final int height = 60;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 60;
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
                pathInstancePath.moveTo(32.7151f, 13.0273f);
                pathInstancePath.cubicTo(37.9356f, 7.80673f, 46.3097f, 7.66172f, 51.7054f, 12.5922f);
                pathInstancePath.lineTo(52.1605f, 13.0273f);
                pathInstancePath.cubicTo(57.3801f, 18.2571f, 57.517f, 26.6234f, 52.586f, 32.0089f);
                pathInstancePath.lineTo(52.1509f, 32.4631f);
                pathInstancePath.lineTo(30.5893f, 53.9823f);
                pathInstancePath.cubicTo(30.264f, 54.307f, 29.7372f, 54.307f, 29.4119f, 53.9823f);
                pathInstancePath.lineTo(7.85028f, 32.4631f);
                pathInstancePath.cubicTo(2.62973f, 27.2529f, 2.47661f, 18.8872f, 7.39695f, 13.4919f);
                pathInstancePath.lineTo(7.8407f, 13.0273f);
                pathInstancePath.cubicTo(13.2104f, 7.65757f, 21.9164f, 7.65757f, 27.2861f, 13.0273f);
                pathInstancePath.lineTo(29.9999f, 15.74f);
                pathInstancePath.lineTo(32.7151f, 13.0273f);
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
