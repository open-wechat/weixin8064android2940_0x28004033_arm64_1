package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_mini_program2 extends c {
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
            pathInstancePath.moveTo(36.0f, 66.0f);
            pathInstancePath.cubicTo(19.431458f, 66.0f, 6.0f, 52.568542f, 6.0f, 36.0f);
            pathInstancePath.cubicTo(6.0f, 19.431458f, 19.431458f, 6.0f, 36.0f, 6.0f);
            pathInstancePath.cubicTo(52.568542f, 6.0f, 66.0f, 19.431458f, 66.0f, 36.0f);
            pathInstancePath.cubicTo(66.0f, 52.568542f, 52.568542f, 66.0f, 36.0f, 66.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(45.536026f, 38.159416f);
            pathInstancePath.cubicTo(50.24942f, 37.3397f, 53.645454f, 33.62253f, 53.645454f, 29.181818f);
            pathInstancePath.cubicTo(53.645454f, 24.142166f, 49.159824f, 20.1f, 43.654545f, 20.1f);
            pathInstancePath.cubicTo(38.149265f, 20.1f, 33.663635f, 24.142166f, 33.663635f, 29.181818f);
            pathInstancePath.lineTo(33.663635f, 42.81818f);
            pathInstancePath.cubicTo(33.663635f, 45.311462f, 31.248707f, 47.372726f, 28.199999f, 47.372726f);
            pathInstancePath.cubicTo(25.15129f, 47.372726f, 22.736362f, 45.311462f, 22.736362f, 42.81818f);
            pathInstancePath.cubicTo(22.736362f, 40.836388f, 24.303173f, 39.063953f, 26.592993f, 38.51124f);
            pathInstancePath.cubicTo(27.61693f, 38.255287f, 28.55695f, 37.51245f, 28.93632f, 36.627254f);
            pathInstancePath.cubicTo(28.997086f, 36.50983f, 29.04934f, 36.355717f, 29.07639f, 36.193413f);
            pathInstancePath.cubicTo(29.095797f, 36.07697f, 29.100494f, 35.987602f, 29.099997f, 35.816437f);
            pathInstancePath.cubicTo(29.099998f, 34.69665f, 28.163311f, 33.918182f, 26.92727f, 33.918182f);
            pathInstancePath.lineTo(26.563635f, 33.918182f);
            pathInstancePath.cubicTo(21.77835f, 34.635788f, 18.3f, 38.397312f, 18.3f, 42.81818f);
            pathInstancePath.cubicTo(18.3f, 47.857834f, 22.78563f, 51.9f, 28.290909f, 51.9f);
            pathInstancePath.cubicTo(33.796185f, 51.9f, 38.28182f, 47.857834f, 38.28182f, 42.81818f);
            pathInstancePath.lineTo(38.28182f, 29.181818f);
            pathInstancePath.cubicTo(38.28182f, 26.688538f, 40.696747f, 24.627274f, 43.745453f, 24.627274f);
            pathInstancePath.cubicTo(46.794163f, 24.627274f, 49.20909f, 26.688538f, 49.20909f, 29.181818f);
            pathInstancePath.cubicTo(49.20909f, 31.239927f, 47.659065f, 33.022903f, 45.35246f, 33.57967f);
            pathInstancePath.cubicTo(44.305294f, 33.81221f, 43.41064f, 34.5268f, 43.009132f, 35.463654f);
            pathInstancePath.cubicTo(42.373043f, 36.894634f, 43.38685f, 38.172726f, 45.01818f, 38.172726f);
            pathInstancePath.lineTo(45.536026f, 38.159416f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
