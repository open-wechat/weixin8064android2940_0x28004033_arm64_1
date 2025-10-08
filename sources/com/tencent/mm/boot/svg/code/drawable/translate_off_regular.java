package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class translate_off_regular extends c {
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
        paintInstancePaint3.setColor(-436207616);
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(14.0f, 20.9975f);
        pathInstancePath.lineTo(14.0f, 15.0213f);
        pathInstancePath.lineTo(12.8f, 13.8213f);
        pathInstancePath.lineTo(12.8f, 20.8f);
        pathInstancePath.lineTo(3.2f, 20.8f);
        pathInstancePath.lineTo(3.2f, 11.2f);
        pathInstancePath.lineTo(10.1787f, 11.2f);
        pathInstancePath.lineTo(8.97868f, 10.0f);
        pathInstancePath.lineTo(3.00247f, 10.0f);
        pathInstancePath.cubicTo(2.44882f, 10.0f, 2.0f, 10.4558f, 2.0f, 11.0025f);
        pathInstancePath.lineTo(2.0f, 20.9975f);
        pathInstancePath.cubicTo(2.0f, 21.5512f, 2.45576f, 22.0f, 3.00247f, 22.0f);
        pathInstancePath.lineTo(12.9975f, 22.0f);
        pathInstancePath.cubicTo(13.5512f, 22.0f, 14.0f, 21.5442f, 14.0f, 20.9975f);
        pathInstancePath.close();
        pathInstancePath.moveTo(10.0f, 7.62838f);
        pathInstancePath.lineTo(4.56904f, 2.19742f);
        pathInstancePath.lineTo(3.72051f, 3.04595f);
        pathInstancePath.lineTo(21.7517f, 21.0772f);
        pathInstancePath.lineTo(22.6003f, 20.2286f);
        pathInstancePath.lineTo(16.3716f, 14.0f);
        pathInstancePath.lineTo(20.9975f, 14.0f);
        pathInstancePath.cubicTo(21.5512f, 14.0f, 22.0f, 13.5442f, 22.0f, 12.9975f);
        pathInstancePath.lineTo(22.0f, 3.00247f);
        pathInstancePath.cubicTo(22.0f, 2.44882f, 21.5442f, 2.0f, 20.9975f, 2.0f);
        pathInstancePath.lineTo(11.0025f, 2.0f);
        pathInstancePath.cubicTo(10.4488f, 2.0f, 10.0f, 2.45576f, 10.0f, 3.00247f);
        pathInstancePath.lineTo(10.0f, 7.62838f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.3716f, 10.0f);
        pathInstancePath.lineTo(11.2f, 8.82838f);
        pathInstancePath.lineTo(11.2f, 3.2f);
        pathInstancePath.lineTo(20.8f, 3.2f);
        pathInstancePath.lineTo(20.8f, 12.8f);
        pathInstancePath.lineTo(15.1716f, 12.8f);
        pathInstancePath.lineTo(14.0f, 11.6284f);
        pathInstancePath.lineTo(14.0f, 11.0025f);
        pathInstancePath.cubicTo(14.0f, 10.8734f, 13.9752f, 10.75f, 13.9303f, 10.6367f);
        pathInstancePath.lineTo(14.7109f, 10.6367f);
        pathInstancePath.lineTo(15.1406f, 9.26953f);
        pathInstancePath.lineTo(17.1211f, 9.26953f);
        pathInstancePath.lineTo(17.5508f, 10.6367f);
        pathInstancePath.lineTo(18.8047f, 10.6367f);
        pathInstancePath.lineTo(16.8438f, 5.0f);
        pathInstancePath.lineTo(15.457f, 5.0f);
        pathInstancePath.lineTo(13.6395f, 10.2349f);
        pathInstancePath.cubicTo(13.4646f, 10.0883f, 13.24f, 10.0f, 12.9975f, 10.0f);
        pathInstancePath.lineTo(12.3716f, 10.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(10.1322f, 14.6969f);
        pathInstancePath.lineTo(11.2252f, 14.6969f);
        pathInstancePath.lineTo(11.2252f, 13.669f);
        pathInstancePath.lineTo(8.1849f, 13.669f);
        pathInstancePath.lineTo(8.77125f, 13.488f);
        pathInstancePath.cubicTo(8.69887f, 13.184f, 8.49618f, 12.7279f, 8.3152f, 12.3877f);
        pathInstancePath.lineTo(7.18594f, 12.7207f);
        pathInstancePath.cubicTo(7.32348f, 13.0102f, 7.45378f, 13.3794f, 7.52617f, 13.669f);
        pathInstancePath.lineTo(4.54375f, 13.669f);
        pathInstancePath.lineTo(4.54375f, 14.6969f);
        pathInstancePath.lineTo(5.68749f, 14.6969f);
        pathInstancePath.cubicTo(6.06391f, 15.6741f, 6.5272f, 16.5066f, 7.12803f, 17.2015f);
        pathInstancePath.cubicTo(6.3969f, 17.7372f, 5.49204f, 18.1136f, 4.38449f, 18.3598f);
        pathInstancePath.cubicTo(4.58718f, 18.6059f, 4.90569f, 19.0981f, 5.02151f, 19.3515f);
        pathInstancePath.cubicTo(6.16526f, 19.033f, 7.12079f, 18.5769f, 7.90983f, 17.9544f);
        pathInstancePath.cubicTo(8.65543f, 18.5552f, 9.56029f, 19.004f, 10.6751f, 19.2936f);
        pathInstancePath.cubicTo(10.8343f, 19.004f, 11.1456f, 18.5407f, 11.3845f, 18.3091f);
        pathInstancePath.cubicTo(10.3349f, 18.0774f, 9.45895f, 17.6938f, 8.73506f, 17.1726f);
        pathInstancePath.cubicTo(9.32865f, 16.4994f, 9.79194f, 15.6814f, 10.1322f, 14.6969f);
        pathInstancePath.close();
        pathInstancePath.moveTo(6.78058f, 14.6969f);
        pathInstancePath.lineTo(8.945f, 14.6969f);
        pathInstancePath.cubicTo(8.69888f, 15.3918f, 8.35865f, 15.9782f, 7.93156f, 16.4704f);
        pathInstancePath.cubicTo(7.44656f, 15.9564f, 7.0629f, 15.3629f, 6.78058f, 14.6969f);
        pathInstancePath.close();
        pathInstancePath.moveTo(16.1172f, 6.07812f);
        pathInstancePath.lineTo(15.3945f, 8.38672f);
        pathInstancePath.lineTo(16.8672f, 8.38672f);
        pathInstancePath.lineTo(16.1445f, 6.07812f);
        pathInstancePath.lineTo(16.1172f, 6.07812f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
