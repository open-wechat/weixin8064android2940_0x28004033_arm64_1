package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class lucky_money_topbar_bg extends c {
    private final int width = 1125;
    private final int height = 450;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 1125;
        }
        if (i16 == 1) {
            return 450;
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-830141);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 0.0f);
            pathInstancePath.lineTo(1125.0f, 0.0f);
            pathInstancePath.lineTo(1125.0f, 450.0f);
            pathInstancePath.lineTo(0.0f, 450.0f);
            pathInstancePath.lineTo(0.0f, 0.0f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-7503);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(935.0221f, 137.7136f);
            pathInstancePath2.lineTo(922.7129f, 142.13159f);
            pathInstancePath2.lineTo(927.98267f, 153.08679f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.saveLayerAlpha(null, 51, 31);
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
            canvas.drawPath(pathInstancePath2, paintInstancePaint5);
            canvas.restore();
            Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint6.setColor(-7503);
            Path pathInstancePath3 = c.instancePath(looper);
            pathInstancePath3.moveTo(361.60098f, 63.0f);
            pathInstancePath3.cubicTo(356.8312f, 63.0f, 351.0058f, 70.35558f, 356.30338f, 74.58397f);
            pathInstancePath3.cubicTo(361.60098f, 78.81235f, 366.37076f, 63.0f, 361.60098f, 63.0f);
            pathInstancePath3.close();
            canvas.saveLayerAlpha(null, 51, 31);
            Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint6, looper);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
            canvas.drawPath(pathInstancePath3, paintInstancePaint7);
            canvas.restore();
            Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint8.setColor(-2130713935);
            Path pathInstancePath4 = c.instancePath(looper);
            pathInstancePath4.moveTo(196.39885f, 372.45007f);
            pathInstancePath4.cubicTo(191.62906f, 372.45007f, 185.80365f, 379.80566f, 191.10124f, 384.03406f);
            pathInstancePath4.cubicTo(196.39885f, 388.26242f, 201.16862f, 372.45007f, 196.39885f, 372.45007f);
            pathInstancePath4.close();
            canvas.saveLayerAlpha(null, 51, 31);
            Paint paintInstancePaint9 = c.instancePaint(paintInstancePaint8, looper);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 2);
            canvas.drawPath(pathInstancePath4, paintInstancePaint9);
            canvas.restore();
            Paint paintInstancePaint10 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint10.setColor(-7503);
            Path pathInstancePath5 = c.instancePath(looper);
            pathInstancePath5.moveTo(331.1989f, 330.99368f);
            pathInstancePath5.cubicTo(331.1989f, 330.99368f, 331.79904f, 337.22104f, 334.81866f, 340.22473f);
            pathInstancePath5.cubicTo(337.8383f, 343.22842f, 336.03473f, 330.85147f, 336.03473f, 330.85147f);
            pathInstancePath5.lineTo(331.1989f, 330.99368f);
            pathInstancePath5.close();
            canvas.saveLayerAlpha(null, 51, 31);
            Paint paintInstancePaint11 = c.instancePaint(paintInstancePaint10, looper);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 2);
            canvas.drawPath(pathInstancePath5, paintInstancePaint11);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
