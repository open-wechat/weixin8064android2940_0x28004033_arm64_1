package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class magnifying_glass_filled extends c {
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
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(15.2154f, 16.5889f);
                pathInstancePath.cubicTo(14.0429f, 17.4747f, 12.5828f, 18.0f, 11.0f, 18.0f);
                pathInstancePath.cubicTo(7.134f, 18.0f, 4.0f, 14.866f, 4.0f, 11.0f);
                pathInstancePath.cubicTo(4.0f, 7.134f, 7.134f, 4.0f, 11.0f, 4.0f);
                pathInstancePath.cubicTo(14.866f, 4.0f, 18.0f, 7.134f, 18.0f, 11.0f);
                pathInstancePath.cubicTo(18.0f, 12.5648f, 17.4865f, 14.0097f, 16.6189f, 15.1754f);
                pathInstancePath.cubicTo(16.6366f, 15.1889f, 16.6536f, 15.2037f, 16.6698f, 15.2199f);
                pathInstancePath.lineTo(20.8662f, 19.4163f);
                pathInstancePath.lineTo(19.452f, 20.8305f);
                pathInstancePath.lineTo(15.2555f, 16.6341f);
                pathInstancePath.cubicTo(15.2411f, 16.6197f, 15.2277f, 16.6046f, 15.2154f, 16.5889f);
                pathInstancePath.close();
                pathInstancePath.moveTo(16.0f, 11.0f);
                pathInstancePath.cubicTo(16.0f, 13.7614f, 13.7614f, 16.0f, 11.0f, 16.0f);
                pathInstancePath.cubicTo(8.23857f, 16.0f, 6.0f, 13.7614f, 6.0f, 11.0f);
                pathInstancePath.cubicTo(6.0f, 8.23857f, 8.23857f, 6.0f, 11.0f, 6.0f);
                pathInstancePath.cubicTo(13.7614f, 6.0f, 16.0f, 8.23857f, 16.0f, 11.0f);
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
