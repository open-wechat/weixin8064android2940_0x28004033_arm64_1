package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class bottomsheet_icon_fav extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        paintInstancePaint3.setColor(-15683841);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(61.194798f, 19.200624f);
        pathInstancePath.lineTo(36.597427f, 33.401924f);
        pathInstancePath.lineTo(12.0f, 19.200594f);
        pathInstancePath.cubicTo(12.061533f, 19.16046f, 12.123658f, 19.122423f, 12.186299f, 19.086618f);
        pathInstancePath.lineTo(34.008553f, 6.612736f);
        pathInstancePath.cubicTo(35.438347f, 5.7954464f, 37.757584f, 5.796063f, 39.1863f, 6.612736f);
        pathInstancePath.lineTo(61.008553f, 19.086618f);
        pathInstancePath.cubicTo(61.07118f, 19.122416f, 61.133286f, 19.160461f, 61.194798f, 19.200624f);
        pathInstancePath.lineTo(61.194798f, 19.200624f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-372399);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(64.163666f, 23.027594f);
        pathInstancePath2.cubicTo(64.18416f, 23.187063f, 64.1948f, 23.344381f, 64.1948f, 23.49818f);
        pathInstancePath2.lineTo(64.1948f, 48.50182f);
        pathInstancePath2.cubicTo(64.1948f, 50.120968f, 63.03464f, 52.09671f, 61.605927f, 52.913383f);
        pathInstancePath2.lineTo(39.783672f, 65.38726f);
        pathInstancePath2.cubicTo(39.675545f, 65.44907f, 39.56233f, 65.5062f, 39.444798f, 65.558655f);
        pathInstancePath2.lineTo(39.444798f, 37.299038f);
        pathInstancePath2.lineTo(64.163666f, 23.027594f);
        pathInstancePath2.lineTo(64.163666f, 23.027594f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-15616);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(33.411125f, 65.38726f);
        pathInstancePath3.lineTo(11.588874f, 52.913383f);
        pathInstancePath3.cubicTo(10.159078f, 52.096092f, 9.0f, 50.107227f, 9.0f, 48.50182f);
        pathInstancePath3.lineTo(9.0f, 23.49818f);
        pathInstancePath3.cubicTo(9.0f, 23.344044f, 9.010513f, 23.186676f, 9.030771f, 23.027386f);
        pathInstancePath3.lineTo(33.75f, 37.299038f);
        pathInstancePath3.lineTo(33.75f, 65.55865f);
        pathInstancePath3.cubicTo(33.632458f, 65.506195f, 33.51924f, 65.449066f, 33.411125f, 65.38726f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
