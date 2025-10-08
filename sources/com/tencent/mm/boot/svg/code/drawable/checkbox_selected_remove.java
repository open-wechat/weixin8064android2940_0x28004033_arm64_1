package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class checkbox_selected_remove extends c {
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
                paintInstancePaint3.setColor(-372399);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(1.2002f, 11.99995f);
                pathInstancePath.cubicTo(1.2002f, 6.0352745f, 6.0355244f, 1.19995f, 12.0002f, 1.19995f);
                pathInstancePath.lineTo(12.000199f, 1.19995f);
                pathInstancePath.cubicTo(17.964874f, 1.19995f, 22.8002f, 6.0352745f, 22.8002f, 11.99995f);
                pathInstancePath.lineTo(22.8002f, 11.999949f);
                pathInstancePath.cubicTo(22.8002f, 17.964626f, 17.964874f, 22.79995f, 12.000199f, 22.79995f);
                pathInstancePath.lineTo(12.0002f, 22.79995f);
                pathInstancePath.cubicTo(6.0355244f, 22.79995f, 1.2002f, 17.964626f, 1.2002f, 11.999949f);
                pathInstancePath.lineTo(1.2002f, 11.99995f);
                pathInstancePath.close();
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-1);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(11.3695f, 11.3706f);
                pathInstancePath2.lineTo(12.6295f, 11.3706f);
                pathInstancePath2.lineTo(17.3545f, 11.3706f);
                pathInstancePath2.lineTo(17.3545f, 12.6307f);
                pathInstancePath2.lineTo(12.6295f, 12.6307f);
                pathInstancePath2.lineTo(11.3695f, 12.6307f);
                pathInstancePath2.lineTo(6.64453f, 12.6307f);
                pathInstancePath2.lineTo(6.64453f, 11.3706f);
                pathInstancePath2.lineTo(11.3695f, 11.3706f);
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
