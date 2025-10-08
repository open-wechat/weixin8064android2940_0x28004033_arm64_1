package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;
import x61.a1;

/* loaded from: classes12.dex */
public class editor_bold_unpress extends c {
    private final int width = 144;
    private final int height = 144;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 144;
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
        paintInstancePaint3.setColor(-855638017);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 28.8f);
        pathInstancePath.cubicTo(0.0f, 12.894198f, 12.894198f, 0.0f, 28.8f, 0.0f);
        pathInstancePath.lineTo(115.2f, 0.0f);
        pathInstancePath.cubicTo(131.1058f, 0.0f, 144.0f, 12.894198f, 144.0f, 28.8f);
        pathInstancePath.lineTo(144.0f, 115.2f);
        pathInstancePath.cubicTo(144.0f, 131.1058f, 131.1058f, 144.0f, 115.2f, 144.0f);
        pathInstancePath.lineTo(28.8f, 144.0f);
        pathInstancePath.cubicTo(12.894198f, 144.0f, 0.0f, 131.1058f, 0.0f, 115.2f);
        pathInstancePath.lineTo(0.0f, 28.8f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(55.95f, 100.0f);
        pathInstancePath2.lineTo(55.95f, 45.325f);
        pathInstancePath2.lineTo(71.025f, 45.325f);
        pathInstancePath2.cubicTo(82.05f, 45.325f, 89.25f, 49.375f, 89.25f, 58.6f);
        pathInstancePath2.cubicTo(89.25f, 64.225f, 86.325f, 68.875f, 80.85f, 70.525f);
        pathInstancePath2.lineTo(80.85f, 70.9f);
        pathInstancePath2.cubicTo(87.9f, 72.1f, 92.55f, 76.525f, 92.55f, 84.025f);
        pathInstancePath2.cubicTo(92.55f, 94.6f, 84.45f, 100.0f, 72.15f, 100.0f);
        pathInstancePath2.lineTo(55.95f, 100.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(60.45f, 69.175f);
        pathInstancePath2.lineTo(69.6f, 69.175f);
        pathInstancePath2.cubicTo(80.4f, 69.175f, 84.75f, 65.35f, 84.75f, 59.125f);
        pathInstancePath2.cubicTo(84.75f, 51.7f, 79.725f, 49.0f, 70.05f, 49.0f);
        pathInstancePath2.lineTo(60.45f, 49.0f);
        pathInstancePath2.lineTo(60.45f, 69.175f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(60.45f, 96.25f);
        pathInstancePath2.lineTo(71.1f, 96.25f);
        pathInstancePath2.cubicTo(81.675f, 96.25f, 88.125f, 92.5f, 88.125f, 84.025f);
        pathInstancePath2.cubicTo(88.125f, 76.375f, 81.975f, 72.775f, 71.1f, 72.775f);
        pathInstancePath2.lineTo(60.45f, 72.775f);
        pathInstancePath2.lineTo(60.45f, 96.25f);
        pathInstancePath2.close();
        canvas.saveLayerAlpha(null, a1.CTRL_INDEX, 31);
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
