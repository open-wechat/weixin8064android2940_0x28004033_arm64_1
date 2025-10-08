package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class album_test_unlike extends c {
    private final int width = 46;
    private final int height = 46;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 46;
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
                paintInstancePaint3.setColor(-11184811);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(33.0f, 23.0f);
                pathInstancePath.lineTo(32.0f, 23.0f);
                pathInstancePath.lineTo(32.0f, 23.0f);
                pathInstancePath.lineTo(32.0f, 4.4975147f);
                pathInstancePath.cubicTo(32.0f, 3.1216204f, 30.880713f, 2.0f, 29.5f, 2.0f);
                pathInstancePath.cubicTo(28.109663f, 2.0f, 27.0f, 3.1181755f, 27.0f, 4.4975147f);
                pathInstancePath.lineTo(27.0f, 23.0f);
                pathInstancePath.lineTo(26.0f, 23.0f);
                pathInstancePath.lineTo(26.0f, 2.497515f);
                pathInstancePath.cubicTo(26.0f, 1.1216205f, 24.880713f, -3.5527137E-15f, 23.5f, -3.5527137E-15f);
                pathInstancePath.cubicTo(22.109663f, -3.5527137E-15f, 21.0f, 1.1181755f, 21.0f, 2.497515f);
                pathInstancePath.lineTo(21.0f, 23.0f);
                pathInstancePath.lineTo(21.0f, 23.0f);
                pathInstancePath.lineTo(20.0f, 23.0f);
                pathInstancePath.lineTo(20.0f, 23.0f);
                pathInstancePath.lineTo(20.0f, 4.4976234f);
                pathInstancePath.cubicTo(20.0f, 3.119065f, 18.880713f, 2.0f, 17.5f, 2.0f);
                pathInstancePath.cubicTo(16.109663f, 2.0f, 15.0f, 3.118224f, 15.0f, 4.4976234f);
                pathInstancePath.lineTo(15.0f, 23.0f);
                pathInstancePath.lineTo(14.0f, 23.0f);
                pathInstancePath.lineTo(14.0f, 7.492989f);
                pathInstancePath.cubicTo(14.0f, 6.1171875f, 12.880712f, 5.0f, 11.5f, 5.0f);
                pathInstancePath.cubicTo(10.109662f, 5.0f, 9.0f, 6.1161494f, 9.0f, 7.492989f);
                pathInstancePath.lineTo(9.0f, 25.753506f);
                pathInstancePath.lineTo(9.0f, 25.753506f);
                pathInstancePath.lineTo(9.0f, 33.0f);
                pathInstancePath.lineTo(9.07604f, 33.0f);
                pathInstancePath.cubicTo(9.823915f, 40.30732f, 15.996335f, 46.0f, 23.5f, 46.0f);
                pathInstancePath.cubicTo(31.008278f, 46.0f, 37.17619f, 40.30293f, 37.923923f, 33.0f);
                pathInstancePath.lineTo(37.923923f, 33.0f);
                pathInstancePath.lineTo(38.0f, 33.0f);
                pathInstancePath.lineTo(38.0f, 26.245796f);
                pathInstancePath.lineTo(38.0f, 17.508408f);
                pathInstancePath.cubicTo(38.0f, 16.115417f, 36.88071f, 15.0f, 35.5f, 15.0f);
                pathInstancePath.cubicTo(34.10966f, 15.0f, 33.0f, 16.123053f, 33.0f, 17.508408f);
                pathInstancePath.lineTo(33.0f, 23.0f);
                pathInstancePath.lineTo(33.0f, 23.0f);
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
