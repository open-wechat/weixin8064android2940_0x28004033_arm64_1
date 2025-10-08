package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import ev4.c;

/* loaded from: classes12.dex */
public class multitalk_loading3 extends c {
    private final int width = 120;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 120;
        }
        if (i16 == 1) {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-1);
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-1);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(60.0f, 24.0f);
        pathInstancePath.cubicTo(66.62742f, 24.0f, 72.0f, 18.627417f, 72.0f, 12.0f);
        pathInstancePath.cubicTo(72.0f, 5.372583f, 66.62742f, 0.0f, 60.0f, 0.0f);
        pathInstancePath.cubicTo(53.37258f, 0.0f, 48.0f, 5.372583f, 48.0f, 12.0f);
        pathInstancePath.cubicTo(48.0f, 18.627417f, 53.37258f, 24.0f, 60.0f, 24.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.0f, 24.0f);
        pathInstancePath.cubicTo(18.627417f, 24.0f, 24.0f, 18.627417f, 24.0f, 12.0f);
        pathInstancePath.cubicTo(24.0f, 5.372583f, 18.627417f, 0.0f, 12.0f, 0.0f);
        pathInstancePath.cubicTo(5.372583f, 0.0f, 0.0f, 5.372583f, 0.0f, 12.0f);
        pathInstancePath.cubicTo(0.0f, 18.627417f, 5.372583f, 24.0f, 12.0f, 24.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(108.0f, 24.0f);
        pathInstancePath.cubicTo(114.62742f, 24.0f, 120.0f, 18.627417f, 120.0f, 12.0f);
        pathInstancePath.cubicTo(120.0f, 5.372583f, 114.62742f, 0.0f, 108.0f, 0.0f);
        pathInstancePath.cubicTo(101.37258f, 0.0f, 96.0f, 5.372583f, 96.0f, 12.0f);
        pathInstancePath.cubicTo(96.0f, 18.627417f, 101.37258f, 24.0f, 108.0f, 24.0f);
        pathInstancePath.close();
        canvas.saveLayerAlpha(null, 76, 31);
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint5);
        canvas.restore();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint6.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(108.0f, 0.0f);
        pathInstancePath2.cubicTo(114.62742f, 0.0f, 120.0f, 5.3725824f, 120.0f, 12.0f);
        pathInstancePath2.cubicTo(120.0f, 18.627419f, 114.62742f, 24.0f, 108.0f, 24.0f);
        pathInstancePath2.cubicTo(101.37258f, 24.0f, 96.0f, 18.627419f, 96.0f, 12.0f);
        pathInstancePath2.cubicTo(96.0f, 5.3725824f, 101.37258f, 0.0f, 108.0f, 0.0f);
        pathInstancePath2.close();
        canvas.saveLayerAlpha(null, ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS, 31);
        canvas.drawPath(pathInstancePath2, c.instancePaint(paintInstancePaint6, looper));
        canvas.restore();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint7.setColor(-1);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(60.0f, 0.0f);
        pathInstancePath3.cubicTo(66.62742f, 0.0f, 72.0f, 5.3725824f, 72.0f, 12.0f);
        pathInstancePath3.cubicTo(72.0f, 18.627419f, 66.62742f, 24.0f, 60.0f, 24.0f);
        pathInstancePath3.cubicTo(53.37258f, 24.0f, 48.0f, 18.627419f, 48.0f, 12.0f);
        pathInstancePath3.cubicTo(48.0f, 5.3725824f, 53.37258f, 0.0f, 60.0f, 0.0f);
        pathInstancePath3.close();
        canvas.saveLayerAlpha(null, 76, 31);
        canvas.drawPath(pathInstancePath3, c.instancePaint(paintInstancePaint7, looper));
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
