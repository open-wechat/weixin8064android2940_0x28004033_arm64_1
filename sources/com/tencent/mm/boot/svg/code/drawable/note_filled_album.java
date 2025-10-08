package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class note_filled_album extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
        }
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
            c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(20.5f, 14.136058f);
            pathInstancePath.lineTo(20.5f, 5.5f);
            pathInstancePath.lineTo(3.5f, 5.5f);
            pathInstancePath.lineTo(3.5f, 13.849606f);
            pathInstancePath.lineTo(8.199245f, 10.049258f);
            pathInstancePath.cubicTo(8.661799f, 9.675185f, 9.404626f, 9.693327f, 9.850495f, 10.085084f);
            pathInstancePath.lineTo(14.326923f, 14.018227f);
            pathInstancePath.lineTo(16.609102f, 12.0774975f);
            pathInstancePath.cubicTo(17.071318f, 11.684438f, 17.806723f, 11.692423f, 18.255432f, 12.095083f);
            pathInstancePath.lineTo(20.5f, 14.136058f);
            pathInstancePath.close();
            pathInstancePath.moveTo(2.9918032f, 4.0f);
            pathInstancePath.lineTo(21.008198f, 4.0f);
            pathInstancePath.cubicTo(21.544695f, 4.0f, 22.0f, 4.481137f, 22.0f, 5.0746493f);
            pathInstancePath.lineTo(22.0f, 18.92535f);
            pathInstancePath.cubicTo(22.0f, 19.521152f, 21.555954f, 20.0f, 21.008198f, 20.0f);
            pathInstancePath.lineTo(2.9918032f, 20.0f);
            pathInstancePath.cubicTo(2.4553056f, 20.0f, 2.0f, 19.518864f, 2.0f, 18.92535f);
            pathInstancePath.lineTo(2.0f, 5.0746493f);
            pathInstancePath.cubicTo(2.0f, 4.4788485f, 2.4440453f, 4.0f, 2.9918032f, 4.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
