package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_pay_minifund extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        pathInstancePath.moveTo(19.604445f, 26.17499f);
        pathInstancePath.lineTo(36.0f, 66.0f);
        pathInstancePath.lineTo(6.2137012f, 27.233997f);
        pathInstancePath.cubicTo(5.992266f, 26.945807f, 6.0463824f, 26.532673f, 6.334574f, 26.311237f);
        pathInstancePath.cubicTo(6.44956f, 26.222887f, 6.590509f, 26.17499f, 6.735518f, 26.17499f);
        pathInstancePath.lineTo(19.604445f, 26.17499f);
        pathInstancePath.close();
        pathInstancePath.moveTo(65.26448f, 26.17499f);
        pathInstancePath.cubicTo(65.40949f, 26.17499f, 65.55044f, 26.222887f, 65.66543f, 26.311237f);
        pathInstancePath.cubicTo(65.95362f, 26.532673f, 66.00774f, 26.945807f, 65.7863f, 27.233997f);
        pathInstancePath.lineTo(65.7863f, 27.233997f);
        pathInstancePath.lineTo(36.0f, 66.0f);
        pathInstancePath.lineTo(52.697777f, 26.17499f);
        pathInstancePath.close();
        pathInstancePath.moveTo(47.9f, 26.17499f);
        pathInstancePath.lineTo(36.0f, 66.0f);
        pathInstancePath.lineTo(24.1f, 26.17499f);
        pathInstancePath.lineTo(47.9f, 26.17499f);
        pathInstancePath.close();
        pathInstancePath.moveTo(29.2f, 12.0f);
        pathInstancePath.lineTo(19.927273f, 22.125f);
        pathInstancePath.lineTo(7.422167f, 22.125f);
        pathInstancePath.cubicTo(7.211729f, 22.125f, 7.0139832f, 22.024357f, 6.8901353f, 21.854223f);
        pathInstancePath.cubicTo(6.6762424f, 21.56039f, 6.7410464f, 21.148798f, 7.034879f, 20.934904f);
        pathInstancePath.lineTo(7.034879f, 20.934904f);
        pathInstancePath.lineTo(19.135954f, 12.126033f);
        pathInstancePath.cubicTo(19.248474f, 12.044126f, 19.384068f, 12.0f, 19.523241f, 12.0f);
        pathInstancePath.lineTo(19.523241f, 12.0f);
        pathInstancePath.lineTo(29.2f, 12.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(39.4f, 12.0f);
        pathInstancePath.lineTo(47.9f, 22.125f);
        pathInstancePath.lineTo(24.1f, 22.125f);
        pathInstancePath.lineTo(32.6f, 12.0f);
        pathInstancePath.lineTo(39.4f, 12.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(51.51333f, 12.0f);
        pathInstancePath.cubicTo(51.65526f, 12.0f, 51.793385f, 12.045888f, 51.9071f, 12.130816f);
        pathInstancePath.lineTo(63.70182f, 20.939688f);
        pathInstancePath.cubicTo(63.99301f, 21.157164f, 64.05277f, 21.569519f, 63.835293f, 21.86071f);
        pathInstancePath.cubicTo(63.71107f, 22.02704f, 63.515644f, 22.125f, 63.308044f, 22.125f);
        pathInstancePath.lineTo(51.43068f, 22.125f);
        pathInstancePath.lineTo(41.488907f, 12.0f);
        pathInstancePath.lineTo(51.51333f, 12.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
