package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class biz_finder_play_icon extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(9.524097f, 4.9379063f);
        pathInstancePath.lineTo(19.616055f, 11.148342f);
        pathInstancePath.cubicTo(20.086412f, 11.437793f, 20.233067f, 12.05374f, 19.943617f, 12.524097f);
        pathInstancePath.cubicTo(19.861572f, 12.657418f, 19.749376f, 12.769615f, 19.616055f, 12.851658f);
        pathInstancePath.lineTo(9.524097f, 19.062094f);
        pathInstancePath.cubicTo(9.05374f, 19.351545f, 8.437793f, 19.204891f, 8.148342f, 18.734533f);
        pathInstancePath.cubicTo(8.0513525f, 18.576925f, 8.0f, 18.395494f, 8.0f, 18.210436f);
        pathInstancePath.lineTo(8.0f, 5.7895646f);
        pathInstancePath.cubicTo(8.0f, 5.23728f, 8.447715f, 4.7895646f, 9.0f, 4.7895646f);
        pathInstancePath.cubicTo(9.18506f, 4.7895646f, 9.366489f, 4.8409166f, 9.524097f, 4.9379063f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-1);
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint5, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(9.524097f, 4.9379063f);
        pathInstancePath2.lineTo(19.616055f, 11.148342f);
        pathInstancePath2.cubicTo(20.086412f, 11.437793f, 20.233067f, 12.05374f, 19.943617f, 12.524097f);
        pathInstancePath2.cubicTo(19.861572f, 12.657418f, 19.749376f, 12.769615f, 19.616055f, 12.851658f);
        pathInstancePath2.lineTo(9.524097f, 19.062094f);
        pathInstancePath2.cubicTo(9.05374f, 19.351545f, 8.437793f, 19.204891f, 8.148342f, 18.734533f);
        pathInstancePath2.cubicTo(8.0513525f, 18.576925f, 8.0f, 18.395494f, 8.0f, 18.210436f);
        pathInstancePath2.lineTo(8.0f, 5.7895646f);
        pathInstancePath2.cubicTo(8.0f, 5.23728f, 8.447715f, 4.7895646f, 9.0f, 4.7895646f);
        pathInstancePath2.cubicTo(9.18506f, 4.7895646f, 9.366489f, 4.8409166f, 9.524097f, 4.9379063f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
