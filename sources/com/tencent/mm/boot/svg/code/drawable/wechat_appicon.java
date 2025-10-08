package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import com.tencent.wxmm.v2helper;
import ev4.c;

/* loaded from: classes12.dex */
public class wechat_appicon extends c {
    private final int width = v2helper.VOIP_ENC_HEIGHT_LV1;
    private final int height = v2helper.VOIP_ENC_HEIGHT_LV1;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = v2helper.VOIP_ENC_HEIGHT_LV1;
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
                pathInstancePath.moveTo(34.0f, 149.90361f);
                pathInstancePath.cubicTo(34.0f, 176.09787f, 48.20221f, 199.87598f, 70.5679f, 216.00713f);
                pathInstancePath.cubicTo(72.2153f, 217.21967f, 73.09682f, 218.60667f, 73.09616f, 220.93523f);
                pathInstancePath.cubicTo(73.09669f, 221.57909f, 73.00636f, 222.2616f, 72.82791f, 223.09119f);
                pathInstancePath.lineTo(68.45821f, 241.32338f);
                pathInstancePath.lineTo(68.45821f, 241.32338f);
                pathInstancePath.cubicTo(68.1624f, 242.49634f, 67.696075f, 243.27773f, 67.75499f, 244.13629f);
                pathInstancePath.cubicTo(67.696075f, 246.08324f, 69.26602f, 247.65244f, 71.27113f, 247.65244f);
                pathInstancePath.cubicTo(71.97204f, 247.65244f, 72.596504f, 247.36713f, 73.38082f, 246.9492f);
                pathInstancePath.lineTo(96.58737f, 233.58786f);
                pathInstancePath.cubicTo(98.056656f, 232.69884f, 99.705894f, 232.24063f, 100.81911f, 232.24063f);
                pathInstancePath.cubicTo(101.93233f, 232.24063f, 103.79032f, 232.58623f, 105.02612f, 232.88463f);
                pathInstancePath.cubicTo(115.784966f, 235.63449f, 127.401535f, 237.35384f, 139.48434f, 237.104f);
                pathInstancePath.cubicTo(141.37552f, 237.35384f, 143.3041f, 237.30379f, 145.11017f, 237.104f);
                pathInstancePath.cubicTo(142.93292f, 230.37633f, 141.68149f, 223.17357f, 141.59402f, 216.00713f);
                pathInstancePath.cubicTo(141.68149f, 171.568f, 184.7295f, 135.76443f, 237.93639f, 135.83904f);
                pathInstancePath.cubicTo(239.76025f, 135.76443f, 241.66374f, 135.82451f, 243.56221f, 135.83904f);
                pathInstancePath.cubicTo(235.62222f, 94.032f, 192.02998f, 62.0f, 139.48434f, 62.0f);
                pathInstancePath.cubicTo(81.2036f, 62.0f, 34.0f, 101.25728f, 34.0f, 149.90361f);
                pathInstancePath.close();
                pathInstancePath.moveTo(103.61966f, 135.83904f);
                pathInstancePath.cubicTo(95.8509f, 135.83904f, 89.555084f, 129.5438f, 89.555084f, 121.77446f);
                pathInstancePath.cubicTo(89.555084f, 114.00764f, 95.8509f, 107.70988f, 103.61966f, 107.70988f);
                pathInstancePath.cubicTo(111.38843f, 107.70988f, 117.68424f, 114.00764f, 117.68424f, 121.77446f);
                pathInstancePath.cubicTo(117.68424f, 129.5438f, 111.38843f, 135.83904f, 103.61966f, 135.83904f);
                pathInstancePath.close();
                pathInstancePath.moveTo(237.93639f, 142.87132f);
                pathInstancePath.cubicTo(286.48123f, 142.87132f, 325.84f, 175.58182f, 325.84f, 216.00713f);
                pathInstancePath.cubicTo(325.84f, 237.94698f, 313.99673f, 257.766f, 295.60117f, 270.85898f);
                pathInstancePath.cubicTo(293.9761f, 272.22168f, 293.22433f, 273.7804f, 293.22433f, 275.23184f);
                pathInstancePath.cubicTo(293.22433f, 276.6833f, 293.31876f, 277.1246f, 293.49146f, 277.89127f);
                pathInstancePath.lineTo(293.91864f, 279.72702f);
                pathInstancePath.cubicTo(295.19144f, 285.05353f, 297.0894f, 291.95926f, 297.27335f, 292.58093f);
                pathInstancePath.lineTo(297.52615f, 293.4125f);
                pathInstancePath.cubicTo(297.64383f, 293.83292f, 297.73126f, 294.27014f, 297.71085f, 294.76877f);
                pathInstancePath.cubicTo(297.74487f, 296.27277f, 296.4376f, 297.5817f, 294.89792f, 297.5817f);
                pathInstancePath.cubicTo(294.2991f, 297.5817f, 293.84036f, 297.4183f, 293.19815f, 297.09305f);
                pathInstancePath.lineTo(292.78824f, 296.87845f);
                pathInstancePath.lineTo(273.80106f, 285.6268f);
                pathInstancePath.lineTo(272.9753f, 285.19626f);
                pathInstancePath.cubicTo(271.84116f, 284.6254f, 270.5732f, 284.12613f, 269.15796f, 284.40378f);
                pathInstancePath.lineTo(267.4173f, 284.7566f);
                pathInstancePath.cubicTo(267.20474f, 284.8057f, 267.0502f, 284.84824f, 266.76877f, 284.92355f);
                pathInstancePath.cubicTo(257.6509f, 287.56833f, 247.96552f, 288.99738f, 237.93639f, 289.14294f);
                pathInstancePath.cubicTo(189.38904f, 288.99738f, 150.03278f, 256.2869f, 150.03278f, 216.00713f);
                pathInstancePath.cubicTo(150.03278f, 175.58182f, 189.38904f, 142.87132f, 237.93639f, 142.87132f);
                pathInstancePath.close();
                pathInstancePath.moveTo(208.05981f, 180.84569f);
                pathInstancePath.cubicTo(202.18839f, 180.84569f, 197.14911f, 185.88443f, 197.14911f, 191.7564f);
                pathInstancePath.cubicTo(197.14911f, 198.31268f, 202.18839f, 203.34901f, 208.05981f, 203.34901f);
                pathInstancePath.cubicTo(214.61797f, 203.34901f, 219.65244f, 198.31268f, 219.65244f, 191.7564f);
                pathInstancePath.cubicTo(219.65244f, 185.88443f, 214.61797f, 180.84569f, 208.05981f, 180.84569f);
                pathInstancePath.close();
                pathInstancePath.moveTo(266.42783f, 180.84569f);
                pathInstancePath.cubicTo(260.5564f, 180.84569f, 255.5171f, 185.88443f, 255.5171f, 191.7564f);
                pathInstancePath.cubicTo(255.5171f, 198.31268f, 260.5564f, 203.34901f, 266.42783f, 203.34901f);
                pathInstancePath.cubicTo(272.98596f, 203.34901f, 278.02045f, 198.31268f, 278.02045f, 191.7564f);
                pathInstancePath.cubicTo(278.02045f, 185.88443f, 272.98596f, 180.84569f, 266.42783f, 180.84569f);
                pathInstancePath.close();
                pathInstancePath.moveTo(173.94255f, 107.70988f);
                pathInstancePath.cubicTo(181.70937f, 107.70988f, 188.00713f, 114.00764f, 188.00713f, 121.77446f);
                pathInstancePath.cubicTo(188.00713f, 129.5438f, 181.70937f, 135.83904f, 173.94255f, 135.83904f);
                pathInstancePath.cubicTo(166.17323f, 135.83904f, 159.87798f, 129.5438f, 159.87798f, 121.77446f);
                pathInstancePath.cubicTo(159.87798f, 114.00764f, 166.17323f, 107.70988f, 173.94255f, 107.70988f);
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
