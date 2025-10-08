package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import ev4.c;

/* loaded from: classes12.dex */
public class image_gallery_load_hd_cancel_icon extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-1);
        canvas.saveLayerAlpha(null, ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS, 31);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.5f, 0.0f);
        pathInstancePath.lineTo(1.32f, 0.0f);
        pathInstancePath.cubicTo(5.04f, 3.33f, 8.42f, 7.02f, 12.0f, 10.5f);
        pathInstancePath.cubicTo(15.57f, 7.02f, 18.96f, 3.36f, 22.63f, 0.0f);
        pathInstancePath.lineTo(23.38f, 0.0f);
        pathInstancePath.lineTo(23.52f, 0.52f);
        pathInstancePath.lineTo(24.0f, 0.5f);
        pathInstancePath.lineTo(24.0f, 1.32f);
        pathInstancePath.cubicTo(20.67f, 5.04f, 16.98f, 8.42f, 13.5f, 12.0f);
        pathInstancePath.cubicTo(16.99f, 15.56f, 20.63f, 18.96f, 24.0f, 22.63f);
        pathInstancePath.lineTo(24.0f, 23.38f);
        pathInstancePath.lineTo(23.48f, 23.52f);
        pathInstancePath.lineTo(23.5f, 24.0f);
        pathInstancePath.lineTo(22.67f, 24.0f);
        pathInstancePath.cubicTo(18.96f, 20.66f, 15.58f, 16.98f, 12.0f, 13.51f);
        pathInstancePath.cubicTo(8.43f, 16.98f, 5.04f, 20.65f, 1.35f, 24.0f);
        pathInstancePath.lineTo(0.55f, 24.0f);
        pathInstancePath.lineTo(0.56f, 23.47f);
        pathInstancePath.lineTo(0.0f, 23.48f);
        pathInstancePath.lineTo(0.0f, 22.69f);
        pathInstancePath.cubicTo(3.32f, 18.96f, 7.02f, 15.59f, 10.48f, 12.0f);
        pathInstancePath.cubicTo(7.02f, 8.43f, 3.36f, 5.04f, 0.0f, 1.37f);
        pathInstancePath.lineTo(0.0f, 0.62f);
        pathInstancePath.lineTo(0.52f, 0.48f);
        pathInstancePath.lineTo(0.5f, 0.0f);
        pathInstancePath.lineTo(0.5f, 0.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
