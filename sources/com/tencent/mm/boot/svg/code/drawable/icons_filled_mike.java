package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_mike extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
            c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(38.25f, 56.88088f);
            pathInstancePath.lineTo(38.25f, 66.0f);
            pathInstancePath.lineTo(33.75f, 66.0f);
            pathInstancePath.lineTo(33.75f, 56.88088f);
            pathInstancePath.cubicTo(23.210026f, 55.75819f, 15.0f, 46.83787f, 15.0f, 36.0f);
            pathInstancePath.lineTo(15.0f, 30.0f);
            pathInstancePath.lineTo(19.5f, 30.0f);
            pathInstancePath.lineTo(19.5f, 36.0f);
            pathInstancePath.cubicTo(19.5f, 45.112698f, 26.887302f, 52.5f, 36.0f, 52.5f);
            pathInstancePath.cubicTo(45.112698f, 52.5f, 52.5f, 45.112698f, 52.5f, 36.0f);
            pathInstancePath.lineTo(52.5f, 30.0f);
            pathInstancePath.lineTo(57.0f, 30.0f);
            pathInstancePath.lineTo(57.0f, 36.0f);
            pathInstancePath.cubicTo(57.0f, 46.83787f, 48.789974f, 55.75819f, 38.25f, 56.88088f);
            pathInstancePath.close();
            pathInstancePath.moveTo(24.0f, 18.0f);
            pathInstancePath.cubicTo(24.0f, 11.372583f, 29.372583f, 6.0f, 36.0f, 6.0f);
            pathInstancePath.cubicTo(42.62742f, 6.0f, 48.0f, 11.372583f, 48.0f, 18.0f);
            pathInstancePath.lineTo(48.0f, 36.0f);
            pathInstancePath.cubicTo(48.0f, 42.62742f, 42.62742f, 48.0f, 36.0f, 48.0f);
            pathInstancePath.cubicTo(29.372583f, 48.0f, 24.0f, 42.62742f, 24.0f, 36.0f);
            pathInstancePath.lineTo(24.0f, 18.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
