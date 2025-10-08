package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class mass_send_icon extends c {
    private final int width = 480;
    private final int height = 480;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 480;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-12206054);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(172.1131f, 158.48434f);
        pathInstancePath.cubicTo(170.05316f, 158.1662f, 167.92174f, 158.0f, 165.72351f, 158.0f);
        pathInstancePath.cubicTo(140.01566f, 158.0f, 123.447014f, 180.72963f, 123.447014f, 203.41473f);
        pathInstancePath.cubicTo(123.447014f, 225.27332f, 130.86368f, 230.84035f, 139.55563f, 243.80075f);
        pathInstancePath.cubicTo(151.07164f, 260.9691f, 133.30182f, 268.42276f, 124.72742f, 273.15573f);
        pathInstancePath.cubicTo(93.9516f, 290.1507f, 80.0f, 296.73767f, 80.0f, 305.5781f);
        pathInstancePath.lineTo(80.0f, 316.63174f);
        pathInstancePath.cubicTo(80.0f, 320.7442f, 82.90328f, 324.0f, 87.454994f, 324.0f);
        pathInstancePath.lineTo(106.0f, 324.0f);
        pathInstancePath.lineTo(106.0f, 313.84015f);
        pathInstancePath.cubicTo(106.0f, 303.6577f, 139.99591f, 281.85004f, 175.02455f, 261.5621f);
        pathInstancePath.cubicTo(180.41614f, 258.4394f, 185.67838f, 257.80884f, 188.21204f, 255.71149f);
        pathInstancePath.cubicTo(187.972f, 253.70976f, 188.22223f, 251.50589f, 189.12248f, 249.07043f);
        pathInstancePath.cubicTo(188.03903f, 245.9484f, 185.5458f, 241.54929f, 181.16434f, 235.14435f);
        pathInstancePath.cubicTo(168.40218f, 216.4851f, 167.3978f, 205.0813f, 167.39778f, 191.28004f);
        pathInstancePath.cubicTo(167.39778f, 184.88632f, 167.8619f, 171.26468f, 172.1131f, 158.48434f);
        pathInstancePath.lineTo(172.1131f, 158.48434f);
        pathInstancePath.close();
        pathInstancePath.moveTo(307.8869f, 158.48434f);
        pathInstancePath.cubicTo(309.94684f, 158.1662f, 312.07825f, 158.0f, 314.2765f, 158.0f);
        pathInstancePath.cubicTo(339.98434f, 158.0f, 356.55298f, 180.72963f, 356.55298f, 203.41473f);
        pathInstancePath.cubicTo(356.55298f, 225.27332f, 349.13632f, 230.84035f, 340.44437f, 243.80075f);
        pathInstancePath.cubicTo(328.92834f, 260.9691f, 346.69818f, 268.42276f, 355.27258f, 273.15573f);
        pathInstancePath.cubicTo(386.0484f, 290.1507f, 400.0f, 296.73767f, 400.0f, 305.5781f);
        pathInstancePath.lineTo(400.0f, 316.63174f);
        pathInstancePath.cubicTo(400.0f, 320.7442f, 397.0967f, 324.0f, 392.545f, 324.0f);
        pathInstancePath.lineTo(374.0f, 324.0f);
        pathInstancePath.lineTo(374.0f, 313.84015f);
        pathInstancePath.cubicTo(374.0f, 303.6577f, 340.0041f, 281.85004f, 304.97543f, 261.5621f);
        pathInstancePath.cubicTo(299.58386f, 258.4394f, 294.32162f, 257.80884f, 291.78796f, 255.71149f);
        pathInstancePath.cubicTo(292.028f, 253.70976f, 291.77777f, 251.50589f, 290.8775f, 249.07043f);
        pathInstancePath.cubicTo(291.96097f, 245.9484f, 294.4542f, 241.54929f, 298.83566f, 235.14435f);
        pathInstancePath.cubicTo(311.59784f, 216.4851f, 312.6022f, 205.0813f, 312.6022f, 191.28004f);
        pathInstancePath.cubicTo(312.6022f, 184.88632f, 312.13812f, 171.26468f, 307.8869f, 158.48434f);
        pathInstancePath.lineTo(307.8869f, 158.48434f);
        pathInstancePath.close();
        pathInstancePath.moveTo(281.31888f, 388.0f);
        pathInstancePath.lineTo(444.008f, 388.0f);
        pathInstancePath.cubicTo(455.05103f, 388.0f, 464.0f, 379.04703f, 464.0f, 368.00302f);
        pathInstancePath.lineTo(464.0f, 97.996994f);
        pathInstancePath.cubicTo(464.0f, 86.9641f, 455.04926f, 78.0f, 444.008f, 78.0f);
        pathInstancePath.lineTo(35.992016f, 78.0f);
        pathInstancePath.cubicTo(24.948969f, 78.0f, 16.0f, 86.95296f, 16.0f, 97.996994f);
        pathInstancePath.lineTo(16.0f, 368.00302f);
        pathInstancePath.cubicTo(16.0f, 379.0359f, 24.950731f, 388.0f, 35.992016f, 388.0f);
        pathInstancePath.lineTo(196.66887f, 388.0f);
        pathInstancePath.cubicTo(199.28546f, 390.60144f, 232.7567f, 422.68564f, 234.85847f, 424.65842f);
        pathInstancePath.cubicTo(236.74309f, 426.43124f, 241.24739f, 426.46307f, 243.132f, 424.65842f);
        pathInstancePath.cubicTo(246.00592f, 421.9054f, 279.603f, 389.66174f, 281.26654f, 388.0517f);
        pathInstancePath.cubicTo(281.28433f, 388.03445f, 281.30176f, 388.01724f, 281.31885f, 388.0f);
        pathInstancePath.lineTo(281.31888f, 388.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(185.27148f, 181.28253f);
        pathInstancePath.cubicTo(185.27148f, 210.77846f, 195.04807f, 218.29059f, 206.50572f, 235.77933f);
        pathInstancePath.cubicTo(221.68604f, 258.94623f, 198.26201f, 269.00418f, 186.9593f, 275.39087f);
        pathInstancePath.cubicTo(146.39088f, 298.32385f, 128.0f, 307.21228f, 128.0f, 319.1415f);
        pathInstancePath.lineTo(128.0f, 334.05728f);
        pathInstancePath.cubicTo(128.0f, 339.60663f, 131.82709f, 344.0f, 137.82712f, 344.0f);
        pathInstancePath.lineTo(344.17288f, 344.0f);
        pathInstancePath.cubicTo(350.1729f, 344.0f, 354.0f, 339.60663f, 354.0f, 334.05728f);
        pathInstancePath.lineTo(354.0f, 319.1415f);
        pathInstancePath.cubicTo(354.0f, 307.21228f, 335.60913f, 298.32385f, 295.04068f, 275.39087f);
        pathInstancePath.cubicTo(283.738f, 269.00418f, 260.31396f, 258.94623f, 275.49426f, 235.77933f);
        pathInstancePath.cubicTo(286.95193f, 218.29059f, 296.72852f, 210.77846f, 296.72852f, 181.28253f);
        pathInstancePath.cubicTo(296.72852f, 150.67131f, 274.88788f, 120.0f, 241.0f, 120.0f);
        pathInstancePath.cubicTo(207.11212f, 120.0f, 185.27148f, 150.67131f, 185.27148f, 181.28253f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
