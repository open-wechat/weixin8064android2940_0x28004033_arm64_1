package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class music_page_rest_darkmode extends c {
    private final int width = 240;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 240;
        }
        if (i16 == 1) {
            return 48;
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
            paintInstancePaint3.setColor(637534208);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 22.5f);
            pathInstancePath.lineTo(72.0f, 22.5f);
            pathInstancePath.lineTo(72.0f, 25.5f);
            pathInstancePath.lineTo(0.0f, 25.5f);
            pathInstancePath.lineTo(0.0f, 22.5f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(637534208);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(168.0f, 22.5f);
            pathInstancePath2.lineTo(240.0f, 22.5f);
            pathInstancePath2.lineTo(240.0f, 25.5f);
            pathInstancePath2.lineTo(168.0f, 25.5f);
            pathInstancePath2.lineTo(168.0f, 22.5f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint5.setColor(637534208);
            Path pathInstancePath3 = c.instancePath(looper);
            pathInstancePath3.moveTo(115.881f, 0.188201f);
            pathInstancePath3.lineTo(125.992f, 13.762f);
            pathInstancePath3.cubicTo(126.491f, 14.4316f, 126.51f, 15.3587f, 126.04f, 16.0501f);
            pathInstancePath3.lineTo(122.194f, 21.7072f);
            pathInstancePath3.cubicTo(120.808f, 23.7445f, 120.838f, 26.4693f, 122.267f, 28.474f);
            pathInstancePath3.lineTo(127.627f, 35.9911f);
            pathInstancePath3.cubicTo(127.782f, 36.204f, 127.736f, 36.5058f, 127.527f, 36.6624f);
            pathInstancePath3.cubicTo(127.401f, 36.7573f, 127.237f, 36.7806f, 127.091f, 36.7219f);
            pathInstancePath3.cubicTo(123.533f, 35.3372f, 120.936f, 35.6908f, 119.3f, 37.7828f);
            pathInstancePath3.cubicTo(117.737f, 39.7801f, 118.319f, 42.9386f, 121.046f, 47.2583f);
            pathInstancePath3.cubicTo(121.188f, 47.4804f, 121.126f, 47.7791f, 120.909f, 47.9235f);
            pathInstancePath3.cubicTo(120.743f, 48.0341f, 120.528f, 48.0248f, 120.375f, 47.8954f);
            pathInstancePath3.lineTo(114.867f, 43.4838f);
            pathInstancePath3.cubicTo(112.202f, 41.3492f, 111.518f, 37.5085f, 113.22f, 34.5461f);
            pathInstancePath3.lineTo(113.449f, 34.1749f);
            pathInstancePath3.cubicTo(115.315f, 31.3f, 118.944f, 30.3268f, 121.911f, 31.8477f);
            pathInstancePath3.lineTo(122.238f, 32.027f);
            pathInstancePath3.lineTo(113.444f, 20.8929f);
            pathInstancePath3.cubicTo(113.164f, 20.5393f, 113.163f, 20.0318f, 113.44f, 19.6765f);
            pathInstancePath3.lineTo(117.407f, 14.5905f);
            pathInstancePath3.cubicTo(119.364f, 12.082f, 119.608f, 8.58109f, 118.019f, 5.80836f);
            pathInstancePath3.lineTo(115.11f, 0.728596f);
            pathInstancePath3.cubicTo(114.978f, 0.499246f, 115.051f, 0.203214f, 115.273f, 0.0673914f);
            pathInstancePath3.cubicTo(115.476f, -0.0568995f, 115.737f, -0.00505792f, 115.881f, 0.188201f);
            pathInstancePath3.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
            canvas.drawPath(pathInstancePath3, paintInstancePaint5);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
