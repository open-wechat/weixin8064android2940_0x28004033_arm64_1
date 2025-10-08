package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class live_user_level_20_29 extends c {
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
        paintInstancePaint3.setColor(-1);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(6.6f, 15.599999f);
        pathInstancePath.cubicTo(7.5941124f, 15.599999f, 8.4f, 16.405888f, 8.4f, 17.4f);
        pathInstancePath.cubicTo(8.4f, 18.394112f, 7.5941124f, 19.199999f, 6.6f, 19.199999f);
        pathInstancePath.cubicTo(5.6058874f, 19.199999f, 4.8f, 18.394112f, 4.8f, 17.4f);
        pathInstancePath.cubicTo(4.8f, 16.405888f, 5.6058874f, 15.599999f, 6.6f, 15.599999f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(17.4f, 15.599999f);
        pathInstancePath2.cubicTo(18.394112f, 15.599999f, 19.199999f, 16.405888f, 19.199999f, 17.4f);
        pathInstancePath2.cubicTo(19.199999f, 18.394112f, 18.394112f, 19.199999f, 17.4f, 19.199999f);
        pathInstancePath2.cubicTo(16.405888f, 19.199999f, 15.599999f, 18.394112f, 15.599999f, 17.4f);
        pathInstancePath2.cubicTo(15.599999f, 16.405888f, 16.405888f, 15.599999f, 17.4f, 15.599999f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-1);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 0.70710677f, -0.70710677f, 12.0f, 0.70710677f, 0.70710677f, -4.970562f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(12.0f, 14.4f);
        pathInstancePath3.lineTo(8.687623f, 15.8386135f);
        pathInstancePath3.cubicTo(8.484995f, 15.926618f, 8.249391f, 15.833697f, 8.1613865f, 15.631068f);
        pathInstancePath3.cubicTo(8.117241f, 15.529425f, 8.117241f, 15.414021f, 8.1613865f, 15.312377f);
        pathInstancePath3.lineTo(9.6f, 12.0f);
        pathInstancePath3.lineTo(9.6f, 12.0f);
        pathInstancePath3.lineTo(8.1613865f, 8.687623f);
        pathInstancePath3.cubicTo(8.073382f, 8.484995f, 8.166303f, 8.249391f, 8.368932f, 8.1613865f);
        pathInstancePath3.cubicTo(8.470575f, 8.117241f, 8.585979f, 8.117241f, 8.687623f, 8.1613865f);
        pathInstancePath3.lineTo(12.0f, 9.6f);
        pathInstancePath3.lineTo(12.0f, 9.6f);
        pathInstancePath3.lineTo(15.312377f, 8.1613865f);
        pathInstancePath3.cubicTo(15.515005f, 8.073382f, 15.750609f, 8.166303f, 15.8386135f, 8.368932f);
        pathInstancePath3.cubicTo(15.882759f, 8.470575f, 15.882759f, 8.585979f, 15.8386135f, 8.687623f);
        pathInstancePath3.lineTo(14.4f, 12.0f);
        pathInstancePath3.lineTo(14.4f, 12.0f);
        pathInstancePath3.lineTo(15.8386135f, 15.312377f);
        pathInstancePath3.cubicTo(15.926618f, 15.515005f, 15.833697f, 15.750609f, 15.631068f, 15.8386135f);
        pathInstancePath3.cubicTo(15.529425f, 15.882759f, 15.414021f, 15.882759f, 15.312377f, 15.8386135f);
        pathInstancePath3.lineTo(12.0f, 14.4f);
        pathInstancePath3.lineTo(12.0f, 14.4f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-1);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(6.6f, 4.8f);
        pathInstancePath4.cubicTo(7.5941124f, 4.8f, 8.4f, 5.6058874f, 8.4f, 6.6f);
        pathInstancePath4.cubicTo(8.4f, 7.5941124f, 7.5941124f, 8.4f, 6.6f, 8.4f);
        pathInstancePath4.cubicTo(5.6058874f, 8.4f, 4.8f, 7.5941124f, 4.8f, 6.6f);
        pathInstancePath4.cubicTo(4.8f, 5.6058874f, 5.6058874f, 4.8f, 6.6f, 4.8f);
        pathInstancePath4.close();
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint7.setColor(-1);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(17.4f, 4.8f);
        pathInstancePath5.cubicTo(18.394112f, 4.8f, 19.199999f, 5.6058874f, 19.199999f, 6.6f);
        pathInstancePath5.cubicTo(19.199999f, 7.5941124f, 18.394112f, 8.4f, 17.4f, 8.4f);
        pathInstancePath5.cubicTo(16.405888f, 8.4f, 15.599999f, 7.5941124f, 15.599999f, 6.6f);
        pathInstancePath5.cubicTo(15.599999f, 5.6058874f, 16.405888f, 4.8f, 17.4f, 4.8f);
        pathInstancePath5.close();
        canvas.drawPath(pathInstancePath5, paintInstancePaint7);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
