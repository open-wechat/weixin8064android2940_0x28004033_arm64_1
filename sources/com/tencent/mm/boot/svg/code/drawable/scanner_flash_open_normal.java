package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class scanner_flash_open_normal extends c {
    private final int width = 24;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 24;
        }
        if (i16 == 1) {
            return 32;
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
            c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-419430401);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(14.5f, 19.85078f);
            pathInstancePath.lineTo(14.5f, 30.0f);
            pathInstancePath.cubicTo(14.5f, 30.552284f, 14.052284f, 31.0f, 13.5f, 31.0f);
            pathInstancePath.lineTo(10.5f, 31.0f);
            pathInstancePath.cubicTo(9.947715f, 31.0f, 9.5f, 30.552284f, 9.5f, 30.0f);
            pathInstancePath.lineTo(9.5f, 19.85078f);
            pathInstancePath.cubicTo(9.5f, 19.623709f, 9.422719f, 19.403399f, 9.280869f, 19.226086f);
            pathInstancePath.lineTo(7.719131f, 17.273914f);
            pathInstancePath.cubicTo(7.5772805f, 17.096601f, 7.5f, 16.876291f, 7.5f, 16.64922f);
            pathInstancePath.lineTo(7.5f, 14.0f);
            pathInstancePath.cubicTo(7.5f, 13.447716f, 7.9477153f, 13.0f, 8.5f, 13.0f);
            pathInstancePath.lineTo(15.5f, 13.0f);
            pathInstancePath.cubicTo(16.052284f, 13.0f, 16.5f, 13.447716f, 16.5f, 14.0f);
            pathInstancePath.lineTo(16.5f, 16.64922f);
            pathInstancePath.cubicTo(16.5f, 16.876291f, 16.42272f, 17.096601f, 16.280869f, 17.273914f);
            pathInstancePath.lineTo(14.719131f, 19.226086f);
            pathInstancePath.cubicTo(14.577281f, 19.403399f, 14.5f, 19.623709f, 14.5f, 19.85078f);
            pathInstancePath.close();
            pathInstancePath.moveTo(13.3f, 19.079063f);
            pathInstancePath.lineTo(15.3f, 16.579063f);
            pathInstancePath.lineTo(15.3f, 14.2f);
            pathInstancePath.lineTo(8.7f, 14.2f);
            pathInstancePath.lineTo(8.7f, 16.579063f);
            pathInstancePath.lineTo(10.7f, 19.079063f);
            pathInstancePath.lineTo(10.7f, 29.8f);
            pathInstancePath.lineTo(13.3f, 29.8f);
            pathInstancePath.lineTo(13.3f, 19.079063f);
            pathInstancePath.close();
            pathInstancePath.moveTo(8.1f, 11.0f);
            pathInstancePath.lineTo(15.9f, 11.0f);
            pathInstancePath.cubicTo(16.23137f, 11.0f, 16.5f, 11.268629f, 16.5f, 11.6f);
            pathInstancePath.cubicTo(16.5f, 11.931371f, 16.23137f, 12.2f, 15.9f, 12.2f);
            pathInstancePath.lineTo(8.1f, 12.2f);
            pathInstancePath.cubicTo(7.768629f, 12.2f, 7.5f, 11.931371f, 7.5f, 11.6f);
            pathInstancePath.cubicTo(7.5f, 11.268629f, 7.768629f, 11.0f, 8.1f, 11.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(12.0f, 21.0f);
            pathInstancePath.cubicTo(12.33137f, 21.0f, 12.6f, 21.26863f, 12.6f, 21.6f);
            pathInstancePath.lineTo(12.6f, 22.9f);
            pathInstancePath.cubicTo(12.6f, 23.23137f, 12.33137f, 23.5f, 12.0f, 23.5f);
            pathInstancePath.cubicTo(11.66863f, 23.5f, 11.4f, 23.23137f, 11.4f, 22.9f);
            pathInstancePath.lineTo(11.4f, 21.6f);
            pathInstancePath.cubicTo(11.4f, 21.26863f, 11.66863f, 21.0f, 12.0f, 21.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
