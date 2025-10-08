package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_filled_switch_camera extends c {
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
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(24.0f, 0.0f);
        pathInstancePath.lineTo(24.0f, 24.0f);
        pathInstancePath.lineTo(0.0f, 24.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(14.732409f, 4.0f);
        pathInstancePath2.cubicTo(14.899585f, 4.0f, 15.0557f, 4.0835505f, 15.148434f, 4.22265f);
        pathInstancePath2.lineTo(17.0f, 7.0f);
        pathInstancePath2.lineTo(21.0f, 7.0f);
        pathInstancePath2.cubicTo(21.552284f, 7.0f, 22.0f, 7.4477153f, 22.0f, 8.0f);
        pathInstancePath2.lineTo(22.0f, 19.0f);
        pathInstancePath2.cubicTo(22.0f, 19.552284f, 21.552284f, 20.0f, 21.0f, 20.0f);
        pathInstancePath2.lineTo(3.0f, 20.0f);
        pathInstancePath2.cubicTo(2.4477153f, 20.0f, 2.0f, 19.552284f, 2.0f, 19.0f);
        pathInstancePath2.lineTo(2.0f, 8.0f);
        pathInstancePath2.cubicTo(2.0f, 7.4477153f, 2.4477153f, 7.0f, 3.0f, 7.0f);
        pathInstancePath2.lineTo(7.0f, 7.0f);
        pathInstancePath2.lineTo(8.851566f, 4.22265f);
        pathInstancePath2.cubicTo(8.9443f, 4.0835505f, 9.100415f, 4.0f, 9.267591f, 4.0f);
        pathInstancePath2.lineTo(14.732409f, 4.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(8.0f, 12.0f);
        pathInstancePath2.lineTo(6.0f, 14.0f);
        pathInstancePath2.lineTo(7.409008f, 14.000028f);
        pathInstancePath2.cubicTo(7.8656044f, 16.059689f, 9.702923f, 17.6f, 11.9f, 17.6f);
        pathInstancePath2.cubicTo(13.146032f, 17.6f, 14.312778f, 17.101137f, 15.168172f, 16.237185f);
        pathInstancePath2.lineTo(15.335031f, 16.059566f);
        pathInstancePath2.lineTo(14.439188f, 15.261151f);
        pathInstancePath2.lineTo(14.297587f, 15.410781f);
        pathInstancePath2.cubicTo(13.666547f, 16.038834f, 12.813014f, 16.4f, 11.9f, 16.4f);
        pathInstancePath2.cubicTo(10.43684f, 16.4f, 9.189546f, 15.475769f, 8.710076f, 14.179267f);
        pathInstancePath2.lineTo(8.649506f, 14.000216f);
        pathInstancePath2.lineTo(10.0f, 14.0f);
        pathInstancePath2.lineTo(8.0f, 12.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(12.0f, 8.4f);
        pathInstancePath2.cubicTo(10.753968f, 8.4f, 9.587222f, 8.898863f, 8.731828f, 9.762815f);
        pathInstancePath2.lineTo(8.56497f, 9.9404335f);
        pathInstancePath2.lineTo(9.460812f, 10.738849f);
        pathInstancePath2.lineTo(9.602413f, 10.589219f);
        pathInstancePath2.cubicTo(10.233454f, 9.961165f, 11.086987f, 9.6f, 12.0f, 9.6f);
        pathInstancePath2.cubicTo(13.46281f, 9.6f, 14.709857f, 10.523788f, 15.189579f, 11.819803f);
        pathInstancePath2.lineTo(15.250188f, 11.998787f);
        pathInstancePath2.lineTo(14.0f, 12.0f);
        pathInstancePath2.lineTo(16.0f, 14.0f);
        pathInstancePath2.lineTo(18.0f, 12.0f);
        pathInstancePath2.lineTo(16.49077f, 11.998976f);
        pathInstancePath2.cubicTo(16.033802f, 9.939815f, 14.196723f, 8.4f, 12.0f, 8.4f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 2.0f, 0.0f, 1.0f, 4.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
