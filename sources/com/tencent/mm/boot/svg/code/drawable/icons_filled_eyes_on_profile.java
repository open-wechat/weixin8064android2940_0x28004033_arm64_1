package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_eyes_on_profile extends c {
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
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(12.0f, 17.8f);
                pathInstancePath.cubicTo(16.034317f, 17.8f, 19.686224f, 15.549875f, 21.647873f, 12.0f);
                pathInstancePath.cubicTo(19.686224f, 8.450126f, 16.034317f, 6.2f, 12.0f, 6.2f);
                pathInstancePath.cubicTo(7.9656825f, 6.2f, 4.313775f, 8.450126f, 2.3521278f, 12.0f);
                pathInstancePath.cubicTo(4.313775f, 15.549875f, 7.9656825f, 17.8f, 12.0f, 17.8f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.0f, 5.0f);
                pathInstancePath.cubicTo(16.80779f, 5.0f, 20.972063f, 7.8476276f, 23.0f, 12.0f);
                pathInstancePath.cubicTo(20.972063f, 16.152372f, 16.80779f, 19.0f, 12.0f, 19.0f);
                pathInstancePath.cubicTo(7.1922092f, 19.0f, 3.0279365f, 16.152372f, 1.0f, 12.0f);
                pathInstancePath.cubicTo(3.0279365f, 7.8476276f, 7.1922092f, 5.0f, 12.0f, 5.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.0f, 14.8f);
                pathInstancePath.cubicTo(13.546397f, 14.8f, 14.8f, 13.546397f, 14.8f, 12.0f);
                pathInstancePath.cubicTo(14.8f, 10.453603f, 13.546397f, 9.2f, 12.0f, 9.2f);
                pathInstancePath.cubicTo(10.453603f, 9.2f, 9.2f, 10.453603f, 9.2f, 12.0f);
                pathInstancePath.cubicTo(9.2f, 13.546397f, 10.453603f, 14.8f, 12.0f, 14.8f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.0f, 16.0f);
                pathInstancePath.cubicTo(9.790861f, 16.0f, 8.0f, 14.209139f, 8.0f, 12.0f);
                pathInstancePath.cubicTo(8.0f, 9.790861f, 9.790861f, 8.0f, 12.0f, 8.0f);
                pathInstancePath.cubicTo(14.209139f, 8.0f, 16.0f, 9.790861f, 16.0f, 12.0f);
                pathInstancePath.cubicTo(16.0f, 14.209139f, 14.209139f, 16.0f, 12.0f, 16.0f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
