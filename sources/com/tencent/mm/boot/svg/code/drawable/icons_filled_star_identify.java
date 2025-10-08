package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_star_identify extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(16.394873f, 2.7448633f);
        pathInstancePath.lineTo(17.818247f, 6.1812334f);
        pathInstancePath.lineTo(21.255136f, 7.605128f);
        pathInstancePath.cubicTo(21.629316f, 7.760118f, 21.807005f, 8.189095f, 21.652014f, 8.563274f);
        pathInstancePath.lineTo(20.228193f, 11.999358f);
        pathInstancePath.lineTo(21.652014f, 15.436726f);
        pathInstancePath.cubicTo(21.807005f, 15.810905f, 21.629316f, 16.239882f, 21.255136f, 16.394873f);
        pathInstancePath.lineTo(17.818436f, 17.817028f);
        pathInstancePath.lineTo(16.394873f, 21.255136f);
        pathInstancePath.cubicTo(16.239882f, 21.629316f, 15.810905f, 21.807005f, 15.436726f, 21.652014f);
        pathInstancePath.lineTo(11.999004f, 20.227514f);
        pathInstancePath.lineTo(8.563274f, 21.652014f);
        pathInstancePath.cubicTo(8.189095f, 21.807005f, 7.760118f, 21.629316f, 7.605128f, 21.255136f);
        pathInstancePath.lineTo(6.181335f, 17.817757f);
        pathInstancePath.lineTo(2.7448633f, 16.394873f);
        pathInstancePath.cubicTo(2.370684f, 16.239882f, 2.192996f, 15.810905f, 2.347986f, 15.436726f);
        pathInstancePath.lineTo(3.7713885f, 11.999633f);
        pathInstancePath.lineTo(2.347986f, 8.563274f);
        pathInstancePath.cubicTo(2.192996f, 8.189095f, 2.370684f, 7.760118f, 2.7448633f, 7.605128f);
        pathInstancePath.lineTo(6.1819115f, 6.180115f);
        pathInstancePath.lineTo(7.605128f, 2.7448633f);
        pathInstancePath.cubicTo(7.760118f, 2.370684f, 8.189095f, 2.192996f, 8.563274f, 2.347986f);
        pathInstancePath.lineTo(11.99873f, 3.7707102f);
        pathInstancePath.lineTo(15.436726f, 2.347986f);
        pathInstancePath.cubicTo(15.810905f, 2.192996f, 16.239882f, 2.370684f, 16.394873f, 2.7448633f);
        pathInstancePath.close();
        pathInstancePath.moveTo(16.422754f, 8.54f);
        pathInstancePath.lineTo(10.823438f, 14.139317f);
        pathInstancePath.lineTo(8.057538f, 11.373417f);
        pathInstancePath.lineTo(7.0f, 12.430955f);
        pathInstancePath.lineTo(10.354426f, 15.7878065f);
        pathInstancePath.lineTo(10.354426f, 15.7878065f);
        pathInstancePath.lineTo(10.437046f, 15.858263f);
        pathInstancePath.cubicTo(10.697526f, 16.045769f, 11.062864f, 16.022406f, 11.297163f, 15.788075f);
        pathInstancePath.lineTo(11.297163f, 15.788075f);
        pathInstancePath.lineTo(17.485281f, 9.602528f);
        pathInstancePath.lineTo(16.422754f, 8.54f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
