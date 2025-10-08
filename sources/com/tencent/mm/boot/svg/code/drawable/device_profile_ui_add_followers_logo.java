package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class device_profile_ui_add_followers_logo extends c {
    private final int width = 60;
    private final int height = 60;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 60;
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                canvas.saveLayerAlpha(null, 51, 31);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(29.73f, 4.822f);
                pathInstancePath.cubicTo(15.804f, 4.822f, 4.514f, 16.111f, 4.514f, 30.038f);
                pathInstancePath.cubicTo(4.514f, 43.965f, 15.804f, 55.253f, 29.73f, 55.253f);
                pathInstancePath.cubicTo(43.656f, 55.253f, 54.946f, 43.963997f, 54.946f, 30.036999f);
                pathInstancePath.cubicTo(54.946f, 16.11f, 43.656f, 4.822f, 29.73f, 4.822f);
                pathInstancePath.close();
                pathInstancePath.moveTo(29.73f, 53.27f);
                pathInstancePath.cubicTo(16.898998f, 53.27f, 6.4969997f, 42.868f, 6.4969997f, 30.037f);
                pathInstancePath.cubicTo(6.4969997f, 17.206001f, 16.899f, 6.805f, 29.73f, 6.805f);
                pathInstancePath.cubicTo(42.561f, 6.805f, 52.962997f, 17.207f, 52.962997f, 30.038f);
                pathInstancePath.cubicTo(52.962997f, 42.869f, 42.561f, 53.27f, 29.73f, 53.27f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(31.23f, 15.037f);
                pathInstancePath2.lineTo(28.23f, 15.037f);
                pathInstancePath2.lineTo(28.23f, 28.537f);
                pathInstancePath2.lineTo(14.73f, 28.537f);
                pathInstancePath2.lineTo(14.73f, 31.537f);
                pathInstancePath2.lineTo(28.23f, 31.537f);
                pathInstancePath2.lineTo(28.23f, 45.037f);
                pathInstancePath2.lineTo(31.23f, 45.037f);
                pathInstancePath2.lineTo(31.23f, 31.537f);
                pathInstancePath2.lineTo(44.73f, 31.537f);
                pathInstancePath2.lineTo(44.73f, 28.537f);
                pathInstancePath2.lineTo(31.23f, 28.537f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint5);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
