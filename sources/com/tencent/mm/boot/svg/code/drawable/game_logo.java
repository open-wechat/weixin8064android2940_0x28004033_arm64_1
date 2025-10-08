package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class game_logo extends c {
    private final int width = 64;
    private final int height = 64;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 64;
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
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(64.0f, 0.0f);
        pathInstancePath.lineTo(64.0f, 64.0f);
        pathInstancePath.lineTo(0.0f, 64.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 14.0f, 0.0f, 1.0f, 14.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-15616);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(10.4624405f, 16.854254f);
        pathInstancePath2.cubicTo(11.012562f, 13.594092f, 13.590585f, 11.023504f, 16.854254f, 10.484127f);
        pathInstancePath2.lineTo(16.854254f, 1.0373106f);
        pathInstancePath2.cubicTo(16.854254f, 0.46435454f, 16.389896f, 3.5527137E-14f, 15.817086f, 3.5527137E-14f);
        pathInstancePath2.lineTo(15.572806f, 3.5527137E-14f);
        pathInstancePath2.cubicTo(15.297821f, 3.5527137E-14f, 15.034029f, 0.10935776f, 14.839513f, 0.3038724f);
        pathInstancePath2.lineTo(0.30372387f, 14.839531f);
        pathInstancePath2.cubicTo(0.10920749f, 15.033894f, -4.1922021E-13f, 15.297835f, -4.1922021E-13f, 15.572818f);
        pathInstancePath2.lineTo(-4.1922021E-13f, 15.817095f);
        pathInstancePath2.cubicTo(-4.1922021E-13f, 16.3899f, 0.4643587f, 16.854254f, 1.0371686f, 16.854254f);
        pathInstancePath2.lineTo(10.4624405f, 16.854254f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-15683841);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(19.101488f, 10.490272f);
        pathInstancePath3.cubicTo(22.347433f, 11.043116f, 24.907736f, 13.606618f, 25.455734f, 16.854254f);
        pathInstancePath3.lineTo(34.74585f, 16.854254f);
        pathInstancePath3.cubicTo(35.413944f, 16.854254f, 35.95574f, 16.312603f, 35.95574f, 15.64435f);
        pathInstancePath3.lineTo(35.95574f, 15.619847f);
        pathInstancePath3.cubicTo(35.95574f, 15.299031f, 35.828236f, 14.991223f, 35.601353f, 14.764338f);
        pathInstancePath3.lineTo(21.191387f, 0.35439494f);
        pathInstancePath3.cubicTo(20.964502f, 0.12735832f, 20.656698f, 3.5527137E-14f, 20.335884f, 3.5527137E-14f);
        pathInstancePath3.lineTo(20.311382f, 3.5527137E-14f);
        pathInstancePath3.cubicTo(19.643135f, 3.5527137E-14f, 19.101488f, 0.54165095f, 19.101488f, 1.209904f);
        pathInstancePath3.lineTo(19.101488f, 10.490272f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-372399);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(16.854254f, 25.485985f);
        pathInstancePath4.cubicTo(13.585773f, 24.945852f, 11.005052f, 22.368458f, 10.460077f, 19.101488f);
        pathInstancePath4.lineTo(1.2098931f, 19.101488f);
        pathInstancePath4.cubicTo(0.5417974f, 19.101488f, -4.1922021E-13f, 19.643135f, -4.1922021E-13f, 20.311382f);
        pathInstancePath4.lineTo(-4.1922021E-13f, 20.32212f);
        pathInstancePath4.cubicTo(-4.1922021E-13f, 20.642933f, 0.12750843f, 20.950739f, 0.35439175f, 21.177622f);
        pathInstancePath4.lineTo(14.778121f, 35.601353f);
        pathInstancePath4.cubicTo(15.005004f, 35.828236f, 15.312809f, 35.95574f, 15.633622f, 35.95574f);
        pathInstancePath4.lineTo(15.6443615f, 35.95574f);
        pathInstancePath4.cubicTo(16.312609f, 35.95574f, 16.854254f, 35.413944f, 16.854254f, 34.74585f);
        pathInstancePath4.lineTo(16.854254f, 25.485985f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 2);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint7.setColor(-16268960);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(25.458155f, 19.101488f);
        pathInstancePath5.cubicTo(24.915146f, 22.355904f, 22.352272f, 24.926037f, 19.101488f, 25.479784f);
        pathInstancePath5.lineTo(19.101488f, 34.74585f);
        pathInstancePath5.cubicTo(19.101488f, 35.413944f, 19.643135f, 35.95574f, 20.311382f, 35.95574f);
        pathInstancePath5.lineTo(20.346624f, 35.95574f);
        pathInstancePath5.cubicTo(20.667437f, 35.95574f, 20.975243f, 35.828236f, 21.202126f, 35.601353f);
        pathInstancePath5.lineTo(35.601353f, 21.202126f);
        pathInstancePath5.cubicTo(35.828236f, 20.975243f, 35.95574f, 20.667437f, 35.95574f, 20.346624f);
        pathInstancePath5.lineTo(35.95574f, 20.311382f);
        pathInstancePath5.cubicTo(35.95574f, 19.643135f, 35.413944f, 19.101488f, 34.74585f, 19.101488f);
        pathInstancePath5.lineTo(25.458155f, 19.101488f);
        pathInstancePath5.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 2);
        canvas.drawPath(pathInstancePath5, paintInstancePaint7);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
