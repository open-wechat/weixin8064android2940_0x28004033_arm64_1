package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_time_limit extends c {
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(12.0f, 3.25f);
                pathInstancePath.cubicTo(7.16751f, 3.25f, 3.25f, 7.16751f, 3.25f, 12.0f);
                pathInstancePath.cubicTo(3.25f, 16.8325f, 7.16751f, 20.75f, 12.0f, 20.75f);
                pathInstancePath.cubicTo(14.3163f, 20.75f, 16.4209f, 19.851f, 17.9867f, 18.3814f);
                pathInstancePath.cubicTo(18.2041f, 18.1773f, 18.4111f, 17.9623f, 18.6068f, 17.7372f);
                pathInstancePath.lineTo(19.7389f, 18.7212f);
                pathInstancePath.cubicTo(19.5099f, 18.9847f, 19.2677f, 19.2363f, 19.0133f, 19.4751f);
                pathInstancePath.cubicTo(17.1804f, 21.1953f, 14.7126f, 22.25f, 12.0f, 22.25f);
                pathInstancePath.cubicTo(6.33908f, 22.25f, 1.75f, 17.6609f, 1.75f, 12.0f);
                pathInstancePath.cubicTo(1.75f, 6.33908f, 6.33908f, 1.75f, 12.0f, 1.75f);
                pathInstancePath.cubicTo(12.3386f, 1.75f, 12.6736f, 1.76644f, 13.0042f, 1.79862f);
                pathInstancePath.lineTo(12.8589f, 3.29156f);
                pathInstancePath.cubicTo(12.5765f, 3.26408f, 12.29f, 3.25f, 12.0f, 3.25f);
                pathInstancePath.close();
                pathInstancePath.moveTo(16.1249f, 4.2812f);
                pathInstancePath.cubicTo(15.624f, 4.0129f, 15.0941f, 3.79204f, 14.5412f, 3.62451f);
                pathInstancePath.lineTo(14.9761f, 2.18895f);
                pathInstancePath.cubicTo(15.6248f, 2.38547f, 16.2461f, 2.64449f, 16.8332f, 2.95892f);
                pathInstancePath.lineTo(16.1249f, 4.2812f);
                pathInstancePath.close();
                pathInstancePath.moveTo(18.7644f, 6.44929f);
                pathInstancePath.cubicTo(18.4004f, 6.00627f, 17.9937f, 5.5996f, 17.5507f, 5.23561f);
                pathInstancePath.lineTo(18.503f, 4.07663f);
                pathInstancePath.cubicTo(19.0215f, 4.50264f, 19.4974f, 4.97855f, 19.9234f, 5.49705f);
                pathInstancePath.lineTo(18.7644f, 6.44929f);
                pathInstancePath.close();
                pathInstancePath.moveTo(20.3755f, 9.45883f);
                pathInstancePath.cubicTo(20.208f, 8.90586f, 19.9871f, 8.37596f, 19.7188f, 7.87505f);
                pathInstancePath.lineTo(21.0411f, 7.16682f);
                pathInstancePath.cubicTo(21.3555f, 7.75386f, 21.6145f, 8.37524f, 21.8111f, 9.02389f);
                pathInstancePath.lineTo(20.3755f, 9.45883f);
                pathInstancePath.close();
                pathInstancePath.moveTo(20.75f, 12.0f);
                pathInstancePath.cubicTo(20.75f, 11.71f, 20.7359f, 11.4235f, 20.7084f, 11.1411f);
                pathInstancePath.lineTo(22.2014f, 10.9958f);
                pathInstancePath.cubicTo(22.2336f, 11.3264f, 22.25f, 11.6614f, 22.25f, 12.0f);
                pathInstancePath.cubicTo(22.25f, 12.3524f, 22.2322f, 12.701f, 22.1974f, 13.0447f);
                pathInstancePath.lineTo(20.705f, 12.8935f);
                pathInstancePath.cubicTo(20.7347f, 12.5999f, 20.75f, 12.3019f, 20.75f, 12.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(19.635f, 16.2777f);
                pathInstancePath.cubicTo(19.9246f, 15.762f, 20.1634f, 15.2142f, 20.3446f, 14.6409f);
                pathInstancePath.lineTo(21.7748f, 15.0931f);
                pathInstancePath.cubicTo(21.5622f, 15.7656f, 21.2822f, 16.4079f, 20.9429f, 17.0122f);
                pathInstancePath.lineTo(19.635f, 16.2777f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.75f, 6.0f);
                pathInstancePath.lineTo(11.25f, 6.0f);
                pathInstancePath.lineTo(11.25f, 12.3107f);
                pathInstancePath.lineTo(15.4697f, 16.5303f);
                pathInstancePath.lineTo(16.5303f, 15.4697f);
                pathInstancePath.lineTo(12.75f, 11.6893f);
                pathInstancePath.lineTo(12.75f, 6.0f);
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
