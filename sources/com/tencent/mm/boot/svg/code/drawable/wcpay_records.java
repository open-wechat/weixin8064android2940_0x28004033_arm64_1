package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class wcpay_records extends c {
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
        pathInstancePath.moveTo(5.076923f, 2.9f);
        pathInstancePath.cubicTo(5.4592743f, 2.9f, 5.769231f, 3.2099566f, 5.769231f, 3.5923078f);
        pathInstancePath.lineTo(5.769231f, 3.6076922f);
        pathInstancePath.cubicTo(5.769231f, 3.9900434f, 5.4592743f, 4.3f, 5.076923f, 4.3f);
        pathInstancePath.lineTo(4.384f, 4.3f);
        pathInstancePath.lineTo(4.384f, 21.099f);
        pathInstancePath.lineTo(19.615f, 21.099f);
        pathInstancePath.lineTo(19.615f, 4.3f);
        pathInstancePath.lineTo(18.923077f, 4.3f);
        pathInstancePath.cubicTo(18.540726f, 4.3f, 18.23077f, 3.9900434f, 18.23077f, 3.6076922f);
        pathInstancePath.lineTo(18.23077f, 3.5923078f);
        pathInstancePath.cubicTo(18.23077f, 3.2099566f, 18.540726f, 2.9f, 18.923077f, 2.9f);
        pathInstancePath.lineTo(20.307692f, 2.9f);
        pathInstancePath.cubicTo(20.690042f, 2.9f, 21.0f, 3.2099566f, 21.0f, 3.5923078f);
        pathInstancePath.lineTo(21.0f, 21.807692f);
        pathInstancePath.cubicTo(21.0f, 22.190042f, 20.690042f, 22.5f, 20.307692f, 22.5f);
        pathInstancePath.lineTo(20.294f, 22.499f);
        pathInstancePath.lineTo(3.705498f, 22.499876f);
        pathInstancePath.cubicTo(3.701111f, 22.499958f, 3.6967142f, 22.5f, 3.6923077f, 22.5f);
        pathInstancePath.cubicTo(3.3099568f, 22.5f, 3.0f, 22.190042f, 3.0f, 21.807692f);
        pathInstancePath.lineTo(3.0f, 3.5923078f);
        pathInstancePath.cubicTo(3.0f, 3.2099566f, 3.3099568f, 2.9f, 3.6923077f, 2.9f);
        pathInstancePath.lineTo(5.076923f, 2.9f);
        pathInstancePath.close();
        pathInstancePath.moveTo(16.153847f, 15.5f);
        pathInstancePath.cubicTo(16.536198f, 15.5f, 16.846153f, 15.809957f, 16.846153f, 16.192308f);
        pathInstancePath.lineTo(16.846153f, 16.207693f);
        pathInstancePath.cubicTo(16.846153f, 16.590044f, 16.536198f, 16.9f, 16.153847f, 16.9f);
        pathInstancePath.lineTo(7.8461537f, 16.9f);
        pathInstancePath.cubicTo(7.463803f, 16.9f, 7.1538463f, 16.590044f, 7.1538463f, 16.207693f);
        pathInstancePath.lineTo(7.1538463f, 16.192308f);
        pathInstancePath.cubicTo(7.1538463f, 15.809957f, 7.463803f, 15.5f, 7.8461537f, 15.5f);
        pathInstancePath.lineTo(16.153847f, 15.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(16.153847f, 9.9f);
        pathInstancePath.cubicTo(16.536198f, 9.9f, 16.846153f, 10.209957f, 16.846153f, 10.592308f);
        pathInstancePath.lineTo(16.846153f, 10.607693f);
        pathInstancePath.cubicTo(16.846153f, 10.990044f, 16.536198f, 11.3f, 16.153847f, 11.3f);
        pathInstancePath.lineTo(7.8461537f, 11.3f);
        pathInstancePath.cubicTo(7.463803f, 11.3f, 7.1538463f, 10.990044f, 7.1538463f, 10.607693f);
        pathInstancePath.lineTo(7.1538463f, 10.592308f);
        pathInstancePath.cubicTo(7.1538463f, 10.209957f, 7.463803f, 9.9f, 7.8461537f, 9.9f);
        pathInstancePath.lineTo(16.153847f, 9.9f);
        pathInstancePath.close();
        pathInstancePath.moveTo(7.8461537f, 1.5f);
        pathInstancePath.cubicTo(8.228505f, 1.5f, 8.538462f, 1.8099567f, 8.538462f, 2.1923077f);
        pathInstancePath.lineTo(8.538462f, 5.0076923f);
        pathInstancePath.cubicTo(8.538462f, 5.3900433f, 8.228505f, 5.7f, 7.8461537f, 5.7f);
        pathInstancePath.cubicTo(7.463803f, 5.7f, 7.1538463f, 5.3900433f, 7.1538463f, 5.0076923f);
        pathInstancePath.lineTo(7.1538463f, 2.1923077f);
        pathInstancePath.cubicTo(7.1538463f, 1.8099567f, 7.463803f, 1.5f, 7.8461537f, 1.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(16.153847f, 1.5f);
        pathInstancePath.cubicTo(16.536198f, 1.5f, 16.846153f, 1.8099567f, 16.846153f, 2.1923077f);
        pathInstancePath.lineTo(16.846153f, 5.0076923f);
        pathInstancePath.cubicTo(16.846153f, 5.3900433f, 16.536198f, 5.7f, 16.153847f, 5.7f);
        pathInstancePath.cubicTo(15.771495f, 5.7f, 15.461538f, 5.3900433f, 15.461538f, 5.0076923f);
        pathInstancePath.lineTo(15.461538f, 2.1923077f);
        pathInstancePath.cubicTo(15.461538f, 1.8099567f, 15.771495f, 1.5f, 16.153847f, 1.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(13.384615f, 2.9f);
        pathInstancePath.cubicTo(13.766967f, 2.9f, 14.076923f, 3.2099566f, 14.076923f, 3.5923078f);
        pathInstancePath.lineTo(14.076923f, 3.6076922f);
        pathInstancePath.cubicTo(14.076923f, 3.9900434f, 13.766967f, 4.3f, 13.384615f, 4.3f);
        pathInstancePath.lineTo(10.615385f, 4.3f);
        pathInstancePath.cubicTo(10.233033f, 4.3f, 9.923077f, 3.9900434f, 9.923077f, 3.6076922f);
        pathInstancePath.lineTo(9.923077f, 3.5923078f);
        pathInstancePath.cubicTo(9.923077f, 3.2099566f, 10.233033f, 2.9f, 10.615385f, 2.9f);
        pathInstancePath.lineTo(13.384615f, 2.9f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
