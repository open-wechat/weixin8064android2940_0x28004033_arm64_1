package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_live_checkbox extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 16;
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
                paintInstancePaint3.setColor(-40634);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(16.0f, 8.098765f);
                pathInstancePath.cubicTo(16.0f, 3.5816295f, 12.41837f, 0.0f, 7.9012346f, 0.0f);
                pathInstancePath.cubicTo(3.5816295f, 0.0f, 0.0f, 3.5816295f, 0.0f, 8.098765f);
                pathInstancePath.cubicTo(0.0f, 12.41837f, 3.5816295f, 16.0f, 7.9012346f, 16.0f);
                pathInstancePath.cubicTo(12.41837f, 16.0f, 16.0f, 12.41837f, 16.0f, 8.098765f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-1);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(6.9093075f, 10.209139f);
                pathInstancePath2.lineTo(4.7071066f, 8.006938f);
                pathInstancePath2.lineTo(4.0f, 8.714046f);
                pathInstancePath2.lineTo(6.437903f, 11.151948f);
                pathInstancePath2.cubicTo(6.698252f, 11.412297f, 7.1203623f, 11.412297f, 7.380712f, 11.151948f);
                pathInstancePath2.lineTo(12.49222f, 6.04044f);
                pathInstancePath2.lineTo(12.49222f, 6.04044f);
                pathInstancePath2.lineTo(11.785113f, 5.3333335f);
                pathInstancePath2.lineTo(6.9093075f, 10.209139f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
