package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_eyes_off extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(56.010414f, 50.919243f);
        pathInstancePath.lineTo(64.27494f, 59.183765f);
        pathInstancePath.lineTo(61.72935f, 61.72935f);
        pathInstancePath.lineTo(11.545586f, 11.545585f);
        pathInstancePath.lineTo(14.09117f, 9.0f);
        pathInstancePath.lineTo(22.657404f, 17.566235f);
        pathInstancePath.cubicTo(26.795906f, 15.908959f, 31.295248f, 15.0f, 36.0f, 15.0f);
        pathInstancePath.cubicTo(50.42337f, 15.0f, 62.91619f, 23.542883f, 69.0f, 36.0f);
        pathInstancePath.cubicTo(66.02669f, 42.08811f, 61.522564f, 47.241302f, 56.010414f, 50.919243f);
        pathInstancePath.close();
        pathInstancePath.moveTo(25.45887f, 20.3677f);
        pathInstancePath.lineTo(30.449322f, 25.35815f);
        pathInstancePath.cubicTo(32.109215f, 24.490591f, 33.997314f, 24.0f, 36.0f, 24.0f);
        pathInstancePath.cubicTo(42.62742f, 24.0f, 48.0f, 29.372583f, 48.0f, 36.0f);
        pathInstancePath.cubicTo(48.0f, 38.002686f, 47.50941f, 39.890785f, 46.64185f, 41.55068f);
        pathInstancePath.lineTo(53.409218f, 48.31805f);
        pathInstancePath.cubicTo(58.13192f, 45.318756f, 62.12102f, 41.10788f, 64.94362f, 36.0f);
        pathInstancePath.cubicTo(59.058674f, 25.350376f, 48.102955f, 18.6f, 36.0f, 18.6f);
        pathInstancePath.cubicTo(32.345703f, 18.6f, 28.795996f, 19.215393f, 25.45887f, 20.3677f);
        pathInstancePath.close();
        pathInstancePath.moveTo(43.913937f, 38.82277f);
        pathInstancePath.cubicTo(44.228634f, 37.94056f, 44.399998f, 36.99029f, 44.399998f, 36.0f);
        pathInstancePath.cubicTo(44.399998f, 31.360807f, 40.63919f, 27.599998f, 36.0f, 27.599998f);
        pathInstancePath.cubicTo(35.009705f, 27.599998f, 34.059437f, 27.771364f, 33.17723f, 28.08606f);
        pathInstancePath.lineTo(43.913937f, 38.82277f);
        pathInstancePath.close();
        pathInstancePath.moveTo(49.342594f, 54.433765f);
        pathInstancePath.cubicTo(45.204094f, 56.09104f, 40.704754f, 57.0f, 36.0f, 57.0f);
        pathInstancePath.cubicTo(21.576628f, 57.0f, 9.08381f, 48.45712f, 3.0f, 36.0f);
        pathInstancePath.cubicTo(5.973314f, 29.911886f, 10.477438f, 24.7587f, 15.989586f, 21.080757f);
        pathInstancePath.lineTo(18.59078f, 23.681952f);
        pathInstancePath.cubicTo(13.868081f, 26.681242f, 9.878979f, 30.89212f, 7.0563836f, 36.0f);
        pathInstancePath.cubicTo(12.941325f, 46.649624f, 23.897047f, 53.4f, 36.0f, 53.4f);
        pathInstancePath.cubicTo(39.654297f, 53.4f, 43.204006f, 52.784607f, 46.54113f, 51.6323f);
        pathInstancePath.lineTo(49.342594f, 54.433765f);
        pathInstancePath.close();
        pathInstancePath.moveTo(25.35815f, 30.449322f);
        pathInstancePath.lineTo(28.08606f, 33.17723f);
        pathInstancePath.cubicTo(27.771364f, 34.059437f, 27.599998f, 35.009705f, 27.599998f, 36.0f);
        pathInstancePath.cubicTo(27.599998f, 40.63919f, 31.360807f, 44.399998f, 36.0f, 44.399998f);
        pathInstancePath.cubicTo(36.99029f, 44.399998f, 37.94056f, 44.228634f, 38.82277f, 43.913937f);
        pathInstancePath.lineTo(41.55068f, 46.64185f);
        pathInstancePath.cubicTo(39.890785f, 47.50941f, 38.002686f, 48.0f, 36.0f, 48.0f);
        pathInstancePath.cubicTo(29.372583f, 48.0f, 24.0f, 42.62742f, 24.0f, 36.0f);
        pathInstancePath.cubicTo(24.0f, 33.997314f, 24.490591f, 32.109215f, 25.35815f, 30.449322f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
