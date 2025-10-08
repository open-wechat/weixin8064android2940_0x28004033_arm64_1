package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;
import x61.a1;

/* loaded from: classes12.dex */
public class icons_filled_vr extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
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
                canvas.saveLayerAlpha(null, a1.CTRL_INDEX, 31);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(57.0f, 7.5f);
                pathInstancePath.cubicTo(58.656853f, 7.5f, 60.0f, 8.843145f, 60.0f, 10.5f);
                pathInstancePath.lineTo(60.0f, 61.5f);
                pathInstancePath.cubicTo(60.0f, 63.156853f, 58.656853f, 64.5f, 57.0f, 64.5f);
                pathInstancePath.lineTo(15.0f, 64.5f);
                pathInstancePath.cubicTo(13.343145f, 64.5f, 12.0f, 63.156853f, 12.0f, 61.5f);
                pathInstancePath.lineTo(12.0f, 10.5f);
                pathInstancePath.cubicTo(12.0f, 8.843145f, 13.343145f, 7.5f, 15.0f, 7.5f);
                pathInstancePath.lineTo(57.0f, 7.5f);
                pathInstancePath.close();
                pathInstancePath.moveTo(22.352573f, 26.25f);
                pathInstancePath.lineTo(18.0f, 26.25f);
                pathInstancePath.lineTo(24.346334f, 46.5f);
                pathInstancePath.lineTo(29.288612f, 46.5f);
                pathInstancePath.lineTo(35.663025f, 26.25f);
                pathInstancePath.lineTo(31.450857f, 26.25f);
                pathInstancePath.lineTo(28.75507f, 36.101353f);
                pathInstancePath.cubicTo(28.109205f, 38.345272f, 27.631824f, 40.37027f, 26.98596f, 42.641556f);
                pathInstancePath.lineTo(26.845554f, 42.641556f);
                pathInstancePath.cubicTo(26.171606f, 40.37027f, 25.75039f, 38.345272f, 25.104525f, 36.101353f);
                pathInstancePath.lineTo(22.352573f, 26.25f);
                pathInstancePath.close();
                pathInstancePath.moveTo(45.294853f, 26.25f);
                pathInstancePath.lineTo(38.049923f, 26.25f);
                pathInstancePath.lineTo(38.049923f, 46.5f);
                pathInstancePath.lineTo(42.20593f, 46.5f);
                pathInstancePath.lineTo(42.20593f, 38.837837f);
                pathInstancePath.lineTo(45.098286f, 38.837837f);
                pathInstancePath.lineTo(49.366615f, 46.5f);
                pathInstancePath.lineTo(54.0f, 46.5f);
                pathInstancePath.lineTo(49.141964f, 38.208447f);
                pathInstancePath.cubicTo(51.528862f, 37.305405f, 53.101402f, 35.41723f, 53.101402f, 32.37973f);
                pathInstancePath.cubicTo(53.101402f, 27.727703f, 49.647427f, 26.25f, 45.294853f, 26.25f);
                pathInstancePath.close();
                pathInstancePath.moveTo(44.901714f, 29.451689f);
                pathInstancePath.cubicTo(47.569424f, 29.451689f, 49.02964f, 30.19054f, 49.02964f, 32.37973f);
                pathInstancePath.cubicTo(49.02964f, 34.541553f, 47.569424f, 35.63615f, 44.901714f, 35.63615f);
                pathInstancePath.lineTo(42.20593f, 35.63615f);
                pathInstancePath.lineTo(42.20593f, 29.451689f);
                pathInstancePath.lineTo(44.901714f, 29.451689f);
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
