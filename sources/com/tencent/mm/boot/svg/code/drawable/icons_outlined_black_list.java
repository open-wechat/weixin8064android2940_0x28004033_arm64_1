package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;
import x61.a1;

/* loaded from: classes12.dex */
public class icons_outlined_black_list extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 32;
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
                canvas.saveLayerAlpha(null, a1.CTRL_INDEX, 31);
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(22.96748f, 16.5f);
                pathInstancePath.cubicTo(26.64938f, 16.5f, 29.63408f, 19.4848f, 29.63408f, 23.1667f);
                pathInstancePath.cubicTo(29.63408f, 26.8486f, 26.64938f, 29.8333f, 22.96748f, 29.8333f);
                pathInstancePath.cubicTo(19.28558f, 29.8333f, 16.30078f, 26.8486f, 16.30078f, 23.1667f);
                pathInstancePath.cubicTo(16.30078f, 19.4848f, 19.28558f, 16.5f, 22.96748f, 16.5f);
                pathInstancePath.close();
                pathInstancePath.moveTo(19.08298f, 19.9131f);
                pathInstancePath.cubicTo(18.34488f, 20.7933f, 17.90038f, 21.9281f, 17.90038f, 23.1668f);
                pathInstancePath.cubicTo(17.90038f, 25.965f, 20.16878f, 28.2334f, 22.96708f, 28.2334f);
                pathInstancePath.cubicTo(24.20568f, 28.2334f, 25.34048f, 27.789f, 26.22068f, 27.0508f);
                pathInstancePath.lineTo(19.08298f, 19.9131f);
                pathInstancePath.close();
                pathInstancePath.moveTo(15.66668f, 3.0f);
                pathInstancePath.cubicTo(18.61218f, 3.0f, 20.99998f, 5.39064f, 20.99998f, 8.33361f);
                pathInstancePath.lineTo(20.99998f, 8.33361f);
                pathInstancePath.lineTo(20.99998f, 10.6136f);
                pathInstancePath.cubicTo(20.99998f, 12.1324f, 20.20128f, 14.3105f, 19.22408f, 15.4688f);
                pathInstancePath.lineTo(19.22408f, 15.4688f);
                pathInstancePath.lineTo(18.74208f, 16.0402f);
                pathInstancePath.cubicTo(18.65288f, 16.146f, 18.57688f, 16.255f, 18.51398f, 16.366f);
                pathInstancePath.cubicTo(18.08698f, 16.6484f, 17.68778f, 16.9692f, 17.32118f, 17.3237f);
                pathInstancePath.lineTo(17.32118f, 17.3237f);
                pathInstancePath.lineTo(16.68428f, 17.3238f);
                pathInstancePath.cubicTo(16.65658f, 16.6055f, 16.87638f, 15.8617f, 17.36838f, 15.1988f);
                pathInstancePath.lineTo(17.36838f, 15.1988f);
                pathInstancePath.lineTo(17.52848f, 14.997f);
                pathInstancePath.lineTo(18.00118f, 14.4371f);
                pathInstancePath.cubicTo(18.66758f, 13.6471f, 19.28448f, 12.066f, 19.38548f, 10.9255f);
                pathInstancePath.lineTo(19.38548f, 10.9255f);
                pathInstancePath.lineTo(19.39948f, 10.6361f);
                pathInstancePath.lineTo(19.39998f, 8.33361f);
                pathInstancePath.cubicTo(19.39998f, 6.27304f, 17.72728f, 4.6f, 15.66668f, 4.6f);
                pathInstancePath.cubicTo(13.71158f, 4.6f, 12.08718f, 6.11507f, 11.94358f, 8.05488f);
                pathInstancePath.lineTo(11.94358f, 8.05488f);
                pathInstancePath.lineTo(11.93368f, 8.31508f);
                pathInstancePath.lineTo(11.93338f, 10.6124f);
                pathInstancePath.cubicTo(11.93338f, 11.6476f, 12.48058f, 13.2478f, 13.14148f, 14.1868f);
                pathInstancePath.lineTo(13.14148f, 14.1868f);
                pathInstancePath.lineTo(13.31818f, 14.4177f);
                pathInstancePath.lineTo(13.81418f, 15.0064f);
                pathInstancePath.cubicTo(15.21588f, 16.6678f, 14.81008f, 18.9607f, 12.94908f, 20.0169f);
                pathInstancePath.lineTo(12.94908f, 20.0169f);
                pathInstancePath.lineTo(12.72108f, 20.1368f);
                pathInstancePath.lineTo(5.18715f, 23.813f);
                pathInstancePath.cubicTo(4.96384f, 23.922f, 4.73377f, 24.2581f, 4.64258f, 24.5214f);
                pathInstancePath.lineTo(4.64258f, 24.5214f);
                pathInstancePath.lineTo(4.61064f, 24.6534f);
                pathInstancePath.lineTo(4.6f, 24.92f);
                pathInstancePath.lineTo(4.6f, 25.4f);
                pathInstancePath.lineTo(15.07838f, 25.3987f);
                pathInstancePath.cubicTo(15.22248f, 25.9401f, 15.42008f, 26.4596f, 15.66538f, 26.9513f);
                pathInstancePath.lineTo(15.66538f, 26.9513f);
                pathInstancePath.lineTo(15.66538f, 27.0f);
                pathInstancePath.lineTo(4.33524f, 27.0f);
                pathInstancePath.cubicTo(3.59781f, 27.0f, 3.0f, 26.4077f, 3.0f, 25.6688f);
                pathInstancePath.lineTo(3.0f, 25.6688f);
                pathInstancePath.lineTo(3.0f, 24.754f);
                pathInstancePath.cubicTo(3.0f, 23.8405f, 3.6642f, 22.7759f, 4.48546f, 22.3751f);
                pathInstancePath.lineTo(4.48546f, 22.3751f);
                pathInstancePath.lineTo(12.03258f, 18.6922f);
                pathInstancePath.cubicTo(13.12718f, 18.1581f, 13.38168f, 16.975f, 12.59128f, 16.0382f);
                pathInstancePath.lineTo(12.59128f, 16.0382f);
                pathInstancePath.lineTo(12.10918f, 15.4669f);
                pathInstancePath.cubicTo(11.12838f, 14.3044f, 10.33338f, 12.1327f, 10.33338f, 10.6124f);
                pathInstancePath.lineTo(10.33338f, 10.6124f);
                pathInstancePath.lineTo(10.33338f, 8.33277f);
                pathInstancePath.cubicTo(10.33338f, 5.38756f, 12.72718f, 3.0f, 15.66668f, 3.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(22.96708f, 18.1001f);
                pathInstancePath.cubicTo(21.98608f, 18.1001f, 21.07008f, 18.3789f, 20.29428f, 18.8616f);
                pathInstancePath.lineTo(27.27218f, 25.8396f);
                pathInstancePath.cubicTo(27.75488f, 25.0637f, 28.03368f, 24.1478f, 28.03368f, 23.1668f);
                pathInstancePath.cubicTo(28.03368f, 20.3685f, 25.76528f, 18.1001f, 22.96708f, 18.1001f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
