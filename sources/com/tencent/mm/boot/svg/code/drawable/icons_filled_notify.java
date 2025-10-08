package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_notify extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        paintInstancePaint3.setColor(-15616);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(45.0f, 11.412743f);
        pathInstancePath.cubicTo(46.656853f, 11.412743f, 48.0f, 12.755889f, 48.0f, 14.412743f);
        pathInstancePath.lineTo(48.0f, 14.412743f);
        pathInstancePath.lineTo(48.0f, 57.587257f);
        pathInstancePath.cubicTo(48.0f, 58.149517f, 47.84199f, 58.70046f, 47.543995f, 59.177254f);
        pathInstancePath.cubicTo(46.665863f, 60.582264f, 44.815014f, 61.009384f, 43.410004f, 60.131252f);
        pathInstancePath.lineTo(43.410004f, 60.131252f);
        pathInstancePath.lineTo(24.0f, 48.0f);
        pathInstancePath.lineTo(18.0f, 48.0f);
        pathInstancePath.cubicTo(11.372583f, 48.0f, 6.0f, 42.62742f, 6.0f, 36.0f);
        pathInstancePath.cubicTo(6.0f, 29.372583f, 11.372583f, 24.0f, 18.0f, 24.0f);
        pathInstancePath.lineTo(18.0f, 24.0f);
        pathInstancePath.lineTo(24.0f, 24.0f);
        pathInstancePath.lineTo(43.410004f, 11.868748f);
        pathInstancePath.cubicTo(43.8868f, 11.570751f, 44.43774f, 11.412743f, 45.0f, 11.412743f);
        pathInstancePath.close();
        pathInstancePath.moveTo(55.328876f, 45.316196f);
        pathInstancePath.lineTo(67.34059f, 51.316196f);
        pathInstancePath.lineTo(64.65941f, 56.683804f);
        pathInstancePath.lineTo(52.647686f, 50.683804f);
        pathInstancePath.lineTo(55.328876f, 45.316196f);
        pathInstancePath.close();
        pathInstancePath.moveTo(66.0f, 33.0f);
        pathInstancePath.lineTo(66.0f, 39.0f);
        pathInstancePath.lineTo(53.98828f, 39.0f);
        pathInstancePath.lineTo(53.98828f, 33.0f);
        pathInstancePath.lineTo(66.0f, 33.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(64.65941f, 15.316195f);
        pathInstancePath.lineTo(67.34059f, 20.683805f);
        pathInstancePath.lineTo(55.328876f, 26.683805f);
        pathInstancePath.lineTo(52.647686f, 21.316195f);
        pathInstancePath.lineTo(64.65941f, 15.316195f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.0f, 0.0f);
        pathInstancePath2.lineTo(72.0f, 0.0f);
        pathInstancePath2.lineTo(72.0f, 72.0f);
        pathInstancePath2.lineTo(0.0f, 72.0f);
        pathInstancePath2.lineTo(0.0f, 0.0f);
        pathInstancePath2.close();
        c.done(looper);
        return 0;
    }
}
