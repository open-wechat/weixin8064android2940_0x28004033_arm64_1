package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class live_user_level_10_19 extends c {
    private final int width = 20;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 20;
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
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(4.6f, 4.8f);
        pathInstancePath.cubicTo(5.5941124f, 4.8f, 6.3999996f, 5.6058874f, 6.3999996f, 6.6f);
        pathInstancePath.cubicTo(6.3999996f, 7.5941124f, 5.5941124f, 8.4f, 4.6f, 8.4f);
        pathInstancePath.cubicTo(3.6058874f, 8.4f, 2.8f, 7.5941124f, 2.8f, 6.6f);
        pathInstancePath.cubicTo(2.8f, 5.6058874f, 3.6058874f, 4.8f, 4.6f, 4.8f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(15.4f, 15.599999f);
        pathInstancePath2.cubicTo(16.394112f, 15.599999f, 17.199999f, 16.405888f, 17.199999f, 17.4f);
        pathInstancePath2.cubicTo(17.199999f, 18.394112f, 16.394112f, 19.199999f, 15.4f, 19.199999f);
        pathInstancePath2.cubicTo(14.405887f, 19.199999f, 13.599999f, 18.394112f, 13.599999f, 17.4f);
        pathInstancePath2.cubicTo(13.599999f, 16.405888f, 14.405887f, 15.599999f, 15.4f, 15.599999f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-1);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 0.70710677f, -0.70710677f, 11.414213f, 0.70710677f, 0.70710677f, -3.5563488f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(10.0f, 14.4f);
        pathInstancePath3.lineTo(6.6876235f, 15.8386135f);
        pathInstancePath3.cubicTo(6.4849954f, 15.926618f, 6.249391f, 15.833697f, 6.1613865f, 15.631068f);
        pathInstancePath3.cubicTo(6.117241f, 15.529425f, 6.117241f, 15.414021f, 6.1613865f, 15.312377f);
        pathInstancePath3.lineTo(7.6f, 12.0f);
        pathInstancePath3.lineTo(7.6f, 12.0f);
        pathInstancePath3.lineTo(6.1613865f, 8.687623f);
        pathInstancePath3.cubicTo(6.0733824f, 8.484995f, 6.166303f, 8.249391f, 6.3689313f, 8.1613865f);
        pathInstancePath3.cubicTo(6.470576f, 8.117241f, 6.585979f, 8.117241f, 6.6876235f, 8.1613865f);
        pathInstancePath3.lineTo(10.0f, 9.6f);
        pathInstancePath3.lineTo(10.0f, 9.6f);
        pathInstancePath3.lineTo(13.312377f, 8.1613865f);
        pathInstancePath3.cubicTo(13.515005f, 8.073382f, 13.750609f, 8.166303f, 13.8386135f, 8.368932f);
        pathInstancePath3.cubicTo(13.882759f, 8.470575f, 13.882759f, 8.585979f, 13.8386135f, 8.687623f);
        pathInstancePath3.lineTo(12.4f, 12.0f);
        pathInstancePath3.lineTo(12.4f, 12.0f);
        pathInstancePath3.lineTo(13.8386135f, 15.312377f);
        pathInstancePath3.cubicTo(13.926618f, 15.515005f, 13.833697f, 15.750609f, 13.631068f, 15.8386135f);
        pathInstancePath3.cubicTo(13.529425f, 15.882759f, 13.414021f, 15.882759f, 13.312377f, 15.8386135f);
        pathInstancePath3.lineTo(10.0f, 14.4f);
        pathInstancePath3.lineTo(10.0f, 14.4f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-2565928);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(0.0f, 0.0f);
        pathInstancePath4.lineTo(20.0f, 0.0f);
        pathInstancePath4.lineTo(20.0f, 24.0f);
        pathInstancePath4.lineTo(0.0f, 24.0f);
        pathInstancePath4.lineTo(0.0f, 0.0f);
        pathInstancePath4.close();
        canvas.saveLayerAlpha(null, 0, 31);
        canvas.drawPath(pathInstancePath4, c.instancePaint(paintInstancePaint6, looper));
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
