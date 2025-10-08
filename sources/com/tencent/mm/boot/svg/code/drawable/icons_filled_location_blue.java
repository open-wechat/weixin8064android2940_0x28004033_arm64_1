package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_location_blue extends c {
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
                paintInstancePaint3.setColor(-6640172);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(12.0f, 2.5f);
                pathInstancePath.cubicTo(16.1421f, 2.5f, 19.5f, 5.83401f, 19.5f, 9.94673f);
                pathInstancePath.cubicTo(19.5f, 15.5488f, 12.6788f, 21.2544f, 12.6788f, 21.2544f);
                pathInstancePath.cubicTo(12.3033f, 21.5963f, 11.702f, 21.5952f, 11.3344f, 21.2666f);
                pathInstancePath.cubicTo(11.3344f, 21.2666f, 4.5f, 15.5488f, 4.5f, 9.94673f);
                pathInstancePath.cubicTo(4.5f, 5.83401f, 7.85786f, 2.5f, 12.0f, 2.5f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.0f, 7.0f);
                pathInstancePath.cubicTo(10.3431f, 7.0f, 9.0f, 8.34315f, 9.0f, 10.0f);
                pathInstancePath.cubicTo(9.0f, 11.6569f, 10.3431f, 13.0f, 12.0f, 13.0f);
                pathInstancePath.cubicTo(13.6569f, 13.0f, 15.0f, 11.6569f, 15.0f, 10.0f);
                pathInstancePath.cubicTo(15.0f, 8.34315f, 13.6569f, 7.0f, 12.0f, 7.0f);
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
