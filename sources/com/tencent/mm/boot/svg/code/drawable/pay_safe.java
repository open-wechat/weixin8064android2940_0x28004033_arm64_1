package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class pay_safe extends c {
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
        pathInstancePath.moveTo(12.0f, 2.5f);
        pathInstancePath.lineTo(20.0f, 5.5f);
        pathInstancePath.lineTo(20.0f, 11.253789f);
        pathInstancePath.cubicTo(20.0f, 16.100143f, 16.701654f, 20.324587f, 12.0f, 21.5f);
        pathInstancePath.cubicTo(7.298345f, 20.324587f, 4.0f, 16.100143f, 4.0f, 11.253789f);
        pathInstancePath.lineTo(4.0f, 5.5f);
        pathInstancePath.lineTo(12.0f, 2.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.0f, 3.7369318f);
        pathInstancePath.lineTo(5.2f, 6.4369316f);
        pathInstancePath.lineTo(5.2f, 11.253789f);
        pathInstancePath.cubicTo(5.2f, 15.448791f, 7.9881096f, 19.118086f, 12.0f, 20.258121f);
        pathInstancePath.cubicTo(16.01189f, 19.118086f, 18.8f, 15.448791f, 18.8f, 11.253789f);
        pathInstancePath.lineTo(18.801006f, 10.326383f);
        pathInstancePath.cubicTo(15.521906f, 12.101424f, 10.328912f, 14.912494f, 10.328912f, 14.912494f);
        pathInstancePath.lineTo(10.269167f, 14.94499f);
        pathInstancePath.cubicTo(10.195391f, 14.97961f, 10.112337f, 15.0f, 10.024304f, 15.0f);
        pathInstancePath.cubicTo(9.81995f, 15.0f, 9.6423f, 14.89444f, 9.549062f, 14.738543f);
        pathInstancePath.lineTo(9.513533f, 14.665479f);
        pathInstancePath.lineTo(8.026025f, 11.602328f);
        pathInstancePath.cubicTo(8.009957f, 11.568983f, 8.0f, 11.531177f, 8.0f, 11.494432f);
        pathInstancePath.cubicTo(8.0f, 11.353402f, 8.121979f, 11.239135f, 8.272245f, 11.239135f);
        pathInstancePath.cubicTo(8.333801f, 11.239135f, 8.389698f, 11.258038f, 8.435412f, 11.289897f);
        pathInstancePath.lineTo(10.1904125f, 12.462525f);
        pathInstancePath.cubicTo(10.318275f, 12.541111f, 10.471936f, 12.587414f, 10.636687f, 12.587414f);
        pathInstancePath.cubicTo(10.734677f, 12.587414f, 10.828594f, 12.570422f, 10.915722f, 12.540474f);
        pathInstancePath.cubicTo(10.915722f, 12.540474f, 16.60513f, 10.16986f, 18.801807f, 9.256366f);
        pathInstancePath.lineTo(18.8f, 6.4369316f);
        pathInstancePath.lineTo(12.0f, 3.7369318f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-2565928);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.0f, 0.0f);
        pathInstancePath2.lineTo(24.0f, 0.0f);
        pathInstancePath2.lineTo(24.0f, 24.0f);
        pathInstancePath2.lineTo(0.0f, 24.0f);
        pathInstancePath2.lineTo(0.0f, 0.0f);
        pathInstancePath2.close();
        canvas.saveLayerAlpha(null, 0, 31);
        canvas.drawPath(pathInstancePath2, c.instancePaint(paintInstancePaint5, looper));
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
