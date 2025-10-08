package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_subtitle_icon extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        pathInstancePath.moveTo(7.19531f, 20.9997f);
        pathInstancePath.cubicTo(7.19531f, 16.6919f, 10.6875f, 13.1997f, 14.9953f, 13.1997f);
        pathInstancePath.lineTo(56.9953f, 13.1997f);
        pathInstancePath.cubicTo(61.3031f, 13.1997f, 64.7953f, 16.6919f, 64.7953f, 20.9997f);
        pathInstancePath.lineTo(64.7953f, 50.9997f);
        pathInstancePath.cubicTo(64.7953f, 55.3075f, 61.3031f, 58.7997f, 56.9953f, 58.7997f);
        pathInstancePath.lineTo(14.9953f, 58.7997f);
        pathInstancePath.cubicTo(10.6875f, 58.7997f, 7.19531f, 55.3075f, 7.19531f, 50.9997f);
        pathInstancePath.lineTo(7.19531f, 20.9997f);
        pathInstancePath.close();
        pathInstancePath.moveTo(14.9953f, 16.7997f);
        pathInstancePath.cubicTo(12.6757f, 16.7997f, 10.7953f, 18.6801f, 10.7953f, 20.9997f);
        pathInstancePath.lineTo(10.7953f, 50.9997f);
        pathInstancePath.cubicTo(10.7953f, 53.3193f, 12.6757f, 55.1997f, 14.9953f, 55.1997f);
        pathInstancePath.lineTo(56.9953f, 55.1997f);
        pathInstancePath.cubicTo(59.3149f, 55.1997f, 61.1953f, 53.3193f, 61.1953f, 50.9997f);
        pathInstancePath.lineTo(61.1953f, 20.9997f);
        pathInstancePath.cubicTo(61.1953f, 18.6801f, 59.3149f, 16.7997f, 56.9953f, 16.7997f);
        pathInstancePath.lineTo(14.9953f, 16.7997f);
        pathInstancePath.close();
        pathInstancePath.moveTo(50.9953f, 46.7997f);
        pathInstancePath.lineTo(35.9953f, 46.7997f);
        pathInstancePath.cubicTo(35.0012f, 46.7997f, 34.1953f, 45.9938f, 34.1953f, 44.9997f);
        pathInstancePath.cubicTo(34.1953f, 44.0056f, 35.0012f, 43.1997f, 35.9953f, 43.1997f);
        pathInstancePath.lineTo(50.9953f, 43.1997f);
        pathInstancePath.cubicTo(51.9894f, 43.1997f, 52.7953f, 44.0056f, 52.7953f, 44.9997f);
        pathInstancePath.cubicTo(52.7953f, 45.9938f, 51.9894f, 46.7997f, 50.9953f, 46.7997f);
        pathInstancePath.close();
        pathInstancePath.moveTo(20.9953f, 43.1997f);
        pathInstancePath.cubicTo(20.0012f, 43.1997f, 19.1953f, 44.0056f, 19.1953f, 44.9997f);
        pathInstancePath.cubicTo(19.1953f, 45.9938f, 20.0012f, 46.7997f, 20.9953f, 46.7997f);
        pathInstancePath.lineTo(26.9953f, 46.7997f);
        pathInstancePath.cubicTo(27.9894f, 46.7997f, 28.7953f, 45.9938f, 28.7953f, 44.9997f);
        pathInstancePath.cubicTo(28.7953f, 44.0056f, 27.9894f, 43.1997f, 26.9953f, 43.1997f);
        pathInstancePath.lineTo(20.9953f, 43.1997f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
