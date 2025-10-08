package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_webview_custom_menu_pdd_profile extends c {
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
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(12.0f, 3.09996f);
                pathInstancePath.cubicTo(10.0762f, 3.09996f, 8.51665f, 4.6595f, 8.51665f, 6.5833f);
                pathInstancePath.cubicTo(8.51665f, 8.50709f, 10.0762f, 10.0666f, 12.0f, 10.0666f);
                pathInstancePath.cubicTo(13.9238f, 10.0666f, 15.4833f, 8.50709f, 15.4833f, 6.5833f);
                pathInstancePath.cubicTo(15.4833f, 4.6595f, 13.9238f, 3.09996f, 12.0f, 3.09996f);
                pathInstancePath.close();
                pathInstancePath.moveTo(7.31665f, 6.5833f);
                pathInstancePath.cubicTo(7.31665f, 3.99676f, 9.41345f, 1.89996f, 12.0f, 1.89996f);
                pathInstancePath.cubicTo(14.5865f, 1.89996f, 16.6833f, 3.99676f, 16.6833f, 6.5833f);
                pathInstancePath.cubicTo(16.6833f, 9.16983f, 14.5865f, 11.2666f, 12.0f, 11.2666f);
                pathInstancePath.cubicTo(9.41345f, 11.2666f, 7.31665f, 9.16983f, 7.31665f, 6.5833f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-436207616);
                paintInstancePaint4.setColor(-436207616);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(13.5138f, 13.2f);
                pathInstancePath2.lineTo(10.4861f, 13.2f);
                pathInstancePath2.cubicTo(9.34987f, 13.2f, 8.91093f, 13.2033f, 8.54112f, 13.2588f);
                pathInstancePath2.cubicTo(6.61631f, 13.5481f, 5.00492f, 14.8691f, 4.3438f, 16.6998f);
                pathInstancePath2.cubicTo(4.21678f, 17.0516f, 4.12749f, 17.4813f, 3.90465f, 18.5955f);
                pathInstancePath2.cubicTo(3.77471f, 19.2452f, 3.75003f, 19.3978f, 3.74952f, 19.493f);
                pathInstancePath2.cubicTo(3.74617f, 20.118f, 4.18794f, 20.6568f, 4.80139f, 20.7761f);
                pathInstancePath2.cubicTo(4.89485f, 20.7943f, 5.04933f, 20.8f, 5.71187f, 20.8f);
                pathInstancePath2.lineTo(18.2881f, 20.8f);
                pathInstancePath2.cubicTo(18.9506f, 20.8f, 19.1051f, 20.7943f, 19.1986f, 20.7761f);
                pathInstancePath2.cubicTo(19.812f, 20.6568f, 20.2538f, 20.118f, 20.2505f, 19.493f);
                pathInstancePath2.cubicTo(20.25f, 19.3978f, 20.2253f, 19.2452f, 20.0953f, 18.5955f);
                pathInstancePath2.cubicTo(19.8725f, 17.4813f, 19.7832f, 17.0516f, 19.6562f, 16.6998f);
                pathInstancePath2.cubicTo(18.9951f, 14.8691f, 17.3837f, 13.5481f, 15.4589f, 13.2588f);
                pathInstancePath2.cubicTo(15.089f, 13.2033f, 14.6501f, 13.2f, 13.5138f, 13.2f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(3.21514f, 16.2922f);
                pathInstancePath2.cubicTo(3.05019f, 16.749f, 2.94277f, 17.2861f, 2.72795f, 18.3602f);
                pathInstancePath2.cubicTo(2.60987f, 18.9506f, 2.55083f, 19.2458f, 2.54954f, 19.4866f);
                pathInstancePath2.cubicTo(2.54309f, 20.6884f, 3.39266f, 21.7247f, 4.57237f, 21.954f);
                pathInstancePath2.cubicTo(4.80872f, 22.0f, 5.10977f, 22.0f, 5.71187f, 22.0f);
                pathInstancePath2.lineTo(18.2881f, 22.0f);
                pathInstancePath2.cubicTo(18.8902f, 22.0f, 19.1913f, 22.0f, 19.4276f, 21.954f);
                pathInstancePath2.cubicTo(20.6073f, 21.7247f, 21.4569f, 20.6884f, 21.4504f, 19.4866f);
                pathInstancePath2.cubicTo(21.4492f, 19.2458f, 21.3901f, 18.9506f, 21.272f, 18.3602f);
                pathInstancePath2.lineTo(21.272f, 18.3602f);
                pathInstancePath2.cubicTo(21.0572f, 17.2861f, 20.9498f, 16.749f, 20.7848f, 16.2922f);
                pathInstancePath2.cubicTo(19.974f, 14.047f, 17.9978f, 12.4269f, 15.6372f, 12.0722f);
                pathInstancePath2.cubicTo(15.1569f, 12.0f, 14.6092f, 12.0f, 13.5138f, 12.0f);
                pathInstancePath2.lineTo(10.4861f, 12.0f);
                pathInstancePath2.cubicTo(9.39076f, 12.0f, 8.84306f, 12.0f, 8.3628f, 12.0722f);
                pathInstancePath2.cubicTo(6.00218f, 12.4269f, 4.02594f, 14.047f, 3.21514f, 16.2922f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
