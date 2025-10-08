package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_do_fav extends c {
    private final int width = 20;
    private final int height = 20;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 20;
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
                paintInstancePaint3.setColor(-1);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(9.99976f, 13.8453f);
                pathInstancePath.lineTo(14.2035f, 16.0553f);
                pathInstancePath.lineTo(13.4007f, 11.3744f);
                pathInstancePath.lineTo(16.8016f, 8.05929f);
                pathInstancePath.lineTo(12.1016f, 7.37634f);
                pathInstancePath.lineTo(9.99976f, 3.11746f);
                pathInstancePath.lineTo(7.89788f, 7.37634f);
                pathInstancePath.lineTo(3.19792f, 8.05929f);
                pathInstancePath.lineTo(6.59884f, 11.3744f);
                pathInstancePath.lineTo(5.79599f, 16.0553f);
                pathInstancePath.lineTo(9.99976f, 13.8453f);
                pathInstancePath.close();
                pathInstancePath.moveTo(5.25574f, 11.8108f);
                pathInstancePath.lineTo(4.44648f, 16.5291f);
                pathInstancePath.cubicTo(4.32379f, 17.2445f, 5.10452f, 17.8311f, 5.7624f, 17.4852f);
                pathInstancePath.lineTo(9.99976f, 15.2575f);
                pathInstancePath.lineTo(14.2371f, 17.4852f);
                pathInstancePath.cubicTo(14.8795f, 17.8229f, 15.6787f, 17.2617f, 15.553f, 16.5291f);
                pathInstancePath.lineTo(14.7438f, 11.8108f);
                pathInstancePath.lineTo(18.1719f, 8.46919f);
                pathInstancePath.cubicTo(18.6916f, 7.9626f, 18.4048f, 7.02912f, 17.6692f, 6.92224f);
                pathInstancePath.lineTo(12.9317f, 6.23383f);
                pathInstancePath.lineTo(10.813f, 1.94091f);
                pathInstancePath.cubicTo(10.4918f, 1.29009f, 9.51542f, 1.27441f, 9.18648f, 1.94091f);
                pathInstancePath.lineTo(7.06779f, 6.23383f);
                pathInstancePath.lineTo(2.33028f, 6.92224f);
                pathInstancePath.cubicTo(1.61205f, 7.0266f, 1.2954f, 7.95039f, 1.82764f, 8.46919f);
                pathInstancePath.lineTo(5.25574f, 11.8108f);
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
