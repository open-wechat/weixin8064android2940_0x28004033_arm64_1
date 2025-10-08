package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class news_regular extends c {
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
        pathInstancePath.moveTo(16.0161f, 5.12966f);
        pathInstancePath.lineTo(13.2831f, 2.42691f);
        pathInstancePath.cubicTo(12.5732f, 1.72489f, 11.427f, 1.72489f, 10.7171f, 2.42691f);
        pathInstancePath.lineTo(7.9841f, 5.12964f);
        pathInstancePath.lineTo(4.24843f, 6.12055f);
        pathInstancePath.cubicTo(3.28112f, 6.37464f, 2.70283f, 7.36497f, 2.96171f, 8.3288f);
        pathInstancePath.lineTo(3.96299f, 12.03f);
        pathInstancePath.lineTo(2.96211f, 15.72f);
        pathInstancePath.cubicTo(2.70284f, 16.6853f, 3.28113f, 17.6756f, 4.24984f, 17.9301f);
        pathInstancePath.lineTo(7.9841f, 18.9206f);
        pathInstancePath.lineTo(10.7171f, 21.6233f);
        pathInstancePath.cubicTo(11.427f, 22.3254f, 12.5732f, 22.3254f, 13.2831f, 21.6233f);
        pathInstancePath.lineTo(16.0434f, 18.9034f);
        pathInstancePath.lineTo(19.7518f, 17.9197f);
        pathInstancePath.cubicTo(20.7191f, 17.6656f, 21.2974f, 16.6753f, 21.0385f, 15.7114f);
        pathInstancePath.lineTo(20.0373f, 12.0201f);
        pathInstancePath.lineTo(21.0381f, 8.33022f);
        pathInstancePath.cubicTo(21.2974f, 7.36497f, 20.7191f, 6.37464f, 19.7504f, 6.12018f);
        pathInstancePath.lineTo(16.0161f, 5.12966f);
        pathInstancePath.close();
        pathInstancePath.moveTo(15.1049f, 6.70767f);
        pathInstancePath.lineTo(12.9121f, 7.96906f);
        pathInstancePath.cubicTo(12.3504f, 8.29931f, 11.653f, 8.29984f, 11.0909f, 7.97065f);
        pathInstancePath.lineTo(8.89532f, 6.70766f);
        pathInstancePath.lineTo(8.90248f, 9.21504f);
        pathInstancePath.cubicTo(8.90248f, 9.85874f, 8.55672f, 10.4561f, 7.99878f, 10.7842f);
        pathInstancePath.lineTo(5.80116f, 12.0301f);
        pathInstancePath.lineTo(7.98834f, 13.2701f);
        pathInstancePath.cubicTo(8.55234f, 13.5867f, 8.9025f, 14.1874f, 8.9025f, 14.8352f);
        pathInstancePath.lineTo(8.89534f, 17.3426f);
        pathInstancePath.lineTo(11.0882f, 16.0812f);
        pathInstancePath.cubicTo(11.6497f, 15.751f, 12.3455f, 15.751f, 12.9162f, 16.0777f);
        pathInstancePath.lineTo(15.1049f, 17.3367f);
        pathInstancePath.lineTo(15.0977f, 14.8252f);
        pathInstancePath.cubicTo(15.0977f, 14.1894f, 15.4453f, 13.5931f, 16.0014f, 13.2661f);
        pathInstancePath.lineTo(18.1991f, 12.0201f);
        pathInstancePath.lineTo(16.0119f, 10.7801f);
        pathInstancePath.cubicTo(15.4479f, 10.4636f, 15.0977f, 9.86282f, 15.0977f, 9.21504f);
        pathInstancePath.lineTo(15.1049f, 6.70767f);
        pathInstancePath.close();
        pathInstancePath.moveTo(11.6973f, 6.93514f);
        pathInstancePath.lineTo(9.27439f, 5.54133f);
        pathInstancePath.lineTo(11.5609f, 3.28015f);
        pathInstancePath.cubicTo(11.8033f, 3.04047f, 12.1969f, 3.04047f, 12.4393f, 3.28015f);
        pathInstancePath.lineTo(14.7258f, 5.54133f);
        pathInstancePath.lineTo(12.3137f, 6.92884f);
        pathInstancePath.cubicTo(12.1242f, 7.04026f, 11.8888f, 7.04725f, 11.6973f, 6.93514f);
        pathInstancePath.close();
        pathInstancePath.moveTo(4.5533f, 7.28118f);
        pathInstancePath.lineTo(7.69458f, 6.44794f);
        pathInstancePath.lineTo(7.70248f, 9.21631f);
        pathInstancePath.cubicTo(7.70203f, 9.42562f, 7.58942f, 9.62992f, 7.3966f, 9.74612f);
        pathInstancePath.lineTo(4.96174f, 11.1266f);
        pathInstancePath.lineTo(4.12044f, 8.01677f);
        pathInstancePath.cubicTo(4.03589f, 7.70037f, 4.22509f, 7.36739f, 4.5533f, 7.28118f);
        pathInstancePath.close();
        pathInstancePath.moveTo(4.12103f, 16.0313f);
        pathInstancePath.lineTo(4.9613f, 12.9334f);
        pathInstancePath.lineTo(7.39651f, 14.314f);
        pathInstancePath.cubicTo(7.58313f, 14.4188f, 7.70207f, 14.6196f, 7.70249f, 14.834f);
        pathInstancePath.lineTo(7.69459f, 17.6023f);
        pathInstancePath.lineTo(4.55751f, 16.7702f);
        pathInstancePath.cubicTo(4.24069f, 16.6869f, 4.03567f, 16.3502f, 4.12103f, 16.0313f);
        pathInstancePath.close();
        pathInstancePath.moveTo(9.27439f, 18.5089f);
        pathInstancePath.lineTo(11.5609f, 20.7701f);
        pathInstancePath.cubicTo(11.8016f, 21.0081f, 12.2008f, 21.0059f, 12.4408f, 20.7686f);
        pathInstancePath.lineTo(14.7347f, 18.5082f);
        pathInstancePath.lineTo(12.32f, 17.1191f);
        pathInstancePath.cubicTo(12.1161f, 17.0027f, 11.8796f, 17.0079f, 11.6964f, 17.1156f);
        pathInstancePath.lineTo(9.27439f, 18.5089f);
        pathInstancePath.close();
        pathInstancePath.moveTo(19.4469f, 16.7591f);
        pathInstancePath.lineTo(16.3056f, 17.5923f);
        pathInstancePath.lineTo(16.2977f, 14.824f);
        pathInstancePath.cubicTo(16.2982f, 14.6275f, 16.4081f, 14.4219f, 16.6036f, 14.3041f);
        pathInstancePath.lineTo(19.0389f, 12.9234f);
        pathInstancePath.lineTo(19.8799f, 16.0238f);
        pathInstancePath.cubicTo(19.9642f, 16.3401f, 19.775f, 16.6729f, 19.4469f, 16.7591f);
        pathInstancePath.close();
        pathInstancePath.moveTo(19.4455f, 7.28081f);
        pathInstancePath.lineTo(16.3056f, 6.44794f);
        pathInstancePath.lineTo(16.2977f, 9.21629f);
        pathInstancePath.cubicTo(16.2982f, 9.43071f, 16.4171f, 9.63149f, 16.6037f, 9.73623f);
        pathInstancePath.lineTo(19.0389f, 11.1168f);
        pathInstancePath.lineTo(19.8792f, 8.01893f);
        pathInstancePath.cubicTo(19.965f, 7.69858f, 19.7644f, 7.36457f, 19.4455f, 7.28081f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
