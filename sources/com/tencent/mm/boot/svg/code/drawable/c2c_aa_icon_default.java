package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class c2c_aa_icon_default extends c {
    private final int width = 120;
    private final int height = 120;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 120;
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
        pathInstancePath.lineTo(84.70588f, 32.35207f);
        pathInstancePath.lineTo(84.70588f, 62.52294f);
        pathInstancePath.lineTo(61.71054f, 72.06421f);
        pathInstancePath.cubicTo(61.447872f, 72.15308f, 61.16587f, 72.20466f, 60.87054f, 72.20466f);
        pathInstancePath.cubicTo(60.3752f, 72.20466f, 59.914528f, 72.066696f, 59.52853f, 71.83116f);
        pathInstancePath.lineTo(59.52853f, 71.83116f);
        pathInstancePath.lineTo(54.25052f, 68.32798f);
        pathInstancePath.cubicTo(54.113846f, 68.232895f, 53.94452f, 68.17634f, 53.760517f, 68.17634f);
        pathInstancePath.cubicTo(53.307846f, 68.17634f, 52.941177f, 68.51877f, 52.941177f, 68.94012f);
        pathInstancePath.cubicTo(52.941177f, 69.04949f, 52.971176f, 69.16198f, 53.019848f, 69.26203f);
        pathInstancePath.lineTo(53.019848f, 69.26203f);
        pathInstancePath.lineTo(57.49253f, 78.41121f);
        pathInstancePath.lineTo(57.599857f, 78.630585f);
        pathInstancePath.cubicTo(57.880527f, 79.09606f, 58.414528f, 79.411766f, 59.02853f, 79.411766f);
        pathInstancePath.cubicTo(59.293858f, 79.411766f, 59.54387f, 79.35148f, 59.76587f, 79.247086f);
        pathInstancePath.lineTo(59.76587f, 79.247086f);
        pathInstancePath.lineTo(59.945198f, 79.15075f);
        pathInstancePath.lineTo(84.70588f, 65.823906f);
        pathInstancePath.lineTo(84.70588f, 87.64793f);
        pathInstancePath.cubicTo(84.70588f, 88.94694f, 83.650986f, 90.0f, 82.355896f, 90.0f);
        pathInstancePath.lineTo(82.355896f, 90.0f);
        pathInstancePath.lineTo(37.644104f, 90.0f);
        pathInstancePath.cubicTo(36.34625f, 90.0f, 35.294117f, 88.94589f, 35.294117f, 87.64793f);
        pathInstancePath.lineTo(35.294117f, 87.64793f);
        pathInstancePath.lineTo(35.294117f, 32.35207f);
        pathInstancePath.cubicTo(35.294117f, 31.053059f, 36.34901f, 30.0f, 37.644104f, 30.0f);
        pathInstancePath.lineTo(37.644104f, 30.0f);
        pathInstancePath.lineTo(82.355896f, 30.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(61.764706f, 47.64706f);
        pathInstancePath.lineTo(44.11765f, 47.64706f);
        pathInstancePath.lineTo(44.11765f, 51.17647f);
        pathInstancePath.lineTo(61.764706f, 51.17647f);
        pathInstancePath.lineTo(61.764706f, 47.64706f);
        pathInstancePath.close();
        pathInstancePath.moveTo(61.764706f, 38.82353f);
        pathInstancePath.lineTo(44.11765f, 38.82353f);
        pathInstancePath.lineTo(44.11765f, 42.35294f);
        pathInstancePath.lineTo(61.764706f, 42.35294f);
        pathInstancePath.lineTo(61.764706f, 38.82353f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
