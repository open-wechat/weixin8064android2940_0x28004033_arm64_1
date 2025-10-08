package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_full_share_outlined extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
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
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(0.0f, 0.0f);
                pathInstancePath.lineTo(72.0f, 0.0f);
                pathInstancePath.lineTo(72.0f, 72.0f);
                pathInstancePath.lineTo(0.0f, 72.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.close();
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(39.011105f, 8.994088f);
                pathInstancePath2.cubicTo(39.8018f, 8.994088f, 40.560524f, 9.306245f, 41.122288f, 9.862679f);
                pathInstancePath2.lineTo(62.636173f, 31.172398f);
                pathInstancePath2.cubicTo(63.722767f, 32.248684f, 63.814068f, 33.94996f, 62.904613f, 35.131184f);
                pathInstancePath2.lineTo(62.636173f, 35.43522f);
                pathInstancePath2.lineTo(41.122288f, 56.744938f);
                pathInstancePath2.cubicTo(39.94514f, 57.91091f, 38.04567f, 57.901855f, 36.879696f, 56.724712f);
                pathInstancePath2.cubicTo(36.32326f, 56.162945f, 36.011105f, 55.404224f, 36.011105f, 54.61353f);
                pathInstancePath2.lineTo(36.011105f, 44.764744f);
                pathInstancePath2.cubicTo(28.995237f, 45.32863f, 18.754921f, 49.474026f, 13.427593f, 62.465485f);
                pathInstancePath2.cubicTo(12.542523f, 64.623856f, 10.371325f, 64.60521f, 9.898796f, 61.807617f);
                pathInstancePath2.cubicTo(6.1593475f, 39.6683f, 18.754921f, 24.644394f, 36.011105f, 21.925137f);
                pathInstancePath2.lineTo(36.011105f, 11.994088f);
                pathInstancePath2.cubicTo(36.011105f, 10.337234f, 37.35425f, 8.994088f, 39.011105f, 8.994088f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(39.609f, 13.434f);
                pathInstancePath2.lineTo(39.611103f, 25.002266f);
                pathInstancePath2.lineTo(36.571484f, 25.481255f);
                pathInstancePath2.cubicTo(22.094788f, 27.762516f, 12.642968f, 39.040146f, 12.850238f, 54.758244f);
                pathInstancePath2.lineTo(12.87f, 55.62f);
                pathInstancePath2.lineTo(12.945931f, 55.49552f);
                pathInstancePath2.cubicTo(18.267673f, 46.925255f, 26.308218f, 42.200375f, 34.86534f, 41.25795f);
                pathInstancePath2.lineTo(35.722694f, 41.176315f);
                pathInstancePath2.lineTo(39.611103f, 40.863792f);
                pathInstancePath2.lineTo(39.609f, 53.172f);
                pathInstancePath2.lineTo(59.673f, 33.303f);
                pathInstancePath2.lineTo(39.609f, 13.434f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
