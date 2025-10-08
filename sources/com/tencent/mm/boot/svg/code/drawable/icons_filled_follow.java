package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_follow extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(50.244003f, 56.653404f);
            pathInstancePath.lineTo(64.84218f, 42.055225f);
            pathInstancePath.lineTo(68.51913f, 45.732174f);
            pathInstancePath.lineTo(51.608696f, 62.637745f);
            pathInstancePath.cubicTo(50.98391f, 63.262634f, 50.01399f, 63.331936f, 49.312534f, 62.84585f);
            pathInstancePath.lineTo(49.06327f, 62.63722f);
            pathInstancePath.lineTo(49.06327f, 62.63722f);
            pathInstancePath.lineTo(40.614532f, 54.18394f);
            pathInstancePath.lineTo(44.194534f, 50.60394f);
            pathInstancePath.lineTo(50.244003f, 56.653404f);
            pathInstancePath.close();
            pathInstancePath.moveTo(35.7f, 9.0f);
            pathInstancePath.cubicTo(42.327415f, 9.0f, 47.7f, 14.378941f, 47.7f, 21.000622f);
            pathInstancePath.lineTo(47.7f, 26.130558f);
            pathInstancePath.cubicTo(47.7f, 29.547888f, 45.902798f, 34.44858f, 43.70426f, 37.054718f);
            pathInstancePath.lineTo(42.619663f, 38.340397f);
            pathInstancePath.cubicTo(41.160698f, 40.06985f, 41.281265f, 42.18849f, 42.756573f, 43.554497f);
            pathInstancePath.lineTo(36.37303f, 49.94016f);
            pathInstancePath.cubicTo(34.03147f, 52.284f, 34.030964f, 56.08211f, 36.37189f, 58.42658f);
            pathInstancePath.lineTo(40.941f, 63.0f);
            pathInstancePath.lineTo(10.2042885f, 63.0f);
            pathInstancePath.cubicTo(8.545066f, 63.0f, 7.2f, 61.667267f, 7.2f, 60.004684f);
            pathInstancePath.lineTo(7.2f, 57.94639f);
            pathInstancePath.cubicTo(7.2f, 55.891125f, 8.694452f, 53.495724f, 10.542293f, 52.593998f);
            pathInstancePath.lineTo(27.523352f, 44.30743f);
            pathInstancePath.cubicTo(29.986132f, 43.10562f, 30.558777f, 40.443787f, 28.780336f, 38.33592f);
            pathInstancePath.lineTo(27.695738f, 37.050415f);
            pathInstancePath.cubicTo(25.488953f, 34.434856f, 23.7f, 29.548489f, 23.7f, 26.127872f);
            pathInstancePath.lineTo(23.7f, 20.998741f);
            pathInstancePath.cubicTo(23.7f, 14.37202f, 29.08607f, 9.0f, 35.7f, 9.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
