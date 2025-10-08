package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class emoji_download_item_pressed extends c {
    private final int width = 60;
    private final int height = 60;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 60;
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16216826);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(27.52f, 0.0f);
        pathInstancePath.lineTo(32.07f, 0.0f);
        pathInstancePath.cubicTo(46.45f, 0.9f, 58.83f, 13.19f, 60.0f, 27.52f);
        pathInstancePath.lineTo(60.0f, 32.08f);
        pathInstancePath.cubicTo(59.09f, 46.46f, 46.8f, 58.83f, 32.48f, 60.0f);
        pathInstancePath.lineTo(27.93f, 60.0f);
        pathInstancePath.cubicTo(13.55f, 59.1f, 1.17f, 46.81f, 0.0f, 32.48f);
        pathInstancePath.lineTo(0.0f, 27.93f);
        pathInstancePath.cubicTo(0.9f, 13.55f, 13.2f, 1.17f, 27.52f, 0.0f);
        pathInstancePath.lineTo(27.52f, 0.0f);
        pathInstancePath.lineTo(27.52f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(24.383501f, 3.6703784f);
        pathInstancePath.cubicTo(11.597891f, 6.255954f, 1.8089068f, 19.054052f, 3.117434f, 32.111706f);
        pathInstancePath.cubicTo(3.9265237f, 46.387276f, 17.730988f, 58.336826f, 32.024902f, 56.879322f);
        pathInstancePath.cubicTo(46.738342f, 56.09067f, 58.884674f, 41.515614f, 56.75707f, 26.890642f);
        pathInstancePath.cubicTo(55.318687f, 11.726592f, 39.286728f, 0.026614152f, 24.383501f, 3.6703784f);
        pathInstancePath.lineTo(24.383501f, 3.6703784f);
        pathInstancePath.lineTo(24.383501f, 3.6703784f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(25.0f, 15.0f);
        pathInstancePath2.lineTo(36.0f, 15.0f);
        pathInstancePath2.lineTo(36.0f, 31.0f);
        pathInstancePath2.lineTo(25.0f, 31.0f);
        pathInstancePath2.lineTo(25.0f, 15.0f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(14.176433f, 30.047743f);
        pathInstancePath3.lineTo(30.5319f, 46.112846f);
        pathInstancePath3.lineTo(46.914062f, 30.035374f);
        pathInstancePath3.lineTo(14.176433f, 30.047743f);
        pathInstancePath3.lineTo(14.176433f, 30.047743f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
