package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class live_user_level_1_9 extends c {
    private final int width = 16;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 16;
        }
        if (i16 == 1) {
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
        paintInstancePaint3.setColor(-1);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 0.70710677f, -0.70710677f, 10.828426f, 0.70710677f, 0.70710677f, -2.1421351f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(8.0f, 14.4f);
        pathInstancePath.lineTo(4.6876235f, 15.8386135f);
        pathInstancePath.cubicTo(4.4849954f, 15.926618f, 4.249391f, 15.833697f, 4.1613865f, 15.631068f);
        pathInstancePath.cubicTo(4.117241f, 15.529425f, 4.117241f, 15.414021f, 4.1613865f, 15.312377f);
        pathInstancePath.lineTo(5.6f, 12.0f);
        pathInstancePath.lineTo(5.6f, 12.0f);
        pathInstancePath.lineTo(4.1613865f, 8.687623f);
        pathInstancePath.cubicTo(4.0733824f, 8.484995f, 4.166303f, 8.249391f, 4.3689313f, 8.1613865f);
        pathInstancePath.cubicTo(4.470576f, 8.117241f, 4.585979f, 8.117241f, 4.6876235f, 8.1613865f);
        pathInstancePath.lineTo(8.0f, 9.6f);
        pathInstancePath.lineTo(8.0f, 9.6f);
        pathInstancePath.lineTo(11.312377f, 8.1613865f);
        pathInstancePath.cubicTo(11.515005f, 8.073382f, 11.750609f, 8.166303f, 11.8386135f, 8.368932f);
        pathInstancePath.cubicTo(11.882759f, 8.470575f, 11.882759f, 8.585979f, 11.8386135f, 8.687623f);
        pathInstancePath.lineTo(10.4f, 12.0f);
        pathInstancePath.lineTo(10.4f, 12.0f);
        pathInstancePath.lineTo(11.8386135f, 15.312377f);
        pathInstancePath.cubicTo(11.926618f, 15.515005f, 11.833697f, 15.750609f, 11.631068f, 15.8386135f);
        pathInstancePath.cubicTo(11.529425f, 15.882759f, 11.414021f, 15.882759f, 11.312377f, 15.8386135f);
        pathInstancePath.lineTo(8.0f, 14.4f);
        pathInstancePath.lineTo(8.0f, 14.4f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-2565928);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.0f, 0.0f);
        pathInstancePath2.lineTo(16.0f, 0.0f);
        pathInstancePath2.lineTo(16.0f, 24.0f);
        pathInstancePath2.lineTo(0.0f, 24.0f);
        pathInstancePath2.lineTo(0.0f, 0.0f);
        pathInstancePath2.close();
        canvas.saveLayerAlpha(null, 0, 31);
        canvas.drawPath(pathInstancePath2, c.instancePaint(paintInstancePaint4, looper));
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
