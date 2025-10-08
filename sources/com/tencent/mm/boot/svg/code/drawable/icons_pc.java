package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_pc extends c {
    private final int width = 64;
    private final int height = 64;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 64;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(8.5f, 15.733299f);
        pathInstancePath.cubicTo(8.5f, 14.683958f, 9.350658f, 13.8333f, 10.4f, 13.8333f);
        pathInstancePath.lineTo(53.6f, 13.8333f);
        pathInstancePath.cubicTo(54.649338f, 13.8333f, 55.5f, 14.683958f, 55.5f, 15.733299f);
        pathInstancePath.lineTo(55.5f, 46.933296f);
        pathInstancePath.cubicTo(55.5f, 47.982635f, 54.649338f, 48.833298f, 53.6f, 48.833298f);
        pathInstancePath.lineTo(10.4f, 48.833298f);
        pathInstancePath.cubicTo(9.350658f, 48.833298f, 8.5f, 47.982635f, 8.5f, 46.933296f);
        pathInstancePath.lineTo(8.5f, 15.733299f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-436207616);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(23.4f, 52.4532f);
        pathInstancePath2.cubicTo(22.8477f, 52.4532f, 22.4f, 52.9009f, 22.4f, 53.4532f);
        pathInstancePath2.lineTo(22.4f, 53.5001f);
        pathInstancePath2.lineTo(41.6f, 53.5001f);
        pathInstancePath2.lineTo(41.6f, 53.4532f);
        pathInstancePath2.cubicTo(41.6f, 52.9009f, 41.1523f, 52.4532f, 40.6f, 52.4532f);
        pathInstancePath2.lineTo(23.4f, 52.4532f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
