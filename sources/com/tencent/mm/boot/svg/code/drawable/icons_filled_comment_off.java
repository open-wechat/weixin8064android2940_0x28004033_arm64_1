package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_comment_off extends c {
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
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(0.0f, 0.0f);
                pathInstancePath.lineTo(24.0f, 0.0f);
                pathInstancePath.lineTo(24.0f, 24.0f);
                pathInstancePath.lineTo(0.0f, 24.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.close();
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(17.0f, 12.0f);
                pathInstancePath2.cubicTo(19.761423f, 12.0f, 22.0f, 14.238576f, 22.0f, 17.0f);
                pathInstancePath2.cubicTo(22.0f, 19.761423f, 19.761423f, 22.0f, 17.0f, 22.0f);
                pathInstancePath2.cubicTo(14.238576f, 22.0f, 12.0f, 19.761423f, 12.0f, 17.0f);
                pathInstancePath2.cubicTo(12.0f, 14.238576f, 14.238576f, 12.0f, 17.0f, 12.0f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(20.5f, 4.0f);
                pathInstancePath2.cubicTo(21.328426f, 4.0f, 22.0f, 4.6715727f, 22.0f, 5.5f);
                pathInstancePath2.lineTo(22.001322f, 12.848017f);
                pathInstancePath2.cubicTo(20.809025f, 11.413408f, 19.01118f, 10.5f, 17.0f, 10.5f);
                pathInstancePath2.cubicTo(13.41015f, 10.5f, 10.5f, 13.41015f, 10.5f, 17.0f);
                pathInstancePath2.cubicTo(10.5f, 17.749784f, 10.62695f, 18.469917f, 10.860529f, 19.140076f);
                pathInstancePath2.lineTo(8.707107f, 21.292892f);
                pathInstancePath2.cubicTo(8.316583f, 21.683418f, 7.6834173f, 21.683418f, 7.2928934f, 21.292892f);
                pathInstancePath2.cubicTo(7.1053567f, 21.105356f, 7.0f, 20.851004f, 7.0f, 20.585787f);
                pathInstancePath2.lineTo(7.0f, 19.0f);
                pathInstancePath2.lineTo(3.5f, 19.0f);
                pathInstancePath2.cubicTo(2.671573f, 19.0f, 2.0f, 18.328426f, 2.0f, 17.5f);
                pathInstancePath2.lineTo(2.0f, 5.5f);
                pathInstancePath2.cubicTo(2.0f, 4.6715727f, 2.671573f, 4.0f, 3.5f, 4.0f);
                pathInstancePath2.lineTo(20.5f, 4.0f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(14.051692f, 15.113071f);
                pathInstancePath2.cubicTo(13.702494f, 15.657558f, 13.5f, 16.305132f, 13.5f, 17.0f);
                pathInstancePath2.cubicTo(13.5f, 18.932997f, 15.067003f, 20.5f, 17.0f, 20.5f);
                pathInstancePath2.cubicTo(17.694868f, 20.5f, 18.342442f, 20.297506f, 18.886929f, 19.948309f);
                pathInstancePath2.lineTo(14.051692f, 15.113071f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(17.0f, 13.5f);
                pathInstancePath2.cubicTo(16.305132f, 13.5f, 15.657558f, 13.702494f, 15.113071f, 14.051692f);
                pathInstancePath2.lineTo(19.948309f, 18.886929f);
                pathInstancePath2.cubicTo(20.297506f, 18.342442f, 20.5f, 17.694868f, 20.5f, 17.0f);
                pathInstancePath2.cubicTo(20.5f, 15.067003f, 18.932997f, 13.5f, 17.0f, 13.5f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
