package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_cancel_fav extends c {
    private final int width = 20;
    private final int height = 20;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 20;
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
        paintInstancePaint3.setColor(-1);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(4.2677f, 2.5f);
        pathInstancePath.lineTo(7.78438f, 6.01667f);
        pathInstancePath.lineTo(9.25265f, 3.04329f);
        pathInstancePath.cubicTo(9.45634f, 2.63057f, 9.95602f, 2.46113f, 10.3687f, 2.66481f);
        pathInstancePath.cubicTo(10.5331f, 2.74592f, 10.6661f, 2.87894f, 10.7472f, 3.04329f);
        pathInstancePath.lineTo(12.6939f, 6.9878f);
        pathInstancePath.lineTo(17.047f, 7.62034f);
        pathInstancePath.cubicTo(17.5024f, 7.68652f, 17.818f, 8.10939f, 17.7518f, 8.56484f);
        pathInstancePath.cubicTo(17.7255f, 8.7462f, 17.6401f, 8.91382f, 17.5088f, 9.04175f);
        pathInstancePath.lineTo(14.3589f, 12.1121f);
        pathInstancePath.lineTo(14.4577f, 12.69f);
        pathInstancePath.lineTo(18.4098f, 16.6421f);
        pathInstancePath.lineTo(17.5259f, 17.526f);
        pathInstancePath.lineTo(3.38381f, 3.38388f);
        pathInstancePath.lineTo(4.2677f, 2.5f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(5.745f, 7.5f);
        pathInstancePath2.lineTo(15.3359f, 17.089f);
        pathInstancePath2.cubicTo(15.2442f, 17.3757f, 14.9998f, 17.6026f, 14.6827f, 17.657f);
        pathInstancePath2.cubicTo(14.502f, 17.688f, 14.3162f, 17.6586f, 14.154f, 17.5733f);
        pathInstancePath2.lineTo(10.2606f, 15.5264f);
        pathInstancePath2.lineTo(6.36708f, 17.5733f);
        pathInstancePath2.cubicTo(5.95971f, 17.7875f, 5.45585f, 17.6309f, 5.24169f, 17.2235f);
        pathInstancePath2.cubicTo(5.1564f, 17.0613f, 5.12697f, 16.8755f, 5.15795f, 16.6948f);
        pathInstancePath2.lineTo(5.90154f, 12.3594f);
        pathInstancePath2.lineTo(2.75166f, 9.28901f);
        pathInstancePath2.cubicTo(2.42209f, 8.96776f, 2.41534f, 8.44016f, 2.7366f, 8.11059f);
        pathInstancePath2.cubicTo(2.86452f, 7.97936f, 3.03214f, 7.89395f, 3.2135f, 7.8676f);
        pathInstancePath2.lineTo(5.745f, 7.5f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
