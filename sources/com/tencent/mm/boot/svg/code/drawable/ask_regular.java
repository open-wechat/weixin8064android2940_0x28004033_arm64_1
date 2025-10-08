package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class ask_regular extends c {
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
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(4.5f, 7.48f);
            pathInstancePath.cubicTo(4.5f, 4.19f, 7.86f, 1.51f, 12.0f, 1.51f);
            pathInstancePath.lineTo(12.0f, 1.5f);
            pathInstancePath.cubicTo(16.14f, 1.5f, 19.5f, 4.18f, 19.5f, 7.47f);
            pathInstancePath.cubicTo(19.5f, 9.14f, 18.62f, 10.69f, 16.94f, 11.96f);
            pathInstancePath.cubicTo(16.92f, 11.96f, 15.87f, 12.77f, 15.15f, 13.77f);
            pathInstancePath.cubicTo(14.77f, 14.29f, 14.5f, 15.18f, 14.36f, 16.01f);
            pathInstancePath.cubicTo(14.26f, 16.59f, 13.76f, 17.0f, 13.18f, 17.0f);
            pathInstancePath.lineTo(10.86f, 17.0f);
            pathInstancePath.cubicTo(10.39f, 17.0f, 10.0f, 16.62f, 10.0f, 16.14f);
            pathInstancePath.cubicTo(10.0f, 15.66f, 10.38f, 15.28f, 10.86f, 15.28f);
            pathInstancePath.lineTo(11.68f, 15.28f);
            pathInstancePath.cubicTo(12.1f, 15.28f, 12.91f, 15.35f, 12.91f, 15.35f);
            pathInstancePath.cubicTo(13.08f, 14.46f, 13.39f, 13.61f, 13.91f, 12.89f);
            pathInstancePath.cubicTo(14.7324f, 11.7521f, 15.8656f, 10.8702f, 16.007f, 10.7602f);
            pathInstancePath.cubicTo(16.0134f, 10.7552f, 16.0178f, 10.7517f, 16.02f, 10.75f);
            pathInstancePath.cubicTo(16.91f, 10.08f, 17.98f, 8.96f, 17.98f, 7.47f);
            pathInstancePath.cubicTo(17.98f, 5.33f, 15.69f, 3.02f, 12.0f, 3.02f);
            pathInstancePath.cubicTo(8.31f, 3.02f, 6.02f, 5.33f, 6.02f, 7.47f);
            pathInstancePath.cubicTo(6.02f, 8.99f, 7.11f, 10.44f, 8.86f, 11.26f);
            pathInstancePath.cubicTo(9.24f, 11.44f, 9.41f, 11.89f, 9.23f, 12.27f);
            pathInstancePath.cubicTo(9.05f, 12.65f, 8.6f, 12.82f, 8.22f, 12.64f);
            pathInstancePath.cubicTo(5.92f, 11.57f, 4.5f, 9.59f, 4.5f, 7.48f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-16777216);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(14.0f, 21.0f);
            pathInstancePath2.cubicTo(14.0f, 21.8284f, 13.1941f, 22.5f, 12.2f, 22.5f);
            pathInstancePath2.cubicTo(11.2059f, 22.5f, 10.4f, 21.8284f, 10.4f, 21.0f);
            pathInstancePath2.cubicTo(10.4f, 20.1716f, 11.2059f, 19.5f, 12.2f, 19.5f);
            pathInstancePath2.cubicTo(13.1941f, 19.5f, 14.0f, 20.1716f, 14.0f, 21.0f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
