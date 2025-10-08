package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class audio_panel_music_icon extends c {
    private final int width = 48;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 48;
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-13054593);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 0.0f);
            pathInstancePath.lineTo(48.0f, 0.0f);
            pathInstancePath.lineTo(48.0f, 48.0f);
            pathInstancePath.lineTo(0.0f, 48.0f);
            pathInstancePath.lineTo(0.0f, 0.0f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-1);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(32.5787f, 17.5787f);
            pathInstancePath2.cubicTo(30.1787f, 15.5654f, 26.0854f, 15.5921f, 25.6987f, 12.3387f);
            pathInstancePath2.lineTo(25.6987f, 12.2854f);
            pathInstancePath2.cubicTo(25.6987f, 11.7787f, 25.3387f, 11.3254f, 24.832f, 11.2587f);
            pathInstancePath2.cubicTo(24.2187f, 11.1787f, 23.6987f, 11.6587f, 23.6987f, 12.2454f);
            pathInstancePath2.lineTo(23.6987f, 23.8187f);
            pathInstancePath2.cubicTo(23.6987f, 28.4721f, 22.7787f, 27.4854f, 19.8454f, 28.2187f);
            pathInstancePath2.cubicTo(17.6854f, 28.7654f, 15.8854f, 30.2187f, 15.8854f, 32.4587f);
            pathInstancePath2.cubicTo(15.8854f, 34.6987f, 17.832f, 36.4987f, 20.0854f, 36.4587f);
            pathInstancePath2.cubicTo(25.552f, 36.3387f, 25.6987f, 30.8854f, 25.6987f, 28.3121f);
            pathInstancePath2.lineTo(25.6987f, 18.4454f);
            pathInstancePath2.cubicTo(25.7654f, 17.0587f, 26.4454f, 16.9121f, 27.8854f, 17.3521f);
            pathInstancePath2.cubicTo(29.792f, 18.1121f, 32.0054f, 18.4187f, 32.8054f, 20.4321f);
            pathInstancePath2.cubicTo(33.3387f, 22.2854f, 32.0854f, 23.9787f, 30.352f, 24.7254f);
            pathInstancePath2.cubicTo(30.1387f, 24.8187f, 30.232f, 25.1254f, 30.4587f, 25.0987f);
            pathInstancePath2.cubicTo(33.832f, 24.5387f, 35.8187f, 20.1387f, 32.5787f, 17.5921f);
            pathInstancePath2.lineTo(32.5787f, 17.5787f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
