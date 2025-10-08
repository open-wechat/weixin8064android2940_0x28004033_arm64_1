package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class audio_panel_default_cover extends c {
    private final int width = 60;
    private final int height = 60;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 60;
        }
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
            paintInstancePaint3.setColor(134217727);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 0.0f);
            pathInstancePath.lineTo(60.0f, 0.0f);
            pathInstancePath.lineTo(60.0f, 60.0f);
            pathInstancePath.lineTo(0.0f, 60.0f);
            pathInstancePath.lineTo(0.0f, 0.0f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(1291845631);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(30.8152f, 20.5527f);
            pathInstancePath2.cubicTo(30.263f, 20.5527f, 29.8152f, 21.0004f, 29.8152f, 21.5527f);
            pathInstancePath2.lineTo(29.8152f, 31.88f);
            pathInstancePath2.lineTo(29.8123f, 32.3254f);
            pathInstancePath2.cubicTo(29.8123f, 33.479f, 29.4739f, 33.6789f, 28.1667f, 33.7836f);
            pathInstancePath2.cubicTo(27.7108f, 33.8201f, 27.2323f, 33.8384f, 26.7544f, 33.9664f);
            pathInstancePath2.cubicTo(24.4872f, 34.5739f, 23.0368f, 36.513f, 23.515f, 38.2974f);
            pathInstancePath2.cubicTo(23.9931f, 40.0819f, 26.2187f, 41.036f, 28.4859f, 40.4285f);
            pathInstancePath2.cubicTo(30.4959f, 39.8899f, 31.8639f, 38.3048f, 31.8152f, 36.7087f);
            pathInstancePath2.lineTo(31.8152f, 25.9899f);
            pathInstancePath2.cubicTo(31.8152f, 25.877f, 31.9086f, 25.7858f, 32.0212f, 25.7945f);
            pathInstancePath2.cubicTo(32.6402f, 25.8421f, 33.4846f, 26.0437f, 34.0985f, 26.8458f);
            pathInstancePath2.cubicTo(34.7075f, 27.6416f, 34.6671f, 28.4165f, 34.6282f, 29.1646f);
            pathInstancePath2.cubicTo(34.6217f, 29.2885f, 34.6153f, 29.4117f, 34.6119f, 29.5341f);
            pathInstancePath2.cubicTo(34.6097f, 29.6104f, 34.6899f, 29.6568f, 34.7495f, 29.6091f);
            pathInstancePath2.cubicTo(35.5639f, 28.9584f, 36.3519f, 26.6377f, 35.4679f, 24.7156f);
            pathInstancePath2.cubicTo(34.6881f, 23.02f, 33.1267f, 22.2949f, 32.1403f, 21.9853f);
            pathInstancePath2.cubicTo(31.9497f, 21.9255f, 31.8152f, 21.7524f, 31.8152f, 21.5527f);
            pathInstancePath2.lineTo(31.8152f, 21.5527f);
            pathInstancePath2.cubicTo(31.8152f, 21.0004f, 31.3675f, 20.5527f, 30.8152f, 20.5527f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
