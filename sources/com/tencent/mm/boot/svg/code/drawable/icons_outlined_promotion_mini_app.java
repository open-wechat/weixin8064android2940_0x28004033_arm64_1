package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_promotion_mini_app extends c {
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(20.0f, 3.0f);
        pathInstancePath.cubicTo(20.552284f, 3.0f, 21.0f, 3.4477153f, 21.0f, 4.0f);
        pathInstancePath.lineTo(21.0f, 20.0f);
        pathInstancePath.cubicTo(21.0f, 20.552284f, 20.552284f, 21.0f, 20.0f, 21.0f);
        pathInstancePath.lineTo(4.0f, 21.0f);
        pathInstancePath.cubicTo(3.4477153f, 21.0f, 3.0f, 20.552284f, 3.0f, 20.0f);
        pathInstancePath.lineTo(3.0f, 4.0f);
        pathInstancePath.cubicTo(3.0f, 3.4477153f, 3.4477153f, 3.0f, 4.0f, 3.0f);
        pathInstancePath.lineTo(20.0f, 3.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(19.8f, 4.2f);
        pathInstancePath.lineTo(4.2f, 4.2f);
        pathInstancePath.lineTo(4.2f, 19.8f);
        pathInstancePath.lineTo(19.8f, 19.8f);
        pathInstancePath.lineTo(19.8f, 4.2f);
        pathInstancePath.close();
        pathInstancePath.moveTo(17.4f, 8.0f);
        pathInstancePath.cubicTo(17.698235f, 8.0f, 17.945646f, 8.217589f, 17.992147f, 8.502677f);
        pathInstancePath.lineTo(18.0f, 8.6f);
        pathInstancePath.lineTo(18.0f, 12.1f);
        pathInstancePath.lineTo(16.8f, 12.1f);
        pathInstancePath.lineTo(16.798737f, 10.048f);
        pathInstancePath.lineTo(12.924264f, 13.924264f);
        pathInstancePath.cubicTo(12.715984f, 14.132544f, 12.392675f, 14.155685f, 12.1588335f, 13.9936905f);
        pathInstancePath.lineTo(12.075736f, 13.924264f);
        pathInstancePath.lineTo(10.5f, 12.349f);
        pathInstancePath.lineTo(6.424264f, 16.424265f);
        pathInstancePath.lineTo(5.575736f, 15.575736f);
        pathInstancePath.lineTo(10.075736f, 11.075736f);
        pathInstancePath.cubicTo(10.284016f, 10.867456f, 10.607325f, 10.844315f, 10.8411665f, 11.0063095f);
        pathInstancePath.lineTo(10.924264f, 11.075736f);
        pathInstancePath.lineTo(12.5f, 12.651f);
        pathInstancePath.lineTo(15.9517355f, 9.199f);
        pathInstancePath.lineTo(13.9f, 9.2f);
        pathInstancePath.lineTo(13.9f, 8.0f);
        pathInstancePath.lineTo(17.4f, 8.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
