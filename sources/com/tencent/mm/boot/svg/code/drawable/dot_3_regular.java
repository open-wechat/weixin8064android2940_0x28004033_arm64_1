package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class dot_3_regular extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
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
            pathInstancePath.moveTo(6.75f, 12.0f);
            pathInstancePath.cubicTo(6.75f, 12.9664f, 5.96635f, 13.75f, 5.0f, 13.75f);
            pathInstancePath.cubicTo(4.03365f, 13.75f, 3.25f, 12.9664f, 3.25f, 12.0f);
            pathInstancePath.cubicTo(3.25f, 11.0333f, 4.03365f, 10.25f, 5.0f, 10.25f);
            pathInstancePath.cubicTo(5.96635f, 10.25f, 6.75f, 11.0333f, 6.75f, 12.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-16777216);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(12.0f, 10.25f);
            pathInstancePath2.cubicTo(12.9664f, 10.25f, 13.75f, 11.0333f, 13.75f, 12.0f);
            pathInstancePath2.cubicTo(13.75f, 12.9664f, 12.9664f, 13.75f, 12.0f, 13.75f);
            pathInstancePath2.cubicTo(11.0336f, 13.75f, 10.25f, 12.9664f, 10.25f, 12.0f);
            pathInstancePath2.cubicTo(10.25f, 11.0333f, 11.0336f, 10.25f, 12.0f, 10.25f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint5.setColor(-16777216);
            Path pathInstancePath3 = c.instancePath(looper);
            pathInstancePath3.moveTo(20.75f, 12.0f);
            pathInstancePath3.cubicTo(20.75f, 11.0333f, 19.9664f, 10.25f, 19.0f, 10.25f);
            pathInstancePath3.cubicTo(18.0337f, 10.25f, 17.25f, 11.0333f, 17.25f, 12.0f);
            pathInstancePath3.cubicTo(17.25f, 12.9664f, 18.0337f, 13.75f, 19.0f, 13.75f);
            pathInstancePath3.cubicTo(19.9664f, 13.75f, 20.75f, 12.9664f, 20.75f, 12.0f);
            pathInstancePath3.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
            canvas.drawPath(pathInstancePath3, paintInstancePaint5);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
