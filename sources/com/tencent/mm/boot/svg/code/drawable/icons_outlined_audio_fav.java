package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_audio_fav extends c {
    private final int width = 25;
    private final int height = 25;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 25;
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(15.448f, 7.33594f);
        pathInstancePath.cubicTo(16.0003f, 7.33594f, 16.448f, 6.88822f, 16.448f, 6.33594f);
        pathInstancePath.cubicTo(16.448f, 5.78365f, 16.0003f, 5.33594f, 15.448f, 5.33594f);
        pathInstancePath.cubicTo(14.8957f, 5.33594f, 14.448f, 5.78365f, 14.448f, 6.33594f);
        pathInstancePath.cubicTo(14.448f, 6.88822f, 14.8957f, 7.33594f, 15.448f, 7.33594f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(4.35504f, 9.13903f);
        pathInstancePath2.cubicTo(4.35504f, 8.80766f, 4.62367f, 8.53903f, 4.95504f, 8.53903f);
        pathInstancePath2.cubicTo(5.28641f, 8.53903f, 5.55504f, 8.80766f, 5.55504f, 9.13903f);
        pathInstancePath2.lineTo(5.55504f, 13.939f);
        pathInstancePath2.cubicTo(5.55504f, 14.2704f, 5.28641f, 14.539f, 4.95504f, 14.539f);
        pathInstancePath2.cubicTo(4.62367f, 14.539f, 4.35504f, 14.2704f, 4.35504f, 13.939f);
        pathInstancePath2.lineTo(4.35504f, 9.13903f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(9.6131f, 10.4452f);
        pathInstancePath3.cubicTo(9.6131f, 10.1139f, 9.88173f, 9.84525f, 10.2131f, 9.84525f);
        pathInstancePath3.cubicTo(10.5445f, 9.84525f, 10.8131f, 10.1139f, 10.8131f, 10.4452f);
        pathInstancePath3.lineTo(10.8131f, 20.3703f);
        pathInstancePath3.cubicTo(10.8131f, 20.7017f, 10.5445f, 20.9703f, 10.2131f, 20.9703f);
        pathInstancePath3.cubicTo(9.88173f, 20.9703f, 9.6131f, 20.7017f, 9.6131f, 20.3703f);
        pathInstancePath3.lineTo(9.6131f, 10.4452f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-16777216);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(14.8712f, 9.13903f);
        pathInstancePath4.cubicTo(14.8712f, 8.80766f, 15.1398f, 8.53903f, 15.4712f, 8.53903f);
        pathInstancePath4.cubicTo(15.8025f, 8.53903f, 16.0712f, 8.80766f, 16.0712f, 9.13903f);
        pathInstancePath4.lineTo(16.0712f, 16.5855f);
        pathInstancePath4.cubicTo(16.0712f, 16.9169f, 15.8025f, 17.1855f, 15.4712f, 17.1855f);
        pathInstancePath4.cubicTo(15.1398f, 17.1855f, 14.8712f, 16.9169f, 14.8712f, 16.5855f);
        pathInstancePath4.lineTo(14.8712f, 9.13903f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint7.setColor(-16777216);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(20.1292f, 10.4096f);
        pathInstancePath5.cubicTo(20.1292f, 10.0782f, 20.3978f, 9.8096f, 20.7292f, 9.8096f);
        pathInstancePath5.cubicTo(21.0606f, 9.8096f, 21.3292f, 10.0782f, 21.3292f, 10.4096f);
        pathInstancePath5.lineTo(21.3292f, 13.939f);
        pathInstancePath5.cubicTo(21.3292f, 14.2704f, 21.0606f, 14.539f, 20.7292f, 14.539f);
        pathInstancePath5.cubicTo(20.3978f, 14.539f, 20.1292f, 14.2704f, 20.1292f, 13.939f);
        pathInstancePath5.lineTo(20.1292f, 10.4096f);
        pathInstancePath5.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 1);
        canvas.drawPath(pathInstancePath5, paintInstancePaint7);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
