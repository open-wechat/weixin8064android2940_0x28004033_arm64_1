package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class bullet_screen_on_filled extends c {
    private final int width = 72;
    private final int height = 73;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 72;
        }
        if (i16 == 1) {
            return 73;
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
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(32.31f, 9.02557f);
        pathInstancePath.lineTo(37.3367f, 18.1649f);
        pathInstancePath.lineTo(40.3879f, 18.1649f);
        pathInstancePath.lineTo(45.4146f, 9.02557f);
        pathInstancePath.lineTo(50.6719f, 11.9171f);
        pathInstancePath.lineTo(47.2356f, 18.1649f);
        pathInstancePath.lineTo(49.5706f, 18.1649f);
        pathInstancePath.cubicTo(51.9916f, 18.1649f, 53.9542f, 20.1276f, 53.9542f, 22.5486f);
        pathInstancePath.lineTo(53.9542f, 36.5114f);
        pathInstancePath.cubicTo(50.1582f, 37.5561f, 46.8908f, 39.8766f, 44.642f, 42.9828f);
        pathInstancePath.lineTo(41.8594f, 42.9828f);
        pathInstancePath.lineTo(41.8594f, 46.3917f);
        pathInstancePath.lineTo(42.726f, 46.3917f);
        pathInstancePath.cubicTo(41.8734f, 48.4247f, 41.4023f, 50.6573f, 41.4023f, 53.0f);
        pathInstancePath.cubicTo(41.4023f, 54.3573f, 41.5605f, 55.6777f, 41.8594f, 56.9438f);
        pathInstancePath.lineTo(41.8594f, 60.1424f);
        pathInstancePath.lineTo(35.8594f, 60.1446f);
        pathInstancePath.lineTo(35.8594f, 52.3917f);
        pathInstancePath.lineTo(24.0703f, 52.3917f);
        pathInstancePath.lineTo(24.0703f, 46.3917f);
        pathInstancePath.lineTo(35.8594f, 46.3917f);
        pathInstancePath.lineTo(35.8594f, 42.9828f);
        pathInstancePath.lineTo(28.1434f, 42.9828f);
        pathInstancePath.cubicTo(25.7224f, 42.9828f, 23.7598f, 41.0202f, 23.7598f, 38.5992f);
        pathInstancePath.lineTo(23.7598f, 22.5486f);
        pathInstancePath.cubicTo(23.7598f, 20.1275f, 25.7224f, 18.1649f, 28.1434f, 18.1649f);
        pathInstancePath.lineTo(30.489f, 18.1649f);
        pathInstancePath.lineTo(27.0527f, 11.9171f);
        pathInstancePath.lineTo(32.31f, 9.02557f);
        pathInstancePath.close();
        pathInstancePath.moveTo(41.8594f, 36.9828f);
        pathInstancePath.lineTo(47.9542f, 36.9828f);
        pathInstancePath.lineTo(47.9542f, 33.5738f);
        pathInstancePath.lineTo(41.8594f, 33.5738f);
        pathInstancePath.lineTo(41.8594f, 36.9828f);
        pathInstancePath.close();
        pathInstancePath.moveTo(35.8594f, 33.5738f);
        pathInstancePath.lineTo(35.8594f, 36.9828f);
        pathInstancePath.lineTo(29.7598f, 36.9828f);
        pathInstancePath.lineTo(29.7598f, 33.5738f);
        pathInstancePath.lineTo(35.8594f, 33.5738f);
        pathInstancePath.close();
        pathInstancePath.moveTo(41.8594f, 27.5738f);
        pathInstancePath.lineTo(47.9542f, 27.5738f);
        pathInstancePath.lineTo(47.9542f, 24.1649f);
        pathInstancePath.lineTo(41.8594f, 24.1649f);
        pathInstancePath.lineTo(41.8594f, 27.5738f);
        pathInstancePath.close();
        pathInstancePath.moveTo(35.8594f, 24.1649f);
        pathInstancePath.lineTo(35.8594f, 27.5738f);
        pathInstancePath.lineTo(29.7598f, 27.5738f);
        pathInstancePath.lineTo(29.7598f, 24.1649f);
        pathInstancePath.lineTo(35.8594f, 24.1649f);
        pathInstancePath.close();
        pathInstancePath.moveTo(6.59926f, 19.9751f);
        pathInstancePath.lineTo(6.59926f, 13.9751f);
        pathInstancePath.lineTo(15.7215f, 13.9751f);
        pathInstancePath.cubicTo(18.9101f, 13.9751f, 21.4865f, 16.5606f, 21.4865f, 19.7424f);
        pathInstancePath.lineTo(21.4865f, 26.1893f);
        pathInstancePath.cubicTo(21.4865f, 29.3745f, 18.9043f, 31.9566f, 15.7191f, 31.9566f);
        pathInstancePath.lineTo(11.209f, 31.9566f);
        pathInstancePath.lineTo(11.209f, 36.9827f);
        pathInstancePath.lineTo(15.7191f, 36.9827f);
        pathInstancePath.cubicTo(18.9043f, 36.9827f, 21.4865f, 39.5649f, 21.4865f, 42.7501f);
        pathInstancePath.lineTo(21.4865f, 49.1545f);
        pathInstancePath.cubicTo(21.4865f, 55.3964f, 16.4264f, 60.4565f, 10.1844f, 60.4565f);
        pathInstancePath.lineTo(6.59926f, 60.4565f);
        pathInstancePath.lineTo(6.59926f, 54.4565f);
        pathInstancePath.lineTo(10.1844f, 54.4565f);
        pathInstancePath.cubicTo(13.1127f, 54.4565f, 15.4865f, 52.0827f, 15.4865f, 49.1545f);
        pathInstancePath.lineTo(15.4865f, 42.9827f);
        pathInstancePath.lineTo(10.9763f, 42.9827f);
        pathInstancePath.cubicTo(7.79111f, 42.9827f, 5.20898f, 40.4006f, 5.20898f, 37.2154f);
        pathInstancePath.lineTo(5.20898f, 31.7239f);
        pathInstancePath.cubicTo(5.20898f, 28.5387f, 7.79111f, 25.9566f, 10.9763f, 25.9566f);
        pathInstancePath.lineTo(15.4865f, 25.9566f);
        pathInstancePath.lineTo(15.4865f, 19.9751f);
        pathInstancePath.lineTo(6.59926f, 19.9751f);
        pathInstancePath.close();
        pathInstancePath.moveTo(72.0f, 53.0f);
        pathInstancePath.cubicTo(72.0f, 60.4558f, 65.9558f, 66.5f, 58.5f, 66.5f);
        pathInstancePath.cubicTo(51.0442f, 66.5f, 45.0f, 60.4558f, 45.0f, 53.0f);
        pathInstancePath.cubicTo(45.0f, 45.5442f, 51.0442f, 39.5f, 58.5f, 39.5f);
        pathInstancePath.cubicTo(65.9558f, 39.5f, 72.0f, 45.5442f, 72.0f, 53.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(68.2359f, 48.2847f);
        pathInstancePath.lineTo(68.2377f, 48.2827f);
        pathInstancePath.lineTo(65.584f, 45.8501f);
        pathInstancePath.lineTo(65.5821f, 45.8521f);
        pathInstancePath.lineTo(65.2482f, 45.5461f);
        pathInstancePath.lineTo(56.0851f, 55.5422f);
        pathInstancePath.lineTo(51.8034f, 50.5468f);
        pathInstancePath.lineTo(48.3867f, 53.4754f);
        pathInstancePath.lineTo(54.1182f, 60.1621f);
        pathInstancePath.cubicTo(55.104f, 61.3122f, 56.8735f, 61.3416f, 57.8971f, 60.225f);
        pathInstancePath.lineTo(68.5654f, 48.5868f);
        pathInstancePath.lineTo(68.2359f, 48.2847f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
