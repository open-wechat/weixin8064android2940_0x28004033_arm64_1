package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_music_finder extends c {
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(12.4332f, 10.167f);
                pathInstancePath.cubicTo(11.5064f, 10.2569f, 10.88f, 11.1572f, 11.1211f, 12.0566f);
                pathInstancePath.lineTo(14.5891f, 24.9895f);
                pathInstancePath.cubicTo(14.7928f, 25.7492f, 14.2406f, 26.4565f, 13.4809f, 26.6601f);
                pathInstancePath.cubicTo(10.2801f, 27.5177f, 8.38059f, 30.8077f, 9.23824f, 34.0085f);
                pathInstancePath.cubicTo(10.0959f, 37.2093f, 13.3859f, 39.1088f, 16.5867f, 38.2512f);
                pathInstancePath.cubicTo(19.7875f, 37.3935f, 21.687f, 34.1035f, 20.8294f, 30.9027f);
                pathInstancePath.lineTo(16.6885f, 15.4489f);
                pathInstancePath.lineTo(19.4766f, 15.0035f);
                pathInstancePath.cubicTo(22.6602f, 14.4948f, 24.7384f, 11.3853f, 23.9907f, 8.24918f);
                pathInstancePath.cubicTo(23.9907f, 8.24918f, 21.5429f, 9.01859f, 19.0145f, 9.414f);
                pathInstancePath.cubicTo(17.3779f, 9.66995f, 14.359f, 9.98007f, 12.4332f, 10.167f);
                pathInstancePath.close();
                pathInstancePath.moveTo(63.4741f, 17.5053f);
                pathInstancePath.cubicTo(63.6471f, 16.5238f, 62.8327f, 15.6496f, 61.8415f, 15.7529f);
                pathInstancePath.lineTo(33.486f, 18.7058f);
                pathInstancePath.cubicTo(32.1537f, 18.8446f, 31.0748f, 19.8498f, 30.8423f, 21.169f);
                pathInstancePath.lineTo(26.4534f, 46.0714f);
                pathInstancePath.cubicTo(26.1897f, 47.5676f, 24.5674f, 48.2273f, 23.0712f, 47.9635f);
                pathInstancePath.cubicTo(18.992f, 47.2443f, 15.1021f, 49.968f, 14.3828f, 54.0472f);
                pathInstancePath.cubicTo(13.6636f, 58.1264f, 16.3873f, 62.0164f, 20.4665f, 62.7356f);
                pathInstancePath.lineTo(20.9549f, 62.8056f);
                pathInstancePath.cubicTo(24.8519f, 63.2348f, 28.4644f, 60.568f, 29.1549f, 56.6519f);
                pathInstancePath.lineTo(33.8065f, 30.2719f);
                pathInstancePath.lineTo(57.0805f, 27.8506f);
                pathInstancePath.lineTo(54.085f, 44.851f);
                pathInstancePath.cubicTo(53.8214f, 46.3472f, 52.1991f, 47.007f, 50.7029f, 46.7432f);
                pathInstancePath.cubicTo(46.6237f, 46.0239f, 42.7338f, 48.7477f, 42.0145f, 52.8269f);
                pathInstancePath.cubicTo(41.2952f, 56.9061f, 44.019f, 60.796f, 48.0982f, 61.5153f);
                pathInstancePath.cubicTo(52.1774f, 62.2346f, 56.0674f, 59.5108f, 56.7866f, 55.4316f);
                pathInstancePath.lineTo(63.4741f, 17.5053f);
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
