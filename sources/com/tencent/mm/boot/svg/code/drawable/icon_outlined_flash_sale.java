package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_outlined_flash_sale extends c {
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
        pathInstancePath.moveTo(11.6775f, 10.7633f);
        pathInstancePath.cubicTo(11.8575f, 10.476f, 12.2416f, 10.3858f, 12.5354f, 10.5618f);
        pathInstancePath.cubicTo(12.7998f, 10.7202f, 12.9009f, 11.0403f, 12.7873f, 11.3121f);
        pathInstancePath.lineTo(12.7414f, 11.4007f);
        pathInstancePath.lineTo(11.8921f, 13.3197f);
        pathInstancePath.lineTo(13.7521f, 13.3199f);
        pathInstancePath.cubicTo(14.2113f, 13.3199f, 14.5018f, 13.7823f, 14.3242f, 14.1741f);
        pathInstancePath.lineTo(14.2789f, 14.2568f);
        pathInstancePath.lineTo(12.1682f, 17.509f);
        pathInstancePath.cubicTo(11.9836f, 17.7934f, 11.5981f, 17.8777f, 11.3072f, 17.6972f);
        pathInstancePath.cubicTo(11.0454f, 17.5347f, 10.9494f, 17.2131f, 11.0674f, 16.9431f);
        pathInstancePath.lineTo(11.1147f, 16.8552f);
        pathInstancePath.lineTo(12.1682f, 14.5397f);
        pathInstancePath.lineTo(10.4248f, 14.54f);
        pathInstancePath.cubicTo(9.96983f, 14.54f, 9.67891f, 14.085f, 9.84923f, 13.6939f);
        pathInstancePath.lineTo(9.89289f, 13.6113f);
        pathInstancePath.lineTo(11.6775f, 10.7633f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(7.5f, 6.5f);
        pathInstancePath2.cubicTo(7.5f, 4.01472f, 9.51472f, 2.0f, 12.0f, 2.0f);
        pathInstancePath2.cubicTo(14.4853f, 2.0f, 16.5f, 4.01472f, 16.5f, 6.5f);
        pathInstancePath2.lineTo(16.5f, 7.0f);
        pathInstancePath2.lineTo(18.9991f, 7.0f);
        pathInstancePath2.cubicTo(19.5485f, 7.0f, 20.0f, 7.44551f, 20.0f, 8.00748f);
        pathInstancePath2.lineTo(20.0f, 20.0081f);
        pathInstancePath2.cubicTo(20.0f, 21.1079f, 19.1058f, 22.0f, 18.0059f, 22.0f);
        pathInstancePath2.lineTo(5.99406f, 22.0f);
        pathInstancePath2.cubicTo(4.89267f, 22.0f, 4.0f, 21.1065f, 4.0f, 20.0081f);
        pathInstancePath2.lineTo(4.0f, 8.00748f);
        pathInstancePath2.cubicTo(4.0f, 7.44506f, 4.4506f, 7.0f, 5.00087f, 7.0f);
        pathInstancePath2.lineTo(7.5f, 7.0f);
        pathInstancePath2.lineTo(7.5f, 6.5f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(12.0f, 3.2f);
        pathInstancePath2.cubicTo(10.1775f, 3.2f, 8.7f, 4.67746f, 8.7f, 6.5f);
        pathInstancePath2.lineTo(8.7f, 7.0f);
        pathInstancePath2.lineTo(15.3f, 7.0f);
        pathInstancePath2.lineTo(15.3f, 6.5f);
        pathInstancePath2.cubicTo(15.3f, 4.67746f, 13.8225f, 3.2f, 12.0f, 3.2f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(5.2f, 20.0081f);
        pathInstancePath2.lineTo(5.2f, 8.2f);
        pathInstancePath2.lineTo(18.8f, 8.2f);
        pathInstancePath2.lineTo(18.8f, 20.0081f);
        pathInstancePath2.cubicTo(18.8f, 20.4436f, 18.4446f, 20.8f, 18.0059f, 20.8f);
        pathInstancePath2.lineTo(5.99406f, 20.8f);
        pathInstancePath2.cubicTo(5.55493f, 20.8f, 5.2f, 20.4433f, 5.2f, 20.0081f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
