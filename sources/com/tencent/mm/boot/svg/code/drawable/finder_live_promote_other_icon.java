package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_promote_other_icon extends c {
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
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(2.0f, 12.0f);
                pathInstancePath.cubicTo(2.0f, 17.5228f, 6.47715f, 22.0f, 12.0f, 22.0f);
                pathInstancePath.cubicTo(17.5228f, 22.0f, 22.0f, 17.5228f, 22.0f, 12.0f);
                pathInstancePath.cubicTo(22.0f, 6.47715f, 17.5228f, 2.0f, 12.0f, 2.0f);
                pathInstancePath.cubicTo(6.47715f, 2.0f, 2.0f, 6.47715f, 2.0f, 12.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.0f, 13.5f);
                pathInstancePath.cubicTo(12.8284f, 13.5f, 13.5f, 12.8284f, 13.5f, 12.0f);
                pathInstancePath.cubicTo(13.5f, 11.1716f, 12.8284f, 10.5f, 12.0f, 10.5f);
                pathInstancePath.cubicTo(11.1716f, 10.5f, 10.5f, 11.1716f, 10.5f, 12.0f);
                pathInstancePath.cubicTo(10.5f, 12.8284f, 11.1716f, 13.5f, 12.0f, 13.5f);
                pathInstancePath.close();
                pathInstancePath.moveTo(18.0f, 12.0f);
                pathInstancePath.cubicTo(18.0f, 12.8284f, 17.3284f, 13.5f, 16.5f, 13.5f);
                pathInstancePath.cubicTo(15.6716f, 13.5f, 15.0f, 12.8284f, 15.0f, 12.0f);
                pathInstancePath.cubicTo(15.0f, 11.1716f, 15.6716f, 10.5f, 16.5f, 10.5f);
                pathInstancePath.cubicTo(17.3284f, 10.5f, 18.0f, 11.1716f, 18.0f, 12.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(7.5f, 13.5f);
                pathInstancePath.cubicTo(8.32843f, 13.5f, 9.0f, 12.8284f, 9.0f, 12.0f);
                pathInstancePath.cubicTo(9.0f, 11.1716f, 8.32843f, 10.5f, 7.5f, 10.5f);
                pathInstancePath.cubicTo(6.67157f, 10.5f, 6.0f, 11.1716f, 6.0f, 12.0f);
                pathInstancePath.cubicTo(6.0f, 12.8284f, 6.67157f, 13.5f, 7.5f, 13.5f);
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
