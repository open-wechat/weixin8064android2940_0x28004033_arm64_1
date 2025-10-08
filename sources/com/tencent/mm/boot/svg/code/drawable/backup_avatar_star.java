package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class backup_avatar_star extends c {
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
        paintInstancePaint3.setColor(-15616);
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
        pathInstancePath2.moveTo(19.9999f, 28.6667f);
        pathInstancePath2.lineTo(13.7704f, 31.9417f);
        pathInstancePath2.cubicTo(12.8032f, 32.4502f, 11.6554f, 31.5878f, 11.8358f, 30.5362f);
        pathInstancePath2.lineTo(13.0255f, 23.5995f);
        pathInstancePath2.lineTo(7.98571f, 18.6869f);
        pathInstancePath2.cubicTo(7.20325f, 17.9241f, 7.66877f, 16.566f, 8.72466f, 16.4126f);
        pathInstancePath2.lineTo(15.6895f, 15.4005f);
        pathInstancePath2.lineTo(18.8043f, 9.08931f);
        pathInstancePath2.cubicTo(19.2879f, 8.10945f, 20.7234f, 8.13251f, 21.1956f, 9.08931f);
        pathInstancePath2.lineTo(24.3104f, 15.4005f);
        pathInstancePath2.lineTo(31.2752f, 16.4126f);
        pathInstancePath2.cubicTo(32.3566f, 16.5697f, 32.7782f, 17.9421f, 32.0142f, 18.6869f);
        pathInstancePath2.lineTo(26.9744f, 23.5995f);
        pathInstancePath2.lineTo(28.1641f, 30.5362f);
        pathInstancePath2.cubicTo(28.3488f, 31.6131f, 27.1739f, 32.4382f, 26.2295f, 31.9417f);
        pathInstancePath2.lineTo(19.9999f, 28.6667f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
