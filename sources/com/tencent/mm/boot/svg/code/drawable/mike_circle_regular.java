package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class mike_circle_regular extends c {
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
        pathInstancePath.moveTo(8.53711f, 12.4033f);
        pathInstancePath.cubicTo(8.53758f, 14.4288f, 10.1805f, 16.0711f, 12.2061f, 16.0713f);
        pathInstancePath.cubicTo(14.2317f, 16.0712f, 15.8736f, 14.4289f, 15.874f, 12.4033f);
        pathInstancePath.lineTo(15.874f, 11.4883f);
        pathInstancePath.lineTo(17.0742f, 11.4883f);
        pathInstancePath.lineTo(17.0742f, 12.4033f);
        pathInstancePath.cubicTo(17.0738f, 14.8887f, 15.2113f, 16.937f, 12.8057f, 17.2324f);
        pathInstancePath.lineTo(12.8057f, 18.501f);
        pathInstancePath.lineTo(11.6064f, 18.501f);
        pathInstancePath.lineTo(11.6064f, 17.2324f);
        pathInstancePath.cubicTo(9.20121f, 16.9367f, 7.33832f, 14.8885f, 7.33789f, 12.4033f);
        pathInstancePath.lineTo(7.33789f, 11.4883f);
        pathInstancePath.lineTo(8.53711f, 11.4883f);
        pathInstancePath.lineTo(8.53711f, 12.4033f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(12.4863f, 6.01465f);
        pathInstancePath2.cubicTo(13.87f, 6.15513f, 14.9502f, 7.32336f, 14.9502f, 8.74414f);
        pathInstancePath2.lineTo(14.9502f, 12.4023f);
        pathInstancePath2.lineTo(14.9355f, 12.6836f);
        pathInstancePath2.cubicTo(14.7948f, 14.067f, 13.6266f, 15.1464f, 12.2061f, 15.1465f);
        pathInstancePath2.lineTo(11.9258f, 15.1328f);
        pathInstancePath2.cubicTo(10.6345f, 15.0017f, 9.6079f, 13.9748f, 9.47656f, 12.6836f);
        pathInstancePath2.lineTo(9.46191f, 12.4023f);
        pathInstancePath2.lineTo(9.46191f, 8.74414f);
        pathInstancePath2.cubicTo(9.46191f, 7.22882f, 10.6908f, 6.00023f, 12.2061f, 6.0f);
        pathInstancePath2.lineTo(12.4863f, 6.01465f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(12.2061f, 7.2002f);
        pathInstancePath2.cubicTo(11.3535f, 7.20043f, 10.6621f, 7.89156f, 10.6621f, 8.74414f);
        pathInstancePath2.lineTo(10.6621f, 12.4023f);
        pathInstancePath2.cubicTo(10.6621f, 13.2549f, 11.3535f, 13.9461f, 12.2061f, 13.9463f);
        pathInstancePath2.cubicTo(13.0587f, 13.9462f, 13.75f, 13.255f, 13.75f, 12.4023f);
        pathInstancePath2.lineTo(13.75f, 8.74414f);
        pathInstancePath2.cubicTo(13.75f, 7.89146f, 13.0587f, 7.20027f, 12.2061f, 7.2002f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(12.2061f, 2.0f);
        pathInstancePath3.cubicTo(17.7289f, 2.0f, 22.2061f, 6.47715f, 22.2061f, 12.0f);
        pathInstancePath3.cubicTo(22.2061f, 17.5228f, 17.7289f, 22.0f, 12.2061f, 22.0f);
        pathInstancePath3.cubicTo(6.68335f, 21.9998f, 2.20605f, 17.5227f, 2.20605f, 12.0f);
        pathInstancePath3.cubicTo(2.20605f, 6.47725f, 6.68335f, 2.00016f, 12.2061f, 2.0f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(12.2061f, 3.2002f);
        pathInstancePath3.cubicTo(7.34609f, 3.20036f, 3.40625f, 7.14f, 3.40625f, 12.0f);
        pathInstancePath3.cubicTo(3.40625f, 16.86f, 7.34609f, 20.7996f, 12.2061f, 20.7998f);
        pathInstancePath3.cubicTo(17.0662f, 20.7998f, 21.0059f, 16.8601f, 21.0059f, 12.0f);
        pathInstancePath3.cubicTo(21.0059f, 7.13989f, 17.0662f, 3.2002f, 12.2061f, 3.2002f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
