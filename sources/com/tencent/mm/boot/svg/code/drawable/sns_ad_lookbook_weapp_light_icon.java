package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class sns_ad_lookbook_weapp_light_icon extends c {
    private final int width = 13;
    private final int height = 13;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 13;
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
                canvas.saveLayerAlpha(null, 76, 31);
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(10.925f, 4.73582f);
                pathInstancePath.cubicTo(10.925f, 3.54196f, 9.85212f, 2.5752f, 8.52471f, 2.5752f);
                pathInstancePath.cubicTo(7.1973f, 2.5752f, 6.12447f, 3.54196f, 6.12447f, 4.73582f);
                pathInstancePath.lineTo(6.12447f, 8.33007f);
                pathInstancePath.cubicTo(6.12447f, 9.12492f, 5.3761f, 9.76369f, 4.45123f, 9.76369f);
                pathInstancePath.cubicTo(3.52636f, 9.76369f, 2.77799f, 9.12492f, 2.77799f, 8.33007f);
                pathInstancePath.cubicTo(2.77799f, 7.69414f, 3.26962f, 7.13798f, 3.97236f, 6.96836f);
                pathInstancePath.cubicTo(4.20383f, 6.91049f, 4.45597f, 6.7144f, 4.4553f, 6.48502f);
                pathInstancePath.cubicTo(4.4553f, 6.25227f, 4.24339f, 6.18439f, 4.03115f, 6.21652f);
                pathInstancePath.cubicTo(2.90414f, 6.38714f, 2.07495f, 7.28383f, 2.07495f, 8.33007f);
                pathInstancePath.cubicTo(2.07495f, 9.52392f, 3.14778f, 10.4907f, 4.47519f, 10.4907f);
                pathInstancePath.cubicTo(5.8026f, 10.4907f, 6.87543f, 9.52392f, 6.87543f, 8.33007f);
                pathInstancePath.lineTo(6.87543f, 4.73582f);
                pathInstancePath.cubicTo(6.87543f, 3.94097f, 7.6238f, 3.30219f, 8.54867f, 3.30219f);
                pathInstancePath.cubicTo(9.47354f, 3.30219f, 10.2219f, 3.94097f, 10.2219f, 4.73582f);
                pathInstancePath.cubicTo(10.2219f, 5.39096f, 9.73536f, 5.95064f, 9.02562f, 6.12194f);
                pathInstancePath.cubicTo(8.81855f, 6.16795f, 8.64452f, 6.30695f, 8.56849f, 6.48433f);
                pathInstancePath.cubicTo(8.43306f, 6.78904f, 8.73112f, 6.9164f, 8.98662f, 6.87138f);
                pathInstancePath.cubicTo(10.1179f, 6.67203f, 10.925f, 5.78687f, 10.925f, 4.73582f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
