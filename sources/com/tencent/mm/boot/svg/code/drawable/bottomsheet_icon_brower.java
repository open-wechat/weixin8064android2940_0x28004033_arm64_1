package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class bottomsheet_icon_brower extends c {
    private final int width = 96;
    private final int height = 96;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 96;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-8683387);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(68.0f, 68.0f);
        pathInstancePath.lineTo(68.0f, 73.0f);
        pathInstancePath.cubicTo(62.75382f, 77.365776f, 55.755802f, 80.0f, 48.0f, 80.0f);
        pathInstancePath.cubicTo(43.030067f, 80.0f, 38.205288f, 78.816f, 34.0f, 77.0f);
        pathInstancePath.lineTo(48.0f, 52.0f);
        pathInstancePath.lineTo(44.0f, 48.0f);
        pathInstancePath.lineTo(36.0f, 48.0f);
        pathInstancePath.lineTo(28.0f, 40.0f);
        pathInstancePath.lineTo(44.0f, 24.0f);
        pathInstancePath.lineTo(38.0f, 18.0f);
        pathInstancePath.cubicTo(40.952587f, 16.616444f, 44.470387f, 16.0f, 48.0f, 16.0f);
        pathInstancePath.cubicTo(52.40803f, 16.0f, 56.485584f, 16.82889f, 60.0f, 18.0f);
        pathInstancePath.lineTo(60.0f, 24.0f);
        pathInstancePath.lineTo(64.0f, 28.0f);
        pathInstancePath.lineTo(73.0f, 28.0f);
        pathInstancePath.cubicTo(75.21601f, 30.406666f, 76.81651f, 33.097332f, 78.0f, 36.0f);
        pathInstancePath.lineTo(64.0f, 36.0f);
        pathInstancePath.lineTo(56.0f, 44.0f);
        pathInstancePath.lineTo(56.0f, 56.0f);
        pathInstancePath.lineTo(68.0f, 68.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(24.0f, 69.0f);
        pathInstancePath.cubicTo(19.024445f, 63.343204f, 16.0f, 55.91894f, 16.0f, 48.0f);
        pathInstancePath.cubicTo(16.0f, 46.501648f, 16.08311f, 45.241016f, 16.0f, 44.0f);
        pathInstancePath.lineTo(24.0f, 52.0f);
        pathInstancePath.lineTo(24.0f, 69.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(48.0f, 8.0f);
        pathInstancePath.cubicTo(25.908443f, 8.0f, 8.0f, 25.908443f, 8.0f, 48.0f);
        pathInstancePath.cubicTo(8.0f, 70.09155f, 25.908443f, 88.0f, 48.0f, 88.0f);
        pathInstancePath.cubicTo(70.09155f, 88.0f, 88.0f, 70.09155f, 88.0f, 48.0f);
        pathInstancePath.cubicTo(88.0f, 25.908443f, 70.09155f, 8.0f, 48.0f, 8.0f);
        pathInstancePath.lineTo(48.0f, 8.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
