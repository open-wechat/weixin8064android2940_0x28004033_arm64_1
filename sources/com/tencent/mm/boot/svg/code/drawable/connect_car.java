package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class connect_car extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
        }
        if (i16 == 2) {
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
            pathInstancePath.moveTo(13.776992f, 18.44776f);
            pathInstancePath.cubicTo(13.265816f, 17.781214f, 12.962358f, 16.949373f, 12.962358f, 16.047218f);
            pathInstancePath.cubicTo(12.962358f, 13.855613f, 14.753219f, 12.078964f, 16.962358f, 12.078964f);
            pathInstancePath.cubicTo(17.609716f, 12.078964f, 18.221155f, 12.231525f, 18.762138f, 12.502383f);
            pathInstancePath.cubicTo(18.807144f, 12.174689f, 18.830395f, 11.84006f, 18.830395f, 11.5f);
            pathInstancePath.cubicTo(18.830395f, 7.4683213f, 15.562075f, 4.2f, 11.5303955f, 4.2f);
            pathInstancePath.cubicTo(7.498717f, 4.2f, 4.2303953f, 7.4683213f, 4.2303953f, 11.5f);
            pathInstancePath.cubicTo(4.2303953f, 15.531679f, 7.498717f, 18.8f, 11.5303955f, 18.8f);
            pathInstancePath.cubicTo(12.314257f, 18.8f, 13.069262f, 18.676453f, 13.777f, 18.447771f);
            pathInstancePath.close();
            pathInstancePath.moveTo(14.764329f, 19.363182f);
            pathInstancePath.cubicTo(13.767437f, 19.77362f, 12.675353f, 20.0f, 11.5303955f, 20.0f);
            pathInstancePath.cubicTo(6.835975f, 20.0f, 3.0303955f, 16.19442f, 3.0303955f, 11.5f);
            pathInstancePath.cubicTo(3.0303955f, 6.8055797f, 6.835975f, 3.0f, 11.5303955f, 3.0f);
            pathInstancePath.cubicTo(16.224815f, 3.0f, 20.030396f, 6.8055797f, 20.030396f, 11.5f);
            pathInstancePath.cubicTo(20.030396f, 12.114792f, 19.965126f, 12.714339f, 19.841137f, 13.292091f);
            pathInstancePath.cubicTo(20.535353f, 14.005841f, 20.962358f, 14.977059f, 20.962358f, 16.047218f);
            pathInstancePath.cubicTo(20.962358f, 18.238825f, 19.171497f, 20.015472f, 16.962358f, 20.015472f);
            pathInstancePath.cubicTo(16.15048f, 20.015472f, 15.395096f, 19.775515f, 14.764337f, 19.363186f);
            pathInstancePath.close();
            pathInstancePath.moveTo(16.962358f, 18.815472f);
            pathInstancePath.cubicTo(18.510887f, 18.815472f, 19.762358f, 17.573933f, 19.762358f, 16.047218f);
            pathInstancePath.cubicTo(19.762358f, 14.520504f, 18.510887f, 13.278965f, 16.962358f, 13.278965f);
            pathInstancePath.cubicTo(15.41383f, 13.278965f, 14.162358f, 14.520504f, 14.162358f, 16.047218f);
            pathInstancePath.cubicTo(14.162358f, 17.573933f, 15.41383f, 18.815472f, 16.962358f, 18.815472f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
