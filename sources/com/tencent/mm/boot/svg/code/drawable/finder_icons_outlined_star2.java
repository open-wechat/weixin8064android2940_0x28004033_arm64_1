package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_icons_outlined_star2 extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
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
                paintInstancePaint3.setColor(-436207616);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(37.327698f, 9.593318f);
                pathInstancePath.cubicTo(37.919334f, 9.885308f, 38.398216f, 10.364191f, 38.69021f, 10.955829f);
                pathInstancePath.lineTo(45.698456f, 25.156092f);
                pathInstancePath.lineTo(61.369377f, 27.433208f);
                pathInstancePath.cubicTo(63.00901f, 27.671463f, 64.14506f, 29.19379f, 63.906803f, 30.833426f);
                pathInstancePath.cubicTo(63.811928f, 31.486336f, 63.504467f, 32.089764f, 63.032017f, 32.55029f);
                pathInstancePath.lineTo(51.692432f, 43.603653f);
                pathInstancePath.lineTo(54.369347f, 59.21125f);
                pathInstancePath.cubicTo(54.64943f, 60.84426f, 53.552666f, 62.395126f, 51.919655f, 62.675213f);
                pathInstancePath.cubicTo(51.269382f, 62.786743f, 50.60048f, 62.680798f, 50.0165f, 62.37378f);
                pathInstancePath.lineTo(36.0f, 55.00487f);
                pathInstancePath.lineTo(21.983503f, 62.37378f);
                pathInstancePath.cubicTo(20.51697f, 63.144783f, 18.703089f, 62.580944f, 17.932085f, 61.11441f);
                pathInstancePath.cubicTo(17.625069f, 60.53043f, 17.519125f, 59.861523f, 17.630655f, 59.21125f);
                pathInstancePath.lineTo(20.307568f, 43.603653f);
                pathInstancePath.lineTo(8.967983f, 32.55029f);
                pathInstancePath.cubicTo(7.781533f, 31.393785f, 7.7572556f, 29.494446f, 8.913759f, 28.307995f);
                pathInstancePath.cubicTo(9.374285f, 27.835545f, 9.977713f, 27.528084f, 10.630624f, 27.433208f);
                pathInstancePath.lineTo(26.301544f, 25.156092f);
                pathInstancePath.lineTo(33.30979f, 10.955829f);
                pathInstancePath.cubicTo(34.04306f, 9.470068f, 35.841938f, 8.860051f, 37.327698f, 9.593318f);
                pathInstancePath.close();
                pathInstancePath.moveTo(43.30782f, 28.44652f);
                pathInstancePath.lineTo(36.0f, 13.641f);
                pathInstancePath.lineTo(28.692179f, 28.44652f);
                pathInstancePath.lineTo(12.348f, 30.819f);
                pathInstancePath.lineTo(24.175697f, 42.34682f);
                pathInstancePath.lineTo(21.381f, 58.623f);
                pathInstancePath.lineTo(36.0f, 50.93768f);
                pathInstancePath.lineTo(50.616f, 58.623f);
                pathInstancePath.lineTo(47.824303f, 42.34682f);
                pathInstancePath.lineTo(59.649f, 30.819f);
                pathInstancePath.lineTo(43.30782f, 28.44652f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
