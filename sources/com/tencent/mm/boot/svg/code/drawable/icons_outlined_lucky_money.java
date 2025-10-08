package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_lucky_money extends c {
    private final int width = 28;
    private final int height = 28;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 28;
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
                paintInstancePaint3.setColor(-855638017);
                paintInstancePaint3.setColor(-855638017);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(21.5833f, 2.9165f);
                pathInstancePath.cubicTo(22.2277f, 2.9165f, 22.75f, 3.43884f, 22.75f, 4.08317f);
                pathInstancePath.lineTo(22.75f, 23.9165f);
                pathInstancePath.cubicTo(22.75f, 24.5608f, 22.2277f, 25.0832f, 21.5833f, 25.0832f);
                pathInstancePath.lineTo(6.41667f, 25.0832f);
                pathInstancePath.cubicTo(5.77233f, 25.0832f, 5.25f, 24.5608f, 5.25f, 23.9165f);
                pathInstancePath.lineTo(5.25f, 4.08317f);
                pathInstancePath.cubicTo(5.25f, 3.43884f, 5.77233f, 2.9165f, 6.41667f, 2.9165f);
                pathInstancePath.lineTo(21.5833f, 2.9165f);
                pathInstancePath.close();
                pathInstancePath.moveTo(21.35f, 4.3165f);
                pathInstancePath.lineTo(6.65f, 4.3165f);
                pathInstancePath.lineTo(6.64933f, 8.27833f);
                pathInstancePath.cubicTo(7.78306f, 9.63103f, 9.52561f, 10.6508f, 11.577f, 11.107f);
                pathInstancePath.cubicTo(11.5285f, 11.3026f, 11.5f, 11.506f, 11.5f, 11.7167f);
                pathInstancePath.cubicTo(11.5f, 11.8003f, 11.5045f, 11.8828f, 11.5125f, 11.9644f);
                pathInstancePath.cubicTo(9.7236f, 11.6843f, 8.07335f, 11.108f, 6.65019f, 10.3044f);
                pathInstancePath.lineTo(6.65f, 23.6832f);
                pathInstancePath.lineTo(21.35f, 23.6832f);
                pathInstancePath.lineTo(21.351f, 10.3038f);
                pathInstancePath.cubicTo(19.9276f, 11.1077f, 18.2769f, 11.6842f, 16.4875f, 11.9644f);
                pathInstancePath.cubicTo(16.4955f, 11.8828f, 16.5f, 11.8003f, 16.5f, 11.7167f);
                pathInstancePath.cubicTo(16.5f, 11.506f, 16.4715f, 11.3026f, 16.423f, 11.107f);
                pathInstancePath.cubicTo(18.475f, 10.6507f, 20.2179f, 9.63044f, 21.3516f, 8.27716f);
                pathInstancePath.lineTo(21.35f, 4.3165f);
                pathInstancePath.close();
                pathInstancePath.moveTo(14.0f, 9.84356f);
                pathInstancePath.cubicTo(15.0068f, 9.84356f, 15.8229f, 10.6597f, 15.8229f, 11.6665f);
                pathInstancePath.cubicTo(15.8229f, 12.6733f, 15.0068f, 13.4894f, 14.0f, 13.4894f);
                pathInstancePath.cubicTo(12.9932f, 13.4894f, 12.1771f, 12.6733f, 12.1771f, 11.6665f);
                pathInstancePath.cubicTo(12.1771f, 10.6597f, 12.9932f, 9.84356f, 14.0f, 9.84356f);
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
