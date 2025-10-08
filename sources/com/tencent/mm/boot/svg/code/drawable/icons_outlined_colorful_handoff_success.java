package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_colorful_handoff_success extends c {
    private final int width = 96;
    private final int height = 96;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 96;
        }
        if (i16 == 2) {
            Canvas canvas = (Canvas) objArr[0];
            Looper looper = (Looper) objArr[1];
            Matrix matrixInstanceMatrix = c.instanceMatrix(looper);
            float[] fArrInstanceMatrixArray = c.instanceMatrixArray(looper);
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
            paintInstancePaint3.setColor(-1184275);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 9.0f, 0.0f, 1.0f, 9.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(52.21949f, 61.344994f);
            pathInstancePath.lineTo(56.907486f, 74.229965f);
            pathInstancePath.cubicTo(57.357132f, 75.466484f, 56.719242f, 76.8334f, 55.48272f, 77.283035f);
            pathInstancePath.cubicTo(55.221767f, 77.37793f, 54.946236f, 77.42647f, 54.668568f, 77.42647f);
            pathInstancePath.lineTo(25.735844f, 77.42647f);
            pathInstancePath.cubicTo(24.420107f, 77.42647f, 23.35349f, 76.359856f, 23.35349f, 75.04412f);
            pathInstancePath.cubicTo(23.35349f, 74.76645f, 23.402033f, 74.49091f, 23.496925f, 74.229965f);
            pathInstancePath.lineTo(28.18049f, 61.344994f);
            pathInstancePath.lineTo(52.21949f, 61.344994f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(76.23529f, 0.0f);
            pathInstancePath2.cubicTo(78.537834f, 0.0f, 80.40441f, 1.8665775f, 80.40441f, 4.1691175f);
            pathInstancePath2.lineTo(80.40441f, 52.411766f);
            pathInstancePath2.cubicTo(80.40441f, 54.714306f, 78.537834f, 56.580883f, 76.23529f, 56.580883f);
            pathInstancePath2.lineTo(4.1691175f, 56.580883f);
            pathInstancePath2.cubicTo(1.8665775f, 56.580883f, 0.0f, 54.714306f, 0.0f, 52.411766f);
            pathInstancePath2.lineTo(0.0f, 4.1691175f);
            pathInstancePath2.cubicTo(0.0f, 1.8665775f, 1.8665775f, 0.0f, 4.1691175f, 0.0f);
            pathInstancePath2.lineTo(76.23529f, 0.0f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(52.69254f, 17.867647f);
            pathInstancePath2.lineTo(37.491932f, 33.456367f);
            pathInstancePath2.lineTo(30.730364f, 26.289095f);
            pathInstancePath2.lineTo(28.290442f, 28.860275f);
            pathInstancePath2.lineTo(35.253075f, 36.242847f);
            pathInstancePath2.lineTo(35.525486f, 36.50045f);
            pathInstancePath2.cubicTo(36.751408f, 37.532043f, 38.53785f, 37.46258f, 39.689095f, 36.281616f);
            pathInstancePath2.lineTo(39.689095f, 36.281616f);
            pathInstancePath2.lineTo(55.09191f, 20.481117f);
            pathInstancePath2.lineTo(52.69254f, 17.867647f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint5);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
