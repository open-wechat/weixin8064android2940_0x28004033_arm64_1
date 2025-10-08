package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class remittance_timed_out extends c {
    private final int width = 270;
    private final int height = 270;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 270;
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-2206378);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(132.38f, 0.0f);
                pathInstancePath.lineTo(139.11f, 0.0f);
                pathInstancePath.cubicTo(170.03f, 0.97f, 200.5f, 12.81f, 223.73f, 33.29f);
                pathInstancePath.cubicTo(252.25f, 57.88f, 269.48f, 94.88f, 270.0f, 132.53f);
                pathInstancePath.lineTo(270.0f, 137.41f);
                pathInstancePath.cubicTo(269.51f, 169.65f, 256.95f, 201.48f, 235.3f, 225.36f);
                pathInstancePath.cubicTo(210.51f, 253.12f, 173.83f, 269.77f, 136.59f, 270.0f);
                pathInstancePath.lineTo(131.83f, 270.0f);
                pathInstancePath.cubicTo(100.09f, 269.31f, 68.8f, 256.99f, 45.18f, 235.78f);
                pathInstancePath.cubicTo(17.51f, 211.35f, 0.78f, 175.18f, 0.0f, 138.28f);
                pathInstancePath.lineTo(0.0f, 132.6f);
                pathInstancePath.cubicTo(0.51f, 95.16f, 17.51f, 58.35f, 45.74f, 33.75f);
                pathInstancePath.cubicTo(69.41f, 12.69f, 100.71f, 0.55f, 132.38f, 0.0f);
                pathInstancePath.lineTo(132.38f, 0.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(129.28561f, 66.398506f);
                pathInstancePath.cubicTo(127.909935f, 67.02799f, 128.00961f, 68.716606f, 128.00961f, 69.97557f);
                pathInstancePath.cubicTo(128.0495f, 101.339806f, 127.989685f, 132.69405f, 128.02956f, 164.05827f);
                pathInstancePath.cubicTo(127.830185f, 165.34721f, 128.65758f, 166.64615f, 129.96349f, 166.88596f);
                pathInstancePath.cubicTo(133.33289f, 167.0758f, 136.72224f, 166.97588f, 140.09164f, 166.9559f);
                pathInstancePath.cubicTo(141.71654f, 167.17572f, 143.26169f, 165.72691f, 142.96263f, 164.05827f);
                pathInstancePath.cubicTo(142.98256f, 132.36432f, 142.9726f, 100.67036f, 142.96263f, 68.9664f);
                pathInstancePath.cubicTo(143.24174f, 67.27779f, 141.6667f, 65.818985f, 140.0119f, 66.07877f);
                pathInstancePath.cubicTo(136.45308f, 66.19867f, 132.77464f, 65.65912f, 129.28561f, 66.398506f);
                pathInstancePath.lineTo(129.28561f, 66.398506f);
                pathInstancePath.close();
                pathInstancePath.moveTo(132.43211f, 189.68253f);
                pathInstancePath.cubicTo(127.108795f, 191.74556f, 126.39702f, 199.80829f, 131.29929f, 202.72841f);
                pathInstancePath.cubicTo(135.77048f, 206.00732f, 142.81812f, 202.52908f, 142.95847f, 197.03766f);
                pathInstancePath.cubicTo(143.56999f, 191.69572f, 137.3043f, 187.25075f, 132.43211f, 189.68253f);
                pathInstancePath.lineTo(132.43211f, 189.68253f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
