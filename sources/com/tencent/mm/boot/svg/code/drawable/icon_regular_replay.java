package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_regular_replay extends c {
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
        pathInstancePath.moveTo(21.4999f, 6.625f);
        pathInstancePath.cubicTo(21.4999f, 5.24429f, 20.3806f, 4.125f, 18.9999f, 4.125f);
        pathInstancePath.lineTo(4.99988f, 4.125f);
        pathInstancePath.cubicTo(3.61917f, 4.125f, 2.49988f, 5.24429f, 2.49988f, 6.625f);
        pathInstancePath.lineTo(2.49988f, 17.375f);
        pathInstancePath.cubicTo(2.49988f, 18.7557f, 3.61917f, 19.875f, 4.99988f, 19.875f);
        pathInstancePath.lineTo(18.9999f, 19.875f);
        pathInstancePath.cubicTo(20.3806f, 19.875f, 21.4999f, 18.7557f, 21.4999f, 17.375f);
        pathInstancePath.lineTo(21.4999f, 6.625f);
        pathInstancePath.close();
        pathInstancePath.moveTo(4.99988f, 5.325f);
        pathInstancePath.lineTo(18.9999f, 5.325f);
        pathInstancePath.lineTo(19.1328f, 5.33171f);
        pathInstancePath.cubicTo(19.7883f, 5.39828f, 20.2999f, 5.9519f, 20.2999f, 6.625f);
        pathInstancePath.lineTo(20.2999f, 17.375f);
        pathInstancePath.lineTo(20.2932f, 17.5079f);
        pathInstancePath.cubicTo(20.2266f, 18.1634f, 19.673f, 18.675f, 18.9999f, 18.675f);
        pathInstancePath.lineTo(4.99988f, 18.675f);
        pathInstancePath.lineTo(4.86696f, 18.6683f);
        pathInstancePath.cubicTo(4.21143f, 18.6017f, 3.69988f, 18.0481f, 3.69988f, 17.375f);
        pathInstancePath.lineTo(3.69988f, 6.625f);
        pathInstancePath.lineTo(3.70659f, 6.49208f);
        pathInstancePath.cubicTo(3.77316f, 5.83655f, 4.32678f, 5.325f, 4.99988f, 5.325f);
        pathInstancePath.close();
        pathInstancePath.moveTo(7.35012f, 11.25f);
        pathInstancePath.cubicTo(7.01875f, 11.25f, 6.75012f, 11.5186f, 6.75012f, 11.85f);
        pathInstancePath.cubicTo(6.75012f, 12.1814f, 7.01875f, 12.45f, 7.35012f, 12.45f);
        pathInstancePath.lineTo(16.6501f, 12.45f);
        pathInstancePath.cubicTo(16.9815f, 12.45f, 17.2501f, 12.1814f, 17.2501f, 11.85f);
        pathInstancePath.cubicTo(17.2501f, 11.5186f, 16.9815f, 11.25f, 16.6501f, 11.25f);
        pathInstancePath.lineTo(7.35012f, 11.25f);
        pathInstancePath.close();
        pathInstancePath.moveTo(15.0001f, 8.85f);
        pathInstancePath.cubicTo(15.0001f, 8.51863f, 15.2688f, 8.25f, 15.6001f, 8.25f);
        pathInstancePath.lineTo(16.6501f, 8.25f);
        pathInstancePath.cubicTo(16.9815f, 8.25f, 17.2501f, 8.51863f, 17.2501f, 8.85f);
        pathInstancePath.cubicTo(17.2501f, 9.18137f, 16.9815f, 9.45f, 16.6501f, 9.45f);
        pathInstancePath.lineTo(15.6001f, 9.45f);
        pathInstancePath.cubicTo(15.2688f, 9.45f, 15.0001f, 9.18137f, 15.0001f, 8.85f);
        pathInstancePath.close();
        pathInstancePath.moveTo(6.60012f, 8.25f);
        pathInstancePath.cubicTo(6.26875f, 8.25f, 6.00012f, 8.51863f, 6.00012f, 8.85f);
        pathInstancePath.cubicTo(6.00012f, 9.18137f, 6.26875f, 9.45f, 6.60012f, 9.45f);
        pathInstancePath.lineTo(12.9001f, 9.45f);
        pathInstancePath.cubicTo(13.2315f, 9.45f, 13.5001f, 9.18137f, 13.5001f, 8.85f);
        pathInstancePath.cubicTo(13.5001f, 8.51863f, 13.2315f, 8.25f, 12.9001f, 8.25f);
        pathInstancePath.lineTo(6.60012f, 8.25f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
