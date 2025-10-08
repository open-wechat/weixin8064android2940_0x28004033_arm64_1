package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class game_comment_reply extends c {
    private final int width = 14;
    private final int height = 14;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 14;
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
                pathInstancePath.moveTo(5.05606f, 10.6562f);
                pathInstancePath.lineTo(5.31261f, 10.7305f);
                pathInstancePath.cubicTo(5.85003f, 10.8861f, 6.41801f, 10.9666f, 7.00005f, 10.9666f);
                pathInstancePath.cubicTo(9.85805f, 10.9666f, 12.1334f, 9.0326f, 12.1334f, 6.7083f);
                pathInstancePath.cubicTo(12.1334f, 4.384f, 9.85805f, 2.44997f, 7.00005f, 2.44997f);
                pathInstancePath.cubicTo(4.14205f, 2.44997f, 1.86672f, 4.384f, 1.86672f, 6.7083f);
                pathInstancePath.cubicTo(1.86672f, 7.91926f, 2.48326f, 9.05686f, 3.55873f, 9.86493f);
                pathInstancePath.lineTo(3.87995f, 10.1063f);
                pathInstancePath.lineTo(3.74283f, 11.2859f);
                pathInstancePath.lineTo(5.05606f, 10.6562f);
                pathInstancePath.close();
                pathInstancePath.moveTo(7.00008f, 11.6667f);
                pathInstancePath.cubicTo(6.34151f, 11.6667f, 5.70842f, 11.5739f, 5.11793f, 11.4029f);
                pathInstancePath.lineTo(3.37787f, 12.2373f);
                pathInstancePath.cubicTo(3.3282f, 12.2611f, 3.2728f, 12.2704f, 3.21809f, 12.264f);
                pathInstancePath.cubicTo(3.05808f, 12.2454f, 2.94345f, 12.1006f, 2.96205f, 11.9406f);
                pathInstancePath.lineTo(3.13827f, 10.4246f);
                pathInstancePath.cubicTo(1.92916f, 9.51611f, 1.16675f, 8.1879f, 1.16675f, 6.70833f);
                pathInstancePath.cubicTo(1.16675f, 3.96992f, 3.77842f, 1.75f, 7.00008f, 1.75f);
                pathInstancePath.cubicTo(10.2217f, 1.75f, 12.8334f, 3.96992f, 12.8334f, 6.70833f);
                pathInstancePath.cubicTo(12.8334f, 9.44674f, 10.2217f, 11.6667f, 7.00008f, 11.6667f);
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
