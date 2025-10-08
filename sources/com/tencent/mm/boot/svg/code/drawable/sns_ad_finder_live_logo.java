package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class sns_ad_finder_live_logo extends c {
    private final int width = 14;
    private final int height = 14;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 14;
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
        paintInstancePaint3.setColor(-436207616);
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(10.2083f, 6.99996f);
        pathInstancePath.cubicTo(10.2083f, 5.22805f, 8.77187f, 3.79163f, 6.99996f, 3.79163f);
        pathInstancePath.cubicTo(5.22805f, 3.79163f, 3.79163f, 5.22805f, 3.79163f, 6.99996f);
        pathInstancePath.cubicTo(3.79163f, 8.77187f, 5.22805f, 10.2083f, 6.99996f, 10.2083f);
        pathInstancePath.cubicTo(8.77187f, 10.2083f, 10.2083f, 8.77187f, 10.2083f, 6.99996f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-436207616);
        paintInstancePaint4.setColor(-436207616);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(12.8333f, 6.99996f);
        pathInstancePath2.cubicTo(12.8333f, 10.2216f, 10.2216f, 12.8333f, 6.99996f, 12.8333f);
        pathInstancePath2.cubicTo(3.7783f, 12.8333f, 1.16663f, 10.2216f, 1.16663f, 6.99996f);
        pathInstancePath2.cubicTo(1.16663f, 3.7783f, 3.7783f, 1.16663f, 6.99996f, 1.16663f);
        pathInstancePath2.cubicTo(10.2216f, 1.16663f, 12.8333f, 3.7783f, 12.8333f, 6.99996f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(11.6666f, 6.99996f);
        pathInstancePath2.cubicTo(11.6666f, 9.57729f, 9.57729f, 11.6666f, 6.99996f, 11.6666f);
        pathInstancePath2.cubicTo(4.42263f, 11.6666f, 2.33329f, 9.57729f, 2.33329f, 6.99996f);
        pathInstancePath2.cubicTo(2.33329f, 4.42263f, 4.42263f, 2.33329f, 6.99996f, 2.33329f);
        pathInstancePath2.cubicTo(9.57729f, 2.33329f, 11.6666f, 4.42263f, 11.6666f, 6.99996f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
