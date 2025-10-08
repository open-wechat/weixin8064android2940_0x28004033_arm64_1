package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_screen_effect_medium extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(10.6666f, 18.6666f);
        pathInstancePath.cubicTo(12.5303f, 18.6666f, 14.0964f, 19.9412f, 14.5405f, 21.6663f);
        pathInstancePath.lineTo(29.3333f, 21.6666f);
        pathInstancePath.lineTo(29.3333f, 23.6666f);
        pathInstancePath.lineTo(14.5402f, 23.6682f);
        pathInstancePath.cubicTo(14.0956f, 25.3926f, 12.5299f, 26.6666f, 10.6666f, 26.6666f);
        pathInstancePath.cubicTo(8.80339f, 26.6666f, 7.23769f, 25.3926f, 6.79307f, 23.6682f);
        pathInstancePath.lineTo(2.66663f, 23.6666f);
        pathInstancePath.lineTo(2.66663f, 21.6666f);
        pathInstancePath.lineTo(6.79273f, 21.6663f);
        pathInstancePath.cubicTo(7.23689f, 19.9412f, 8.80291f, 18.6666f, 10.6666f, 18.6666f);
        pathInstancePath.close();
        pathInstancePath.moveTo(10.6666f, 20.6666f);
        pathInstancePath.cubicTo(9.56206f, 20.6666f, 8.66663f, 21.562f, 8.66663f, 22.6666f);
        pathInstancePath.cubicTo(8.66663f, 23.7712f, 9.56206f, 24.6666f, 10.6666f, 24.6666f);
        pathInstancePath.cubicTo(11.7712f, 24.6666f, 12.6666f, 23.7712f, 12.6666f, 22.6666f);
        pathInstancePath.cubicTo(12.6666f, 21.562f, 11.7712f, 20.6666f, 10.6666f, 20.6666f);
        pathInstancePath.close();
        pathInstancePath.moveTo(21.3333f, 5.33325f);
        pathInstancePath.cubicTo(23.9372f, 5.33325f, 26.1053f, 7.19932f, 26.5731f, 9.66711f);
        pathInstancePath.lineTo(29.3333f, 9.66659f);
        pathInstancePath.lineTo(29.3333f, 11.6666f);
        pathInstancePath.lineTo(26.5729f, 11.6674f);
        pathInstancePath.cubicTo(26.1045f, 14.1345f, 23.9367f, 15.9999f, 21.3333f, 15.9999f);
        pathInstancePath.cubicTo(18.7299f, 15.9999f, 16.5621f, 14.1345f, 16.0937f, 11.6674f);
        pathInstancePath.lineTo(2.66663f, 11.6666f);
        pathInstancePath.lineTo(2.66663f, 9.66659f);
        pathInstancePath.lineTo(16.0935f, 9.66711f);
        pathInstancePath.cubicTo(16.5613f, 7.19932f, 18.7294f, 5.33325f, 21.3333f, 5.33325f);
        pathInstancePath.close();
        pathInstancePath.moveTo(21.3333f, 7.33325f);
        pathInstancePath.cubicTo(19.4923f, 7.33325f, 18.0f, 8.82564f, 18.0f, 10.6666f);
        pathInstancePath.cubicTo(18.0f, 12.5075f, 19.4923f, 13.9999f, 21.3333f, 13.9999f);
        pathInstancePath.cubicTo(23.1742f, 13.9999f, 24.6666f, 12.5075f, 24.6666f, 10.6666f);
        pathInstancePath.cubicTo(24.6666f, 8.82564f, 23.1742f, 7.33325f, 21.3333f, 7.33325f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
