package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_camera_flash_on extends c {
    private final int width = 30;
    private final int height = 30;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 30;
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
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(18.25001f, 3.5f);
        pathInstancePath.cubicTo(18.25001f, 3.2887099f, 18.11711f, 3.10021f, 17.918108f, 3.02911f);
        pathInstancePath.cubicTo(17.719109f, 2.9581099f, 17.496908f, 3.01981f, 17.363008f, 3.18341f);
        pathInstancePath.lineTo(6.1130085f, 16.93341f);
        pathInstancePath.cubicTo(5.990709f, 17.08291f, 5.965409f, 17.28961f, 6.0482087f, 17.46411f);
        pathInstancePath.cubicTo(6.1309085f, 17.63871f, 6.3068085f, 17.75001f, 6.5f, 17.75001f);
        pathInstancePath.lineTo(11.0f, 17.75001f);
        pathInstancePath.lineTo(11.0f, 26.0f);
        pathInstancePath.cubicTo(11.0f, 26.21141f, 11.132909f, 26.39991f, 11.331908f, 26.47091f);
        pathInstancePath.cubicTo(11.530909f, 26.54201f, 11.753208f, 26.48021f, 11.887009f, 26.31661f);
        pathInstancePath.lineTo(23.137009f, 12.56661f);
        pathInstancePath.cubicTo(23.259308f, 12.4171095f, 23.284609f, 12.21051f, 23.201809f, 12.03591f);
        pathInstancePath.cubicTo(23.119108f, 11.86131f, 22.943209f, 11.75001f, 22.75001f, 11.75001f);
        pathInstancePath.lineTo(18.25001f, 11.75001f);
        pathInstancePath.lineTo(18.25001f, 3.5f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-419430401);
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint5, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(18.25001f, 3.5f);
        pathInstancePath2.cubicTo(18.25001f, 3.2887099f, 18.11711f, 3.10021f, 17.918108f, 3.02911f);
        pathInstancePath2.cubicTo(17.719109f, 2.9581099f, 17.496908f, 3.01981f, 17.363008f, 3.18341f);
        pathInstancePath2.lineTo(6.1130085f, 16.93341f);
        pathInstancePath2.cubicTo(5.990709f, 17.08291f, 5.965409f, 17.28961f, 6.0482087f, 17.46411f);
        pathInstancePath2.cubicTo(6.1309085f, 17.63871f, 6.3068085f, 17.75001f, 6.5f, 17.75001f);
        pathInstancePath2.lineTo(11.0f, 17.75001f);
        pathInstancePath2.lineTo(11.0f, 26.0f);
        pathInstancePath2.cubicTo(11.0f, 26.21141f, 11.132909f, 26.39991f, 11.331908f, 26.47091f);
        pathInstancePath2.cubicTo(11.530909f, 26.54201f, 11.753208f, 26.48021f, 11.887009f, 26.31661f);
        pathInstancePath2.lineTo(23.137009f, 12.56661f);
        pathInstancePath2.cubicTo(23.259308f, 12.4171095f, 23.284609f, 12.21051f, 23.201809f, 12.03591f);
        pathInstancePath2.cubicTo(23.119108f, 11.86131f, 22.943209f, 11.75001f, 22.75001f, 11.75001f);
        pathInstancePath2.lineTo(18.25001f, 11.75001f);
        pathInstancePath2.lineTo(18.25001f, 3.5f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
