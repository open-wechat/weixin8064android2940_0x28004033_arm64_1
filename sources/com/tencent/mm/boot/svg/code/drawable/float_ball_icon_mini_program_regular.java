package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class float_ball_icon_mini_program_regular extends c {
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
                pathInstancePath.moveTo(20.8499f, 8.47164f);
                pathInstancePath.cubicTo(20.8499f, 6.08393f, 18.7042f, 4.15039f, 16.0494f, 4.15039f);
                pathInstancePath.cubicTo(13.3946f, 4.15039f, 11.2489f, 6.08393f, 11.2489f, 8.47164f);
                pathInstancePath.lineTo(11.2489f, 15.6601f);
                pathInstancePath.cubicTo(11.2489f, 17.2498f, 9.7522f, 18.5274f, 7.90246f, 18.5274f);
                pathInstancePath.cubicTo(6.05272f, 18.5274f, 4.55597f, 17.2498f, 4.55597f, 15.6601f);
                pathInstancePath.cubicTo(4.55597f, 14.3883f, 5.53924f, 13.276f, 6.94472f, 12.9367f);
                pathInstancePath.cubicTo(7.40766f, 12.821f, 7.91194f, 12.4288f, 7.91061f, 11.97f);
                pathInstancePath.cubicTo(7.91061f, 11.5045f, 7.48679f, 11.3688f, 7.06229f, 11.433f);
                pathInstancePath.cubicTo(4.80828f, 11.7743f, 3.1499f, 13.5677f, 3.1499f, 15.6601f);
                pathInstancePath.cubicTo(3.1499f, 18.0478f, 5.29557f, 19.9814f, 7.95038f, 19.9814f);
                pathInstancePath.cubicTo(10.6052f, 19.9814f, 12.7509f, 18.0478f, 12.7509f, 15.6601f);
                pathInstancePath.lineTo(12.7509f, 8.47164f);
                pathInstancePath.cubicTo(12.7509f, 6.88193f, 14.2476f, 5.60438f, 16.0973f, 5.60438f);
                pathInstancePath.cubicTo(17.9471f, 5.60438f, 19.4438f, 6.88193f, 19.4438f, 8.47164f);
                pathInstancePath.cubicTo(19.4438f, 9.78192f, 18.4707f, 10.9013f, 17.0512f, 11.2439f);
                pathInstancePath.cubicTo(16.6371f, 11.3359f, 16.289f, 11.6139f, 16.137f, 11.9687f);
                pathInstancePath.cubicTo(15.8661f, 12.5781f, 16.4622f, 12.8328f, 16.9732f, 12.7428f);
                pathInstancePath.cubicTo(19.2359f, 12.3441f, 20.8499f, 10.5737f, 20.8499f, 8.47164f);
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
