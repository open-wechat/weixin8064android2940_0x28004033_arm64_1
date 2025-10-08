package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_brand_custom_game_loading_white_logo extends c {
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
            paintInstancePaint3.setColor(-1);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(15.5517f, 7.85772f);
            pathInstancePath.cubicTo(12.0137f, 4.59614f, 6.88074f, 4.48022f, 4.08826f, 7.5969f);
            pathInstancePath.cubicTo(1.29578f, 10.7136f, 1.89844f, 15.8984f, 5.44943f, 19.1468f);
            pathInstancePath.cubicTo(9.00043f, 22.3952f, 14.1204f, 22.5243f, 16.9155f, 19.4102f);
            pathInstancePath.cubicTo(19.7106f, 16.2962f, 19.0897f, 11.1193f, 15.5517f, 7.85772f);
            pathInstancePath.close();
            pathInstancePath.moveTo(15.3205f, 12.5551f);
            pathInstancePath.cubicTo(14.6477f, 13.8303f, 12.8761f, 14.1965f, 11.3669f, 13.3771f);
            pathInstancePath.cubicTo(9.85766f, 12.5578f, 9.17707f, 10.8558f, 9.86545f, 9.57545f);
            pathInstancePath.cubicTo(10.5538f, 8.29505f, 12.3098f, 7.93149f, 13.8191f, 8.75347f);
            pathInstancePath.cubicTo(15.3283f, 9.57545f, 15.9907f, 11.28f, 15.3205f, 12.5551f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-1);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(18.5324f, 3.07323f);
            pathInstancePath2.cubicTo(19.9396f, 2.70085f, 21.4421f, 3.78582f, 21.8785f, 5.48428f);
            pathInstancePath2.cubicTo(22.315f, 7.18273f, 21.5373f, 8.89457f, 20.1301f, 9.26159f);
            pathInstancePath2.cubicTo(18.7229f, 9.6286f, 17.2204f, 8.55167f, 16.7866f, 6.85054f);
            pathInstancePath2.cubicTo(16.3528f, 5.14941f, 17.1305f, 3.4456f, 18.5324f, 3.07323f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
