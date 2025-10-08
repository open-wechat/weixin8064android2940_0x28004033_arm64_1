package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_template extends c {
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
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(5.36798f, 6.00164f);
                pathInstancePath.lineTo(15.4361f, 6.0f);
                pathInstancePath.cubicTo(16.3276f, 6.0f, 16.6509f, 6.09283f, 16.9768f, 6.26713f);
                pathInstancePath.cubicTo(17.3028f, 6.44144f, 17.5586f, 6.69723f, 17.7329f, 7.02315f);
                pathInstancePath.cubicTo(17.9072f, 7.34908f, 18.0f, 7.67237f, 18.0f, 8.56389f);
                pathInstancePath.lineTo(18.0f, 18.4361f);
                pathInstancePath.cubicTo(18.0f, 19.3276f, 17.9072f, 19.6509f, 17.7329f, 19.9768f);
                pathInstancePath.cubicTo(17.5586f, 20.3028f, 17.3028f, 20.5586f, 16.9768f, 20.7329f);
                pathInstancePath.cubicTo(16.6509f, 20.9072f, 16.3276f, 21.0f, 15.4361f, 21.0f);
                pathInstancePath.lineTo(5.56389f, 21.0f);
                pathInstancePath.cubicTo(4.67237f, 21.0f, 4.34908f, 20.9072f, 4.02315f, 20.7329f);
                pathInstancePath.cubicTo(3.69723f, 20.5586f, 3.44144f, 20.3028f, 3.26713f, 19.9768f);
                pathInstancePath.cubicTo(3.10623f, 19.676f, 3.01476f, 19.3774f, 3.00164f, 18.632f);
                pathInstancePath.lineTo(3.0f, 8.56389f);
                pathInstancePath.cubicTo(3.0f, 7.67237f, 3.09283f, 7.34908f, 3.26713f, 7.02315f);
                pathInstancePath.cubicTo(3.44144f, 6.69723f, 3.69723f, 6.44144f, 4.02315f, 6.26713f);
                pathInstancePath.cubicTo(4.32401f, 6.10623f, 4.62261f, 6.01476f, 5.36798f, 6.00164f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-16777216);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(20.5089f, 4.44786f);
                pathInstancePath2.lineTo(11.0191f, 1.7267f);
                pathInstancePath2.cubicTo(10.1622f, 1.48097f, 9.82581f, 1.48109f, 9.46446f, 1.5588f);
                pathInstancePath2.cubicTo(9.10312f, 1.63652f, 8.78673f, 1.8119f, 8.52934f, 2.07715f);
                pathInstancePath2.cubicTo(8.50954f, 2.09756f, 8.49021f, 2.11808f, 8.47128f, 2.13897f);
                pathInstancePath2.lineTo(8.36198f, 2.27075f);
                pathInstancePath2.cubicTo(8.18605f, 2.50448f, 8.0369f, 2.82535f, 7.84787f, 3.48456f);
                pathInstancePath2.lineTo(7.52707f, 4.60129f);
                pathInstancePath2.lineTo(15.4361f, 4.6f);
                pathInstancePath2.cubicTo(16.7241f, 4.6f, 17.1715f, 4.78359f, 17.6371f, 5.03259f);
                pathInstancePath2.cubicTo(18.2106f, 5.33931f, 18.6607f, 5.78941f, 18.9674f, 6.36292f);
                pathInstancePath2.cubicTo(19.2164f, 6.82851f, 19.4f, 7.27589f, 19.4f, 8.56389f);
                pathInstancePath2.lineTo(19.4f, 17.5736f);
                pathInstancePath2.cubicTo(19.4465f, 17.4401f, 19.4946f, 17.2868f, 19.5456f, 17.1089f);
                pathInstancePath2.lineTo(22.3192f, 7.43035f);
                pathInstancePath2.cubicTo(22.5121f, 6.71025f, 22.5064f, 6.398f, 22.4347f, 6.06445f);
                pathInstancePath2.cubicTo(22.357f, 5.7031f, 22.1816f, 5.38672f, 21.9164f, 5.12933f);
                pathInstancePath2.lineTo(21.7905f, 5.01561f);
                pathInstancePath2.cubicTo(21.5498f, 4.81546f, 21.2341f, 4.65579f, 20.5089f, 4.44786f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
