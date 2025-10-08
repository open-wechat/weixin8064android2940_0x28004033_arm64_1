package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_shop extends c {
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
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(36.0f, 6.0f);
        pathInstancePath.cubicTo(42.628906f, 6.0f, 48.0f, 11.371094f, 48.0f, 18.0f);
        pathInstancePath.lineTo(48.0f, 21.0f);
        pathInstancePath.lineTo(56.996094f, 21.0f);
        pathInstancePath.cubicTo(58.65625f, 21.0f, 60.0f, 22.347656f, 60.0f, 24.023438f);
        pathInstancePath.lineTo(60.0f, 60.023438f);
        pathInstancePath.cubicTo(60.0f, 63.32422f, 57.316406f, 66.0f, 54.01953f, 66.0f);
        pathInstancePath.lineTo(17.980469f, 66.0f);
        pathInstancePath.cubicTo(14.679688f, 66.0f, 12.0f, 63.320312f, 12.0f, 60.023438f);
        pathInstancePath.lineTo(12.0f, 24.023438f);
        pathInstancePath.cubicTo(12.0f, 22.351562f, 13.332031f, 21.0f, 15.003906f, 21.0f);
        pathInstancePath.lineTo(24.0f, 21.0f);
        pathInstancePath.lineTo(24.0f, 18.0f);
        pathInstancePath.cubicTo(24.0f, 11.371094f, 29.371094f, 6.0f, 36.0f, 6.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(56.398438f, 24.601562f);
        pathInstancePath.lineTo(48.0f, 24.597656f);
        pathInstancePath.lineTo(48.0f, 33.0f);
        pathInstancePath.lineTo(44.398438f, 33.0f);
        pathInstancePath.lineTo(44.398438f, 24.597656f);
        pathInstancePath.lineTo(27.597656f, 24.597656f);
        pathInstancePath.lineTo(27.601562f, 33.0f);
        pathInstancePath.lineTo(24.0f, 33.0f);
        pathInstancePath.lineTo(24.0f, 24.597656f);
        pathInstancePath.lineTo(15.601562f, 24.601562f);
        pathInstancePath.lineTo(15.601562f, 60.023438f);
        pathInstancePath.cubicTo(15.601562f, 61.33203f, 16.667969f, 62.398438f, 17.980469f, 62.398438f);
        pathInstancePath.lineTo(54.01953f, 62.398438f);
        pathInstancePath.cubicTo(55.33203f, 62.398438f, 56.398438f, 61.33203f, 56.398438f, 60.023438f);
        pathInstancePath.close();
        pathInstancePath.moveTo(36.0f, 9.601562f);
        pathInstancePath.cubicTo(31.359375f, 9.601562f, 27.601562f, 13.359375f, 27.601562f, 18.0f);
        pathInstancePath.lineTo(27.597656f, 21.0f);
        pathInstancePath.lineTo(44.398438f, 21.0f);
        pathInstancePath.lineTo(44.398438f, 18.0f);
        pathInstancePath.cubicTo(44.398438f, 13.359375f, 40.640625f, 9.601562f, 36.0f, 9.601562f);
        pathInstancePath.close();
        pathInstancePath.moveTo(36.0f, 9.601562f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
