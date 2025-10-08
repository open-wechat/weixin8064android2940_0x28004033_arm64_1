package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class eighth_note extends c {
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
                paintInstancePaint3.setColor(-16777216);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(12.3168f, 15.7185f);
                pathInstancePath.cubicTo(12.3581f, 15.7419f, 12.4094f, 15.7409f, 12.4521f, 15.7184f);
                pathInstancePath.cubicTo(12.4937f, 15.6964f, 12.5157f, 15.6609f, 12.5157f, 15.6212f);
                pathInstancePath.lineTo(12.5157f, 2.70557f);
                pathInstancePath.cubicTo(12.5157f, 2.29136f, 12.8515f, 1.95557f, 13.2657f, 1.95557f);
                pathInstancePath.cubicTo(13.6799f, 1.95557f, 14.0157f, 2.29134f, 14.0157f, 2.70557f);
                pathInstancePath.lineTo(14.0157f, 3.09281f);
                pathInstancePath.cubicTo(14.0157f, 3.25913f, 14.1366f, 3.41125f, 14.3133f, 3.46365f);
                pathInstancePath.cubicTo(15.4227f, 3.79265f, 16.7409f, 4.65137f, 17.4679f, 5.93742f);
                pathInstancePath.cubicTo(18.2017f, 7.23561f, 18.3222f, 8.95028f, 17.0606f, 10.9497f);
                pathInstancePath.cubicTo(16.8964f, 11.2096f, 16.5222f, 11.076f, 16.5149f, 10.7949f);
                pathInstancePath.cubicTo(16.4831f, 9.5886f, 16.3202f, 8.55823f, 15.9391f, 7.78706f);
                pathInstancePath.cubicTo(15.5622f, 7.02459f, 14.9716f, 6.51311f, 14.0624f, 6.33328f);
                pathInstancePath.cubicTo(14.0427f, 6.32938f, 14.0157f, 6.34452f, 14.0157f, 6.37735f);
                pathInstancePath.lineTo(14.0157f, 18.3624f);
                pathInstancePath.cubicTo(14.1112f, 20.2555f, 12.4501f, 21.901f, 10.4242f, 22.3877f);
                pathInstancePath.cubicTo(9.30352f, 22.657f, 8.13183f, 22.56f, 7.1741f, 22.1333f);
                pathInstancePath.cubicTo(6.2148f, 21.706f, 5.4642f, 20.9441f, 5.21004f, 19.8862f);
                pathInstancePath.cubicTo(4.95588f, 18.8283f, 5.27847f, 17.8086f, 5.93894f, 16.9921f);
                pathInstancePath.cubicTo(6.59834f, 16.177f, 7.59809f, 15.5583f, 8.71874f, 15.2891f);
                pathInstancePath.moveTo(12.3168f, 15.7185f);
                pathInstancePath.cubicTo(11.3037f, 15.1463f, 9.97831f, 14.9865f, 8.71874f, 15.2891f);
                pathInstancePath.close();
                pathInstancePath.moveTo(9.06914f, 16.7476f);
                pathInstancePath.cubicTo(7.28579f, 17.1761f, 6.42934f, 18.5402f, 6.66854f, 19.5358f);
                pathInstancePath.cubicTo(6.90775f, 20.5314f, 8.29043f, 21.3577f, 10.0738f, 20.9292f);
                pathInstancePath.cubicTo(11.8572f, 20.5008f, 12.7136f, 19.1366f, 12.4744f, 18.141f);
                pathInstancePath.cubicTo(12.2352f, 17.1454f, 10.8525f, 16.3192f, 9.06914f, 16.7476f);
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
