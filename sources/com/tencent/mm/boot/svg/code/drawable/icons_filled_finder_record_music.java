package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_finder_record_music extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
            paintInstancePaint3.setColor(-436207616);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(12.8152f, 2.55273f);
            pathInstancePath.cubicTo(12.263f, 2.55273f, 11.8152f, 3.00045f, 11.8152f, 3.55273f);
            pathInstancePath.lineTo(11.8152f, 13.88f);
            pathInstancePath.lineTo(11.8123f, 14.3254f);
            pathInstancePath.cubicTo(11.8123f, 15.479f, 11.4739f, 15.6789f, 10.1667f, 15.7836f);
            pathInstancePath.cubicTo(9.71077f, 15.8201f, 9.23235f, 15.8384f, 8.75441f, 15.9664f);
            pathInstancePath.cubicTo(6.48718f, 16.5739f, 5.03684f, 18.513f, 5.51498f, 20.2974f);
            pathInstancePath.cubicTo(5.99312f, 22.0819f, 8.21868f, 23.036f, 10.4859f, 22.4285f);
            pathInstancePath.cubicTo(12.4959f, 21.8899f, 13.8639f, 20.3048f, 13.8152f, 18.7087f);
            pathInstancePath.lineTo(13.8152f, 7.9899f);
            pathInstancePath.cubicTo(13.8152f, 7.87696f, 13.9086f, 7.78585f, 14.0212f, 7.7945f);
            pathInstancePath.cubicTo(14.6402f, 7.84206f, 15.4846f, 8.04371f, 16.0985f, 8.84583f);
            pathInstancePath.cubicTo(16.7075f, 9.64164f, 16.6671f, 10.4165f, 16.6282f, 11.1646f);
            pathInstancePath.cubicTo(16.6217f, 11.2885f, 16.6153f, 11.4117f, 16.6119f, 11.5341f);
            pathInstancePath.cubicTo(16.6097f, 11.6104f, 16.6899f, 11.6568f, 16.7495f, 11.6091f);
            pathInstancePath.cubicTo(17.5639f, 10.9584f, 18.3519f, 8.63772f, 17.4679f, 6.71558f);
            pathInstancePath.cubicTo(16.6881f, 5.01997f, 15.1267f, 4.29487f, 14.1403f, 3.98533f);
            pathInstancePath.cubicTo(13.9497f, 3.92553f, 13.8152f, 3.75245f, 13.8152f, 3.55273f);
            pathInstancePath.cubicTo(13.8152f, 3.00045f, 13.3675f, 2.55273f, 12.8152f, 2.55273f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
