package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_icons_filled_top extends c {
    private final int width = 20;
    private final int height = 20;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 20;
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
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(17.296835f, 2.4944706f);
                pathInstancePath.lineTo(18.255894f, 3.4535296f);
                pathInstancePath.cubicTo(18.441393f, 3.6390285f, 18.441393f, 3.939782f, 18.255894f, 4.125281f);
                pathInstancePath.cubicTo(18.234957f, 4.146219f, 18.212107f, 4.165153f, 18.187643f, 4.181836f);
                pathInstancePath.lineTo(15.132125f, 6.265595f);
                pathInstancePath.cubicTo(14.915391f, 6.4134f, 14.619874f, 6.357522f, 14.47207f, 6.1407886f);
                pathInstancePath.cubicTo(14.36151f, 5.9786706f, 14.3620205f, 5.765256f, 14.473352f, 5.603668f);
                pathInstancePath.lineTo(16.56981f, 2.5608506f);
                pathInstancePath.cubicTo(16.718649f, 2.3448253f, 17.01443f, 2.2903595f, 17.230455f, 2.439198f);
                pathInstancePath.cubicTo(17.254215f, 2.4555678f, 17.276432f, 2.4740686f, 17.296835f, 2.4944706f);
                pathInstancePath.close();
                pathInstancePath.moveTo(19.708822f, 6.8773346f);
                pathInstancePath.lineTo(19.917385f, 8.060155f);
                pathInstancePath.cubicTo(19.962938f, 8.318505f, 19.790434f, 8.564868f, 19.532084f, 8.610421f);
                pathInstancePath.cubicTo(19.504852f, 8.615223f, 19.477253f, 8.617638f, 19.4496f, 8.617638f);
                pathInstancePath.lineTo(15.993025f, 8.617638f);
                pathInstancePath.cubicTo(15.73069f, 8.617638f, 15.518025f, 8.404973f, 15.518025f, 8.142638f);
                pathInstancePath.cubicTo(15.518025f, 7.942979f, 15.642881f, 7.764632f, 15.830487f, 7.6963124f);
                pathInstancePath.lineTo(19.0785f, 6.5134916f);
                pathInstancePath.cubicTo(19.324999f, 6.423725f, 19.597597f, 6.5507812f, 19.687363f, 6.7972803f);
                pathInstancePath.cubicTo(19.696835f, 6.823289f, 19.704016f, 6.8500757f, 19.708822f, 6.8773346f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.741262f, 0.8689308f);
                pathInstancePath.lineTo(13.92173f, 1.0770792f);
                pathInstancePath.cubicTo(14.18008f, 1.1226332f, 14.352585f, 1.3689959f, 14.307032f, 1.6273458f);
                pathInstancePath.cubicTo(14.302111f, 1.6552522f, 14.294703f, 1.6826625f, 14.284896f, 1.7092484f);
                pathInstancePath.lineTo(13.104427f, 4.90949f);
                pathInstancePath.cubicTo(13.01364f, 5.155615f, 12.740519f, 5.2815404f, 12.494393f, 5.190753f);
                pathInstancePath.cubicTo(12.307749f, 5.1219053f, 12.18378f, 4.944042f, 12.18378f, 4.745105f);
                pathInstancePath.lineTo(12.18378f, 1.3367145f);
                pathInstancePath.cubicTo(12.18378f, 1.0743792f, 12.396444f, 0.8617145f, 12.658779f, 0.8617145f);
                pathInstancePath.cubicTo(12.686431f, 0.8617145f, 12.71403f, 0.86412907f, 12.741262f, 0.8689308f);
                pathInstancePath.close();
                pathInstancePath.moveTo(6.85f, 16.382578f);
                pathInstancePath.lineTo(5.3596196f, 17.816793f);
                pathInstancePath.cubicTo(5.1057787f, 18.06107f, 4.6942215f, 18.06107f, 4.4403806f, 17.816793f);
                pathInstancePath.cubicTo(4.318482f, 17.69949f, 4.25f, 17.54039f, 4.25f, 17.374495f);
                pathInstancePath.lineTo(4.25f, 16.382578f);
                pathInstancePath.lineTo(1.975f, 16.382578f);
                pathInstancePath.cubicTo(1.4365224f, 16.382578f, 1.0f, 15.962505f, 1.0f, 15.44432f);
                pathInstancePath.lineTo(1.0f, 7.507971f);
                pathInstancePath.cubicTo(1.0f, 6.9897857f, 1.4365224f, 6.569713f, 1.975f, 6.569713f);
                pathInstancePath.lineTo(13.025f, 6.569713f);
                pathInstancePath.cubicTo(13.5634775f, 6.569713f, 14.0f, 6.9897857f, 14.0f, 7.507971f);
                pathInstancePath.lineTo(14.0f, 15.44432f);
                pathInstancePath.cubicTo(14.0f, 15.962505f, 13.5634775f, 16.382578f, 13.025f, 16.382578f);
                pathInstancePath.lineTo(6.85f, 16.382578f);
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
