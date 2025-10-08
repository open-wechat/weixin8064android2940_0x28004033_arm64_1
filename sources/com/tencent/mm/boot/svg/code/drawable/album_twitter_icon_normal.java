package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class album_twitter_icon_normal extends c {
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
        paintInstancePaint3.setColor(-16777216);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 3.0f, 0.0f, 1.0f, 3.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(15.75f, 0.0f);
        pathInstancePath.cubicTo(16.992f, 0.0f, 18.0f, 1.008f, 18.0f, 2.25f);
        pathInstancePath.lineTo(18.0f, 15.75f);
        pathInstancePath.cubicTo(18.0f, 16.992f, 16.992f, 18.0f, 15.75f, 18.0f);
        pathInstancePath.lineTo(2.25f, 18.0f);
        pathInstancePath.cubicTo(1.008f, 18.0f, 0.0f, 16.992f, 0.0f, 15.75f);
        pathInstancePath.lineTo(0.0f, 2.25f);
        pathInstancePath.cubicTo(0.0f, 1.008f, 1.008f, 0.0f, 2.25f, 0.0f);
        pathInstancePath.lineTo(15.75f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(11.1645f, 4.428f);
        pathInstancePath.cubicTo(9.891f, 4.428f, 8.856f, 5.463f, 8.856f, 6.7365f);
        pathInstancePath.cubicTo(8.856f, 6.9165f, 8.8785f, 7.092f, 8.9145f, 7.263f);
        pathInstancePath.cubicTo(6.9975f, 7.1685f, 5.2965f, 6.246f, 4.158f, 4.851f);
        pathInstancePath.cubicTo(3.96f, 5.193f, 3.8475f, 5.589f, 3.8475f, 6.012f);
        pathInstancePath.cubicTo(3.8475f, 6.813f, 4.257f, 7.5195f, 4.8735f, 7.9335f);
        pathInstancePath.cubicTo(4.4955f, 7.92f, 4.14f, 7.8165f, 3.8295f, 7.6455f);
        pathInstancePath.lineTo(3.8295f, 7.677f);
        pathInstancePath.lineTo(3.8295f, 7.677f);
        pathInstancePath.cubicTo(3.8295f, 8.793f, 4.626f, 9.729f, 5.679f, 9.9405f);
        pathInstancePath.cubicTo(5.4855f, 9.9945f, 5.283f, 10.0215f, 5.0715f, 10.0215f);
        pathInstancePath.cubicTo(4.923f, 10.0215f, 4.779f, 10.008f, 4.6395f, 9.981f);
        pathInstancePath.cubicTo(4.932f, 10.899f, 5.787f, 11.565f, 6.795f, 11.583f);
        pathInstancePath.cubicTo(6.003f, 12.204f, 5.0085f, 12.573f, 3.9285f, 12.573f);
        pathInstancePath.cubicTo(3.744f, 12.573f, 3.5595f, 12.564f, 3.3795f, 12.5415f);
        pathInstancePath.cubicTo(4.3965f, 13.1895f, 5.6115f, 13.572f, 6.912f, 13.572f);
        pathInstancePath.cubicTo(11.1555f, 13.572f, 13.4775f, 10.053f, 13.4775f, 7.0065f);
        pathInstancePath.cubicTo(13.4775f, 6.9075f, 13.4775f, 6.8085f, 13.473f, 6.7095f);
        pathInstancePath.cubicTo(13.923f, 6.3855f, 14.3145f, 5.976f, 14.625f, 5.5125f);
        pathInstancePath.cubicTo(14.211f, 5.697f, 13.7655f, 5.8185f, 13.2975f, 5.877f);
        pathInstancePath.cubicTo(13.7745f, 5.5935f, 14.139f, 5.139f, 14.3145f, 4.599f);
        pathInstancePath.cubicTo(13.869f, 4.8645f, 13.374f, 5.0535f, 12.8475f, 5.157f);
        pathInstancePath.cubicTo(12.4245f, 4.707f, 11.826f, 4.428f, 11.1645f, 4.428f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
