package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_htov extends c {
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
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(14.4697f, 3.53039f);
        pathInstancePath.lineTo(16.4697f, 5.53039f);
        pathInstancePath.lineTo(17.5303f, 4.46973f);
        pathInstancePath.lineTo(16.8107f, 3.75011f);
        pathInstancePath.lineTo(17.0001f, 3.75011f);
        pathInstancePath.cubicTo(19.8996f, 3.75011f, 22.2501f, 6.10062f, 22.2501f, 9.00011f);
        pathInstancePath.lineTo(23.7501f, 9.00011f);
        pathInstancePath.cubicTo(23.7501f, 5.27219f, 20.728f, 2.25011f, 17.0001f, 2.25011f);
        pathInstancePath.lineTo(16.8106f, 2.25011f);
        pathInstancePath.lineTo(17.5303f, 1.53039f);
        pathInstancePath.lineTo(16.4697f, 0.469727f);
        pathInstancePath.lineTo(14.4697f, 2.46973f);
        pathInstancePath.cubicTo(14.1768f, 2.76262f, 14.1768f, 3.23749f, 14.4697f, 3.53039f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-436207616);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(3.0f, 8.00012f);
        pathInstancePath2.cubicTo(2.44772f, 8.00012f, 2.0f, 8.44784f, 2.0f, 9.00012f);
        pathInstancePath2.lineTo(2.0f, 18.0001f);
        pathInstancePath2.cubicTo(2.0f, 18.5524f, 2.44772f, 19.0001f, 3.0f, 19.0001f);
        pathInstancePath2.lineTo(18.0f, 19.0001f);
        pathInstancePath2.cubicTo(18.5523f, 19.0001f, 19.0f, 18.5524f, 19.0f, 18.0001f);
        pathInstancePath2.lineTo(19.0f, 9.00012f);
        pathInstancePath2.cubicTo(19.0f, 8.44784f, 18.5523f, 8.00012f, 18.0f, 8.00012f);
        pathInstancePath2.lineTo(3.0f, 8.00012f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
