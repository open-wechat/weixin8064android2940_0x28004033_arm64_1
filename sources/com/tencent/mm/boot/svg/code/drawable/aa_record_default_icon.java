package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class aa_record_default_icon extends c {
    private final int width = 100;
    private final int height = 100;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 100;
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
        paintInstancePaint3.setColor(-2236702);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 10.0f);
        pathInstancePath.cubicTo(0.0f, 4.4771523f, 4.4771523f, 0.0f, 10.0f, 0.0f);
        pathInstancePath.lineTo(90.0f, 0.0f);
        pathInstancePath.cubicTo(95.52285f, 0.0f, 100.0f, 4.4771523f, 100.0f, 10.0f);
        pathInstancePath.lineTo(100.0f, 90.0f);
        pathInstancePath.cubicTo(100.0f, 95.52285f, 95.52285f, 100.0f, 90.0f, 100.0f);
        pathInstancePath.lineTo(10.0f, 100.0f);
        pathInstancePath.cubicTo(4.4771523f, 100.0f, 0.0f, 95.52285f, 0.0f, 90.0f);
        pathInstancePath.lineTo(0.0f, 10.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(74.0f, 52.03699f);
        pathInstancePath2.lineTo(74.0f, 22.99649f);
        pathInstancePath2.cubicTo(74.0f, 21.887833f, 73.10395f, 21.0f, 71.99861f, 21.0f);
        pathInstancePath2.lineTo(28.001389f, 21.0f);
        pathInstancePath2.cubicTo(26.894938f, 21.0f, 26.0f, 21.89386f, 26.0f, 22.99649f);
        pathInstancePath2.lineTo(26.0f, 77.00351f);
        pathInstancePath2.cubicTo(26.0f, 78.11217f, 26.896053f, 79.0f, 28.001389f, 79.0f);
        pathInstancePath2.lineTo(71.99861f, 79.0f);
        pathInstancePath2.cubicTo(73.105064f, 79.0f, 74.0f, 78.10614f, 74.0f, 77.00351f);
        pathInstancePath2.lineTo(74.0f, 55.48232f);
        pathInstancePath2.lineTo(50.747208f, 68.733765f);
        pathInstancePath2.lineTo(50.57445f, 68.832016f);
        pathInstancePath2.cubicTo(50.36059f, 68.938515f, 50.119755f, 69.0f, 49.86415f, 69.0f);
        pathInstancePath2.cubicTo(49.272663f, 69.0f, 48.75824f, 68.677986f, 48.487865f, 68.2032f);
        pathInstancePath2.lineTo(48.384464f, 67.97943f);
        pathInstancePath2.lineTo(44.075783f, 58.647274f);
        pathInstancePath2.cubicTo(44.0289f, 58.54522f, 44.0f, 58.430485f, 44.0f, 58.318916f);
        pathInstancePath2.cubicTo(44.0f, 57.88914f, 44.35322f, 57.539864f, 44.789295f, 57.539864f);
        pathInstancePath2.cubicTo(44.96655f, 57.539864f, 45.129673f, 57.59755f, 45.26133f, 57.694534f);
        pathInstancePath2.lineTo(50.345818f, 61.267784f);
        pathInstancePath2.cubicTo(50.717667f, 61.50803f, 51.161446f, 61.648754f, 51.63862f, 61.648754f);
        pathInstancePath2.cubicTo(51.923122f, 61.648754f, 52.194782f, 61.59614f, 52.44782f, 61.505493f);
        pathInstancePath2.lineTo(74.0f, 52.03699f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(34.0f, 38.0f);
        pathInstancePath2.lineTo(52.0f, 38.0f);
        pathInstancePath2.lineTo(52.0f, 41.0f);
        pathInstancePath2.lineTo(34.0f, 41.0f);
        pathInstancePath2.lineTo(34.0f, 38.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(34.0f, 29.0f);
        pathInstancePath2.lineTo(52.0f, 29.0f);
        pathInstancePath2.lineTo(52.0f, 32.0f);
        pathInstancePath2.lineTo(34.0f, 32.0f);
        pathInstancePath2.lineTo(34.0f, 29.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
