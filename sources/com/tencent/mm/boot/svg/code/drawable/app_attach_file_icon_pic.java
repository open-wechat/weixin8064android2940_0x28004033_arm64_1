package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import ev4.c;

/* loaded from: classes12.dex */
public class app_attach_file_icon_pic extends c {
    private final int width = 90;
    private final int height = 90;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 90;
        }
        if (i16 != 2) {
            return 0;
        }
        Canvas canvas = (Canvas) objArr[0];
        Looper looper = (Looper) objArr[1];
        Matrix matrixInstanceMatrix = c.instanceMatrix(looper);
        float[] fArrInstanceMatrixArray = c.instanceMatrixArray(looper);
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
        paintInstancePaint3.setColor(-855310);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(90.0f, 0.0f);
        pathInstancePath.lineTo(90.0f, 90.0f);
        pathInstancePath.lineTo(0.0f, 90.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 21.0f, 0.0f, 1.0f, 27.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.saveLayerAlpha(null, ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS, 31);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(44.0f, 21.962822f);
        pathInstancePath2.lineTo(44.0f, 4.0f);
        pathInstancePath2.lineTo(4.0f, 4.0f);
        pathInstancePath2.lineTo(4.0f, 20.913124f);
        pathInstancePath2.lineTo(14.878189f, 12.518221f);
        pathInstancePath2.cubicTo(15.9883175f, 11.620444f, 17.771101f, 11.663985f, 18.841188f, 12.6042f);
        pathInstancePath2.lineTo(29.616116f, 22.07142f);
        pathInstancePath2.lineTo(35.061848f, 17.385994f);
        pathInstancePath2.cubicTo(36.17116f, 16.44265f, 37.936134f, 16.461815f, 39.013035f, 17.428202f);
        pathInstancePath2.lineTo(44.0f, 21.962822f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(44.0f, 29.16303f);
        pathInstancePath2.lineTo(44.0f, 27.369196f);
        pathInstancePath2.lineTo(36.995003f, 20.999496f);
        pathInstancePath2.lineTo(32.650444f, 24.737488f);
        pathInstancePath2.lineTo(34.997852f, 26.8f);
        pathInstancePath2.lineTo(28.937702f, 26.8f);
        pathInstancePath2.lineTo(16.771114f, 16.110018f);
        pathInstancePath2.lineTo(4.0f, 25.965727f);
        pathInstancePath2.lineTo(4.0f, 32.0f);
        pathInstancePath2.lineTo(44.0f, 32.0f);
        pathInstancePath2.lineTo(44.0f, 29.16303f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(-2.220446E-15f, 2.4f);
        pathInstancePath2.cubicTo(-2.382771E-15f, 1.0745167f, 1.0745167f, 2.4348735E-16f, 2.4f, 0.0f);
        pathInstancePath2.lineTo(45.6f, -2.220446E-15f);
        pathInstancePath2.cubicTo(46.925484f, -2.4639335E-15f, 48.0f, 1.0745167f, 48.0f, 2.4f);
        pathInstancePath2.lineTo(48.0f, 33.6f);
        pathInstancePath2.cubicTo(48.0f, 34.925484f, 46.925484f, 36.0f, 45.6f, 36.0f);
        pathInstancePath2.lineTo(2.4f, 36.0f);
        pathInstancePath2.cubicTo(1.0745167f, 36.0f, 1.623249E-16f, 34.925484f, 0.0f, 33.6f);
        pathInstancePath2.lineTo(-2.220446E-15f, 2.4f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
