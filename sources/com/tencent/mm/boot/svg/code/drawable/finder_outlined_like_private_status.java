package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_outlined_like_private_status extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(22.0f, 20.8f);
        pathInstancePath.lineTo(22.0f, 22.0f);
        pathInstancePath.lineTo(15.5f, 22.0f);
        pathInstancePath.lineTo(15.5f, 20.8f);
        pathInstancePath.lineTo(22.0f, 20.8f);
        pathInstancePath.close();
        pathInstancePath.moveTo(11.290586f, 6.064466f);
        pathInstancePath.lineTo(11.676765f, 6.4416356f);
        pathInstancePath.lineTo(11.997693f, 6.7465453f);
        pathInstancePath.lineTo(12.460042f, 6.3052197f);
        pathInstancePath.lineTo(12.704801f, 6.064466f);
        pathInstancePath.cubicTo(14.657422f, 4.1118445f, 17.823246f, 4.1118445f, 19.775867f, 6.064466f);
        pathInstancePath.cubicTo(21.710327f, 7.9989243f, 21.728321f, 11.124121f, 19.829851f, 13.080731f);
        pathInstancePath.lineTo(19.009f, 13.9f);
        pathInstancePath.lineTo(17.313f, 13.9f);
        pathInstancePath.lineTo(18.968624f, 12.245095f);
        pathInstancePath.cubicTo(20.362944f, 10.808074f, 20.395308f, 8.544291f, 19.07408f, 7.0680733f);
        pathInstancePath.lineTo(18.92734f, 6.9129944f);
        pathInstancePath.cubicTo(17.443348f, 5.429002f, 15.03732f, 5.429002f, 13.5533285f, 6.9129944f);
        pathInstancePath.lineTo(13.151276f, 7.3057504f);
        pathInstancePath.lineTo(11.997693f, 8.395275f);
        pathInstancePath.lineTo(10.697619f, 7.164419f);
        pathInstancePath.lineTo(10.442059f, 6.9129944f);
        pathInstancePath.cubicTo(8.958066f, 5.429002f, 6.552039f, 5.429002f, 5.068047f, 6.9129944f);
        pathInstancePath.cubicTo(3.6501608f, 8.33088f, 3.5854633f, 10.594131f, 4.870776f, 12.076815f);
        pathInstancePath.lineTo(5.013654f, 12.232613f);
        pathInstancePath.lineTo(11.996f, 19.218f);
        pathInstancePath.lineTo(13.999f, 17.214f);
        pathInstancePath.lineTo(13.999f, 18.911f);
        pathInstancePath.lineTo(12.704763f, 20.206564f);
        pathInstancePath.cubicTo(12.344332f, 20.567102f, 11.777105f, 20.594864f, 11.384798f, 20.28986f);
        pathInstancePath.lineTo(11.290586f, 20.206602f);
        pathInstancePath.lineTo(4.165126f, 13.081141f);
        pathInstancePath.cubicTo(2.2670662f, 11.124121f, 2.2850606f, 7.9989243f, 4.2195187f, 6.064466f);
        pathInstancePath.cubicTo(6.17214f, 4.1118445f, 9.337965f, 4.1118445f, 11.290586f, 6.064466f);
        pathInstancePath.close();
        pathInstancePath.moveTo(22.0f, 18.1f);
        pathInstancePath.lineTo(22.0f, 19.3f);
        pathInstancePath.lineTo(15.5f, 19.3f);
        pathInstancePath.lineTo(15.5f, 18.1f);
        pathInstancePath.lineTo(22.0f, 18.1f);
        pathInstancePath.close();
        pathInstancePath.moveTo(22.0f, 15.4f);
        pathInstancePath.lineTo(22.0f, 16.6f);
        pathInstancePath.lineTo(15.5f, 16.6f);
        pathInstancePath.lineTo(15.5f, 15.4f);
        pathInstancePath.lineTo(22.0f, 15.4f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
