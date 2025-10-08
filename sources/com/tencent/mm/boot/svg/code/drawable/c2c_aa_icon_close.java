package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class c2c_aa_icon_close extends c {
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
            pathInstancePath.moveTo(82.355896f, 30.0f);
            pathInstancePath.cubicTo(83.653755f, 30.0f, 84.70588f, 31.054106f, 84.70588f, 32.35207f);
            pathInstancePath.lineTo(84.70588f, 87.64793f);
            pathInstancePath.cubicTo(84.70588f, 88.94694f, 83.650986f, 90.0f, 82.355896f, 90.0f);
            pathInstancePath.lineTo(37.644104f, 90.0f);
            pathInstancePath.cubicTo(36.34625f, 90.0f, 35.294117f, 88.94589f, 35.294117f, 87.64793f);
            pathInstancePath.lineTo(35.294117f, 32.35207f);
            pathInstancePath.cubicTo(35.294117f, 31.053059f, 36.34901f, 30.0f, 37.644104f, 30.0f);
            pathInstancePath.lineTo(82.355896f, 30.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(81.17647f, 33.52941f);
            pathInstancePath.lineTo(38.82353f, 33.52941f);
            pathInstancePath.lineTo(38.82353f, 86.47059f);
            pathInstancePath.lineTo(81.17647f, 86.47059f);
            pathInstancePath.lineTo(81.17647f, 33.52941f);
            pathInstancePath.close();
            pathInstancePath.moveTo(74.67125f, 60.0f);
            pathInstancePath.lineTo(77.166916f, 62.49567f);
            pathInstancePath.lineTo(68.43207f, 71.230515f);
            pathInstancePath.lineTo(77.166916f, 79.96536f);
            pathInstancePath.lineTo(74.67125f, 82.46104f);
            pathInstancePath.lineTo(65.9364f, 73.72619f);
            pathInstancePath.lineTo(57.201553f, 82.46104f);
            pathInstancePath.lineTo(54.705883f, 79.96536f);
            pathInstancePath.lineTo(63.44073f, 71.230515f);
            pathInstancePath.lineTo(54.705883f, 62.49567f);
            pathInstancePath.lineTo(57.201553f, 60.0f);
            pathInstancePath.lineTo(65.9364f, 68.73485f);
            pathInstancePath.lineTo(74.67125f, 60.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(61.764706f, 47.64706f);
            pathInstancePath.lineTo(61.764706f, 51.17647f);
            pathInstancePath.lineTo(44.11765f, 51.17647f);
            pathInstancePath.lineTo(44.11765f, 47.64706f);
            pathInstancePath.lineTo(61.764706f, 47.64706f);
            pathInstancePath.close();
            pathInstancePath.moveTo(61.764706f, 38.82353f);
            pathInstancePath.lineTo(61.764706f, 42.35294f);
            pathInstancePath.lineTo(44.11765f, 42.35294f);
            pathInstancePath.lineTo(44.11765f, 38.82353f);
            pathInstancePath.lineTo(61.764706f, 38.82353f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
