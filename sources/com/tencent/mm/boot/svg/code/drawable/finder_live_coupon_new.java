package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_coupon_new extends c {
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
                pathInstancePath.moveTo(20.999f, 4.0f);
                pathInstancePath.cubicTo(21.5513f, 4.0f, 21.999f, 4.44772f, 21.999f, 5.0f);
                pathInstancePath.lineTo(21.999f, 9.44762f);
                pathInstancePath.cubicTo(20.8945f, 9.44762f, 19.9991f, 10.4027f, 19.9991f, 11.581f);
                pathInstancePath.cubicTo(19.9991f, 12.7592f, 20.8945f, 13.7143f, 21.999f, 13.7143f);
                pathInstancePath.lineTo(21.999f, 19.0f);
                pathInstancePath.cubicTo(21.999f, 19.5523f, 21.5513f, 20.0f, 20.999f, 20.0f);
                pathInstancePath.lineTo(3.0f, 20.0f);
                pathInstancePath.cubicTo(2.44772f, 20.0f, 2.0f, 19.5523f, 2.0f, 19.0f);
                pathInstancePath.lineTo(2.0f, 14.0f);
                pathInstancePath.cubicTo(3.10457f, 14.0f, 4.0f, 13.1046f, 4.0f, 12.0f);
                pathInstancePath.cubicTo(4.0f, 10.8954f, 3.10457f, 10.0f, 2.0f, 10.0f);
                pathInstancePath.lineTo(2.0f, 5.0f);
                pathInstancePath.cubicTo(2.0f, 4.44772f, 2.44772f, 4.0f, 3.0f, 4.0f);
                pathInstancePath.lineTo(20.999f, 4.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(20.799f, 5.199f);
                pathInstancePath.lineTo(3.2f, 5.199f);
                pathInstancePath.lineTo(3.2f, 9.032f);
                pathInstancePath.cubicTo(4.32231f, 9.4895f, 5.12433f, 10.5563f, 5.19493f, 11.8184f);
                pathInstancePath.lineTo(5.2f, 12.0f);
                pathInstancePath.cubicTo(5.2f, 13.2737f, 4.45587f, 14.3736f, 3.37864f, 14.8886f);
                pathInstancePath.lineTo(3.2f, 14.967f);
                pathInstancePath.lineTo(3.2f, 18.799f);
                pathInstancePath.lineTo(20.799f, 18.799f);
                pathInstancePath.lineTo(20.799f, 14.673f);
                pathInstancePath.lineTo(20.7858f, 14.6673f);
                pathInstancePath.cubicTo(19.6666f, 14.1901f, 18.8739f, 13.0727f, 18.8041f, 11.7685f);
                pathInstancePath.lineTo(18.7991f, 11.581f);
                pathInstancePath.cubicTo(18.7991f, 10.2662f, 19.5339f, 9.11521f, 20.6126f, 8.57479f);
                pathInstancePath.lineTo(20.799f, 8.488f);
                pathInstancePath.lineTo(20.799f, 5.199f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.9705f, 12.9344f);
                pathInstancePath.lineTo(12.9705f, 14.1344f);
                pathInstancePath.lineTo(7.4f, 14.1344f);
                pathInstancePath.lineTo(7.4f, 12.9344f);
                pathInstancePath.lineTo(12.9705f, 12.9344f);
                pathInstancePath.close();
                pathInstancePath.moveTo(15.6658f, 9.40039f);
                pathInstancePath.lineTo(15.6658f, 10.6004f);
                pathInstancePath.lineTo(7.3999f, 10.6004f);
                pathInstancePath.lineTo(7.3999f, 9.40039f);
                pathInstancePath.lineTo(15.6658f, 9.40039f);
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
