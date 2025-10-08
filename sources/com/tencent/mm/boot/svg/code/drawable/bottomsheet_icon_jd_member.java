package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class bottomsheet_icon_jd_member extends c {
    private final int width = 96;
    private final int height = 96;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 96;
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
        paintInstancePaint3.setColor(-8617851);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(65.0f, 53.0f);
        pathInstancePath.cubicTo(65.0f, 55.20933f, 62.761665f, 57.0f, 60.0f, 57.0f);
        pathInstancePath.lineTo(55.0f, 57.0f);
        pathInstancePath.lineTo(55.0f, 41.0f);
        pathInstancePath.lineTo(60.0f, 41.0f);
        pathInstancePath.cubicTo(62.761665f, 41.0f, 65.0f, 42.79111f, 65.0f, 45.0f);
        pathInstancePath.lineTo(65.0f, 53.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(60.0f, 33.0f);
        pathInstancePath.lineTo(48.0f, 33.0f);
        pathInstancePath.lineTo(48.0f, 65.0f);
        pathInstancePath.lineTo(60.0f, 65.0f);
        pathInstancePath.cubicTo(66.627556f, 65.0f, 72.0f, 59.627556f, 72.0f, 53.0f);
        pathInstancePath.lineTo(72.0f, 45.0f);
        pathInstancePath.cubicTo(72.0f, 38.37289f, 66.627556f, 33.0f, 60.0f, 33.0f);
        pathInstancePath.lineTo(60.0f, 33.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(48.5f, 78.0f);
        pathInstancePath.cubicTo(32.759857f, 78.0f, 20.0f, 65.24014f, 20.0f, 49.5f);
        pathInstancePath.cubicTo(20.0f, 42.182285f, 22.76043f, 35.511475f, 27.293285f, 30.464714f);
        pathInstancePath.lineTo(29.464714f, 28.293737f);
        pathInstancePath.cubicTo(34.511475f, 23.76043f, 41.182285f, 21.0f, 48.5f, 21.0f);
        pathInstancePath.cubicTo(55.817715f, 21.0f, 62.488525f, 23.76043f, 67.535286f, 28.293737f);
        pathInstancePath.lineTo(69.70671f, 30.464714f);
        pathInstancePath.cubicTo(74.23957f, 35.511475f, 77.0f, 42.182285f, 77.0f, 49.5f);
        pathInstancePath.cubicTo(77.0f, 65.24014f, 64.24014f, 78.0f, 48.5f, 78.0f);
        pathInstancePath.lineTo(48.5f, 78.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(89.0f, 28.320707f);
        pathInstancePath.lineTo(84.54362f, 23.862083f);
        pathInstancePath.lineTo(78.94612f, 29.462835f);
        pathInstancePath.cubicTo(78.10526f, 28.189201f, 77.189674f, 26.969608f, 76.20072f, 25.813969f);
        pathInstancePath.lineTo(81.34762f, 20.664484f);
        pathInstancePath.lineTo(76.891235f, 16.205858f);
        pathInstancePath.lineTo(71.71237f, 21.387772f);
        pathInstancePath.cubicTo(70.703606f, 20.554144f, 69.645325f, 19.779964f, 68.54969f, 19.056675f);
        pathInstancePath.lineTo(74.14538f, 13.458625f);
        pathInstancePath.lineTo(69.688995f, 9.0f);
        pathInstancePath.lineTo(62.753685f, 15.939241f);
        pathInstancePath.cubicTo(58.37472f, 14.0760765f, 53.558674f, 13.040685f, 48.5f, 13.040685f);
        pathInstancePath.cubicTo(43.441326f, 13.040685f, 38.62528f, 14.0760765f, 34.246315f, 15.939241f);
        pathInstancePath.lineTo(27.311008f, 9.0f);
        pathInstancePath.lineTo(22.854622f, 13.458625f);
        pathInstancePath.lineTo(28.450312f, 19.056675f);
        pathInstancePath.cubicTo(27.354671f, 19.779964f, 26.296392f, 20.554144f, 25.287628f, 21.387772f);
        pathInstancePath.lineTo(20.108767f, 16.205858f);
        pathInstancePath.lineTo(15.652381f, 20.664484f);
        pathInstancePath.lineTo(20.799282f, 25.813969f);
        pathInstancePath.cubicTo(19.810324f, 26.969608f, 18.89474f, 28.189201f, 18.053879f, 29.462835f);
        pathInstancePath.lineTo(12.456387f, 23.862083f);
        pathInstancePath.lineTo(8.0f, 28.320707f);
        pathInstancePath.lineTo(14.937108f, 35.2613f);
        pathInstancePath.cubicTo(13.073078f, 39.64066f, 12.038656f, 44.45868f, 12.038656f, 49.520344f);
        pathInstancePath.cubicTo(12.038656f, 69.66747f, 28.362986f, 86.0f, 48.5f, 86.0f);
        pathInstancePath.cubicTo(68.63702f, 86.0f, 84.96134f, 69.66747f, 84.96134f, 49.520344f);
        pathInstancePath.cubicTo(84.96134f, 44.45868f, 83.92692f, 39.64066f, 82.06289f, 35.2613f);
        pathInstancePath.lineTo(89.0f, 28.320707f);
        pathInstancePath.close();
        pathInstancePath.moveTo(36.0f, 53.0f);
        pathInstancePath.cubicTo(36.0f, 55.20933f, 34.20933f, 57.0f, 32.0f, 57.0f);
        pathInstancePath.lineTo(28.0f, 57.0f);
        pathInstancePath.lineTo(28.0f, 65.0f);
        pathInstancePath.lineTo(32.0f, 65.0f);
        pathInstancePath.cubicTo(38.627556f, 65.0f, 44.0f, 59.627556f, 44.0f, 53.0f);
        pathInstancePath.lineTo(44.0f, 33.0f);
        pathInstancePath.lineTo(36.0f, 33.0f);
        pathInstancePath.lineTo(36.0f, 53.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
