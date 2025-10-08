package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class navigation_icon extends c {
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
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(32.0f, 0.0f);
        pathInstancePath.lineTo(32.0f, 32.0f);
        pathInstancePath.lineTo(0.0f, 32.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16268960);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(17.081476f, 2.9393399f);
        pathInstancePath2.lineTo(29.102291f, 14.9601555f);
        pathInstancePath2.cubicTo(29.688078f, 15.545941f, 29.688078f, 16.49569f, 29.102291f, 17.081476f);
        pathInstancePath2.lineTo(17.081476f, 29.102291f);
        pathInstancePath2.cubicTo(16.49569f, 29.688078f, 15.545941f, 29.688078f, 14.9601555f, 29.102291f);
        pathInstancePath2.lineTo(2.9393399f, 17.081476f);
        pathInstancePath2.cubicTo(2.3535533f, 16.49569f, 2.3535533f, 15.545941f, 2.9393399f, 14.9601555f);
        pathInstancePath2.lineTo(14.9601555f, 2.9393399f);
        pathInstancePath2.cubicTo(15.545941f, 2.3535533f, 16.49569f, 2.3535533f, 17.081476f, 2.9393399f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(15.770947f, 10.174019f);
        pathInstancePath2.cubicTo(15.6878195f, 10.101282f, 15.561467f, 10.109706f, 15.488731f, 10.192833f);
        pathInstancePath2.lineTo(12.429484f, 13.689115f);
        pathInstancePath2.cubicTo(12.397584f, 13.725573f, 12.38f, 13.77237f, 12.38f, 13.820815f);
        pathInstancePath2.cubicTo(12.38f, 13.9312725f, 12.469543f, 14.020815f, 12.58f, 14.020815f);
        pathInstancePath2.lineTo(14.939246f, 14.020815f);
        pathInstancePath2.lineTo(14.939246f, 21.820816f);
        pathInstancePath2.cubicTo(14.939246f, 21.931273f, 15.0287895f, 22.020815f, 15.139246f, 22.020815f);
        pathInstancePath2.lineTo(16.439247f, 22.020815f);
        pathInstancePath2.lineTo(16.439f, 19.342531f);
        pathInstancePath2.lineTo(16.44344f, 19.227316f);
        pathInstancePath2.cubicTo(16.501554f, 18.429903f, 17.065067f, 18.030796f, 18.133978f, 18.029997f);
        pathInstancePath2.lineTo(16.607f, 18.02053f);
        pathInstancePath2.lineTo(18.939247f, 18.020815f);
        pathInstancePath2.cubicTo(19.049704f, 18.020815f, 19.139246f, 17.931273f, 19.139246f, 17.820816f);
        pathInstancePath2.lineTo(19.139246f, 16.720816f);
        pathInstancePath2.cubicTo(19.139246f, 16.61036f, 19.049704f, 16.520815f, 18.939247f, 16.520815f);
        pathInstancePath2.lineTo(16.439f, 16.52053f);
        pathInstancePath2.lineTo(16.439247f, 14.020815f);
        pathInstancePath2.lineTo(18.698492f, 14.020815f);
        pathInstancePath2.cubicTo(18.746937f, 14.020815f, 18.793736f, 14.003232f, 18.830194f, 13.971331f);
        pathInstancePath2.cubicTo(18.91332f, 13.898594f, 18.921745f, 13.772242f, 18.849009f, 13.689115f);
        pathInstancePath2.lineTo(15.789762f, 10.192833f);
        pathInstancePath2.cubicTo(15.783915f, 10.186151f, 15.77763f, 10.179865f, 15.770947f, 10.174019f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
