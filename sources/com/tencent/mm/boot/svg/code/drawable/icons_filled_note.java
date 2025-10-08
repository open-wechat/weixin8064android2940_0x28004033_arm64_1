package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_note extends c {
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
                paintInstancePaint3.setColor(-15432210);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(20.199f, 6.40021f);
                pathInstancePath.lineTo(11.9999f, 11.134f);
                pathInstancePath.lineTo(3.80078f, 6.4002f);
                pathInstancePath.cubicTo(3.82129f, 6.38682f, 3.842f, 6.37414f, 3.86288f, 6.36221f);
                pathInstancePath.lineTo(11.137f, 2.20425f);
                pathInstancePath.cubicTo(11.6136f, 1.93182f, 12.3866f, 1.93202f, 12.8629f, 2.20425f);
                pathInstancePath.lineTo(20.137f, 6.36221f);
                pathInstancePath.cubicTo(20.1578f, 6.37414f, 20.1785f, 6.38682f, 20.199f, 6.40021f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-372399);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(20.9896f, 7.67578f);
                pathInstancePath2.cubicTo(20.9965f, 7.72894f, 21.0f, 7.78138f, 21.0f, 7.83264f);
                pathInstancePath2.lineTo(21.0f, 16.1672f);
                pathInstancePath2.cubicTo(21.0f, 16.7069f, 20.6133f, 17.3655f, 20.137f, 17.6377f);
                pathInstancePath2.lineTo(12.863f, 21.7957f);
                pathInstancePath2.cubicTo(12.8269f, 21.8163f, 12.7892f, 21.8353f, 12.75f, 21.8528f);
                pathInstancePath2.lineTo(12.75f, 12.4329f);
                pathInstancePath2.lineTo(20.9896f, 7.67578f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint5.setColor(-15616);
                Path pathInstancePath3 = c.instancePath(looper);
                pathInstancePath3.moveTo(11.25f, 21.8529f);
                pathInstancePath3.cubicTo(11.2108f, 21.8354f, 11.1731f, 21.8163f, 11.137f, 21.7957f);
                pathInstancePath3.lineTo(3.86296f, 17.6378f);
                pathInstancePath3.cubicTo(3.38636f, 17.3654f, 3.0f, 16.7024f, 3.0f, 16.1673f);
                pathInstancePath3.lineTo(3.0f, 7.83271f);
                pathInstancePath3.cubicTo(3.0f, 7.78133f, 3.0035f, 7.72888f, 3.01026f, 7.67578f);
                pathInstancePath3.lineTo(11.25f, 12.433f);
                pathInstancePath3.lineTo(11.25f, 21.8529f);
                pathInstancePath3.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
                canvas.drawPath(pathInstancePath3, paintInstancePaint5);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
