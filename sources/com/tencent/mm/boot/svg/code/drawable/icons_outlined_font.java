package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_font extends c {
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(34.450928f, 52.877197f);
            pathInstancePath.lineTo(30.94629f, 42.89502f);
            pathInstancePath.lineTo(17.072754f, 42.89502f);
            pathInstancePath.lineTo(13.568115f, 52.877197f);
            pathInstancePath.lineTo(9.0f, 52.877197f);
            pathInstancePath.lineTo(21.858398f, 18.0f);
            pathInstancePath.lineTo(26.160645f, 18.0f);
            pathInstancePath.lineTo(39.019043f, 52.877197f);
            pathInstancePath.lineTo(34.450928f, 52.877197f);
            pathInstancePath.close();
            pathInstancePath.moveTo(23.937012f, 23.293213f);
            pathInstancePath.lineTo(18.35376f, 39.19702f);
            pathInstancePath.lineTo(29.665283f, 39.19702f);
            pathInstancePath.lineTo(24.082031f, 23.293213f);
            pathInstancePath.lineTo(23.937012f, 23.293213f);
            pathInstancePath.close();
            pathInstancePath.moveTo(50.983154f, 49.46924f);
            pathInstancePath.cubicTo(55.23706f, 49.46924f, 58.35498f, 46.713867f, 58.35498f, 42.96753f);
            pathInstancePath.lineTo(58.35498f, 40.864746f);
            pathInstancePath.lineTo(51.539062f, 41.299805f);
            pathInstancePath.cubicTo(47.623535f, 41.541504f, 45.59326f, 42.96753f, 45.59326f, 45.4812f);
            pathInstancePath.cubicTo(45.59326f, 47.898193f, 47.696045f, 49.46924f, 50.983154f, 49.46924f);
            pathInstancePath.close();
            pathInstancePath.moveTo(50.088867f, 53.118896f);
            pathInstancePath.cubicTo(44.795654f, 53.118896f, 41.291016f, 50.073486f, 41.291016f, 45.45703f);
            pathInstancePath.cubicTo(41.291016f, 40.985596f, 44.723145f, 38.351074f, 51.055664f, 37.964355f);
            pathInstancePath.lineTo(58.35498f, 37.529297f);
            pathInstancePath.lineTo(58.35498f, 35.354004f);
            pathInstancePath.cubicTo(58.35498f, 32.115234f, 56.228027f, 30.32666f, 52.38501f, 30.32666f);
            pathInstancePath.cubicTo(49.36377f, 30.32666f, 47.115967f, 31.873535f, 46.6084f, 34.338867f);
            pathInstancePath.lineTo(42.57202f, 34.338867f);
            pathInstancePath.cubicTo(42.69287f, 29.939941f, 46.970947f, 26.580322f, 52.43335f, 26.580322f);
            pathInstancePath.cubicTo(58.59668f, 26.580322f, 62.560547f, 29.867432f, 62.560547f, 34.991455f);
            pathInstancePath.lineTo(62.560547f, 52.877197f);
            pathInstancePath.lineTo(58.57251f, 52.877197f);
            pathInstancePath.lineTo(58.57251f, 48.35742f);
            pathInstancePath.lineTo(58.47583f, 48.35742f);
            pathInstancePath.cubicTo(57.001465f, 51.257812f, 53.738525f, 53.118896f, 50.088867f, 53.118896f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
