package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_black_list_on_light extends c {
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
                Matrix matrixInstanceMatrix = c.instanceMatrix(looper);
                float[] fArrInstanceMatrixArray = c.instanceMatrixArray(looper);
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
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 3.0f, 0.0f, 1.0f, 3.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(17.99998f, 5.33361f);
                pathInstancePath.cubicTo(17.99998f, 2.39064f, 15.61218f, 0.0f, 12.66668f, 0.0f);
                pathInstancePath.cubicTo(9.72718f, 0.0f, 7.33338f, 2.38756f, 7.33338f, 5.33277f);
                pathInstancePath.lineTo(7.33338f, 7.6124f);
                pathInstancePath.cubicTo(7.33338f, 9.1327f, 8.12838f, 11.3044f, 9.10918f, 12.4669f);
                pathInstancePath.lineTo(9.59128f, 13.0382f);
                pathInstancePath.cubicTo(10.38168f, 13.975f, 10.12718f, 15.1581f, 9.03258f, 15.6922f);
                pathInstancePath.lineTo(1.48546f, 19.3751f);
                pathInstancePath.cubicTo(0.6642f, 19.7759f, 0.0f, 20.8405f, 0.0f, 21.754f);
                pathInstancePath.lineTo(0.0f, 22.6688f);
                pathInstancePath.cubicTo(0.0f, 23.4077f, 0.59781f, 24.0f, 1.33524f, 24.0f);
                pathInstancePath.lineTo(12.66538f, 24.0f);
                pathInstancePath.lineTo(12.66538f, 23.9513f);
                pathInstancePath.cubicTo(12.42008f, 23.4596f, 12.22248f, 22.9401f, 12.07838f, 22.3987f);
                pathInstancePath.lineTo(1.6f, 22.4f);
                pathInstancePath.lineTo(1.6f, 21.92f);
                pathInstancePath.lineTo(1.61064f, 21.6534f);
                pathInstancePath.lineTo(1.64258f, 21.5214f);
                pathInstancePath.cubicTo(1.73377f, 21.2581f, 1.96384f, 20.922f, 2.18715f, 20.813f);
                pathInstancePath.lineTo(9.72108f, 17.1368f);
                pathInstancePath.lineTo(9.94908f, 17.0169f);
                pathInstancePath.cubicTo(11.81008f, 15.9607f, 12.21588f, 13.6678f, 10.81418f, 12.0064f);
                pathInstancePath.lineTo(10.31818f, 11.4177f);
                pathInstancePath.lineTo(10.14148f, 11.1868f);
                pathInstancePath.cubicTo(9.48058f, 10.2478f, 8.93338f, 8.6476f, 8.93338f, 7.6124f);
                pathInstancePath.lineTo(8.93368f, 5.31508f);
                pathInstancePath.lineTo(8.94358f, 5.05488f);
                pathInstancePath.cubicTo(9.08718f, 3.11507f, 10.71158f, 1.6f, 12.66668f, 1.6f);
                pathInstancePath.cubicTo(14.72728f, 1.6f, 16.39998f, 3.27304f, 16.39998f, 5.33361f);
                pathInstancePath.lineTo(16.39948f, 7.6361f);
                pathInstancePath.lineTo(16.38548f, 7.9255f);
                pathInstancePath.cubicTo(16.28448f, 9.066f, 15.66758f, 10.6471f, 15.00118f, 11.4371f);
                pathInstancePath.lineTo(14.52848f, 11.997f);
                pathInstancePath.lineTo(14.36838f, 12.1988f);
                pathInstancePath.cubicTo(13.87638f, 12.8617f, 13.65658f, 13.6055f, 13.68428f, 14.3238f);
                pathInstancePath.lineTo(14.32118f, 14.3237f);
                pathInstancePath.cubicTo(14.68778f, 13.9692f, 15.08698f, 13.6484f, 15.51398f, 13.366f);
                pathInstancePath.cubicTo(15.57688f, 13.255f, 15.65288f, 13.146f, 15.74208f, 13.0402f);
                pathInstancePath.lineTo(16.22408f, 12.4688f);
                pathInstancePath.cubicTo(17.20128f, 11.3105f, 17.99998f, 9.1324f, 17.99998f, 7.6136f);
                pathInstancePath.lineTo(17.99998f, 5.33361f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-372399);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(19.96748f, 13.5f);
                pathInstancePath2.cubicTo(23.64938f, 13.5f, 26.63408f, 16.4848f, 26.63408f, 20.1667f);
                pathInstancePath2.cubicTo(26.63408f, 23.8486f, 23.64938f, 26.8333f, 19.96748f, 26.8333f);
                pathInstancePath2.cubicTo(16.28558f, 26.8333f, 13.30078f, 23.8486f, 13.30078f, 20.1667f);
                pathInstancePath2.cubicTo(13.30078f, 16.4848f, 16.28558f, 13.5f, 19.96748f, 13.5f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(16.08298f, 16.9131f);
                pathInstancePath2.cubicTo(15.34488f, 17.7933f, 14.90038f, 18.9281f, 14.90038f, 20.1668f);
                pathInstancePath2.cubicTo(14.90038f, 22.965f, 17.16878f, 25.2334f, 19.96708f, 25.2334f);
                pathInstancePath2.cubicTo(21.20568f, 25.2334f, 22.34048f, 24.789f, 23.22068f, 24.0508f);
                pathInstancePath2.lineTo(16.08298f, 16.9131f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(17.29428f, 15.8616f);
                pathInstancePath2.lineTo(24.27218f, 22.8396f);
                pathInstancePath2.cubicTo(24.75488f, 22.0637f, 25.03368f, 21.1478f, 25.03368f, 20.1668f);
                pathInstancePath2.cubicTo(25.03368f, 17.3685f, 22.76528f, 15.1001f, 19.96708f, 15.1001f);
                pathInstancePath2.cubicTo(18.98608f, 15.1001f, 18.07008f, 15.3789f, 17.29428f, 15.8616f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
