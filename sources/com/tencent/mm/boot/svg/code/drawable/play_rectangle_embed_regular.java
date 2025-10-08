package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class play_rectangle_embed_regular extends c {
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
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(2.5f, 4.9375f);
                pathInstancePath.cubicTo(2.5f, 4.41973f, 2.92533f, 4.0f, 3.45f, 4.0f);
                pathInstancePath.lineTo(20.55f, 4.0f);
                pathInstancePath.cubicTo(21.0747f, 4.0f, 21.5f, 4.41973f, 21.5f, 4.9375f);
                pathInstancePath.lineTo(21.5f, 15.4592f);
                pathInstancePath.lineTo(20.36f, 14.3192f);
                pathInstancePath.lineTo(20.36f, 5.125f);
                pathInstancePath.lineTo(3.64f, 5.125f);
                pathInstancePath.lineTo(3.64f, 17.875f);
                pathInstancePath.lineTo(10.7749f, 17.875f);
                pathInstancePath.cubicTo(10.6746f, 18.2429f, 10.6761f, 18.6328f, 10.7794f, 19.0f);
                pathInstancePath.lineTo(3.45f, 19.0f);
                pathInstancePath.cubicTo(2.92533f, 19.0f, 2.5f, 18.5803f, 2.5f, 18.0625f);
                pathInstancePath.lineTo(2.5f, 4.9375f);
                pathInstancePath.close();
                pathInstancePath.moveTo(15.748f, 12.0971f);
                pathInstancePath.lineTo(10.2026f, 15.25f);
                pathInstancePath.cubicTo(9.83289f, 15.4585f, 9.33117f, 15.3282f, 9.11991f, 14.9634f);
                pathInstancePath.cubicTo(9.04069f, 14.8331f, 9.01429f, 14.7028f, 9.01429f, 14.5725f);
                pathInstancePath.lineTo(9.01429f, 8.26666f);
                pathInstancePath.cubicTo(9.01429f, 7.82369f, 9.35757f, 7.48494f, 9.80649f, 7.48494f);
                pathInstancePath.cubicTo(9.93852f, 7.48494f, 10.0706f, 7.511f, 10.2026f, 7.58917f);
                pathInstancePath.lineTo(15.748f, 10.7421f);
                pathInstancePath.cubicTo(16.1177f, 10.9506f, 16.2497f, 11.4456f, 16.0385f, 11.8104f);
                pathInstancePath.cubicTo(15.9592f, 11.9407f, 15.88f, 12.0189f, 15.748f, 12.0971f);
                pathInstancePath.close();
                pathInstancePath.moveTo(10.1545f, 13.9791f);
                pathInstancePath.lineTo(14.6562f, 11.4196f);
                pathInstancePath.lineTo(10.1545f, 8.86007f);
                pathInstancePath.lineTo(10.1545f, 13.9791f);
                pathInstancePath.close();
                pathInstancePath.moveTo(15.8121f, 21.1047f);
                pathInstancePath.lineTo(17.3288f, 15.4443f);
                pathInstancePath.lineTo(18.4879f, 15.7549f);
                pathInstancePath.lineTo(16.9713f, 21.4152f);
                pathInstancePath.lineTo(15.8121f, 21.1047f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.3765f, 18.0046f);
                pathInstancePath.lineTo(14.4665f, 15.9146f);
                pathInstancePath.lineTo(15.315f, 16.7631f);
                pathInstancePath.lineTo(13.6492f, 18.4289f);
                pathInstancePath.lineTo(15.315f, 20.0947f);
                pathInstancePath.lineTo(14.4665f, 20.9432f);
                pathInstancePath.lineTo(12.3765f, 18.8532f);
                pathInstancePath.cubicTo(12.1421f, 18.6188f, 12.1421f, 18.239f, 12.3765f, 18.0046f);
                pathInstancePath.close();
                pathInstancePath.moveTo(21.9243f, 18.0046f);
                pathInstancePath.lineTo(19.8342f, 15.9146f);
                pathInstancePath.lineTo(18.9857f, 16.7631f);
                pathInstancePath.lineTo(20.6515f, 18.4289f);
                pathInstancePath.lineTo(18.9857f, 20.0947f);
                pathInstancePath.lineTo(19.8342f, 20.9432f);
                pathInstancePath.lineTo(21.9243f, 18.8532f);
                pathInstancePath.cubicTo(22.1586f, 18.6188f, 22.1586f, 18.239f, 21.9243f, 18.0046f);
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
