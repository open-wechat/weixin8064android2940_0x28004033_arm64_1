package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class voice_input_icon_festival extends c {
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-1);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 12.0f);
        pathInstancePath.cubicTo(0.0f, 5.3725824f, 5.3725824f, 0.0f, 12.0f, 0.0f);
        pathInstancePath.lineTo(12.0f, 0.0f);
        pathInstancePath.cubicTo(18.627419f, 0.0f, 24.0f, 5.3725824f, 24.0f, 12.0f);
        pathInstancePath.lineTo(24.0f, 12.0f);
        pathInstancePath.cubicTo(24.0f, 18.627419f, 18.627419f, 24.0f, 12.0f, 24.0f);
        pathInstancePath.lineTo(12.0f, 24.0f);
        pathInstancePath.cubicTo(5.3725824f, 24.0f, 0.0f, 18.627419f, 0.0f, 12.0f);
        pathInstancePath.lineTo(0.0f, 12.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-5796769);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(8.897905f, 8.756343f);
        pathInstancePath2.lineTo(8.093485f, 8.282515f);
        pathInstancePath2.lineTo(7.7207007f, 8.941259f);
        pathInstancePath2.cubicTo(6.4518085f, 11.183511f, 6.9088583f, 13.968303f, 8.6956f, 15.557907f);
        pathInstancePath2.lineTo(7.811896f, 17.119495f);
        pathInstancePath2.lineTo(9.420736f, 18.067152f);
        pathInstancePath2.lineTo(10.3044405f, 16.505564f);
        pathInstancePath2.lineTo(10.3044405f, 16.505564f);
        pathInstancePath2.cubicTo(12.547149f, 17.289433f, 15.139547f, 16.300861f, 16.40844f, 14.05861f);
        pathInstancePath2.lineTo(16.781223f, 13.399865f);
        pathInstancePath2.lineTo(15.976804f, 12.926036f);
        pathInstancePath2.lineTo(15.604019f, 13.584781f);
        pathInstancePath2.cubicTo(14.407016f, 15.7f, 11.875845f, 16.439146f, 9.999716f, 15.334046f);
        pathInstancePath2.cubicTo(7.966277f, 14.136288f, 7.328117f, 11.530307f, 8.525121f, 9.415088f);
        pathInstancePath2.lineTo(8.897905f, 8.756343f);
        pathInstancePath2.lineTo(8.897905f, 8.756343f);
        pathInstancePath2.lineTo(8.897905f, 8.756343f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(7.6466455f, 17.675043f);
        pathInstancePath2.cubicTo(7.634969f, 17.550129f, 7.7120023f, 17.499817f, 7.8195677f, 17.563177f);
        pathInstancePath2.lineTo(9.04028f, 18.282215f);
        pathInstancePath2.cubicTo(9.147459f, 18.345346f, 9.143215f, 18.438997f, 9.031784f, 18.490932f);
        pathInstancePath2.lineTo(7.9801126f, 18.98109f);
        pathInstancePath2.cubicTo(7.8682413f, 19.033232f, 7.7680407f, 18.973745f, 7.75641f, 18.849323f);
        pathInstancePath2.lineTo(7.6466455f, 17.675043f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(11.453351f, 6.515008f);
        pathInstancePath2.cubicTo(12.2725315f, 5.06744f, 14.091164f, 4.5691423f, 15.512824f, 5.406545f);
        pathInstancePath2.cubicTo(16.934797f, 6.2441325f, 17.421965f, 8.097922f, 16.60164f, 9.547512f);
        pathInstancePath2.lineTo(14.632907f, 13.026451f);
        pathInstancePath2.cubicTo(13.813726f, 14.474019f, 11.995094f, 14.972317f, 10.573434f, 14.134913f);
        pathInstancePath2.cubicTo(9.15146f, 13.297326f, 8.664292f, 11.443537f, 9.484617f, 9.993947f);
        pathInstancePath2.lineTo(11.453351f, 6.515008f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
