package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_giff_effect_on extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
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
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(57.087f, 48.0f);
                pathInstancePath.lineTo(59.3587f, 54.6413f);
                pathInstancePath.lineTo(66.0f, 56.913f);
                pathInstancePath.lineTo(59.3587f, 59.1848f);
                pathInstancePath.lineTo(57.087f, 66.0f);
                pathInstancePath.lineTo(54.8152f, 59.1848f);
                pathInstancePath.lineTo(48.0f, 56.913f);
                pathInstancePath.lineTo(54.8152f, 54.6413f);
                pathInstancePath.lineTo(57.087f, 48.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(30.2089f, 38.6092f);
                pathInstancePath.lineTo(33.3911f, 41.7909f);
                pathInstancePath.lineTo(10.5952f, 64.5909f);
                pathInstancePath.lineTo(7.4129f, 61.4092f);
                pathInstancePath.lineTo(30.2089f, 38.6092f);
                pathInstancePath.close();
                pathInstancePath.moveTo(36.4309f, 2.98864f);
                pathInstancePath.lineTo(36.6773f, 3.14553f);
                pathInstancePath.lineTo(48.4872f, 12.0045f);
                pathInstancePath.lineTo(62.2854f, 7.44241f);
                pathInstancePath.cubicTo(63.69f, 6.97782f, 65.0242f, 8.312f, 64.5596f, 9.7166f);
                pathInstancePath.lineTo(59.9953f, 23.5127f);
                pathInstancePath.lineTo(68.8565f, 35.3247f);
                pathInstancePath.cubicTo(69.6978f, 36.4459f, 68.9877f, 38.012f, 67.6685f, 38.1887f);
                pathInstancePath.lineTo(67.3768f, 38.2046f);
                pathInstancePath.lineTo(52.7744f, 37.8783f);
                pathInstancePath.lineTo(44.4579f, 49.7174f);
                pathInstancePath.cubicTo(43.656f, 50.859f, 41.9539f, 50.6779f, 41.3713f, 49.4827f);
                pathInstancePath.lineTo(41.2703f, 49.2302f);
                pathInstancePath.lineTo(36.7923f, 35.2054f);
                pathInstancePath.lineTo(22.7718f, 30.7317f);
                pathInstancePath.cubicTo(21.4428f, 30.3073f, 21.1072f, 28.6288f, 22.0739f, 27.7159f);
                pathInstancePath.lineTo(22.2846f, 27.5441f);
                pathInstancePath.lineTo(34.1216f, 19.2255f);
                pathInstancePath.lineTo(33.7974f, 4.62518f);
                pathInstancePath.cubicTo(33.7663f, 3.22371f, 35.2555f, 2.3641f, 36.4309f, 2.98864f);
                pathInstancePath.close();
                pathInstancePath.moveTo(38.4194f, 10.0741f);
                pathInstancePath.lineTo(38.6738f, 21.5265f);
                pathInstancePath.lineTo(29.3232f, 28.0969f);
                pathInstancePath.lineTo(40.3728f, 31.6243f);
                pathInstancePath.lineTo(43.903f, 42.6767f);
                pathInstancePath.lineTo(50.473f, 33.3257f);
                pathInstancePath.lineTo(61.9236f, 33.5784f);
                pathInstancePath.lineTo(54.9844f, 24.3319f);
                pathInstancePath.lineTo(58.5995f, 13.3982f);
                pathInstancePath.lineTo(47.6676f, 17.0151f);
                pathInstancePath.lineTo(38.4194f, 10.0741f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.1174f, 6.00002f);
                pathInstancePath.lineTo(13.5259f, 10.4741f);
                pathInstancePath.lineTo(18.0f, 12.1174f);
                pathInstancePath.lineTo(13.5259f, 13.5259f);
                pathInstancePath.lineTo(12.1174f, 18.0f);
                pathInstancePath.lineTo(10.4741f, 13.5259f);
                pathInstancePath.lineTo(6.0f, 12.1174f);
                pathInstancePath.lineTo(10.4741f, 10.4741f);
                pathInstancePath.lineTo(12.1174f, 6.00002f);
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
