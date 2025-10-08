package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_music2 extends c {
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(11.5f, 4.276247f);
                pathInstancePath.cubicTo(11.5f, 4.1579003f, 11.582233f, 4.05876f, 11.6926775f, 4.03285f);
                pathInstancePath.lineTo(11.762453f, 4.0265574f);
                pathInstancePath.lineTo(11.762453f, 4.0265574f);
                pathInstancePath.lineTo(16.274876f, 4.4774876f);
                pathInstancePath.cubicTo(16.402676f, 4.4902678f, 16.5f, 4.597809f, 16.5f, 4.726247f);
                pathInstancePath.lineTo(16.5f, 7.223753f);
                pathInstancePath.cubicTo(16.5f, 7.3420997f, 16.417767f, 7.44124f, 16.307323f, 7.46715f);
                pathInstancePath.lineTo(16.237547f, 7.4734426f);
                pathInstancePath.lineTo(16.237547f, 7.4734426f);
                pathInstancePath.lineTo(13.5f, 7.199247f);
                pathInstancePath.lineTo(13.5f, 17.0f);
                pathInstancePath.cubicTo(13.5f, 18.597681f, 12.25108f, 19.903662f, 10.676272f, 19.994907f);
                pathInstancePath.lineTo(10.5f, 20.0f);
                pathInstancePath.cubicTo(8.843145f, 20.0f, 7.5f, 18.656855f, 7.5f, 17.0f);
                pathInstancePath.cubicTo(7.5f, 15.343145f, 8.843145f, 14.0f, 10.5f, 14.0f);
                pathInstancePath.cubicTo(10.850972f, 14.0f, 11.187867f, 14.060269f, 11.5009f, 14.171024f);
                pathInstancePath.lineTo(11.5f, 4.276247f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
