package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class scanner_flash_open_on extends c {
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
            pathInstancePath.moveTo(15.5f, 13.0f);
            pathInstancePath.cubicTo(16.052284f, 13.0f, 16.5f, 13.447716f, 16.5f, 14.0f);
            pathInstancePath.lineTo(16.5f, 16.64922f);
            pathInstancePath.cubicTo(16.5f, 16.876291f, 16.42272f, 17.096601f, 16.280869f, 17.273914f);
            pathInstancePath.lineTo(14.719131f, 19.226086f);
            pathInstancePath.cubicTo(14.577281f, 19.403399f, 14.5f, 19.623709f, 14.5f, 19.85078f);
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
            pathInstancePath.close();
            pathInstancePath.moveTo(12.0f, 19.0f);
            pathInstancePath.cubicTo(11.620304f, 19.0f, 11.306509f, 19.282154f, 11.256846f, 19.64823f);
            pathInstancePath.lineTo(11.25f, 19.75f);
            pathInstancePath.lineTo(11.25f, 21.25f);
            pathInstancePath.cubicTo(11.25f, 21.664213f, 11.585787f, 22.0f, 12.0f, 22.0f);
            pathInstancePath.cubicTo(12.379696f, 22.0f, 12.693491f, 21.717846f, 12.743154f, 21.35177f);
            pathInstancePath.lineTo(12.75f, 21.25f);
            pathInstancePath.lineTo(12.75f, 19.75f);
            pathInstancePath.cubicTo(12.75f, 19.335787f, 12.414213f, 19.0f, 12.0f, 19.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(15.9f, 11.0f);
            pathInstancePath.cubicTo(16.23137f, 11.0f, 16.5f, 11.268629f, 16.5f, 11.6f);
            pathInstancePath.cubicTo(16.5f, 11.931371f, 16.23137f, 12.2f, 15.9f, 12.2f);
            pathInstancePath.lineTo(8.1f, 12.2f);
            pathInstancePath.cubicTo(7.768629f, 12.2f, 7.5f, 11.931371f, 7.5f, 11.6f);
            pathInstancePath.cubicTo(7.5f, 11.268629f, 7.768629f, 11.0f, 8.1f, 11.0f);
            pathInstancePath.lineTo(15.9f, 11.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(19.311651f, 6.4393396f);
            pathInstancePath.cubicTo(19.604544f, 6.732233f, 19.604544f, 7.2071066f, 19.311651f, 7.5f);
            pathInstancePath.lineTo(18.25099f, 8.56066f);
            pathInstancePath.cubicTo(17.958097f, 8.853554f, 17.483223f, 8.853554f, 17.19033f, 8.56066f);
            pathInstancePath.cubicTo(16.897436f, 8.267767f, 16.897436f, 7.7928934f, 17.19033f, 7.5f);
            pathInstancePath.lineTo(18.25099f, 6.4393396f);
            pathInstancePath.cubicTo(18.543884f, 6.1464467f, 19.018757f, 6.1464467f, 19.311651f, 6.4393396f);
            pathInstancePath.close();
            pathInstancePath.moveTo(4.6893396f, 6.4393396f);
            pathInstancePath.cubicTo(4.982233f, 6.1464467f, 5.4571066f, 6.1464467f, 5.75f, 6.4393396f);
            pathInstancePath.lineTo(6.8106604f, 7.5f);
            pathInstancePath.cubicTo(7.1035533f, 7.7928934f, 7.1035533f, 8.267767f, 6.8106604f, 8.56066f);
            pathInstancePath.cubicTo(6.517767f, 8.853554f, 6.0428934f, 8.853554f, 5.75f, 8.56066f);
            pathInstancePath.lineTo(4.6893396f, 7.5f);
            pathInstancePath.cubicTo(4.3964467f, 7.2071066f, 4.3964467f, 6.732233f, 4.6893396f, 6.4393396f);
            pathInstancePath.close();
            pathInstancePath.moveTo(11.997767f, 3.5f);
            pathInstancePath.cubicTo(12.411981f, 3.5f, 12.747767f, 3.8357863f, 12.747767f, 4.25f);
            pathInstancePath.lineTo(12.747767f, 5.75f);
            pathInstancePath.cubicTo(12.747767f, 6.1642137f, 12.411981f, 6.5f, 11.997767f, 6.5f);
            pathInstancePath.cubicTo(11.583553f, 6.5f, 11.247767f, 6.1642137f, 11.247767f, 5.75f);
            pathInstancePath.lineTo(11.247767f, 4.25f);
            pathInstancePath.cubicTo(11.247767f, 3.8357863f, 11.583553f, 3.5f, 11.997767f, 3.5f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
