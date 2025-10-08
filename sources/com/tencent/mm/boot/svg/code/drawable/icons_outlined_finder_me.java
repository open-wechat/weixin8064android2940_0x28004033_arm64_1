package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_finder_me extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
        }
        if (i16 != 2) {
            return 0;
        }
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
        pathInstancePath.moveTo(35.995f, 11.25f);
        pathInstancePath.cubicTo(42.070133f, 11.25f, 46.995f, 16.180696f, 46.995f, 22.25057f);
        pathInstancePath.lineTo(46.995f, 26.95301f);
        pathInstancePath.cubicTo(46.995f, 30.085564f, 45.347565f, 34.577866f, 43.33224f, 36.966827f);
        pathInstancePath.lineTo(42.338024f, 38.145367f);
        pathInstancePath.cubicTo(40.71684f, 40.067116f, 41.223267f, 42.513092f, 43.49026f, 43.618904f);
        pathInstancePath.lineTo(59.056232f, 51.211784f);
        pathInstancePath.cubicTo(60.748302f, 52.037155f, 62.12f, 54.21922f, 62.12f, 56.117523f);
        pathInstancePath.lineTo(62.12f, 58.0f);
        pathInstancePath.cubicTo(62.12f, 59.518784f, 60.888783f, 60.75f, 59.37f, 60.75f);
        pathInstancePath.lineTo(12.62f, 60.75f);
        pathInstancePath.cubicTo(11.101217f, 60.75f, 9.87f, 59.518784f, 9.87f, 58.0f);
        pathInstancePath.lineTo(9.87f, 56.117523f);
        pathInstancePath.cubicTo(9.87f, 54.23353f, 11.239915f, 52.037746f, 12.933768f, 51.211166f);
        pathInstancePath.lineTo(28.499739f, 43.615143f);
        pathInstancePath.cubicTo(30.757288f, 42.513485f, 31.282213f, 40.07347f, 29.651974f, 38.14126f);
        pathInstancePath.lineTo(28.65776f, 36.96288f);
        pathInstancePath.cubicTo(26.634874f, 34.565285f, 24.995f, 30.086115f, 24.995f, 26.950548f);
        pathInstancePath.lineTo(24.995f, 22.248846f);
        pathInstancePath.cubicTo(24.995f, 16.17435f, 29.93223f, 11.25f, 35.995f, 11.25f);
        pathInstancePath.close();
        pathInstancePath.moveTo(35.995f, 14.85f);
        pathInstancePath.cubicTo(32.078655f, 14.85f, 28.861853f, 17.907455f, 28.610775f, 21.76292f);
        pathInstancePath.lineTo(28.595f, 22.248846f);
        pathInstancePath.lineTo(28.595f, 26.950548f);
        pathInstancePath.cubicTo(28.595f, 29.059021f, 29.73527f, 32.337437f, 31.071629f, 34.20531f);
        pathInstancePath.lineTo(31.409258f, 34.6414f);
        pathInstancePath.lineTo(32.403473f, 35.81978f);
        pathInstancePath.cubicTo(35.43148f, 39.40868f, 34.51937f, 44.35105f, 30.533972f, 46.610653f);
        pathInstancePath.lineTo(30.078547f, 46.850475f);
        pathInstancePath.lineTo(14.512574f, 54.446495f);
        pathInstancePath.cubicTo(14.113472f, 54.641254f, 13.614578f, 55.384846f, 13.49609f, 55.908707f);
        pathInstancePath.lineTo(13.47f, 56.117523f);
        pathInstancePath.lineTo(13.47f, 57.15f);
        pathInstancePath.lineTo(58.518f, 57.15f);
        pathInstancePath.lineTo(58.52f, 56.117523f);
        pathInstancePath.cubicTo(58.52f, 55.665947f, 58.07466f, 54.897854f, 57.654907f, 54.562443f);
        pathInstancePath.lineTo(57.47795f, 54.447372f);
        pathInstancePath.lineTo(41.91198f, 46.854492f);
        pathInstancePath.cubicTo(37.69424f, 44.797134f, 36.534393f, 39.905018f, 39.26672f, 36.22748f);
        pathInstancePath.lineTo(39.586372f, 35.824074f);
        pathInstancePath.lineTo(40.580585f, 34.645535f);
        pathInstancePath.cubicTo(41.937996f, 33.03646f, 43.1875f, 29.784601f, 43.371696f, 27.501966f);
        pathInstancePath.lineTo(43.395f, 26.95301f);
        pathInstancePath.lineTo(43.395f, 22.25057f);
        pathInstancePath.cubicTo(43.395f, 18.166672f, 40.07966f, 14.85f, 35.995f, 14.85f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
