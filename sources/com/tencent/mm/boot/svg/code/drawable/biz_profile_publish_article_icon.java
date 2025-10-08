package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class biz_profile_publish_article_icon extends c {
    private final int width = 20;
    private final int height = 20;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 20;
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
                pathInstancePath.moveTo(2.5f, 3.36339f);
                pathInstancePath.cubicTo(2.5f, 2.88655f, 2.89576f, 2.5f, 3.38396f, 2.5f);
                pathInstancePath.lineTo(13.9915f, 2.5f);
                pathInstancePath.cubicTo(14.4797f, 2.5f, 14.8754f, 2.88655f, 14.8754f, 3.36339f);
                pathInstancePath.lineTo(14.8754f, 10.2705f);
                pathInstancePath.lineTo(6.9198f, 18.041f);
                pathInstancePath.lineTo(3.38396f, 18.041f);
                pathInstancePath.cubicTo(2.89576f, 18.041f, 2.5f, 17.6544f, 2.5f, 17.1776f);
                pathInstancePath.lineTo(2.5f, 3.36339f);
                pathInstancePath.close();
                pathInstancePath.moveTo(4.7099f, 5.02108f);
                pathInstancePath.lineTo(10.0137f, 5.02108f);
                pathInstancePath.lineTo(10.0137f, 6.31616f);
                pathInstancePath.lineTo(4.7099f, 6.31616f);
                pathInstancePath.lineTo(4.7099f, 5.02108f);
                pathInstancePath.close();
                pathInstancePath.moveTo(10.0137f, 7.62852f);
                pathInstancePath.lineTo(4.7099f, 7.62852f);
                pathInstancePath.lineTo(4.7099f, 8.92361f);
                pathInstancePath.lineTo(10.0137f, 8.92361f);
                pathInstancePath.lineTo(10.0137f, 7.62852f);
                pathInstancePath.close();
                pathInstancePath.moveTo(16.2947f, 10.8815f);
                pathInstancePath.cubicTo(16.4567f, 10.7363f, 16.7086f, 10.747f, 16.8572f, 10.9053f);
                pathInstancePath.lineTo(17.3953f, 11.4786f);
                pathInstancePath.cubicTo(17.5439f, 11.6369f, 17.533f, 11.8829f, 17.3709f, 12.028f);
                pathInstancePath.lineTo(11.8206f, 17.3775f);
                pathInstancePath.lineTo(9.92815f, 18.3083f);
                pathInstancePath.cubicTo(9.81031f, 18.3663f, 9.66668f, 18.32f, 9.60734f, 18.2049f);
                pathInstancePath.cubicTo(9.56965f, 18.1318f, 9.57392f, 18.0448f, 9.61859f, 17.9755f);
                pathInstancePath.lineTo(10.7444f, 16.2308f);
                pathInstancePath.lineTo(16.2947f, 10.8815f);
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
