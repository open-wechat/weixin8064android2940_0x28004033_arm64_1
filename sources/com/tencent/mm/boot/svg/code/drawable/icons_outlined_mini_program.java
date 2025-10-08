package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_mini_program extends c {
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
            pathInstancePath.moveTo(62.55f, 25.413738f);
            pathInstancePath.cubicTo(62.55f, 18.25061f, 56.113007f, 12.45f, 48.148563f, 12.45f);
            pathInstancePath.cubicTo(40.184116f, 12.45f, 33.747124f, 18.25061f, 33.747124f, 25.413738f);
            pathInstancePath.lineTo(33.747124f, 46.979233f);
            pathInstancePath.cubicTo(33.747124f, 51.74834f, 29.256884f, 55.58099f, 23.707668f, 55.58099f);
            pathInstancePath.cubicTo(18.158451f, 55.58099f, 13.668211f, 51.74834f, 13.668211f, 46.979233f);
            pathInstancePath.cubicTo(13.668211f, 43.16366f, 16.61802f, 39.82672f, 20.834455f, 38.808975f);
            pathInstancePath.cubicTo(22.039108f, 38.507828f, 23.166615f, 37.616833f, 23.598444f, 36.611534f);
            pathInstancePath.cubicTo(23.658064f, 36.493694f, 23.69515f, 36.384315f, 23.713804f, 36.27239f);
            pathInstancePath.cubicTo(23.728848f, 36.182133f, 23.732689f, 36.109043f, 23.73211f, 35.908947f);
            pathInstancePath.cubicTo(23.73211f, 34.97101f, 22.928375f, 34.303036f, 21.69489f, 34.303036f);
            pathInstancePath.lineTo(21.187166f, 34.297966f);
            pathInstancePath.cubicTo(14.425144f, 35.321667f, 9.45f, 40.70184f, 9.45f, 46.979233f);
            pathInstancePath.cubicTo(9.45f, 54.14236f, 15.886992f, 59.94297f, 23.851439f, 59.94297f);
            pathInstancePath.cubicTo(31.815884f, 59.94297f, 38.252876f, 54.14236f, 38.252876f, 46.979233f);
            pathInstancePath.lineTo(38.252876f, 25.413738f);
            pathInstancePath.cubicTo(38.252876f, 20.64463f, 42.743114f, 16.811981f, 48.29233f, 16.811981f);
            pathInstancePath.cubicTo(53.84155f, 16.811981f, 58.33179f, 20.64463f, 58.33179f, 25.413738f);
            pathInstancePath.cubicTo(58.33179f, 29.344591f, 55.412464f, 32.702663f, 51.154003f, 33.73049f);
            pathInstancePath.cubicTo(49.91159f, 34.00651f, 48.8674f, 34.840534f, 48.411232f, 35.904827f);
            pathInstancePath.cubicTo(47.841995f, 37.18553f, 48.673428f, 38.233707f, 50.3003f, 38.23373f);
            pathInstancePath.lineTo(50.920006f, 38.227108f);
            pathInstancePath.cubicTo(57.70792f, 37.031017f, 62.55f, 31.720058f, 62.55f, 25.413738f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
