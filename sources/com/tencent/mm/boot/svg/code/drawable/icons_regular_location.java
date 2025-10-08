package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_regular_location extends c {
    private final int width = 16;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 16;
        }
        if (i16 == 1) {
            return 24;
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
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(7.5155f, 18.72f);
            pathInstancePath.cubicTo(7.5155f, 18.72f, 2.75f, 14.7063f, 2.75f, 10.7568f);
            pathInstancePath.cubicTo(2.75f, 7.8573f, 5.1005f, 5.5068f, 8.0f, 5.5068f);
            pathInstancePath.cubicTo(10.8995f, 5.5068f, 13.25f, 7.8573f, 13.25f, 10.7568f);
            pathInstancePath.cubicTo(13.25f, 14.7063f, 8.4845f, 18.72f, 8.4845f, 18.72f);
            pathInstancePath.cubicTo(8.2189f, 18.9639f, 7.78308f, 18.9613f, 7.5155f, 18.72f);
            pathInstancePath.close();
            pathInstancePath.moveTo(8.0f, 13.0537f);
            pathInstancePath.cubicTo(9.26853f, 13.0537f, 10.2969f, 12.0253f, 10.2969f, 10.7568f);
            pathInstancePath.cubicTo(10.2969f, 9.48827f, 9.26853f, 8.45992f, 8.0f, 8.45992f);
            pathInstancePath.cubicTo(6.73147f, 8.45992f, 5.70312f, 9.48827f, 5.70312f, 10.7568f);
            pathInstancePath.cubicTo(5.70312f, 12.0253f, 6.73147f, 13.0537f, 8.0f, 13.0537f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
