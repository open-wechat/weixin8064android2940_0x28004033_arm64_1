package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class biz_info_trademark_protection extends c {
    private final int width = 48;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 48;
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16336124);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(24.0f, 4.0f);
        pathInstancePath.cubicTo(24.0f, 4.0f, 16.25142f, 8.95561f, 7.0f, 11.0f);
        pathInstancePath.cubicTo(7.039861f, 42.419357f, 24.0f, 44.0f, 24.0f, 44.0f);
        pathInstancePath.lineTo(24.0f, 4.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(24.0f, 4.0f);
        pathInstancePath.cubicTo(24.0f, 4.0f, 31.74858f, 8.95561f, 41.0f, 11.0f);
        pathInstancePath.cubicTo(40.96014f, 42.419357f, 24.0f, 44.0f, 24.0f, 44.0f);
        pathInstancePath.lineTo(24.0f, 4.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1315349);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(24.0f, 6.0f);
        pathInstancePath2.cubicTo(24.0f, 6.0f, 17.163017f, 10.46005f, 9.0f, 12.3f);
        pathInstancePath2.cubicTo(9.0351715f, 40.577423f, 24.0f, 42.0f, 24.0f, 42.0f);
        pathInstancePath2.lineTo(24.0f, 6.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(24.0f, 6.0f);
        pathInstancePath2.cubicTo(24.0f, 6.0f, 30.836983f, 10.46005f, 39.0f, 12.3f);
        pathInstancePath2.cubicTo(38.96483f, 40.577423f, 24.0f, 42.0f, 24.0f, 42.0f);
        pathInstancePath2.lineTo(24.0f, 6.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16336124);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(20.410254f, 18.501059f);
        pathInstancePath3.lineTo(20.410254f, 23.028254f);
        pathInstancePath3.lineTo(24.400131f, 23.028254f);
        pathInstancePath3.cubicTo(25.192776f, 23.028254f, 25.787249f, 22.936796f, 26.18357f, 22.753878f);
        pathInstancePath3.cubicTo(26.884756f, 22.433771f, 27.235344f, 21.80119f, 27.235344f, 20.856113f);
        pathInstancePath3.cubicTo(27.235344f, 19.834824f, 26.896189f, 19.148891f, 26.217869f, 18.798298f);
        pathInstancePath3.cubicTo(25.83679f, 18.600138f, 25.265179f, 18.501059f, 24.503021f, 18.501059f);
        pathInstancePath3.lineTo(20.410254f, 18.501059f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(29.578968f, 17.186342f);
        pathInstancePath3.cubicTo(29.944803f, 17.613152f, 30.234419f, 18.085682f, 30.447824f, 18.603949f);
        pathInstancePath3.cubicTo(30.661228f, 19.122217f, 30.76793f, 19.71288f, 30.76793f, 20.375957f);
        pathInstancePath3.cubicTo(30.76793f, 21.176224f, 30.56596f, 21.963139f, 30.162016f, 22.736729f);
        pathInstancePath3.cubicTo(29.758072f, 23.51032f, 29.091194f, 24.05716f, 28.161362f, 24.377266f);
        pathInstancePath3.cubicTo(28.938763f, 24.68975f, 29.489414f, 25.133701f, 29.81333f, 25.709131f);
        pathInstancePath3.cubicTo(30.137247f, 26.28456f, 30.078083f, 26.648375f, 30.447823f, 28.688023f);
        pathInstancePath3.cubicTo(30.817564f, 30.72767f, 31.030872f, 32.425613f, 31.030872f, 32.425613f);
        pathInstancePath3.lineTo(27.155317f, 32.425613f);
        pathInstancePath3.cubicTo(27.075876f, 32.147568f, 26.471811f, 27.43906f, 26.471811f, 27.43906f);
        pathInstancePath3.cubicTo(26.471811f, 27.43906f, 26.282516f, 25.70913f, 24.045729f, 25.817738f);
        pathInstancePath3.lineTo(20.410254f, 25.817738f);
        pathInstancePath3.lineTo(20.410254f, 32.425613f);
        pathInstancePath3.lineTo(16.969128f, 32.425613f);
        pathInstancePath3.lineTo(16.969128f, 15.574387f);
        pathInstancePath3.lineTo(25.23469f, 15.574387f);
        pathInstancePath3.cubicTo(26.416035f, 15.597251f, 27.324894f, 15.742059f, 27.961296f, 16.008814f);
        pathInstancePath3.cubicTo(27.961296f, 16.008814f, 29.136917f, 16.668076f, 29.578968f, 17.186342f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
