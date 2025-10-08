package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class light_bulb_filled extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
        }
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
            pathInstancePath.moveTo(12.0002f, 3.0f);
            pathInstancePath.cubicTo(15.9764f, 3.00022f, 19.1995f, 6.28643f, 19.1995f, 10.3398f);
            pathInstancePath.cubicTo(19.1994f, 12.5975f, 18.1983f, 14.6156f, 16.6252f, 15.9619f);
            pathInstancePath.lineTo(16.0715f, 16.5898f);
            pathInstancePath.cubicTo(15.4509f, 17.2931f, 15.102f, 18.195f, 15.0872f, 19.1328f);
            pathInstancePath.cubicTo(15.0866f, 19.1699f, 15.0559f, 19.2002f, 15.0188f, 19.2002f);
            pathInstancePath.lineTo(8.98071f, 19.2002f);
            pathInstancePath.cubicTo(8.94465f, 19.2002f, 8.91525f, 19.1708f, 8.91528f, 19.1348f);
            pathInstancePath.cubicTo(8.92031f, 18.1985f, 8.57781f, 17.2933f, 7.95435f, 16.5947f);
            pathInstancePath.lineTo(7.4397f, 16.0186f);
            pathInstancePath.cubicTo(5.82866f, 14.6726f, 4.80012f, 12.6289f, 4.80005f, 10.3398f);
            pathInstancePath.cubicTo(4.80005f, 6.28629f, 8.02391f, 3.0f, 12.0002f, 3.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(12.4407f, 7.58887f);
            pathInstancePath.cubicTo(12.1518f, 7.41581f, 11.774f, 7.5038f, 11.5969f, 7.78613f);
            pathInstancePath.lineTo(9.84204f, 10.5879f);
            pathInstancePath.lineTo(9.79907f, 10.6689f);
            pathInstancePath.cubicTo(9.63157f, 11.0536f, 9.91796f, 11.501f, 10.3655f, 11.501f);
            pathInstancePath.lineTo(12.0793f, 11.501f);
            pathInstancePath.lineTo(11.0432f, 13.7783f);
            pathInstancePath.lineTo(10.9973f, 13.8643f);
            pathInstancePath.cubicTo(10.8813f, 14.1298f, 10.9753f, 14.4466f, 11.2327f, 14.6064f);
            pathInstancePath.cubicTo(11.5188f, 14.784f, 11.8978f, 14.7007f, 12.0793f, 14.4209f);
            pathInstancePath.lineTo(14.1555f, 11.2227f);
            pathInstancePath.lineTo(14.2004f, 11.1416f);
            pathInstancePath.cubicTo(14.3751f, 10.7563f, 14.0893f, 10.301f, 13.6379f, 10.3008f);
            pathInstancePath.lineTo(11.8079f, 10.3008f);
            pathInstancePath.lineTo(12.6438f, 8.41309f);
            pathInstancePath.lineTo(12.6887f, 8.32617f);
            pathInstancePath.cubicTo(12.8003f, 8.05887f, 12.7006f, 7.74463f, 12.4407f, 7.58887f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint2, looper);
            paintInstancePaint4.setColor(-16777216);
            paintInstancePaint4.setStrokeWidth(0.899975f);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(10.29f, 20.3701f);
            pathInstancePath2.lineTo(13.71f, 20.3701f);
            pathInstancePath2.cubicTo(13.7596f, 20.3702f, 13.7998f, 20.4103f, 13.7998f, 20.46f);
            pathInstancePath2.cubicTo(13.7998f, 20.5096f, 13.7596f, 20.5498f, 13.71f, 20.5498f);
            pathInstancePath2.lineTo(10.29f, 20.5498f);
            pathInstancePath2.cubicTo(10.2404f, 20.5498f, 10.2002f, 20.5096f, 10.2002f, 20.46f);
            pathInstancePath2.cubicTo(10.2002f, 20.4103f, 10.2403f, 20.3701f, 10.29f, 20.3701f);
            pathInstancePath2.close();
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
