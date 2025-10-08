package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_add_to_cart_icon extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(12.4002f, 8.19983f);
        pathInstancePath.lineTo(13.6002f, 8.19983f);
        pathInstancePath.lineTo(13.6002f, 10.5997f);
        pathInstancePath.lineTo(16.0f, 10.5997f);
        pathInstancePath.lineTo(16.0f, 11.7997f);
        pathInstancePath.lineTo(13.6002f, 11.7997f);
        pathInstancePath.lineTo(13.6002f, 14.1998f);
        pathInstancePath.lineTo(12.4002f, 14.1998f);
        pathInstancePath.lineTo(12.4002f, 11.7997f);
        pathInstancePath.lineTo(10.0f, 11.7997f);
        pathInstancePath.lineTo(10.0f, 10.5997f);
        pathInstancePath.lineTo(12.4002f, 10.5997f);
        pathInstancePath.lineTo(12.4002f, 8.19983f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(3.36477f, 4.15908f);
        pathInstancePath2.lineTo(3.87468f, 6.33647f);
        pathInstancePath2.cubicTo(3.87917f, 6.37417f, 3.88585f, 6.4121f, 3.89482f, 6.45014f);
        pathInstancePath2.lineTo(6.31135f, 16.6996f);
        pathInstancePath2.cubicTo(6.42099f, 17.1646f, 6.84424f, 17.4871f, 7.32167f, 17.4694f);
        pathInstancePath2.lineTo(19.1906f, 17.0298f);
        pathInstancePath2.cubicTo(19.6625f, 17.0123f, 20.0579f, 16.6671f, 20.1388f, 16.2018f);
        pathInstancePath2.lineTo(21.7997f, 6.65199f);
        pathInstancePath2.cubicTo(21.9049f, 6.04688f, 21.4449f, 5.49079f, 20.8308f, 5.48078f);
        pathInstancePath2.lineTo(4.88443f, 5.2208f);
        pathInstancePath2.cubicTo(4.87152f, 5.22058f, 4.85868f, 5.22062f, 4.8459f, 5.22088f);
        pathInstancePath2.lineTo(4.51667f, 3.81506f);
        pathInstancePath2.cubicTo(4.40843f, 3.35286f, 4.01589f, 3.01223f, 3.54305f, 2.9702f);
        pathInstancePath2.lineTo(1.65316f, 2.8022f);
        pathInstancePath2.cubicTo(1.3231f, 2.77286f, 1.03174f, 3.01664f, 1.00239f, 3.34671f);
        pathInstancePath2.cubicTo(0.973052f, 3.67678f, 1.21684f, 3.96814f, 1.54691f, 3.99748f);
        pathInstancePath2.lineTo(3.36477f, 4.15908f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(7.44159f, 16.2641f);
        pathInstancePath2.lineTo(5.81232f, 9.35377f);
        pathInstancePath2.cubicTo(5.8101f, 9.34022f, 5.80741f, 9.32664f, 5.80423f, 9.31307f);
        pathInstancePath2.lineTo(5.12787f, 6.42492f);
        pathInstancePath2.lineTo(20.5773f, 6.67681f);
        pathInstancePath2.lineTo(18.9843f, 15.8366f);
        pathInstancePath2.lineTo(7.44159f, 16.2641f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(6.00003f, 19.9998f);
        pathInstancePath3.cubicTo(6.00003f, 20.5521f, 5.55232f, 20.9998f, 5.00003f, 20.9998f);
        pathInstancePath3.cubicTo(4.44775f, 20.9998f, 4.00003f, 20.5521f, 4.00003f, 19.9998f);
        pathInstancePath3.cubicTo(4.00003f, 19.4475f, 4.44775f, 18.9998f, 5.00003f, 18.9998f);
        pathInstancePath3.cubicTo(5.55232f, 18.9998f, 6.00003f, 19.4475f, 6.00003f, 19.9998f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-16777216);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(19.0f, 20.9998f);
        pathInstancePath4.cubicTo(19.5523f, 20.9998f, 20.0f, 20.5521f, 20.0f, 19.9998f);
        pathInstancePath4.cubicTo(20.0f, 19.4475f, 19.5523f, 18.9998f, 19.0f, 18.9998f);
        pathInstancePath4.cubicTo(18.4478f, 18.9998f, 18.0f, 19.4475f, 18.0f, 19.9998f);
        pathInstancePath4.cubicTo(18.0f, 20.5521f, 18.4478f, 20.9998f, 19.0f, 20.9998f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
