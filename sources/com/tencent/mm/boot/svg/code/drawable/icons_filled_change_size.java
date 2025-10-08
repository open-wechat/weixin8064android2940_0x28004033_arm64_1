package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_change_size extends c {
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
        paintInstancePaint3.setColor(-1);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(5.0f, 4.5f);
        pathInstancePath.cubicTo(4.7238574f, 4.5f, 4.5f, 4.7238574f, 4.5f, 5.0f);
        pathInstancePath.lineTo(4.5f, 8.75f);
        pathInstancePath.lineTo(3.0f, 8.75f);
        pathInstancePath.lineTo(3.0f, 4.0f);
        pathInstancePath.cubicTo(3.0f, 3.4477153f, 3.4477153f, 3.0f, 4.0f, 3.0f);
        pathInstancePath.lineTo(8.75f, 3.0f);
        pathInstancePath.lineTo(8.75f, 4.5f);
        pathInstancePath.lineTo(5.0f, 4.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(5.0f, 19.5f);
        pathInstancePath.lineTo(8.75f, 19.5f);
        pathInstancePath.lineTo(8.75f, 21.0f);
        pathInstancePath.lineTo(4.0f, 21.0f);
        pathInstancePath.cubicTo(3.4477153f, 21.0f, 3.0f, 20.552284f, 3.0f, 20.0f);
        pathInstancePath.lineTo(3.0f, 15.25f);
        pathInstancePath.lineTo(4.5f, 15.25f);
        pathInstancePath.lineTo(4.5f, 19.0f);
        pathInstancePath.cubicTo(4.5f, 19.276142f, 4.7238574f, 19.5f, 5.0f, 19.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(19.0f, 4.5f);
        pathInstancePath.lineTo(15.25f, 4.5f);
        pathInstancePath.lineTo(15.25f, 3.0f);
        pathInstancePath.lineTo(20.0f, 3.0f);
        pathInstancePath.cubicTo(20.552284f, 3.0f, 21.0f, 3.4477153f, 21.0f, 4.0f);
        pathInstancePath.lineTo(21.0f, 8.75f);
        pathInstancePath.lineTo(19.5f, 8.75f);
        pathInstancePath.lineTo(19.5f, 5.0f);
        pathInstancePath.cubicTo(19.5f, 4.7238574f, 19.276142f, 4.5f, 19.0f, 4.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(19.0f, 19.5f);
        pathInstancePath.cubicTo(19.276142f, 19.5f, 19.5f, 19.276142f, 19.5f, 19.0f);
        pathInstancePath.lineTo(19.5f, 15.25f);
        pathInstancePath.lineTo(21.0f, 15.25f);
        pathInstancePath.lineTo(21.0f, 20.0f);
        pathInstancePath.cubicTo(21.0f, 20.552284f, 20.552284f, 21.0f, 20.0f, 21.0f);
        pathInstancePath.lineTo(15.25f, 21.0f);
        pathInstancePath.lineTo(15.25f, 19.5f);
        pathInstancePath.lineTo(19.0f, 19.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(8.0f, 7.0f);
        pathInstancePath.lineTo(16.0f, 7.0f);
        pathInstancePath.cubicTo(16.552284f, 7.0f, 17.0f, 7.4477153f, 17.0f, 8.0f);
        pathInstancePath.lineTo(17.0f, 16.0f);
        pathInstancePath.cubicTo(17.0f, 16.552284f, 16.552284f, 17.0f, 16.0f, 17.0f);
        pathInstancePath.lineTo(8.0f, 17.0f);
        pathInstancePath.cubicTo(7.4477153f, 17.0f, 7.0f, 16.552284f, 7.0f, 16.0f);
        pathInstancePath.lineTo(7.0f, 8.0f);
        pathInstancePath.cubicTo(7.0f, 7.4477153f, 7.4477153f, 7.0f, 8.0f, 7.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
