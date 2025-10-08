package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class game_comment_more_user_dark extends c {
    private final int width = 14;
    private final int height = 12;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 14;
        }
        if (i16 == 1) {
            return 12;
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
            paintInstancePaint3.setColor(-419430401);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(10.9665f, 10.2673f);
            pathInstancePath.lineTo(10.9665f, 10.55f);
            pathInstancePath.lineTo(1.28319f, 10.55f);
            pathInstancePath.lineTo(1.28319f, 10.2673f);
            pathInstancePath.cubicTo(1.28319f, 10.135f, 1.42145f, 9.91356f, 1.54007f, 9.85568f);
            pathInstancePath.lineTo(4.84194f, 8.2444f);
            pathInstancePath.cubicTo(5.73123f, 7.81044f, 5.95372f, 6.76056f, 5.31438f, 6.00278f);
            pathInstancePath.lineTo(5.10348f, 5.75282f);
            pathInstancePath.cubicTo(4.78071f, 5.37026f, 4.49152f, 4.57994f, 4.49152f, 4.08039f);
            pathInstancePath.lineTo(4.49152f, 3.08306f);
            pathInstancePath.cubicTo(4.49152f, 2.18218f, 5.22437f, 1.44997f, 6.12485f, 1.44997f);
            pathInstancePath.cubicTo(7.02645f, 1.44997f, 7.75819f, 2.18201f, 7.75819f, 3.08343f);
            pathInstancePath.lineTo(7.75819f, 4.08092f);
            pathInstancePath.cubicTo(7.75819f, 4.5792f, 7.4678f, 5.37246f, 7.14619f, 5.7537f);
            pathInstancePath.lineTo(6.9353f, 6.00369f);
            pathInstancePath.cubicTo(6.29727f, 6.76001f, 6.51736f, 7.81087f, 7.40787f, 8.24525f);
            pathInstancePath.lineTo(10.7097f, 9.85586f);
            pathInstancePath.cubicTo(10.8292f, 9.91415f, 10.9665f, 10.1335f, 10.9665f, 10.2673f);
            pathInstancePath.close();
            pathInstancePath.moveTo(3.79159f, 4.08042f);
            pathInstancePath.cubicTo(3.79159f, 4.74554f, 4.13944f, 5.69567f, 4.56853f, 6.20425f);
            pathInstancePath.lineTo(4.77943f, 6.45421f);
            pathInstancePath.cubicTo(5.12524f, 6.86407f, 5.01389f, 7.38165f, 4.53502f, 7.61533f);
            pathInstancePath.lineTo(1.23314f, 9.22661f);
            pathInstancePath.cubicTo(0.87384f, 9.40195f, 0.583252f, 9.86772f, 0.583252f, 10.2674f);
            pathInstancePath.lineTo(0.583252f, 10.6676f);
            pathInstancePath.cubicTo(0.583252f, 10.9909f, 0.844793f, 11.25f, 1.16742f, 11.25f);
            pathInstancePath.lineTo(11.0824f, 11.25f);
            pathInstancePath.cubicTo(11.4035f, 11.25f, 11.6666f, 10.9892f, 11.6666f, 10.6676f);
            pathInstancePath.lineTo(11.6666f, 10.2674f);
            pathInstancePath.cubicTo(11.6666f, 9.86468f, 11.3756f, 9.40182f, 11.0167f, 9.22674f);
            pathInstancePath.lineTo(7.71482f, 7.61613f);
            pathInstancePath.cubicTo(7.23394f, 7.38157f, 7.12652f, 6.86272f, 7.47041f, 6.45508f);
            pathInstancePath.lineTo(7.6813f, 6.20508f);
            pathInstancePath.cubicTo(8.1088f, 5.69834f, 8.45825f, 4.74542f, 8.45825f, 4.08094f);
            pathInstancePath.lineTo(8.45825f, 3.08345f);
            pathInstancePath.cubicTo(8.45825f, 1.79591f, 7.41358f, 0.75f, 6.12492f, 0.75f);
            pathInstancePath.cubicTo(4.83888f, 0.75f, 3.79159f, 1.79456f, 3.79159f, 3.08309f);
            pathInstancePath.lineTo(3.79159f, 4.08042f);
            pathInstancePath.close();
            pathInstancePath.moveTo(8.74993f, 1.33332f);
            pathInstancePath.cubicTo(8.43491f, 1.33332f, 8.13689f, 1.40698f, 7.87265f, 1.53786f);
            pathInstancePath.cubicTo(8.02872f, 1.71423f, 8.15853f, 1.91435f, 8.25594f, 2.13208f);
            pathInstancePath.cubicTo(8.40768f, 2.06853f, 8.57463f, 2.03332f, 8.74993f, 2.03332f);
            pathInstancePath.cubicTo(9.44975f, 2.03332f, 10.0148f, 2.59276f, 10.0148f, 3.27787f);
            pathInstancePath.lineTo(10.0148f, 4.10911f);
            pathInstancePath.cubicTo(10.0148f, 4.49534f, 9.78056f, 5.12868f, 9.52786f, 5.42511f);
            pathInstancePath.lineTo(9.35027f, 5.63343f);
            pathInstancePath.cubicTo(8.76249f, 6.32293f, 8.96739f, 7.29108f, 9.7845f, 7.6855f);
            pathInstancePath.lineTo(12.565f, 9.02767f);
            pathInstancePath.cubicTo(12.6269f, 9.05756f, 12.7166f, 9.19934f, 12.7166f, 9.26445f);
            pathInstancePath.lineTo(12.7166f, 9.38332f);
            pathInstancePath.lineTo(11.2446f, 9.38332f);
            pathInstancePath.cubicTo(11.4435f, 9.56273f, 11.5962f, 9.8246f, 11.6477f, 10.0833f);
            pathInstancePath.lineTo(12.9247f, 10.0833f);
            pathInstancePath.cubicTo(13.1951f, 10.0833f, 13.4166f, 9.86602f, 13.4166f, 9.59797f);
            pathInstancePath.lineTo(13.4166f, 9.26445f);
            pathInstancePath.cubicTo(13.4166f, 8.92889f, 13.1716f, 8.54317f, 12.8693f, 8.39727f);
            pathInstancePath.lineTo(10.0888f, 7.0551f);
            pathInstancePath.cubicTo(9.68385f, 6.85963f, 9.59338f, 6.42726f, 9.88297f, 6.08755f);
            pathInstancePath.lineTo(10.0606f, 5.87923f);
            pathInstancePath.cubicTo(10.4206f, 5.45693f, 10.7148f, 4.66284f, 10.7148f, 4.10911f);
            pathInstancePath.lineTo(10.7148f, 3.27787f);
            pathInstancePath.cubicTo(10.7148f, 2.20491f, 9.83512f, 1.33332f, 8.74993f, 1.33332f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
