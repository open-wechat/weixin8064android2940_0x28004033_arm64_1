package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_documentation extends c {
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
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(19.0f, 2.0f);
                pathInstancePath.cubicTo(19.552284f, 2.0f, 20.0f, 2.4477153f, 20.0f, 3.0f);
                pathInstancePath.lineTo(20.0f, 21.001354f);
                pathInstancePath.cubicTo(20.0f, 21.55423f, 19.554161f, 22.0f, 19.004192f, 22.0f);
                pathInstancePath.lineTo(5.9958086f, 22.0f);
                pathInstancePath.cubicTo(5.4489202f, 22.0f, 5.0f, 21.55289f, 5.0f, 21.001354f);
                pathInstancePath.lineTo(5.0f, 2.9986458f);
                pathInstancePath.cubicTo(5.0f, 2.44577f, 5.4458385f, 2.0f, 5.9958086f, 2.0f);
                pathInstancePath.lineTo(19.0f, 2.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(13.0f, 13.0f);
                pathInstancePath.lineTo(8.0f, 13.0f);
                pathInstancePath.lineTo(8.0f, 14.5f);
                pathInstancePath.lineTo(13.0f, 14.5f);
                pathInstancePath.lineTo(13.0f, 13.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(17.0f, 9.0f);
                pathInstancePath.lineTo(8.0f, 9.0f);
                pathInstancePath.lineTo(8.0f, 10.5f);
                pathInstancePath.lineTo(17.0f, 10.5f);
                pathInstancePath.lineTo(17.0f, 9.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(17.0f, 5.0f);
                pathInstancePath.lineTo(8.0f, 5.0f);
                pathInstancePath.lineTo(8.0f, 6.5f);
                pathInstancePath.lineTo(17.0f, 6.5f);
                pathInstancePath.lineTo(17.0f, 5.0f);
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
