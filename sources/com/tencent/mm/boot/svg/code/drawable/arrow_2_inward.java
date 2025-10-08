package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class arrow_2_inward extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(9.80029f, 13.2017f);
        pathInstancePath.cubicTo(10.3524f, 13.2019f, 10.8003f, 13.6495f, 10.8003f, 14.2017f);
        pathInstancePath.lineTo(10.8003f, 19.2017f);
        pathInstancePath.lineTo(9.6001f, 19.2017f);
        pathInstancePath.lineTo(9.6001f, 15.2505f);
        pathInstancePath.lineTo(4.1001f, 20.7495f);
        pathInstancePath.lineTo(3.25146f, 19.9019f);
        pathInstancePath.lineTo(8.75146f, 14.4019f);
        pathInstancePath.lineTo(4.80029f, 14.4019f);
        pathInstancePath.lineTo(4.80029f, 13.2017f);
        pathInstancePath.lineTo(9.80029f, 13.2017f);
        pathInstancePath.close();
        pathInstancePath.moveTo(20.7485f, 4.1001f);
        pathInstancePath.lineTo(15.2485f, 9.6001f);
        pathInstancePath.lineTo(19.1997f, 9.6001f);
        pathInstancePath.lineTo(19.1997f, 10.8003f);
        pathInstancePath.lineTo(14.1997f, 10.8003f);
        pathInstancePath.cubicTo(13.6477f, 10.8002f, 13.1999f, 10.3523f, 13.1997f, 9.80029f);
        pathInstancePath.lineTo(13.1997f, 4.80029f);
        pathInstancePath.lineTo(14.3999f, 4.80029f);
        pathInstancePath.lineTo(14.3999f, 8.75146f);
        pathInstancePath.lineTo(19.8999f, 3.25146f);
        pathInstancePath.lineTo(20.7485f, 4.1001f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
