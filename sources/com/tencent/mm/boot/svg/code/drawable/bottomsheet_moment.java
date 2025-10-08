package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class bottomsheet_moment extends c {
    private final int width = 144;
    private final int height = 144;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 144;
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-9276814);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(71.998f, 42.0f);
                pathInstancePath.cubicTo(73.462f, 42.0f, 74.892f, 42.14f, 76.3f, 42.344f);
                pathInstancePath.lineTo(47.036f, 13.08f);
                pathInstancePath.cubicTo(33.486f, 18.83f, 22.316f, 29.098f, 15.452f, 42.018f);
                pathInstancePath.lineTo(71.672f, 42.018f);
                pathInstancePath.cubicTo(71.784f, 42.018f, 71.888f, 42.0f, 71.998f, 42.0f);
                pathInstancePath.lineTo(71.998f, 42.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(101.998f, 15.5f);
                pathInstancePath.lineTo(101.998f, 72.0f);
                pathInstancePath.cubicTo(101.998f, 73.43f, 101.864f, 74.826f, 101.67f, 76.202f);
                pathInstancePath.lineTo(130.91f, 46.96f);
                pathInstancePath.cubicTo(125.16f, 33.45f, 114.88f, 22.356f, 101.998f, 15.5f);
                pathInstancePath.lineTo(101.998f, 15.5f);
                pathInstancePath.close();
                pathInstancePath.moveTo(93.248f, 50.828f);
                pathInstancePath.cubicTo(94.248f, 51.83f, 95.148f, 52.924f, 95.998f, 54.058f);
                pathInstancePath.lineTo(95.998f, 12.674f);
                pathInstancePath.cubicTo(88.584f, 9.672f, 80.49f, 8.0f, 71.998f, 8.0f);
                pathInstancePath.cubicTo(65.474f, 8.0f, 59.19f, 9.002f, 53.26f, 10.818f);
                pathInstancePath.lineTo(93.26f, 50.818f);
                pathInstancePath.lineTo(93.248f, 50.828f);
                pathInstancePath.lineTo(93.248f, 50.828f);
                pathInstancePath.close();
                pathInstancePath.moveTo(54.046f, 48.018f);
                pathInstancePath.lineTo(12.662f, 48.018f);
                pathInstancePath.cubicTo(9.664f, 55.426f, 8.0f, 63.516f, 8.0f, 72.0f);
                pathInstancePath.cubicTo(8.0f, 78.558f, 9.014f, 84.874f, 10.848f, 90.832f);
                pathInstancePath.lineTo(49.742f, 51.938f);
                pathInstancePath.cubicTo(51.042f, 50.494f, 52.49f, 49.188f, 54.046f, 48.018f);
                pathInstancePath.lineTo(54.046f, 48.018f);
                pathInstancePath.close();
                pathInstancePath.moveTo(41.998f, 128.534f);
                pathInstancePath.lineTo(41.998f, 71.998f);
                pathInstancePath.cubicTo(41.998f, 70.584f, 42.13f, 69.204f, 42.32f, 67.842f);
                pathInstancePath.lineTo(13.114f, 97.048f);
                pathInstancePath.cubicTo(18.87f, 110.554f, 29.116f, 121.684f, 41.998f, 128.534f);
                pathInstancePath.lineTo(41.998f, 128.534f);
                pathInstancePath.close();
                pathInstancePath.moveTo(47.998f, 89.952f);
                pathInstancePath.lineTo(47.998f, 131.328f);
                pathInstancePath.cubicTo(55.412f, 134.33f, 63.508f, 135.998f, 71.998f, 135.998f);
                pathInstancePath.cubicTo(78.582f, 135.998f, 84.918f, 134.976f, 90.894f, 133.128f);
                pathInstancePath.lineTo(52.868f, 95.104f);
                pathInstancePath.cubicTo(51.042f, 93.594f, 49.422f, 91.852f, 47.998f, 89.952f);
                pathInstancePath.lineTo(47.998f, 89.952f);
                pathInstancePath.close();
                pathInstancePath.moveTo(133.18f, 53.178f);
                pathInstancePath.lineTo(93.896f, 92.462f);
                pathInstancePath.cubicTo(92.682f, 93.76f, 91.338f, 94.932f, 89.914f, 96.002f);
                pathInstancePath.lineTo(131.33f, 96.002f);
                pathInstancePath.cubicTo(134.332f, 88.588f, 136.0f, 80.492f, 136.0f, 72.002f);
                pathInstancePath.cubicTo(135.998f, 65.448f, 135.01f, 59.128f, 133.18f, 53.178f);
                pathInstancePath.lineTo(133.18f, 53.178f);
                pathInstancePath.close();
                pathInstancePath.moveTo(67.942f, 101.694f);
                pathInstancePath.lineTo(97.108f, 130.86f);
                pathInstancePath.cubicTo(110.586f, 125.1f, 121.692f, 114.862f, 128.534f, 102.0f);
                pathInstancePath.lineTo(71.998f, 102.0f);
                pathInstancePath.cubicTo(70.62f, 102.0f, 69.272f, 101.874f, 67.942f, 101.694f);
                pathInstancePath.lineTo(67.942f, 101.694f);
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
