package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_transfer extends c {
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(22.590546f, 27.0f);
                pathInstancePath.lineTo(60.0f, 27.0f);
                pathInstancePath.lineTo(60.0f, 31.5f);
                pathInstancePath.lineTo(13.496722f, 31.5f);
                pathInstancePath.cubicTo(12.668295f, 31.5f, 11.996722f, 30.828426f, 11.996722f, 30.0f);
                pathInstancePath.cubicTo(11.996722f, 29.56789f, 12.183069f, 29.15677f, 12.508029f, 28.871954f);
                pathInstancePath.lineTo(27.306252f, 15.901824f);
                pathInstancePath.cubicTo(27.804653f, 15.464992f, 28.562809f, 15.514904f, 28.999641f, 16.013306f);
                pathInstancePath.cubicTo(29.36046f, 16.42498f, 29.39694f, 17.028662f, 29.08832f, 17.480791f);
                pathInstancePath.lineTo(22.590546f, 27.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(49.406178f, 45.0f);
                pathInstancePath.lineTo(11.996722f, 45.0f);
                pathInstancePath.lineTo(11.996722f, 40.5f);
                pathInstancePath.lineTo(53.996723f, 40.5f);
                pathInstancePath.lineTo(58.5f, 40.5f);
                pathInstancePath.cubicTo(59.328426f, 40.5f, 60.0f, 41.171574f, 60.0f, 42.0f);
                pathInstancePath.cubicTo(60.0f, 42.43211f, 59.813652f, 42.84323f, 59.488693f, 43.128044f);
                pathInstancePath.lineTo(44.69047f, 56.098175f);
                pathInstancePath.cubicTo(44.19207f, 56.535007f, 43.433914f, 56.485096f, 42.99708f, 55.986694f);
                pathInstancePath.cubicTo(42.63626f, 55.57502f, 42.59978f, 54.971336f, 42.9084f, 54.51921f);
                pathInstancePath.lineTo(49.406178f, 45.0f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
