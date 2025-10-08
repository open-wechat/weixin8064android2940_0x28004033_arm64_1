package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_eighth_note extends c {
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
            paintInstancePaint3.setColor(-16268960);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(12.815f, 2.55273f);
            pathInstancePath.cubicTo(12.2628f, 2.55273f, 11.815f, 3.00045f, 11.815f, 3.55273f);
            pathInstancePath.lineTo(11.815f, 13.88f);
            pathInstancePath.lineTo(11.8121f, 14.3254f);
            pathInstancePath.cubicTo(11.8121f, 15.479f, 11.4737f, 15.6789f, 10.1665f, 15.7836f);
            pathInstancePath.cubicTo(9.71053f, 15.8201f, 9.23211f, 15.8384f, 8.75416f, 15.9664f);
            pathInstancePath.cubicTo(6.48694f, 16.5739f, 5.0366f, 18.513f, 5.51474f, 20.2974f);
            pathInstancePath.cubicTo(5.99288f, 22.0819f, 8.21844f, 23.036f, 10.4857f, 22.4285f);
            pathInstancePath.cubicTo(12.4957f, 21.8899f, 13.8637f, 20.3048f, 13.815f, 18.7087f);
            pathInstancePath.lineTo(13.815f, 7.9899f);
            pathInstancePath.cubicTo(13.815f, 7.87696f, 13.9084f, 7.78585f, 14.021f, 7.7945f);
            pathInstancePath.cubicTo(14.64f, 7.84206f, 15.4844f, 8.04371f, 16.0983f, 8.84583f);
            pathInstancePath.cubicTo(16.7073f, 9.64164f, 16.6669f, 10.4165f, 16.628f, 11.1646f);
            pathInstancePath.cubicTo(16.6215f, 11.2885f, 16.6151f, 11.4117f, 16.6117f, 11.5341f);
            pathInstancePath.cubicTo(16.6095f, 11.6104f, 16.6897f, 11.6568f, 16.7493f, 11.6091f);
            pathInstancePath.cubicTo(17.5637f, 10.9584f, 18.3517f, 8.63772f, 17.4677f, 6.71558f);
            pathInstancePath.cubicTo(16.6879f, 5.01997f, 15.1265f, 4.29487f, 14.1401f, 3.98533f);
            pathInstancePath.cubicTo(13.9495f, 3.92553f, 13.815f, 3.75245f, 13.815f, 3.55273f);
            pathInstancePath.cubicTo(13.815f, 3.00045f, 13.3673f, 2.55273f, 12.815f, 2.55273f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
