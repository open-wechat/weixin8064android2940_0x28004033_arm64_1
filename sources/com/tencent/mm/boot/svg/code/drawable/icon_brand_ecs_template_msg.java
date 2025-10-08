package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_brand_ecs_template_msg extends c {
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
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(6.00156f, 10.3923f);
                pathInstancePath.lineTo(6.00156f, 13.6073f);
                pathInstancePath.lineTo(8.15307f, 14.2974f);
                pathInstancePath.cubicTo(8.15728f, 14.2987f, 8.16149f, 14.3f, 8.16569f, 14.3014f);
                pathInstancePath.lineTo(8.17996f, 14.306f);
                pathInstancePath.lineTo(20.8016f, 18.3547f);
                pathInstancePath.lineTo(20.8016f, 5.64495f);
                pathInstancePath.lineTo(6.00156f, 10.3923f);
                pathInstancePath.close();
                pathInstancePath.moveTo(14.2597f, 17.5164f);
                pathInstancePath.lineTo(20.9572f, 19.6648f);
                pathInstancePath.cubicTo(21.4735f, 19.8304f, 22.0016f, 19.4453f, 22.0016f, 18.903f);
                pathInstancePath.lineTo(22.0016f, 5.09657f);
                pathInstancePath.cubicTo(22.0016f, 4.55434f, 21.4735f, 4.16918f, 20.9572f, 4.3348f);
                pathInstancePath.lineTo(5.35721f, 9.33881f);
                pathInstancePath.cubicTo(5.02614f, 9.44501f, 4.80156f, 9.75289f, 4.80156f, 10.1006f);
                pathInstancePath.lineTo(4.80156f, 13.899f);
                pathInstancePath.cubicTo(4.80156f, 14.2467f, 5.02614f, 14.5546f, 5.35721f, 14.6608f);
                pathInstancePath.lineTo(7.09471f, 15.2181f);
                pathInstancePath.lineTo(6.83879f, 17.3999f);
                pathInstancePath.cubicTo(6.79437f, 17.7787f, 7.02345f, 18.1361f, 7.38613f, 18.2539f);
                pathInstancePath.lineTo(12.2254f, 19.8263f);
                pathInstancePath.cubicTo(12.5881f, 19.9442f, 12.9835f, 19.7896f, 13.1702f, 19.4571f);
                pathInstancePath.lineTo(14.2597f, 17.5164f);
                pathInstancePath.close();
                pathInstancePath.moveTo(2.60156f, 9.4596f);
                pathInstancePath.cubicTo(2.60156f, 9.15923f, 2.8406f, 8.96603f, 3.04033f, 9.10497f);
                pathInstancePath.lineTo(3.64033f, 9.52236f);
                pathInstancePath.cubicTo(3.73943f, 9.5913f, 3.80156f, 9.72797f, 3.80156f, 9.87699f);
                pathInstancePath.lineTo(3.80156f, 14.1225f);
                pathInstancePath.cubicTo(3.80156f, 14.2715f, 3.73943f, 14.4082f, 3.64033f, 14.4771f);
                pathInstancePath.lineTo(3.04033f, 14.8945f);
                pathInstancePath.cubicTo(2.8406f, 15.0335f, 2.60156f, 14.8402f, 2.60156f, 14.5399f);
                pathInstancePath.lineTo(2.60156f, 9.4596f);
                pathInstancePath.close();
                pathInstancePath.moveTo(8.06883f, 17.214f);
                pathInstancePath.lineTo(8.25891f, 15.5934f);
                pathInstancePath.lineTo(13.0831f, 17.1609f);
                pathInstancePath.lineTo(12.2844f, 18.5837f);
                pathInstancePath.lineTo(8.06883f, 17.214f);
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
