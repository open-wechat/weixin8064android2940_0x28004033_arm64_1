package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class coupon extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(28.666666f, 6.0f);
        pathInstancePath.cubicTo(29.403046f, 6.0f, 30.0f, 6.596954f, 30.0f, 7.3333335f);
        pathInstancePath.lineTo(30.001003f, 13.5f);
        pathInstancePath.cubicTo(28.594185f, 13.5f, 27.454546f, 14.619288f, 27.454546f, 16.0f);
        pathInstancePath.cubicTo(27.454546f, 17.325483f, 28.504837f, 18.410038f, 29.832636f, 18.494682f);
        pathInstancePath.lineTo(30.0f, 18.5f);
        pathInstancePath.lineTo(30.0f, 24.666666f);
        pathInstancePath.cubicTo(30.0f, 25.403046f, 29.403046f, 26.0f, 28.666666f, 26.0f);
        pathInstancePath.lineTo(3.3333333f, 26.0f);
        pathInstancePath.cubicTo(2.5969536f, 26.0f, 2.0f, 25.403046f, 2.0f, 24.666666f);
        pathInstancePath.lineTo(2.0f, 18.5f);
        pathInstancePath.cubicTo(3.4058158f, 18.5f, 4.5454545f, 17.380713f, 4.5454545f, 16.0f);
        pathInstancePath.cubicTo(4.5454545f, 14.619288f, 3.4058158f, 13.5f, 2.0f, 13.5f);
        pathInstancePath.lineTo(2.0f, 7.3333335f);
        pathInstancePath.cubicTo(2.0f, 6.596954f, 2.5969536f, 6.0f, 3.3333333f, 6.0f);
        pathInstancePath.lineTo(28.666666f, 6.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(28.399f, 7.6f);
        pathInstancePath.lineTo(3.599f, 7.6f);
        pathInstancePath.lineTo(3.599f, 12.217f);
        pathInstancePath.lineTo(3.7448542f, 12.280006f);
        pathInstancePath.cubicTo(5.1014175f, 12.903452f, 6.062619f, 14.231622f, 6.140364f, 15.794811f);
        pathInstancePath.lineTo(6.1454544f, 16.0f);
        pathInstancePath.cubicTo(6.1454544f, 17.651552f, 5.1603985f, 19.069443f, 3.7448542f, 19.719994f);
        pathInstancePath.lineTo(3.599f, 19.782f);
        pathInstancePath.lineTo(3.599f, 24.4f);
        pathInstancePath.lineTo(28.399f, 24.4f);
        pathInstancePath.lineTo(28.399f, 19.782f);
        pathInstancePath.lineTo(28.386677f, 19.77784f);
        pathInstancePath.cubicTo(26.956083f, 19.17976f, 25.938618f, 17.811419f, 25.859509f, 16.202349f);
        pathInstancePath.lineTo(25.854546f, 16.0f);
        pathInstancePath.cubicTo(25.854546f, 14.348448f, 26.839602f, 12.930558f, 28.255262f, 12.280006f);
        pathInstancePath.lineTo(28.401f, 12.217f);
        pathInstancePath.lineTo(28.399f, 7.6f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(20.614584f, 12.333333f);
        pathInstancePath2.cubicTo(20.911123f, 12.333333f, 21.151516f, 12.573726f, 21.151516f, 12.870265f);
        pathInstancePath2.lineTo(21.151516f, 13.396401f);
        pathInstancePath2.cubicTo(21.151516f, 13.692941f, 20.911123f, 13.933333f, 20.614584f, 13.933333f);
        pathInstancePath2.lineTo(10.233901f, 13.933333f);
        pathInstancePath2.cubicTo(9.937363f, 13.933333f, 9.69697f, 13.692941f, 9.69697f, 13.396401f);
        pathInstancePath2.lineTo(9.69697f, 12.870265f);
        pathInstancePath2.cubicTo(9.69697f, 12.573726f, 9.937363f, 12.333333f, 10.233901f, 12.333333f);
        pathInstancePath2.lineTo(20.614584f, 12.333333f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(16.796402f, 17.333334f);
        pathInstancePath3.cubicTo(17.092941f, 17.333334f, 17.333334f, 17.573727f, 17.333334f, 17.870266f);
        pathInstancePath3.lineTo(17.333334f, 18.396402f);
        pathInstancePath3.cubicTo(17.333334f, 18.692942f, 17.092941f, 18.933332f, 16.796402f, 18.933332f);
        pathInstancePath3.lineTo(10.233901f, 18.933332f);
        pathInstancePath3.cubicTo(9.937363f, 18.933332f, 9.69697f, 18.692942f, 9.69697f, 18.396402f);
        pathInstancePath3.lineTo(9.69697f, 17.870266f);
        pathInstancePath3.cubicTo(9.69697f, 17.573727f, 9.937363f, 17.333334f, 10.233901f, 17.333334f);
        pathInstancePath3.lineTo(16.796402f, 17.333334f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
