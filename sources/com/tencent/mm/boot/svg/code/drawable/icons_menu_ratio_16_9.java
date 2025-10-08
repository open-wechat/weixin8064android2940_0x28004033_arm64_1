package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_menu_ratio_16_9 extends c {
    private final int width = 30;
    private final int height = 30;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 30;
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
            paintInstancePaint3.setColor(-855638017);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(4.1709f, 20.0f);
            pathInstancePath.lineTo(5.66797f, 20.0f);
            pathInstancePath.lineTo(5.66797f, 10.1357f);
            pathInstancePath.lineTo(4.15723f, 10.1357f);
            pathInstancePath.lineTo(1.55957f, 11.9814f);
            pathInstancePath.lineTo(1.55957f, 13.4307f);
            pathInstancePath.lineTo(4.13672f, 11.6533f);
            pathInstancePath.lineTo(4.1709f, 11.6533f);
            pathInstancePath.lineTo(4.1709f, 20.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(11.7861f, 20.1641f);
            pathInstancePath.cubicTo(13.8643f, 20.1641f, 15.3887f, 18.749f, 15.3887f, 16.7803f);
            pathInstancePath.lineTo(15.3887f, 16.7666f);
            pathInstancePath.cubicTo(15.3887f, 14.9004f, 14.0283f, 13.5264f, 12.1416f, 13.5264f);
            pathInstancePath.cubicTo(10.8018f, 13.5264f, 9.80371f, 14.2236f, 9.41406f, 15.1123f);
            pathInstancePath.lineTo(9.37988f, 15.1123f);
            pathInstancePath.cubicTo(9.37988f, 15.0234f, 9.37988f, 14.9346f, 9.38672f, 14.8457f);
            pathInstancePath.cubicTo(9.44824f, 12.8906f, 10.1387f, 11.2568f, 11.834f, 11.2568f);
            pathInstancePath.cubicTo(12.7773f, 11.2568f, 13.4199f, 11.7217f, 13.7002f, 12.46f);
            pathInstancePath.lineTo(13.7207f, 12.5283f);
            pathInstancePath.lineTo(15.2588f, 12.5283f);
            pathInstancePath.lineTo(15.2383f, 12.4463f);
            pathInstancePath.cubicTo(14.9238f, 10.9766f, 13.6045f, 9.97168f, 11.8477f, 9.97168f);
            pathInstancePath.cubicTo(9.37988f, 9.97168f, 7.91016f, 11.9131f, 7.91016f, 15.2012f);
            pathInstancePath.lineTo(7.91016f, 15.2148f);
            pathInstancePath.cubicTo(7.91016f, 18.7627f, 9.76953f, 20.1641f, 11.7861f, 20.1641f);
            pathInstancePath.close();
            pathInstancePath.moveTo(9.68066f, 16.7871f);
            pathInstancePath.lineTo(9.68066f, 16.7803f);
            pathInstancePath.cubicTo(9.68066f, 15.6113f, 10.5898f, 14.7705f, 11.7861f, 14.7705f);
            pathInstancePath.cubicTo(12.9893f, 14.7705f, 13.8643f, 15.6182f, 13.8643f, 16.8076f);
            pathInstancePath.lineTo(13.8643f, 16.8213f);
            pathInstancePath.cubicTo(13.8643f, 17.9697f, 12.9346f, 18.8789f, 11.7656f, 18.8789f);
            pathInstancePath.cubicTo(10.5967f, 18.8789f, 9.68066f, 17.9561f, 9.68066f, 16.7871f);
            pathInstancePath.close();
            pathInstancePath.moveTo(17.6992f, 13.3965f);
            pathInstancePath.cubicTo(18.1982f, 13.3965f, 18.5947f, 13.0f, 18.5947f, 12.4941f);
            pathInstancePath.cubicTo(18.5947f, 11.9951f, 18.1982f, 11.5986f, 17.6992f, 11.5986f);
            pathInstancePath.cubicTo(17.1934f, 11.5986f, 16.7969f, 11.9951f, 16.7969f, 12.4941f);
            pathInstancePath.cubicTo(16.7969f, 13.0f, 17.1934f, 13.3965f, 17.6992f, 13.3965f);
            pathInstancePath.close();
            pathInstancePath.moveTo(17.6992f, 18.5303f);
            pathInstancePath.cubicTo(18.1982f, 18.5303f, 18.5947f, 18.1338f, 18.5947f, 17.6348f);
            pathInstancePath.cubicTo(18.5947f, 17.1289f, 18.1982f, 16.7393f, 17.6992f, 16.7393f);
            pathInstancePath.cubicTo(17.1934f, 16.7393f, 16.7969f, 17.1289f, 16.7969f, 17.6348f);
            pathInstancePath.cubicTo(16.7969f, 18.1338f, 17.1934f, 18.5303f, 17.6992f, 18.5303f);
            pathInstancePath.close();
            pathInstancePath.moveTo(23.6123f, 9.97168f);
            pathInstancePath.cubicTo(21.5273f, 9.97168f, 20.0029f, 11.3867f, 20.0029f, 13.3555f);
            pathInstancePath.lineTo(20.0029f, 13.3691f);
            pathInstancePath.cubicTo(20.0029f, 15.2354f, 21.3701f, 16.6094f, 23.2568f, 16.6094f);
            pathInstancePath.cubicTo(24.5967f, 16.6094f, 25.5947f, 15.9121f, 25.9844f, 15.0234f);
            pathInstancePath.lineTo(26.0186f, 15.0234f);
            pathInstancePath.cubicTo(26.0186f, 15.1123f, 26.0186f, 15.2012f, 26.0117f, 15.29f);
            pathInstancePath.cubicTo(25.9502f, 17.2451f, 25.2598f, 18.8789f, 23.5645f, 18.8789f);
            pathInstancePath.cubicTo(22.6211f, 18.8789f, 21.9785f, 18.4141f, 21.6982f, 17.6758f);
            pathInstancePath.lineTo(21.6709f, 17.6074f);
            pathInstancePath.lineTo(20.1396f, 17.6074f);
            pathInstancePath.lineTo(20.1602f, 17.6895f);
            pathInstancePath.cubicTo(20.4746f, 19.1592f, 21.7939f, 20.1641f, 23.5508f, 20.1641f);
            pathInstancePath.cubicTo(26.0186f, 20.1641f, 27.4883f, 18.2227f, 27.4883f, 14.9346f);
            pathInstancePath.lineTo(27.4883f, 14.9209f);
            pathInstancePath.cubicTo(27.4883f, 11.373f, 25.6289f, 9.97168f, 23.6123f, 9.97168f);
            pathInstancePath.close();
            pathInstancePath.moveTo(23.6055f, 15.3652f);
            pathInstancePath.cubicTo(22.4092f, 15.3652f, 21.5273f, 14.5176f, 21.5273f, 13.3281f);
            pathInstancePath.lineTo(21.5273f, 13.3145f);
            pathInstancePath.cubicTo(21.5273f, 12.166f, 22.4639f, 11.2568f, 23.626f, 11.2568f);
            pathInstancePath.cubicTo(24.8018f, 11.2568f, 25.7178f, 12.1797f, 25.7178f, 13.3486f);
            pathInstancePath.lineTo(25.7178f, 13.3555f);
            pathInstancePath.cubicTo(25.7178f, 14.5244f, 24.8086f, 15.3652f, 23.6055f, 15.3652f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
