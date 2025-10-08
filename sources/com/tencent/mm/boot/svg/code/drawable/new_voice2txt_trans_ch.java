package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class new_voice2txt_trans_ch extends c {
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
                pathInstancePath.moveTo(4.80591f, 6.76088f);
                pathInstancePath.lineTo(4.80591f, 8.47756f);
                pathInstancePath.lineTo(7.31489f, 8.47756f);
                pathInstancePath.cubicTo(8.00816f, 10.871f, 9.24615f, 12.9673f, 11.0288f, 14.783f);
                pathInstancePath.cubicTo(9.31217f, 16.2356f, 7.13332f, 17.292f, 4.50879f, 17.9688f);
                pathInstancePath.lineTo(5.43315f, 19.4874f);
                pathInstancePath.cubicTo(8.12371f, 18.7281f, 10.4016f, 17.5231f, 12.2503f, 15.889f);
                pathInstancePath.cubicTo(14.0f, 17.3415f, 16.1954f, 18.563f, 18.8364f, 19.5534f);
                pathInstancePath.lineTo(19.7938f, 18.0843f);
                pathInstancePath.cubicTo(17.2848f, 17.16f, 15.172f, 16.0375f, 13.4718f, 14.684f);
                pathInstancePath.cubicTo(14.9904f, 13.0168f, 16.1459f, 10.9535f, 16.9382f, 8.47756f);
                pathInstancePath.lineTo(19.4306f, 8.47756f);
                pathInstancePath.lineTo(19.4306f, 6.76088f);
                pathInstancePath.lineTo(13.1912f, 6.76088f);
                pathInstancePath.cubicTo(12.696f, 5.68796f, 12.1513f, 4.7636f, 11.5571f, 3.98779f);
                pathInstancePath.lineTo(9.82387f, 4.61504f);
                pathInstancePath.cubicTo(10.4181f, 5.2918f, 10.9298f, 6.00158f, 11.3425f, 6.76088f);
                pathInstancePath.lineTo(4.80591f, 6.76088f);
                pathInstancePath.close();
                pathInstancePath.moveTo(8.96554f, 8.47756f);
                pathInstancePath.lineTo(15.1555f, 8.47756f);
                pathInstancePath.cubicTo(14.5117f, 10.4748f, 13.5378f, 12.1915f, 12.2503f, 13.6111f);
                pathInstancePath.cubicTo(10.7317f, 12.1255f, 9.6423f, 10.4253f, 8.96554f, 8.47756f);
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
