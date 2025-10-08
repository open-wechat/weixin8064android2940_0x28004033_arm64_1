package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_brand_change_language extends c {
    private final int width = 33;
    private final int height = 33;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 33;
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
        pathInstancePath.moveTo(6.06387f, 6.35f);
        pathInstancePath.lineTo(6.06387f, 27.15f);
        pathInstancePath.lineTo(26.8639f, 27.15f);
        pathInstancePath.lineTo(26.8639f, 6.35f);
        pathInstancePath.lineTo(6.06387f, 6.35f);
        pathInstancePath.close();
        pathInstancePath.moveTo(5.7972f, 4.75f);
        pathInstancePath.cubicTo(5.06082f, 4.75f, 4.46387f, 5.34695f, 4.46387f, 6.08333f);
        pathInstancePath.lineTo(4.46387f, 27.4167f);
        pathInstancePath.cubicTo(4.46387f, 28.153f, 5.06082f, 28.75f, 5.7972f, 28.75f);
        pathInstancePath.lineTo(27.1305f, 28.75f);
        pathInstancePath.cubicTo(27.8669f, 28.75f, 28.4639f, 28.153f, 28.4639f, 27.4167f);
        pathInstancePath.lineTo(28.4639f, 6.08333f);
        pathInstancePath.cubicTo(28.4639f, 5.34695f, 27.8669f, 4.75f, 27.1305f, 4.75f);
        pathInstancePath.lineTo(5.7972f, 4.75f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(16.464f, 12.0346f);
        pathInstancePath2.cubicTo(13.8598f, 12.0346f, 11.7486f, 14.1458f, 11.7486f, 16.75f);
        pathInstancePath2.lineTo(9.79736f, 16.75f);
        pathInstancePath2.cubicTo(9.79736f, 13.0681f, 12.7821f, 10.0834f, 16.464f, 10.0834f);
        pathInstancePath2.cubicTo(18.0332f, 10.0834f, 19.4752f, 10.6257f, 20.6134f, 11.5319f);
        pathInstancePath2.lineTo(20.6134f, 10.3333f);
        pathInstancePath2.lineTo(22.5646f, 10.3333f);
        pathInstancePath2.lineTo(22.5646f, 13.9918f);
        pathInstancePath2.cubicTo(22.5646f, 14.5307f, 22.1278f, 14.9675f, 21.589f, 14.9675f);
        pathInstancePath2.lineTo(17.9305f, 14.9675f);
        pathInstancePath2.lineTo(17.9305f, 13.0162f);
        pathInstancePath2.lineTo(19.3446f, 13.0162f);
        pathInstancePath2.cubicTo(18.5475f, 12.4003f, 17.5483f, 12.0346f, 16.464f, 12.0346f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(16.4642f, 21.4655f);
        pathInstancePath3.cubicTo(19.0685f, 21.4655f, 21.1796f, 19.3543f, 21.1796f, 16.75f);
        pathInstancePath3.lineTo(23.1309f, 16.75f);
        pathInstancePath3.cubicTo(23.1309f, 20.4319f, 20.1461f, 23.4167f, 16.4642f, 23.4167f);
        pathInstancePath3.cubicTo(14.8995f, 23.4167f, 13.4609f, 22.8772f, 12.3242f, 21.9756f);
        pathInstancePath3.lineTo(12.3242f, 23.008f);
        pathInstancePath3.lineTo(10.373f, 23.008f);
        pathInstancePath3.lineTo(10.373f, 19.3494f);
        pathInstancePath3.cubicTo(10.373f, 18.8106f, 10.8098f, 18.3738f, 11.3486f, 18.3738f);
        pathInstancePath3.lineTo(15.0071f, 18.3738f);
        pathInstancePath3.lineTo(15.0071f, 20.3251f);
        pathInstancePath3.lineTo(13.389f, 20.3251f);
        pathInstancePath3.cubicTo(14.2152f, 21.0366f, 15.2897f, 21.4655f, 16.4642f, 21.4655f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
