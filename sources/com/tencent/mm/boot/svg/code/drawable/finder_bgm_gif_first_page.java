package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_bgm_gif_first_page extends c {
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
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(11.000303f, 3.0548952f);
                pathInstancePath.lineTo(11.000472f, 4.2634444f);
                pathInstancePath.cubicTo(7.1647005f, 4.754101f, 4.2f, 8.030828f, 4.2f, 12.0f);
                pathInstancePath.cubicTo(4.2f, 16.307821f, 7.6921787f, 19.8f, 12.0f, 19.8f);
                pathInstancePath.cubicTo(16.307821f, 19.8f, 19.8f, 16.307821f, 19.8f, 12.0f);
                pathInstancePath.cubicTo(19.8f, 9.97815f, 19.03073f, 8.135974f, 17.768913f, 6.7501936f);
                pathInstancePath.lineTo(19.05774f, 6.41477f);
                pathInstancePath.cubicTo(20.27382f, 7.949388f, 21.0f, 9.88989f, 21.0f, 12.0f);
                pathInstancePath.cubicTo(21.0f, 16.970562f, 16.970562f, 21.0f, 12.0f, 21.0f);
                pathInstancePath.cubicTo(7.029437f, 21.0f, 3.0f, 16.970562f, 3.0f, 12.0f);
                pathInstancePath.cubicTo(3.0f, 7.3673425f, 6.500207f, 3.5522017f, 11.000303f, 3.0548952f);
                pathInstancePath.close();
                pathInstancePath.moveTo(19.296652f, 1.5612323f);
                pathInstancePath.lineTo(19.29916f, 1.5739541f);
                pathInstancePath.lineTo(19.3f, 3.8799644f);
                pathInstancePath.cubicTo(19.3f, 3.92531f, 19.269487f, 3.9649796f, 19.22566f, 3.976616f);
                pathInstancePath.lineTo(14.499f, 5.230869f);
                pathInstancePath.lineTo(14.5f, 12.0f);
                pathInstancePath.cubicTo(14.5f, 13.325483f, 13.468464f, 14.410039f, 12.164375f, 14.494682f);
                pathInstancePath.lineTo(12.0f, 14.5f);
                pathInstancePath.cubicTo(10.619288f, 14.5f, 9.5f, 13.380712f, 9.5f, 12.0f);
                pathInstancePath.cubicTo(9.5f, 10.619288f, 10.619288f, 9.5f, 12.0f, 9.5f);
                pathInstancePath.cubicTo(12.476136f, 9.5f, 12.921185f, 9.633106f, 13.299963f, 9.864139f);
                pathInstancePath.lineTo(13.3f, 3.819039f);
                pathInstancePath.cubicTo(13.3f, 3.3655841f, 13.605117f, 2.9688869f, 14.043387f, 2.8525248f);
                pathInstancePath.lineTo(19.17434f, 1.4902421f);
                pathInstancePath.cubicTo(19.227718f, 1.4760698f, 19.282478f, 1.5078532f, 19.296652f, 1.5612323f);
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
