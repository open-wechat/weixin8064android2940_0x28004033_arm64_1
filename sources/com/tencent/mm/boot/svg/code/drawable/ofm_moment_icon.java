package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class ofm_moment_icon extends c {
    private final int width = 96;
    private final int height = 96;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 96;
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
                paintInstancePaint3.setColor(-1);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(47.999f, 33.0f);
                pathInstancePath.cubicTo(48.731f, 33.0f, 49.446f, 33.07f, 50.15f, 33.172f);
                pathInstancePath.lineTo(35.518f, 18.54f);
                pathInstancePath.cubicTo(28.743f, 21.415f, 23.158f, 26.549f, 19.726f, 33.009f);
                pathInstancePath.lineTo(47.836f, 33.009f);
                pathInstancePath.cubicTo(47.892f, 33.009f, 47.944f, 33.0f, 47.999f, 33.0f);
                pathInstancePath.lineTo(47.999f, 33.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(62.999f, 19.75f);
                pathInstancePath.lineTo(62.999f, 48.0f);
                pathInstancePath.cubicTo(62.999f, 48.715f, 62.932f, 49.413f, 62.835f, 50.101f);
                pathInstancePath.lineTo(77.455f, 35.48f);
                pathInstancePath.cubicTo(74.58f, 28.725f, 69.44f, 23.178f, 62.999f, 19.75f);
                pathInstancePath.lineTo(62.999f, 19.75f);
                pathInstancePath.close();
                pathInstancePath.moveTo(58.624f, 37.414f);
                pathInstancePath.cubicTo(59.124f, 37.915f, 59.574f, 38.462f, 59.999f, 39.029f);
                pathInstancePath.lineTo(59.999f, 18.337f);
                pathInstancePath.cubicTo(56.292f, 16.836f, 52.245f, 16.0f, 47.999f, 16.0f);
                pathInstancePath.cubicTo(44.737f, 16.0f, 41.595f, 16.501f, 38.63f, 17.409f);
                pathInstancePath.lineTo(58.63f, 37.409f);
                pathInstancePath.lineTo(58.624f, 37.414f);
                pathInstancePath.lineTo(58.624f, 37.414f);
                pathInstancePath.close();
                pathInstancePath.moveTo(39.023f, 36.009f);
                pathInstancePath.lineTo(18.331f, 36.009f);
                pathInstancePath.cubicTo(16.832f, 39.713f, 16.0f, 43.758f, 16.0f, 48.0f);
                pathInstancePath.cubicTo(16.0f, 51.279f, 16.507f, 54.437f, 17.424f, 57.416f);
                pathInstancePath.lineTo(36.871f, 37.969f);
                pathInstancePath.cubicTo(37.521f, 37.247f, 38.245f, 36.594f, 39.023f, 36.009f);
                pathInstancePath.lineTo(39.023f, 36.009f);
                pathInstancePath.close();
                pathInstancePath.moveTo(32.999f, 76.267f);
                pathInstancePath.lineTo(32.999f, 47.999f);
                pathInstancePath.cubicTo(32.999f, 47.292f, 33.065f, 46.602f, 33.16f, 45.921f);
                pathInstancePath.lineTo(18.557f, 60.524f);
                pathInstancePath.cubicTo(21.435f, 67.277f, 26.558f, 72.842f, 32.999f, 76.267f);
                pathInstancePath.lineTo(32.999f, 76.267f);
                pathInstancePath.close();
                pathInstancePath.moveTo(35.999f, 56.976f);
                pathInstancePath.lineTo(35.999f, 77.664f);
                pathInstancePath.cubicTo(39.706f, 79.165f, 43.754f, 79.999f, 47.999f, 79.999f);
                pathInstancePath.cubicTo(51.291f, 79.999f, 54.459f, 79.488f, 57.447f, 78.564f);
                pathInstancePath.lineTo(38.434f, 59.552f);
                pathInstancePath.cubicTo(37.521f, 58.797f, 36.711f, 57.926f, 35.999f, 56.976f);
                pathInstancePath.lineTo(35.999f, 56.976f);
                pathInstancePath.close();
                pathInstancePath.moveTo(78.59f, 38.589f);
                pathInstancePath.lineTo(58.948f, 58.231f);
                pathInstancePath.cubicTo(58.341f, 58.88f, 57.669f, 59.466f, 56.957f, 60.001f);
                pathInstancePath.lineTo(77.665f, 60.001f);
                pathInstancePath.cubicTo(79.166f, 56.294f, 80.0f, 52.246f, 80.0f, 48.001f);
                pathInstancePath.cubicTo(79.999f, 44.724f, 79.505f, 41.564f, 78.59f, 38.589f);
                pathInstancePath.lineTo(78.59f, 38.589f);
                pathInstancePath.close();
                pathInstancePath.moveTo(45.971f, 62.847f);
                pathInstancePath.lineTo(60.554f, 77.43f);
                pathInstancePath.cubicTo(67.293f, 74.55f, 72.846f, 69.431f, 76.267f, 63.0f);
                pathInstancePath.lineTo(47.999f, 63.0f);
                pathInstancePath.cubicTo(47.31f, 63.0f, 46.636f, 62.937f, 45.971f, 62.847f);
                pathInstancePath.lineTo(45.971f, 62.847f);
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
