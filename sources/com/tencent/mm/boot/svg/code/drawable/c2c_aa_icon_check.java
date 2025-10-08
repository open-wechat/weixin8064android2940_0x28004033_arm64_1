package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class c2c_aa_icon_check extends c {
    private final int width = 120;
    private final int height = 120;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 120;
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
            paintInstancePaint3.setColor(-1);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(60.0f, 0.0f);
            pathInstancePath.cubicTo(93.137085f, 0.0f, 120.0f, 26.862917f, 120.0f, 60.0f);
            pathInstancePath.cubicTo(120.0f, 93.137085f, 93.137085f, 120.0f, 60.0f, 120.0f);
            pathInstancePath.cubicTo(26.862917f, 120.0f, 0.0f, 93.137085f, 0.0f, 60.0f);
            pathInstancePath.cubicTo(0.0f, 26.862917f, 26.862917f, 0.0f, 60.0f, 0.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(60.0f, 3.5294118f);
            pathInstancePath.cubicTo(28.812153f, 3.5294118f, 3.5294118f, 28.812153f, 3.5294118f, 60.0f);
            pathInstancePath.cubicTo(3.5294118f, 91.18784f, 28.812153f, 116.47059f, 60.0f, 116.47059f);
            pathInstancePath.cubicTo(91.18784f, 116.47059f, 116.47059f, 91.18784f, 116.47059f, 60.0f);
            pathInstancePath.cubicTo(116.47059f, 28.812153f, 91.18784f, 3.5294118f, 60.0f, 3.5294118f);
            pathInstancePath.close();
            pathInstancePath.moveTo(90.694916f, 40.54746f);
            pathInstancePath.lineTo(92.318306f, 42.15407f);
            pathInstancePath.cubicTo(92.54849f, 42.38188f, 92.54888f, 42.75086f, 92.32171f, 42.97568f);
            pathInstancePath.lineTo(51.800766f, 83.07772f);
            pathInstancePath.cubicTo(51.339966f, 83.53375f, 50.591316f, 83.53221f, 50.134388f, 83.08f);
            pathInstancePath.lineTo(31.721106f, 64.857086f);
            pathInstancePath.cubicTo(31.494366f, 64.63269f, 31.471153f, 64.25013f, 31.676823f, 63.993153f);
            pathInstancePath.lineTo(33.931248f, 61.176247f);
            pathInstancePath.cubicTo(34.13353f, 60.923508f, 34.50826f, 60.858036f, 34.7784f, 61.036728f);
            pathInstancePath.lineTo(49.98593f, 71.09692f);
            pathInstancePath.cubicTo(50.527435f, 71.45514f, 51.381306f, 71.41192f, 51.880283f, 71.0107f);
            pathInstancePath.lineTo(89.82304f, 40.50092f);
            pathInstancePath.cubicTo(90.07438f, 40.298813f, 90.47092f, 40.325775f, 90.694916f, 40.54746f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
