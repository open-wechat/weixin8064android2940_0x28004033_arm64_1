package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_like extends c {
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
            pathInstancePath.moveTo(57.853916f, 37.935287f);
            pathInstancePath.cubicTo(62.186268f, 33.470257f, 62.135693f, 26.344612f, 57.730064f, 21.938982f);
            pathInstancePath.cubicTo(53.278088f, 17.487005f, 46.06001f, 17.487005f, 41.60803f, 21.938982f);
            pathInstancePath.cubicTo(41.031235f, 22.515778f, 40.299618f, 23.221498f, 39.40984f, 24.059835f);
            pathInstancePath.lineTo(36.941124f, 26.385826f);
            pathInstancePath.lineTo(34.47241f, 24.059835f);
            pathInstancePath.cubicTo(33.582634f, 23.221498f, 32.851017f, 22.515778f, 32.27422f, 21.938982f);
            pathInstancePath.cubicTo(27.822245f, 17.487005f, 20.604162f, 17.487005f, 16.152185f, 21.938982f);
            pathInstancePath.cubicTo(11.746612f, 26.344557f, 11.695749f, 33.47061f, 15.989021f, 37.897854f);
            pathInstancePath.lineTo(36.940998f, 58.850048f);
            pathInstancePath.lineTo(57.853916f, 37.935287f);
            pathInstancePath.close();
            pathInstancePath.moveTo(13.606602f, 19.393398f);
            pathInstancePath.cubicTo(19.464466f, 13.535534f, 28.96194f, 13.535534f, 34.819805f, 19.393398f);
            pathInstancePath.cubicTo(35.368225f, 19.941818f, 36.075333f, 20.623898f, 36.941124f, 21.439636f);
            pathInstancePath.cubicTo(37.80692f, 20.623898f, 38.514027f, 19.941818f, 39.062447f, 19.393398f);
            pathInstancePath.cubicTo(44.92031f, 13.535534f, 54.417786f, 13.535534f, 60.27565f, 19.393398f);
            pathInstancePath.cubicTo(66.079025f, 25.196774f, 66.133f, 34.57236f, 60.4376f, 40.442192f);
            pathInstancePath.lineTo(39.062447f, 61.819805f);
            pathInstancePath.cubicTo(37.890934f, 62.99144f, 35.99144f, 62.99154f, 34.819805f, 61.820026f);
            pathInstancePath.lineTo(13.443423f, 40.443424f);
            pathInstancePath.cubicTo(7.749244f, 34.57236f, 7.803227f, 25.196774f, 13.606602f, 19.393398f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
