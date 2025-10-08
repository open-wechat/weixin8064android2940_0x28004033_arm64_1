package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class float_ball_icon_close_regular extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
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
                paintInstancePaint3.setColor(-16777216);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(7.10898f, 4.63435f);
                pathInstancePath.lineTo(11.6455f, 9.17165f);
                pathInstancePath.cubicTo(11.8407f, 9.36694f, 12.1573f, 9.36696f, 12.3526f, 9.17171f);
                pathInstancePath.lineTo(16.8906f, 4.63435f);
                pathInstancePath.cubicTo(17.4113f, 4.11365f, 18.1104f, 3.96855f, 18.4522f, 4.31026f);
                pathInstancePath.lineTo(19.6896f, 5.5477f);
                pathInstancePath.cubicTo(20.0313f, 5.88941f, 19.8862f, 6.58853f, 19.3655f, 7.10922f);
                pathInstancePath.lineTo(14.8277f, 11.6457f);
                pathInstancePath.cubicTo(14.6323f, 11.8409f, 14.6323f, 12.1576f, 14.8276f, 12.3529f);
                pathInstancePath.lineTo(19.3655f, 16.8909f);
                pathInstancePath.cubicTo(19.8862f, 17.4116f, 20.0313f, 18.1107f, 19.6896f, 18.4524f);
                pathInstancePath.lineTo(18.4522f, 19.6898f);
                pathInstancePath.cubicTo(18.1104f, 20.0315f, 17.4113f, 19.8864f, 16.8906f, 19.3657f);
                pathInstancePath.lineTo(12.3526f, 14.8278f);
                pathInstancePath.cubicTo(12.1573f, 14.6326f, 11.8407f, 14.6326f, 11.6455f, 14.8279f);
                pathInstancePath.lineTo(7.10898f, 19.3657f);
                pathInstancePath.cubicTo(6.58828f, 19.8864f, 5.88916f, 20.0315f, 5.54745f, 19.6898f);
                pathInstancePath.lineTo(4.31002f, 18.4524f);
                pathInstancePath.cubicTo(3.96831f, 18.1107f, 4.11341f, 17.4116f, 4.63411f, 16.8909f);
                pathInstancePath.lineTo(9.17147f, 12.3528f);
                pathInstancePath.cubicTo(9.36672f, 12.1576f, 9.36669f, 11.841f, 9.17141f, 11.6457f);
                pathInstancePath.lineTo(4.63411f, 7.10922f);
                pathInstancePath.cubicTo(4.11341f, 6.58853f, 3.96831f, 5.88941f, 4.31002f, 5.5477f);
                pathInstancePath.lineTo(5.54745f, 4.31026f);
                pathInstancePath.cubicTo(5.88916f, 3.96855f, 6.58828f, 4.11365f, 7.10898f, 4.63435f);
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
