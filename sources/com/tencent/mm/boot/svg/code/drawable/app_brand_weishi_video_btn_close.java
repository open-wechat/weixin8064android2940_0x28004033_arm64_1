package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_brand_weishi_video_btn_close extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(Integer.MIN_VALUE);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 9.6f);
        pathInstancePath.cubicTo(0.0f, 4.298066f, 4.298066f, 0.0f, 9.6f, 0.0f);
        pathInstancePath.lineTo(86.4f, 0.0f);
        pathInstancePath.cubicTo(91.701935f, 0.0f, 96.0f, 4.298066f, 96.0f, 9.6f);
        pathInstancePath.lineTo(96.0f, 86.4f);
        pathInstancePath.cubicTo(96.0f, 91.701935f, 91.701935f, 96.0f, 86.4f, 96.0f);
        pathInstancePath.lineTo(9.6f, 96.0f);
        pathInstancePath.cubicTo(4.298066f, 96.0f, 0.0f, 91.701935f, 0.0f, 86.4f);
        pathInstancePath.lineTo(0.0f, 9.6f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(48.0f, 45.001343f);
        pathInstancePath2.lineTo(30.427227f, 27.428572f);
        pathInstancePath2.lineTo(27.428572f, 30.427227f);
        pathInstancePath2.lineTo(45.001343f, 48.0f);
        pathInstancePath2.lineTo(27.428572f, 65.57277f);
        pathInstancePath2.lineTo(30.427227f, 68.57143f);
        pathInstancePath2.lineTo(48.0f, 50.998657f);
        pathInstancePath2.lineTo(65.57277f, 68.57143f);
        pathInstancePath2.lineTo(68.57143f, 65.57277f);
        pathInstancePath2.lineTo(50.998657f, 48.0f);
        pathInstancePath2.lineTo(68.57143f, 30.427227f);
        pathInstancePath2.lineTo(65.57277f, 27.428572f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
