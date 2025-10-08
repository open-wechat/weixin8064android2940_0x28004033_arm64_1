package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_role_change extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(13.2181f, 15.0642f);
        pathInstancePath.lineTo(11.8811f, 17.916f);
        pathInstancePath.cubicTo(11.8071f, 18.0739f, 11.8245f, 18.2596f, 11.9267f, 18.4009f);
        pathInstancePath.cubicTo(12.0819f, 18.6158f, 12.382f, 18.6641f, 12.5969f, 18.5088f);
        pathInstancePath.lineTo(18.357f, 14.3461f);
        pathInstancePath.cubicTo(18.5131f, 14.2333f, 18.6056f, 14.0524f, 18.6056f, 13.8598f);
        pathInstancePath.cubicTo(18.6056f, 13.5285f, 18.337f, 13.2598f, 18.0056f, 13.2598f);
        pathInstancePath.lineTo(14.0641f, 13.2598f);
        pathInstancePath.lineTo(14.062f, 13.2642f);
        pathInstancePath.lineTo(6.00006f, 13.2642f);
        pathInstancePath.lineTo(6.00006f, 15.0642f);
        pathInstancePath.lineTo(13.2181f, 15.0642f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(11.0515f, 8.93571f);
        pathInstancePath2.lineTo(12.3885f, 6.08393f);
        pathInstancePath2.cubicTo(12.4626f, 5.92602f, 12.4451f, 5.74037f, 12.343f, 5.59902f);
        pathInstancePath2.cubicTo(12.1877f, 5.38416f, 11.8876f, 5.33585f, 11.6728f, 5.49112f);
        pathInstancePath2.lineTo(5.91259f, 9.65382f);
        pathInstancePath2.cubicTo(5.75649f, 9.76663f, 5.66403f, 9.94752f, 5.66403f, 10.1401f);
        pathInstancePath2.cubicTo(5.66403f, 10.4715f, 5.93265f, 10.7401f, 6.26403f, 10.7401f);
        pathInstancePath2.lineTo(10.2056f, 10.7401f);
        pathInstancePath2.lineTo(10.2076f, 10.7357f);
        pathInstancePath2.lineTo(18.264f, 10.7357f);
        pathInstancePath2.lineTo(18.264f, 8.93571f);
        pathInstancePath2.lineTo(11.0515f, 8.93571f);
        pathInstancePath2.lineTo(11.0515f, 8.93571f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
