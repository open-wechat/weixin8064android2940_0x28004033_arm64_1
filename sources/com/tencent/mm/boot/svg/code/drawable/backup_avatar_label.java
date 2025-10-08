package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class backup_avatar_label extends c {
    private final int width = 40;
    private final int height = 40;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 40;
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
        paintInstancePaint3.setColor(-15432210);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 4.0f);
        pathInstancePath.cubicTo(0.0f, 1.7908609f, 1.7908609f, 0.0f, 4.0f, 0.0f);
        pathInstancePath.lineTo(36.0f, 0.0f);
        pathInstancePath.cubicTo(38.20914f, 0.0f, 40.0f, 1.7908609f, 40.0f, 4.0f);
        pathInstancePath.lineTo(40.0f, 36.0f);
        pathInstancePath.cubicTo(40.0f, 38.20914f, 38.20914f, 40.0f, 36.0f, 40.0f);
        pathInstancePath.lineTo(4.0f, 40.0f);
        pathInstancePath.cubicTo(1.7908609f, 40.0f, 0.0f, 38.20914f, 0.0f, 36.0f);
        pathInstancePath.lineTo(0.0f, 4.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(8.27602f, 21.0572f);
        pathInstancePath2.cubicTo(7.75532f, 21.5779f, 7.75532f, 22.4221f, 8.27602f, 22.9428f);
        pathInstancePath2.lineTo(17.0571f, 31.7239f);
        pathInstancePath2.cubicTo(17.5778f, 32.2446f, 18.422f, 32.2446f, 18.9427f, 31.7239f);
        pathInstancePath2.lineTo(31.6094f, 19.0572f);
        pathInstancePath2.cubicTo(31.8594f, 18.8071f, 31.9999f, 18.468f, 31.9999f, 18.1144f);
        pathInstancePath2.lineTo(31.9999f, 9.33333f);
        pathInstancePath2.cubicTo(31.9999f, 8.59695f, 31.4029f, 8.0f, 30.6665f, 8.0f);
        pathInstancePath2.lineTo(21.8855f, 8.0f);
        pathInstancePath2.cubicTo(21.5319f, 8.0f, 21.1927f, 8.14048f, 20.9427f, 8.39052f);
        pathInstancePath2.lineTo(8.27602f, 21.0572f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(25.3332f, 17.3333f);
        pathInstancePath2.cubicTo(26.806f, 17.3333f, 27.9999f, 16.1394f, 27.9999f, 14.6667f);
        pathInstancePath2.cubicTo(27.9999f, 13.1939f, 26.806f, 12.0f, 25.3332f, 12.0f);
        pathInstancePath2.cubicTo(23.8605f, 12.0f, 22.6665f, 13.1939f, 22.6665f, 14.6667f);
        pathInstancePath2.cubicTo(22.6665f, 16.1394f, 23.8605f, 17.3333f, 25.3332f, 17.3333f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
