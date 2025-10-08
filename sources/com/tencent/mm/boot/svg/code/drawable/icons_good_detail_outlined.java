package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_good_detail_outlined extends c {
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
                pathInstancePath.moveTo(15.6544f, 6.79722f);
                pathInstancePath.lineTo(15.4772f, 9.55466f);
                pathInstancePath.lineTo(19.4862f, 9.55466f);
                pathInstancePath.cubicTo(20.833f, 9.55466f, 21.8455f, 10.94f, 21.6418f, 12.318f);
                pathInstancePath.lineTo(21.6152f, 12.4655f);
                pathInstancePath.lineTo(20.1864f, 19.2095f);
                pathInstancePath.cubicTo(19.9745f, 20.202f, 19.1663f, 20.9225f, 18.2096f, 20.9921f);
                pathInstancePath.lineTo(18.0574f, 20.9976f);
                pathInstancePath.lineTo(4.3501f, 20.9924f);
                pathInstancePath.cubicTo(3.79796f, 20.9919f, 3.35047f, 20.5442f, 3.3501f, 19.9921f);
                pathInstancePath.lineTo(3.3501f, 11.4118f);
                pathInstancePath.cubicTo(3.3501f, 10.8595f, 3.79781f, 10.4118f, 4.3501f, 10.4118f);
                pathInstancePath.lineTo(6.7913f, 10.4118f);
                pathInstancePath.lineTo(8.05324f, 10.3821f);
                pathInstancePath.lineTo(8.47038f, 10.3637f);
                pathInstancePath.lineTo(8.63817f, 10.3493f);
                pathInstancePath.lineTo(8.66647f, 10.3443f);
                pathInstancePath.lineTo(8.66647f, 10.3443f);
                pathInstancePath.cubicTo(10.0216f, 10.0291f, 11.0566f, 7.93788f, 11.2466f, 6.06791f);
                pathInstancePath.lineTo(11.2569f, 5.90795f);
                pathInstancePath.lineTo(11.2787f, 5.33552f);
                pathInstancePath.lineTo(11.3008f, 5.06045f);
                pathInstancePath.cubicTo(11.3741f, 4.35257f, 11.5999f, 3.52042f, 12.3812f, 3.17748f);
                pathInstancePath.cubicTo(14.435f, 2.27605f, 15.7671f, 5.01232f, 15.6544f, 6.79722f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.8635f, 4.2763f);
                pathInstancePath.cubicTo(12.7037f, 4.34643f, 12.5818f, 4.57088f, 12.5181f, 4.99022f);
                pathInstancePath.lineTo(12.4969f, 5.15669f);
                pathInstancePath.lineTo(12.4778f, 5.38109f);
                pathInstancePath.lineTo(12.4544f, 5.98516f);
                pathInstancePath.lineTo(12.4405f, 6.18924f);
                pathInstancePath.cubicTo(12.1879f, 8.6748f, 10.8257f, 11.0741f, 8.93836f, 11.5131f);
                pathInstancePath.lineTo(8.84107f, 11.5313f);
                pathInstancePath.lineTo(8.6379f, 11.5537f);
                pathInstancePath.lineTo(8.45635f, 11.5661f);
                pathInstancePath.lineTo(8.2001f, 11.576f);
                pathInstancePath.lineTo(8.2001f, 19.794f);
                pathInstancePath.lineTo(18.0139f, 19.7984f);
                pathInstancePath.lineTo(18.1226f, 19.7952f);
                pathInstancePath.cubicTo(18.5045f, 19.7674f, 18.8441f, 19.4909f, 18.9785f, 19.086f);
                pathInstancePath.lineTo(19.0125f, 18.9608f);
                pathInstancePath.lineTo(20.4342f, 12.2532f);
                pathInstancePath.lineTo(20.4547f, 12.1425f);
                pathInstancePath.cubicTo(20.5534f, 11.4746f, 20.1005f, 10.8346f, 19.5837f, 10.7616f);
                pathInstancePath.lineTo(19.4862f, 10.7547f);
                pathInstancePath.lineTo(14.1976f, 10.7547f);
                pathInstancePath.lineTo(14.4568f, 6.72159f);
                pathInstancePath.cubicTo(14.5483f, 5.27314f, 13.5938f, 3.95578f, 12.8635f, 4.2763f);
                pathInstancePath.close();
                pathInstancePath.moveTo(7.0001f, 11.607f);
                pathInstancePath.lineTo(6.7913f, 11.6118f);
                pathInstancePath.lineTo(4.5491f, 11.611f);
                pathInstancePath.lineTo(4.5491f, 19.792f);
                pathInstancePath.lineTo(7.0001f, 19.793f);
                pathInstancePath.lineTo(7.0001f, 11.607f);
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
