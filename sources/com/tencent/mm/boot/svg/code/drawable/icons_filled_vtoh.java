package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_vtoh extends c {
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
        pathInstancePath.moveTo(19.25f, 7.0f);
        pathInstancePath.cubicTo(19.25f, 4.1005f, 16.8995f, 1.75f, 14.0f, 1.75f);
        pathInstancePath.lineTo(14.0f, 0.25f);
        pathInstancePath.cubicTo(17.7279f, 0.25f, 20.75f, 3.27208f, 20.75f, 7.0f);
        pathInstancePath.lineTo(20.75f, 7.18945f);
        pathInstancePath.lineTo(21.4697f, 6.46973f);
        pathInstancePath.lineTo(22.5304f, 7.53039f);
        pathInstancePath.lineTo(20.5304f, 9.53039f);
        pathInstancePath.cubicTo(20.2375f, 9.82328f, 19.7626f, 9.82328f, 19.4697f, 9.53039f);
        pathInstancePath.lineTo(17.4697f, 7.53039f);
        pathInstancePath.lineTo(18.5304f, 6.46973f);
        pathInstancePath.lineTo(19.25f, 7.18934f);
        pathInstancePath.lineTo(19.25f, 7.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-436207616);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(5.0f, 5.0f);
        pathInstancePath2.cubicTo(4.44772f, 5.0f, 4.0f, 5.44772f, 4.0f, 6.0f);
        pathInstancePath2.lineTo(4.0f, 21.0f);
        pathInstancePath2.cubicTo(4.0f, 21.5523f, 4.44771f, 22.0f, 5.0f, 22.0f);
        pathInstancePath2.lineTo(14.0f, 22.0f);
        pathInstancePath2.cubicTo(14.5523f, 22.0f, 15.0f, 21.5523f, 15.0f, 21.0f);
        pathInstancePath2.lineTo(15.0f, 6.0f);
        pathInstancePath2.cubicTo(15.0f, 5.44772f, 14.5523f, 5.0f, 14.0f, 5.0f);
        pathInstancePath2.lineTo(5.0f, 5.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
