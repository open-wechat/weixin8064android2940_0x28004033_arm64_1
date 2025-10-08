package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class profile_star_icon extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16384);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(47.824303f, 42.84195f);
        pathInstancePath.lineTo(59.648605f, 31.316103f);
        pathInstancePath.lineTo(43.30782f, 28.941648f);
        pathInstancePath.lineTo(36.0f, 14.134385f);
        pathInstancePath.lineTo(28.692179f, 28.941648f);
        pathInstancePath.lineTo(12.351395f, 31.316103f);
        pathInstancePath.lineTo(24.175697f, 42.84195f);
        pathInstancePath.lineTo(21.384357f, 59.116703f);
        pathInstancePath.lineTo(36.0f, 51.432808f);
        pathInstancePath.lineTo(50.615643f, 59.116703f);
        pathInstancePath.lineTo(47.824303f, 42.84195f);
        pathInstancePath.close();
        pathInstancePath.moveTo(36.0f, 55.5f);
        pathInstancePath.lineTo(21.983503f, 62.868908f);
        pathInstancePath.cubicTo(20.51697f, 63.63991f, 18.703089f, 63.076073f, 17.932085f, 61.60954f);
        pathInstancePath.cubicTo(17.625069f, 61.025555f, 17.519125f, 60.35665f, 17.630655f, 59.70638f);
        pathInstancePath.lineTo(20.307568f, 44.09878f);
        pathInstancePath.lineTo(8.967983f, 33.045418f);
        pathInstancePath.cubicTo(7.781533f, 31.888914f, 7.7572556f, 29.989574f, 8.913759f, 28.803123f);
        pathInstancePath.cubicTo(9.374285f, 28.330673f, 9.977713f, 28.02321f, 10.630624f, 27.928337f);
        pathInstancePath.lineTo(26.301544f, 25.65122f);
        pathInstancePath.lineTo(33.30979f, 11.450957f);
        pathInstancePath.cubicTo(34.04306f, 9.965197f, 35.841938f, 9.355179f, 37.327698f, 10.088447f);
        pathInstancePath.cubicTo(37.919334f, 10.380437f, 38.398216f, 10.85932f, 38.69021f, 11.450957f);
        pathInstancePath.lineTo(45.698456f, 25.65122f);
        pathInstancePath.lineTo(61.369377f, 27.928337f);
        pathInstancePath.cubicTo(63.00901f, 28.16659f, 64.14506f, 29.68892f, 63.906803f, 31.328554f);
        pathInstancePath.cubicTo(63.811928f, 31.981464f, 63.504467f, 32.584892f, 63.032017f, 33.045418f);
        pathInstancePath.lineTo(51.692432f, 44.09878f);
        pathInstancePath.lineTo(54.369347f, 59.70638f);
        pathInstancePath.cubicTo(54.64943f, 61.33939f, 53.552666f, 62.890255f, 51.919655f, 63.170338f);
        pathInstancePath.cubicTo(51.269382f, 63.281868f, 50.60048f, 63.175926f, 50.0165f, 62.868908f);
        pathInstancePath.lineTo(36.0f, 55.5f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
