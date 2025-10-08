package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_live_vote extends c {
    private final int width = 28;
    private final int height = 28;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 28;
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-419430401);
                paintInstancePaint3.setColor(-419430401);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(13.9226f, 24.85f);
                pathInstancePath.cubicTo(13.9744f, 24.8528f, 14.0262f, 24.8528f, 14.0779f, 24.85f);
                pathInstancePath.lineTo(23.9172f, 24.85f);
                pathInstancePath.lineTo(23.9172f, 23.45f);
                pathInstancePath.lineTo(15.9823f, 23.45f);
                pathInstancePath.lineTo(24.5597f, 14.8725f);
                pathInstancePath.cubicTo(25.1065f, 14.3258f, 25.1065f, 13.4394f, 24.5597f, 12.8926f);
                pathInstancePath.lineTo(14.9902f, 3.32314f);
                pathInstancePath.cubicTo(14.4435f, 2.7764f, 13.5571f, 2.7764f, 13.0103f, 3.32314f);
                pathInstancePath.lineTo(3.44081f, 12.8926f);
                pathInstancePath.cubicTo(2.89408f, 13.4394f, 2.89408f, 14.3258f, 3.44081f, 14.8725f);
                pathInstancePath.lineTo(12.0182f, 23.45f);
                pathInstancePath.lineTo(4.08731f, 23.45f);
                pathInstancePath.lineTo(4.08731f, 24.85f);
                pathInstancePath.lineTo(13.9226f, 24.85f);
                pathInstancePath.close();
                pathInstancePath.moveTo(13.9981f, 23.45f);
                pathInstancePath.lineTo(13.9432f, 23.395f);
                pathInstancePath.lineTo(4.43076f, 13.8826f);
                pathInstancePath.lineTo(14.0003f, 4.31309f);
                pathInstancePath.lineTo(23.5698f, 13.8826f);
                pathInstancePath.lineTo(14.0573f, 23.395f);
                pathInstancePath.lineTo(14.0024f, 23.45f);
                pathInstancePath.lineTo(13.9981f, 23.45f);
                pathInstancePath.close();
                pathInstancePath.moveTo(18.5786f, 12.1615f);
                pathInstancePath.lineTo(14.1594f, 16.5807f);
                pathInstancePath.cubicTo(13.7494f, 16.9907f, 13.0845f, 16.9907f, 12.6745f, 16.5807f);
                pathInstancePath.lineTo(10.0053f, 13.9115f);
                pathInstancePath.lineTo(10.9952f, 12.9215f);
                pathInstancePath.lineTo(13.4169f, 15.3432f);
                pathInstancePath.lineTo(17.5886f, 11.1715f);
                pathInstancePath.lineTo(18.5786f, 12.1615f);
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
