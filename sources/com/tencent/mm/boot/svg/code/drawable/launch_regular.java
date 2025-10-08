package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class launch_regular extends c {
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
        pathInstancePath.moveTo(9.67988f, 9.79263f);
        pathInstancePath.lineTo(7.71523f, 9.79263f);
        pathInstancePath.cubicTo(7.04443f, 9.79263f, 6.50002f, 10.3365f, 6.5f, 11.0073f);
        pathInstancePath.lineTo(6.5f, 16.7506f);
        pathInstancePath.cubicTo(6.50033f, 17.4407f, 7.06024f, 18.0004f, 7.75039f, 18.0004f);
        pathInstancePath.lineTo(13.4932f, 18.0004f);
        pathInstancePath.cubicTo(14.1638f, 18.0003f, 14.7082f, 17.4564f, 14.7084f, 16.7858f);
        pathInstancePath.lineTo(14.7084f, 14.8206f);
        pathInstancePath.lineTo(16.2084f, 14.8206f);
        pathInstancePath.lineTo(16.2084f, 16.7858f);
        pathInstancePath.cubicTo(16.2082f, 18.2848f, 14.9922f, 19.5003f, 13.4932f, 19.5004f);
        pathInstancePath.lineTo(7.75039f, 19.5004f);
        pathInstancePath.cubicTo(6.23181f, 19.5004f, 5.00033f, 18.2691f, 5.0f, 16.7506f);
        pathInstancePath.lineTo(5.0f, 11.0073f);
        pathInstancePath.cubicTo(5.00002f, 9.50804f, 6.216f, 8.29263f, 7.71523f, 8.29263f);
        pathInstancePath.lineTo(9.67988f, 8.29263f);
        pathInstancePath.lineTo(9.67988f, 9.79263f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(18.0002f, 5.75024f);
        pathInstancePath2.cubicTo(18.0395f, 5.75026f, 18.078f, 5.75378f, 18.1156f, 5.75962f);
        pathInstancePath2.cubicTo(18.1264f, 5.76129f, 18.1372f, 5.76276f, 18.1479f, 5.76489f);
        pathInstancePath2.cubicTo(18.188f, 5.77293f, 18.2269f, 5.78413f, 18.2645f, 5.79829f);
        pathInstancePath2.cubicTo(18.2717f, 5.80101f, 18.279f, 5.80355f, 18.2861f, 5.80649f);
        pathInstancePath2.cubicTo(18.2985f, 5.81161f, 18.3104f, 5.81774f, 18.3225f, 5.82349f);
        pathInstancePath2.cubicTo(18.3325f, 5.82825f, 18.3425f, 5.8329f, 18.3523f, 5.83813f);
        pathInstancePath2.cubicTo(18.3754f, 5.85045f, 18.3981f, 5.8634f, 18.4197f, 5.87798f);
        pathInstancePath2.lineTo(18.4736f, 5.91841f);
        pathInstancePath2.cubicTo(18.4932f, 5.93437f, 18.5122f, 5.95173f, 18.5305f, 5.96997f);
        pathInstancePath2.cubicTo(18.6137f, 6.05326f, 18.6721f, 6.15158f, 18.708f, 6.25591f);
        pathInstancePath2.cubicTo(18.7108f, 6.26414f, 18.7142f, 6.27216f, 18.7168f, 6.28052f);
        pathInstancePath2.cubicTo(18.72f, 6.29114f, 18.7222f, 6.30201f, 18.725f, 6.31274f);
        pathInstancePath2.cubicTo(18.7287f, 6.32711f, 18.7327f, 6.34142f, 18.7355f, 6.3561f);
        pathInstancePath2.cubicTo(18.7448f, 6.4037f, 18.7502f, 6.45193f, 18.7502f, 6.50024f);
        pathInstancePath2.lineTo(18.7502f, 11.1233f);
        pathInstancePath2.cubicTo(18.7499f, 11.5371f, 18.414f, 11.8731f, 18.0002f, 11.8733f);
        pathInstancePath2.cubicTo(17.5862f, 11.8733f, 17.2505f, 11.5372f, 17.2502f, 11.1233f);
        pathInstancePath2.lineTo(17.2502f, 8.31021f);
        pathInstancePath2.lineTo(11.1336f, 14.4268f);
        pathInstancePath2.cubicTo(10.8407f, 14.7194f, 10.3659f, 14.7195f, 10.073f, 14.4268f);
        pathInstancePath2.cubicTo(9.78037f, 14.134f, 9.78047f, 13.6591f, 10.073f, 13.3663f);
        pathInstancePath2.lineTo(16.1896f, 7.25024f);
        pathInstancePath2.lineTo(13.3771f, 7.25024f);
        pathInstancePath2.cubicTo(12.963f, 7.25024f, 12.6273f, 6.91435f, 12.6271f, 6.50024f);
        pathInstancePath2.cubicTo(12.6271f, 6.08603f, 12.9629f, 5.75024f, 13.3771f, 5.75024f);
        pathInstancePath2.lineTo(18.0002f, 5.75024f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
