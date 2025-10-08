package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_left_down_arrow extends c {
    private final int width = 16;
    private final int height = 17;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 16;
        }
        if (i16 == 1) {
            return 17;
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
            paintInstancePaint3.setColor(-436207616);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(4.61934f, 13.168f);
            pathInstancePath.lineTo(11.286f, 13.168f);
            pathInstancePath.lineTo(11.286f, 11.8346f);
            pathInstancePath.lineTo(5.5623f, 11.8346f);
            pathInstancePath.lineTo(12.6667f, 4.73021f);
            pathInstancePath.lineTo(11.7239f, 3.78741f);
            pathInstancePath.lineTo(4.61934f, 10.892f);
            pathInstancePath.lineTo(4.61934f, 5.16797f);
            pathInstancePath.lineTo(3.28601f, 5.16797f);
            pathInstancePath.lineTo(3.28601f, 11.8346f);
            pathInstancePath.lineTo(3.28601f, 13.168f);
            pathInstancePath.lineTo(4.61934f, 13.168f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
