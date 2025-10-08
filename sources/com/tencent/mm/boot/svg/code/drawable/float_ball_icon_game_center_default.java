package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class float_ball_icon_game_center_default extends c {
    private final int width = 48;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 48;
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
        pathInstancePath.lineTo(48.0f, 0.0f);
        pathInstancePath.lineTo(48.0f, 48.0f);
        pathInstancePath.lineTo(0.0f, 48.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 10.0f, 0.0f, 1.0f, 10.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-352965);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(2.3050551f, 13.125f);
        pathInstancePath2.cubicTo(2.4187791f, 12.8417225f, 2.5899003f, 12.576766f, 2.818128f, 12.348538f);
        pathInstancePath2.lineTo(12.348538f, 2.818128f);
        pathInstancePath2.cubicTo(12.577369f, 2.5892978f, 12.842251f, 2.41826f, 13.125f, 2.3047276f);
        pathInstancePath2.lineTo(13.125f, 9.1779f);
        pathInstancePath2.cubicTo(11.120219f, 9.539286f, 9.539286f, 11.120219f, 9.1779f, 13.125f);
        pathInstancePath2.lineTo(2.3050551f, 13.125f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-15683841);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(25.695272f, 13.125f);
        pathInstancePath3.lineTo(18.8221f, 13.125f);
        pathInstancePath3.cubicTo(18.460714f, 11.120219f, 16.879782f, 9.539286f, 14.875f, 9.1779f);
        pathInstancePath3.lineTo(14.875f, 2.3050551f);
        pathInstancePath3.cubicTo(15.1582775f, 2.4187791f, 15.423234f, 2.5899003f, 15.651462f, 2.818128f);
        pathInstancePath3.lineTo(25.181871f, 12.348538f);
        pathInstancePath3.cubicTo(25.410702f, 12.577369f, 25.58174f, 12.842251f, 25.695272f, 13.125f);
        pathInstancePath3.lineTo(25.695272f, 13.125f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-16268960);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(25.694944f, 14.875f);
        pathInstancePath4.cubicTo(25.58122f, 15.1582775f, 25.410099f, 15.423234f, 25.181871f, 15.651462f);
        pathInstancePath4.lineTo(15.651462f, 25.181871f);
        pathInstancePath4.cubicTo(15.422631f, 25.410702f, 15.157749f, 25.58174f, 14.875f, 25.695272f);
        pathInstancePath4.lineTo(14.875f, 18.8221f);
        pathInstancePath4.cubicTo(16.879782f, 18.460714f, 18.460714f, 16.879782f, 18.8221f, 14.875f);
        pathInstancePath4.lineTo(25.694944f, 14.875f);
        pathInstancePath4.lineTo(25.694944f, 14.875f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 2);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint7.setColor(-372399);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(2.3047276f, 14.875f);
        pathInstancePath5.lineTo(9.1779f, 14.875f);
        pathInstancePath5.cubicTo(9.539286f, 16.879782f, 11.120219f, 18.460714f, 13.125f, 18.8221f);
        pathInstancePath5.lineTo(13.125f, 25.694944f);
        pathInstancePath5.cubicTo(12.8417225f, 25.58122f, 12.576766f, 25.410099f, 12.348538f, 25.181871f);
        pathInstancePath5.lineTo(2.818128f, 15.651462f);
        pathInstancePath5.cubicTo(2.5892978f, 15.422631f, 2.41826f, 15.157749f, 2.3047276f, 14.875f);
        pathInstancePath5.lineTo(2.3047276f, 14.875f);
        pathInstancePath5.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 2);
        canvas.drawPath(pathInstancePath5, paintInstancePaint7);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
