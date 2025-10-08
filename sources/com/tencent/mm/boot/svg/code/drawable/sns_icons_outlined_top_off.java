package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class sns_icons_outlined_top_off extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
        }
        if (i16 != 2) {
            return 0;
        }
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
        pathInstancePath.moveTo(7.408529f, 9.105f);
        pathInstancePath.lineTo(8.256529f, 9.953f);
        pathInstancePath.lineTo(6.412f, 11.799f);
        pathInstancePath.lineTo(9.2f, 11.8f);
        pathInstancePath.lineTo(9.2f, 20.8f);
        pathInstancePath.lineTo(14.8f, 20.8f);
        pathInstancePath.lineTo(14.799529f, 16.496f);
        pathInstancePath.lineTo(15.999529f, 17.696f);
        pathInstancePath.lineTo(16.0f, 21.0f);
        pathInstancePath.cubicTo(16.0f, 21.552284f, 15.552284f, 22.0f, 15.0f, 22.0f);
        pathInstancePath.lineTo(9.0f, 22.0f);
        pathInstancePath.cubicTo(8.447715f, 22.0f, 8.0f, 21.552284f, 8.0f, 21.0f);
        pathInstancePath.lineTo(8.0f, 13.0f);
        pathInstancePath.lineTo(5.928932f, 13.0f);
        pathInstancePath.cubicTo(5.3766475f, 13.0f, 4.928932f, 12.552284f, 4.928932f, 12.0f);
        pathInstancePath.cubicTo(4.928932f, 11.734783f, 5.034289f, 11.48043f, 5.2218256f, 11.292893f);
        pathInstancePath.lineTo(7.408529f, 9.105f);
        pathInstancePath.close();
        pathInstancePath.moveTo(4.697057f, 3.0f);
        pathInstancePath.lineTo(9.105529f, 7.408f);
        pathInstancePath.lineTo(11.292893f, 5.2218256f);
        pathInstancePath.cubicTo(11.683417f, 4.831301f, 12.316583f, 4.831301f, 12.707107f, 5.2218256f);
        pathInstancePath.lineTo(18.778175f, 11.292893f);
        pathInstancePath.cubicTo(19.1687f, 11.683417f, 19.1687f, 12.316583f, 18.778175f, 12.707107f);
        pathInstancePath.cubicTo(18.59064f, 12.894643f, 18.336285f, 13.0f, 18.071068f, 13.0f);
        pathInstancePath.lineTo(16.0f, 13.0f);
        pathInstancePath.lineTo(15.999529f, 14.302f);
        pathInstancePath.lineTo(21.424978f, 19.727922f);
        pathInstancePath.lineTo(20.57645f, 20.57645f);
        pathInstancePath.lineTo(3.8485286f, 3.8485281f);
        pathInstancePath.lineTo(4.697057f, 3.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.0f, 6.212f);
        pathInstancePath.lineTo(9.953528f, 8.257f);
        pathInstancePath.lineTo(14.799529f, 13.102f);
        pathInstancePath.lineTo(14.8f, 11.8f);
        pathInstancePath.lineTo(17.588f, 11.8f);
        pathInstancePath.lineTo(12.0f, 6.212f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
