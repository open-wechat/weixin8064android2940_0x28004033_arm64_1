package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class webview_ting_entry extends c {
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
                pathInstancePath.moveTo(4.60509f, 12.2674f);
                pathInstancePath.cubicTo(4.65582f, 10.4426f, 5.14541f, 8.77261f, 5.98087f, 7.4265f);
                pathInstancePath.cubicTo(7.25773f, 5.3692f, 9.34844f, 4.0501f, 12.0008f, 4.0501f);
                pathInstancePath.cubicTo(14.6736f, 4.0501f, 16.7582f, 5.2674f, 18.0247f, 7.25277f);
                pathInstancePath.cubicTo(18.8799f, 8.59346f, 19.3752f, 10.3079f, 19.3999f, 12.2686f);
                pathInstancePath.cubicTo(19.1346f, 12.1059f, 18.8306f, 11.9958f, 18.5002f, 11.9552f);
                pathInstancePath.cubicTo(17.3233f, 11.8107f, 16.2368f, 12.6063f, 16.0191f, 13.7719f);
                pathInstancePath.lineTo(15.3738f, 17.2278f);
                pathInstancePath.cubicTo(15.1361f, 18.5011f, 16.022f, 19.711f, 17.3076f, 19.8689f);
                pathInstancePath.cubicTo(18.4846f, 20.0134f, 19.5711f, 19.2179f, 19.7888f, 18.0522f);
                pathInstancePath.lineTo(20.2513f, 15.5747f);
                pathInstancePath.lineTo(20.2554f, 15.5756f);
                pathInstancePath.cubicTo(20.3259f, 15.2462f, 20.3854f, 14.9195f, 20.4341f, 14.5961f);
                pathInstancePath.cubicTo(20.4457f, 14.5338f, 20.4546f, 14.4716f, 20.461f, 14.4097f);
                pathInstancePath.cubicTo(20.878f, 11.3913f, 20.3492f, 8.66553f, 19.0364f, 6.60743f);
                pathInstancePath.cubicTo(17.5471f, 4.2728f, 15.079f, 2.8501f, 12.0008f, 2.8501f);
                pathInstancePath.cubicTo(8.90222f, 2.8501f, 6.44009f, 4.411f, 4.96128f, 6.7937f);
                pathInstancePath.cubicTo(3.4913f, 9.16217f, 2.99932f, 12.3237f, 3.74588f, 15.5748f);
                pathInstancePath.lineTo(4.20905f, 18.0554f);
                pathInstancePath.cubicTo(4.42671f, 19.2211f, 5.51321f, 20.0166f, 6.69019f, 19.8721f);
                pathInstancePath.cubicTo(7.97586f, 19.7143f, 8.86174f, 18.5044f, 8.62399f, 17.2311f);
                pathInstancePath.lineTo(7.97872f, 13.7752f);
                pathInstancePath.cubicTo(7.76106f, 12.6095f, 6.67457f, 11.814f, 5.49758f, 11.9585f);
                pathInstancePath.cubicTo(5.17017f, 11.9987f, 4.86869f, 12.1071f, 4.60509f, 12.2674f);
                pathInstancePath.close();
                pathInstancePath.moveTo(19.2684f, 14.2738f);
                pathInstancePath.cubicTo(19.2628f, 14.3141f, 19.2569f, 14.3544f, 19.2509f, 14.3948f);
                pathInstancePath.lineTo(18.6091f, 17.8319f);
                pathInstancePath.cubicTo(18.5078f, 18.3747f, 18.0019f, 18.7451f, 17.4539f, 18.6778f);
                pathInstancePath.cubicTo(16.8552f, 18.6043f, 16.4427f, 18.041f, 16.5534f, 17.4481f);
                pathInstancePath.lineTo(17.1987f, 13.9922f);
                pathInstancePath.cubicTo(17.3001f, 13.4494f, 17.806f, 13.079f, 18.354f, 13.1463f);
                pathInstancePath.cubicTo(18.9181f, 13.2156f, 19.3169f, 13.7198f, 19.2684f, 14.2738f);
                pathInstancePath.close();
                pathInstancePath.moveTo(6.7991f, 13.9954f);
                pathInstancePath.lineTo(7.44438f, 17.4513f);
                pathInstancePath.cubicTo(7.55508f, 18.0442f, 7.14259f, 18.6076f, 6.54395f, 18.6811f);
                pathInstancePath.cubicTo(5.99591f, 18.7483f, 5.49001f, 18.3779f, 5.38867f, 17.8352f);
                pathInstancePath.lineTo(4.74339f, 14.3793f);
                pathInstancePath.cubicTo(4.63269f, 13.7864f, 5.04518f, 13.223f, 5.64382f, 13.1495f);
                pathInstancePath.cubicTo(6.19186f, 13.0822f, 6.69776f, 13.4527f, 6.7991f, 13.9954f);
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
