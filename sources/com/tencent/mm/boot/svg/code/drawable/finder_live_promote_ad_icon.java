package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_promote_ad_icon extends c {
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
                pathInstancePath.moveTo(0.817596f, 5.09214f);
                pathInstancePath.cubicTo(0.599609f, 5.51996f, 0.599609f, 6.08002f, 0.599609f, 7.20012f);
                pathInstancePath.lineTo(0.599609f, 16.8001f);
                pathInstancePath.cubicTo(0.599609f, 17.9202f, 0.599609f, 18.4803f, 0.817596f, 18.9081f);
                pathInstancePath.cubicTo(1.00934f, 19.2844f, 1.3153f, 19.5904f, 1.69163f, 19.7821f);
                pathInstancePath.cubicTo(2.11945f, 20.0001f, 2.6795f, 20.0001f, 3.79961f, 20.0001f);
                pathInstancePath.lineTo(20.3996f, 20.0001f);
                pathInstancePath.cubicTo(21.5197f, 20.0001f, 22.0798f, 20.0001f, 22.5076f, 19.7821f);
                pathInstancePath.cubicTo(22.8839f, 19.5904f, 23.1899f, 19.2844f, 23.3816f, 18.9081f);
                pathInstancePath.cubicTo(23.5996f, 18.4803f, 23.5996f, 17.9202f, 23.5996f, 16.8001f);
                pathInstancePath.lineTo(23.5996f, 7.20012f);
                pathInstancePath.cubicTo(23.5996f, 6.08002f, 23.5996f, 5.51996f, 23.3816f, 5.09214f);
                pathInstancePath.cubicTo(23.1899f, 4.71582f, 22.8839f, 4.40986f, 22.5076f, 4.21811f);
                pathInstancePath.cubicTo(22.0798f, 4.00012f, 21.5197f, 4.00012f, 20.3996f, 4.00012f);
                pathInstancePath.lineTo(3.79961f, 4.00012f);
                pathInstancePath.cubicTo(2.6795f, 4.00012f, 2.11945f, 4.00012f, 1.69163f, 4.21811f);
                pathInstancePath.cubicTo(1.3153f, 4.40986f, 1.00934f, 4.71582f, 0.817596f, 5.09214f);
                pathInstancePath.close();
                pathInstancePath.moveTo(8.32773f, 8.47505f);
                pathInstancePath.cubicTo(8.20173f, 8.11505f, 8.06673f, 7.79105f, 7.92273f, 7.50305f);
                pathInstancePath.lineTo(6.86973f, 7.68305f);
                pathInstancePath.cubicTo(7.02273f, 7.92605f, 7.15773f, 8.18705f, 7.28373f, 8.47505f);
                pathInstancePath.lineTo(4.02573f, 8.47505f);
                pathInstancePath.lineTo(4.02573f, 11.2381f);
                pathInstancePath.cubicTo(4.00773f, 12.9661f, 3.77373f, 14.3251f, 3.32373f, 15.2971f);
                pathInstancePath.lineTo(4.12473f, 16.0081f);
                pathInstancePath.cubicTo(4.66473f, 14.8111f, 4.95273f, 13.2181f, 4.97973f, 11.2381f);
                pathInstancePath.lineTo(4.97973f, 9.38405f);
                pathInstancePath.lineTo(11.5407f, 9.38405f);
                pathInstancePath.lineTo(11.5407f, 8.47505f);
                pathInstancePath.lineTo(8.32773f, 8.47505f);
                pathInstancePath.close();
                pathInstancePath.moveTo(19.5777f, 15.9361f);
                pathInstancePath.lineTo(19.5777f, 12.4801f);
                pathInstancePath.lineTo(13.4757f, 12.4801f);
                pathInstancePath.lineTo(13.4757f, 15.9361f);
                pathInstancePath.lineTo(14.4297f, 15.9361f);
                pathInstancePath.lineTo(14.4297f, 15.5131f);
                pathInstancePath.lineTo(18.6237f, 15.5131f);
                pathInstancePath.lineTo(18.6237f, 15.9361f);
                pathInstancePath.lineTo(19.5777f, 15.9361f);
                pathInstancePath.close();
                pathInstancePath.moveTo(18.6237f, 14.6311f);
                pathInstancePath.lineTo(14.4297f, 14.6311f);
                pathInstancePath.lineTo(14.4297f, 13.3621f);
                pathInstancePath.lineTo(18.6237f, 13.3621f);
                pathInstancePath.lineTo(18.6237f, 14.6311f);
                pathInstancePath.close();
                pathInstancePath.moveTo(13.1247f, 10.7791f);
                pathInstancePath.cubicTo(13.5207f, 10.4461f, 13.8807f, 10.0771f, 14.1867f, 9.67205f);
                pathInstancePath.lineTo(16.1397f, 9.67205f);
                pathInstancePath.lineTo(16.1397f, 10.8331f);
                pathInstancePath.lineTo(12.3867f, 10.8331f);
                pathInstancePath.lineTo(12.3867f, 11.7511f);
                pathInstancePath.lineTo(20.6127f, 11.7511f);
                pathInstancePath.lineTo(20.6127f, 10.8331f);
                pathInstancePath.lineTo(17.0847f, 10.8331f);
                pathInstancePath.lineTo(17.0847f, 9.67205f);
                pathInstancePath.lineTo(19.9197f, 9.67205f);
                pathInstancePath.lineTo(19.9197f, 8.77205f);
                pathInstancePath.lineTo(17.0847f, 8.77205f);
                pathInstancePath.lineTo(17.0847f, 7.60205f);
                pathInstancePath.lineTo(16.1397f, 7.60205f);
                pathInstancePath.lineTo(16.1397f, 8.77205f);
                pathInstancePath.lineTo(14.7357f, 8.77205f);
                pathInstancePath.cubicTo(14.8797f, 8.46605f, 15.0057f, 8.15105f, 15.1047f, 7.80905f);
                pathInstancePath.lineTo(14.1687f, 7.70105f);
                pathInstancePath.cubicTo(13.8897f, 8.61905f, 13.3587f, 9.40205f, 12.5667f, 10.0411f);
                pathInstancePath.lineTo(13.1247f, 10.7791f);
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
