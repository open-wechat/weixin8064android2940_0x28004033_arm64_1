package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;
import x61.a1;

/* loaded from: classes12.dex */
public class finder_icons_filled_share extends c {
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
            paintInstancePaint3.setStrokeWidth(1.0f);
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
            paintInstancePaint4.setColor(-2565928);
            paintInstancePaint5.setColor(-6842473);
            paintInstancePaint5.setStrokeWidth(3.0f);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(1.5f, 1.5f);
            pathInstancePath.lineTo(70.5f, 1.5f);
            pathInstancePath.lineTo(70.5f, 70.5f);
            pathInstancePath.lineTo(1.5f, 70.5f);
            pathInstancePath.lineTo(1.5f, 1.5f);
            pathInstancePath.close();
            canvas.saveLayerAlpha(null, 0, 31);
            Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint4, looper);
            Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint5, looper);
            canvas.drawPath(pathInstancePath, paintInstancePaint6);
            canvas.drawPath(pathInstancePath, paintInstancePaint7);
            canvas.restore();
            Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint, looper);
            Paint paintInstancePaint9 = c.instancePaint(paintInstancePaint3, looper);
            paintInstancePaint8.setColor(-16777216);
            paintInstancePaint9.setColor(-16777216);
            paintInstancePaint9.setStrokeWidth(3.6f);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(43.5f, 12.006086f);
            pathInstancePath2.cubicTo(43.897823f, 12.006086f, 44.279354f, 12.164122f, 44.56066f, 12.445426f);
            pathInstancePath2.lineTo(60.87868f, 28.763445f);
            pathInstancePath2.cubicTo(62.05025f, 29.935019f, 62.05025f, 31.834513f, 60.87868f, 33.006084f);
            pathInstancePath2.lineTo(44.56066f, 49.324104f);
            pathInstancePath2.cubicTo(43.974873f, 49.909893f, 43.025127f, 49.909893f, 42.43934f, 49.324104f);
            pathInstancePath2.cubicTo(42.158035f, 49.0428f, 42.0f, 48.66127f, 42.0f, 48.263447f);
            pathInstancePath2.lineTo(41.999756f, 36.6111f);
            pathInstancePath2.cubicTo(18.210701f, 36.019882f, 13.14624f, 63.715797f, 13.14624f, 60.714478f);
            pathInstancePath2.cubicTo(11.452737f, 41.605106f, 20.863182f, 24.122755f, 41.999332f, 22.901964f);
            pathInstancePath2.lineTo(42.0f, 13.506086f);
            pathInstancePath2.cubicTo(42.0f, 12.677659f, 42.671574f, 12.006086f, 43.5f, 12.006086f);
            pathInstancePath2.close();
            canvas.saveLayerAlpha(null, a1.CTRL_INDEX, 31);
            Paint paintInstancePaint10 = c.instancePaint(paintInstancePaint8, looper);
            Paint paintInstancePaint11 = c.instancePaint(paintInstancePaint9, looper);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
            canvas.drawPath(pathInstancePath2, paintInstancePaint10);
            canvas.drawPath(pathInstancePath2, paintInstancePaint11);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
