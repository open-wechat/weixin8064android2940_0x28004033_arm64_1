package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class game_comment_reply_dark extends c {
    private final int width = 12;
    private final int height = 12;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 12;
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
                paintInstancePaint3.setColor(-419430401);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(4.05606f, 9.65621f);
                pathInstancePath.lineTo(4.31261f, 9.7305f);
                pathInstancePath.cubicTo(4.85003f, 9.88613f, 5.41801f, 9.96664f, 6.00005f, 9.96664f);
                pathInstancePath.cubicTo(8.85805f, 9.96664f, 11.1334f, 8.0326f, 11.1334f, 5.7083f);
                pathInstancePath.cubicTo(11.1334f, 3.384f, 8.85805f, 1.44997f, 6.00005f, 1.44997f);
                pathInstancePath.cubicTo(3.14205f, 1.44997f, 0.866717f, 3.384f, 0.866717f, 5.7083f);
                pathInstancePath.cubicTo(0.866717f, 6.91926f, 1.48326f, 8.05686f, 2.55873f, 8.86493f);
                pathInstancePath.lineTo(2.87995f, 9.10629f);
                pathInstancePath.lineTo(2.74283f, 10.2859f);
                pathInstancePath.lineTo(4.05606f, 9.65621f);
                pathInstancePath.close();
                pathInstancePath.moveTo(6.00008f, 10.6667f);
                pathInstancePath.cubicTo(5.34151f, 10.6667f, 4.70842f, 10.5739f, 4.11793f, 10.4029f);
                pathInstancePath.lineTo(2.37787f, 11.2373f);
                pathInstancePath.cubicTo(2.3282f, 11.2611f, 2.2728f, 11.2704f, 2.21809f, 11.264f);
                pathInstancePath.cubicTo(2.05808f, 11.2454f, 1.94345f, 11.1006f, 1.96205f, 10.9406f);
                pathInstancePath.lineTo(2.13827f, 9.42459f);
                pathInstancePath.cubicTo(0.929164f, 8.51611f, 0.166748f, 7.1879f, 0.166748f, 5.70833f);
                pathInstancePath.cubicTo(0.166748f, 2.96992f, 2.77842f, 0.75f, 6.00008f, 0.75f);
                pathInstancePath.cubicTo(9.22174f, 0.75f, 11.8334f, 2.96992f, 11.8334f, 5.70833f);
                pathInstancePath.cubicTo(11.8334f, 8.44674f, 9.22174f, 10.6667f, 6.00008f, 10.6667f);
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
