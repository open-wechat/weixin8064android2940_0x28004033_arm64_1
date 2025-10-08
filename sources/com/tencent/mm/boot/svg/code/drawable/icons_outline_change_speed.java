package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outline_change_speed extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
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
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(36.0f, 6.0f);
                pathInstancePath.cubicTo(52.568542f, 6.0f, 66.0f, 19.431458f, 66.0f, 36.0f);
                pathInstancePath.cubicTo(66.0f, 52.568542f, 52.568542f, 66.0f, 36.0f, 66.0f);
                pathInstancePath.cubicTo(19.431458f, 66.0f, 6.0f, 52.568542f, 6.0f, 36.0f);
                pathInstancePath.cubicTo(6.0f, 19.431458f, 19.431458f, 6.0f, 36.0f, 6.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(36.0f, 10.8f);
                pathInstancePath.cubicTo(22.082424f, 10.8f, 10.8f, 22.082424f, 10.8f, 36.0f);
                pathInstancePath.cubicTo(10.8f, 49.917576f, 22.082424f, 61.2f, 36.0f, 61.2f);
                pathInstancePath.cubicTo(49.917576f, 61.2f, 61.2f, 49.917576f, 61.2f, 36.0f);
                pathInstancePath.cubicTo(61.2f, 22.082424f, 49.917576f, 10.8f, 36.0f, 10.8f);
                pathInstancePath.close();
                pathInstancePath.moveTo(47.39183f, 23.515844f);
                pathInstancePath.cubicTo(47.463448f, 23.661095f, 47.473305f, 23.829126f, 47.419167f, 23.981754f);
                pathInstancePath.lineTo(42.45432f, 37.982044f);
                pathInstancePath.cubicTo(41.60756f, 40.74275f, 39.03819f, 42.75f, 36.0f, 42.75f);
                pathInstancePath.cubicTo(32.27208f, 42.75f, 29.25f, 39.72792f, 29.25f, 36.0f);
                pathInstancePath.cubicTo(29.25f, 33.34366f, 30.784407f, 31.045694f, 33.015236f, 29.944092f);
                pathInstancePath.lineTo(33.008957f, 29.938238f);
                pathInstancePath.lineTo(46.58836f, 23.243027f);
                pathInstancePath.cubicTo(46.885567f, 23.09649f, 47.245296f, 23.218636f, 47.39183f, 23.515844f);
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
