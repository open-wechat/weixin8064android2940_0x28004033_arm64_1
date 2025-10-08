package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class appbrand_subscribe_msg_voice_broadcast_for_dyeing_item extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 16;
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
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 0.0f);
            pathInstancePath.lineTo(16.0f, 0.0f);
            pathInstancePath.lineTo(16.0f, 16.0f);
            pathInstancePath.lineTo(0.0f, 16.0f);
            pathInstancePath.lineTo(0.0f, 0.0f);
            pathInstancePath.close();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(13.0f, 8.0f);
            pathInstancePath2.cubicTo(13.0f, 11.124449f, 11.768582f, 13.953082f, 9.777688f, 16.0005f);
            pathInstancePath2.lineTo(8.741085f, 14.933333f);
            pathInstancePath2.cubicTo(10.466279f, 13.158938f, 11.533333f, 10.707635f, 11.533333f, 8.0f);
            pathInstancePath2.cubicTo(11.533333f, 5.292365f, 10.466279f, 2.8410614f, 8.741085f, 1.0666667f);
            pathInstancePath2.lineTo(9.778174f, 1.687539E-14f);
            pathInstancePath2.cubicTo(11.768784f, 2.0473785f, 13.0f, 4.875806f, 13.0f, 8.0f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(9.333333f, 8.0f);
            pathInstancePath2.cubicTo(9.333333f, 10.082796f, 8.512522f, 11.968414f, 7.1854496f, 13.333333f);
            pathInstancePath2.lineTo(6.14836f, 12.266666f);
            pathInstancePath2.cubicTo(7.2100177f, 11.174731f, 7.866667f, 9.666237f, 7.866667f, 8.0f);
            pathInstancePath2.cubicTo(7.866667f, 6.333763f, 7.2100177f, 4.8252687f, 6.14836f, 3.7333333f);
            pathInstancePath2.lineTo(7.186409f, 2.6676536f);
            pathInstancePath2.cubicTo(8.5129175f, 4.0324945f, 9.333333f, 5.9177055f, 9.333333f, 8.0f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(5.6666665f, 8.0f);
            pathInstancePath2.cubicTo(5.6666665f, 9.041398f, 5.256261f, 9.984207f, 4.592725f, 10.666667f);
            pathInstancePath2.lineTo(2.0f, 8.0f);
            pathInstancePath2.lineTo(4.592725f, 5.3333335f);
            pathInstancePath2.cubicTo(5.256261f, 6.015793f, 5.6666665f, 6.958602f, 5.6666665f, 8.0f);
            pathInstancePath2.close();
            canvas.saveLayerAlpha(null, 76, 31);
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
