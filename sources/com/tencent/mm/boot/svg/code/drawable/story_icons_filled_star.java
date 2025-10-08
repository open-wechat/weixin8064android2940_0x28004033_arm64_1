package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class story_icons_filled_star extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 3.0f, 0.0f, 1.0f, 3.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(3.0f, 0.0f);
        pathInstancePath.lineTo(15.0f, 0.0f);
        pathInstancePath.cubicTo(16.656855f, -3.043592E-16f, 18.0f, 1.3431457f, 18.0f, 3.0f);
        pathInstancePath.lineTo(18.0f, 15.0f);
        pathInstancePath.cubicTo(18.0f, 16.656855f, 16.656855f, 18.0f, 15.0f, 18.0f);
        pathInstancePath.lineTo(3.0f, 18.0f);
        pathInstancePath.cubicTo(1.3431457f, 18.0f, -6.852723E-16f, 16.656855f, -8.881784E-16f, 15.0f);
        pathInstancePath.lineTo(0.0f, 3.0f);
        pathInstancePath.cubicTo(-2.0290612E-16f, 1.3431457f, 1.3431457f, -5.838192E-16f, 3.0f, -8.881784E-16f);
        pathInstancePath.close();
        pathInstancePath.moveTo(9.0f, 12.857142f);
        pathInstancePath.lineTo(11.811378f, 14.335172f);
        pathInstancePath.cubicTo(11.957373f, 14.411925f, 12.1245985f, 14.438412f, 12.287167f, 14.410529f);
        pathInstancePath.cubicTo(12.695419f, 14.340508f, 12.96961f, 13.952791f, 12.89959f, 13.544539f);
        pathInstancePath.lineTo(12.362664f, 10.414024f);
        pathInstancePath.lineTo(14.637116f, 8.196981f);
        pathInstancePath.cubicTo(14.755229f, 8.08185f, 14.832094f, 7.9309936f, 14.855813f, 7.7677655f);
        pathInstancePath.cubicTo(14.915376f, 7.3578568f, 14.631365f, 6.977275f, 14.221457f, 6.9177117f);
        pathInstancePath.lineTo(11.07824f, 6.4609756f);
        pathInstancePath.lineTo(9.672552f, 3.6127393f);
        pathInstancePath.cubicTo(9.599554f, 3.46483f, 9.479834f, 3.3451092f, 9.331924f, 3.2721117f);
        pathInstancePath.cubicTo(8.9604845f, 3.0887947f, 8.510765f, 3.2412992f, 8.327448f, 3.6127393f);
        pathInstancePath.lineTo(6.921759f, 6.4609756f);
        pathInstancePath.lineTo(3.778544f, 6.9177117f);
        pathInstancePath.cubicTo(3.6153162f, 6.94143f, 3.4644594f, 7.0182953f, 3.3493278f, 7.136408f);
        pathInstancePath.cubicTo(3.060202f, 7.4330206f, 3.066271f, 7.9078555f, 3.3628838f, 8.196981f);
        pathInstancePath.lineTo(5.637336f, 10.414024f);
        pathInstancePath.lineTo(5.1004105f, 13.544539f);
        pathInstancePath.cubicTo(5.072528f, 13.707108f, 5.099014f, 13.874333f, 5.1757684f, 14.0203285f);
        pathInstancePath.cubicTo(5.368519f, 14.386962f, 5.821989f, 14.527922f, 6.1886225f, 14.335172f);
        pathInstancePath.lineTo(9.0f, 12.857142f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
