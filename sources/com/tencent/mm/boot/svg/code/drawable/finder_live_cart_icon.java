package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_cart_icon extends c {
    private final int width = 20;
    private final int height = 20;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 20;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(3.22882f, 5.28054f);
                pathInstancePath.lineTo(2.80389f, 3.46605f);
                pathInstancePath.lineTo(1.28901f, 3.33138f);
                pathInstancePath.cubicTo(1.01395f, 3.30693f, 0.810796f, 3.06413f, 0.835247f, 2.78907f);
                pathInstancePath.cubicTo(0.859698f, 2.51401f, 1.1025f, 2.31086f, 1.37756f, 2.33531f);
                pathInstancePath.lineTo(2.95246f, 2.47531f);
                pathInstancePath.cubicTo(3.34649f, 2.51034f, 3.67361f, 2.79419f, 3.76381f, 3.17936f);
                pathInstancePath.lineTo(4.03817f, 4.35088f);
                pathInstancePath.cubicTo(4.04882f, 4.35066f, 4.05952f, 4.35063f, 4.07028f, 4.3508f);
                pathInstancePath.lineTo(17.3589f, 4.56746f);
                pathInstancePath.cubicTo(17.8706f, 4.5758f, 18.254f, 5.03921f, 18.1663f, 5.54346f);
                pathInstancePath.lineTo(16.7823f, 13.5017f);
                pathInstancePath.cubicTo(16.7148f, 13.8894f, 16.3854f, 14.1771f, 15.9921f, 14.1917f);
                pathInstancePath.lineTo(6.10131f, 14.558f);
                pathInstancePath.cubicTo(5.70345f, 14.5727f, 5.35074f, 14.304f, 5.25938f, 13.9165f);
                pathInstancePath.lineTo(3.2456f, 5.37526f);
                pathInstancePath.cubicTo(3.23813f, 5.34357f, 3.23256f, 5.31196f, 3.22882f, 5.28054f);
                pathInstancePath.close();
                pathInstancePath.moveTo(4.84351f, 7.79494f);
                pathInstancePath.lineTo(6.20124f, 13.5536f);
                pathInstancePath.lineTo(15.8202f, 13.1973f);
                pathInstancePath.lineTo(17.1477f, 5.56415f);
                pathInstancePath.lineTo(4.27314f, 5.35424f);
                pathInstancePath.lineTo(4.83678f, 7.76103f);
                pathInstancePath.cubicTo(4.83943f, 7.77234f, 4.84167f, 7.78365f, 4.84351f, 7.79494f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-16777216);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(4.16662f, 17.5f);
                pathInstancePath2.cubicTo(4.62685f, 17.5f, 4.99995f, 17.1269f, 4.99995f, 16.6667f);
                pathInstancePath2.cubicTo(4.99995f, 16.2064f, 4.62685f, 15.8333f, 4.16662f, 15.8333f);
                pathInstancePath2.cubicTo(3.70638f, 15.8333f, 3.33328f, 16.2064f, 3.33328f, 16.6667f);
                pathInstancePath2.cubicTo(3.33328f, 17.1269f, 3.70638f, 17.5f, 4.16662f, 17.5f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint5.setColor(-16777216);
                Path pathInstancePath3 = c.instancePath(looper);
                pathInstancePath3.moveTo(16.6666f, 16.6667f);
                pathInstancePath3.cubicTo(16.6666f, 17.1269f, 16.2935f, 17.5f, 15.8333f, 17.5f);
                pathInstancePath3.cubicTo(15.373f, 17.5f, 15.0f, 17.1269f, 15.0f, 16.6667f);
                pathInstancePath3.cubicTo(15.0f, 16.2064f, 15.373f, 15.8333f, 15.8333f, 15.8333f);
                pathInstancePath3.cubicTo(16.2935f, 15.8333f, 16.6666f, 16.2064f, 16.6666f, 16.6667f);
                pathInstancePath3.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
                canvas.drawPath(pathInstancePath3, paintInstancePaint5);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
