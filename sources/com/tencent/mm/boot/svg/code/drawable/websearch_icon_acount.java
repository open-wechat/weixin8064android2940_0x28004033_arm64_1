package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class websearch_icon_acount extends c {
    private final int width = 16;
    private final int height = 14;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 16;
        }
        if (i16 == 1) {
            return 14;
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
        paintInstancePaint3.setColor(-5066062);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -265.0f, 0.0f, 1.0f, -604.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 66.0f, 0.0f, 1.0f, 602.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 198.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(15.225f, 14.85f);
        pathInstancePath.lineTo(15.225f, 14.486597f);
        pathInstancePath.cubicTo(15.225f, 14.314545f, 15.04851f, 14.032515f, 14.894857f, 13.957565f);
        pathInstancePath.lineTo(10.649592f, 11.88678f);
        pathInstancePath.cubicTo(9.504656f, 11.328295f, 9.22168f, 9.977185f, 10.042003f, 9.004776f);
        pathInstancePath.lineTo(10.313152f, 8.683356f);
        pathInstancePath.cubicTo(10.726646f, 8.193201f, 11.1f, 7.173293f, 11.1f, 6.532639f);
        pathInstancePath.lineTo(11.1f, 5.2501554f);
        pathInstancePath.cubicTo(11.1f, 4.0911856f, 10.159192f, 3.15f, 9.0f, 3.15f);
        pathInstancePath.cubicTo(7.8422318f, 3.15f, 6.9f, 4.091402f, 6.9f, 5.2496853f);
        pathInstancePath.lineTo(6.9f, 6.531968f);
        pathInstancePath.cubicTo(6.9f, 7.1742477f, 7.27181f, 8.190363f, 7.6868086f, 8.682234f);
        pathInstancePath.lineTo(7.957958f, 9.00361f);
        pathInstancePath.cubicTo(8.779977f, 9.977895f, 8.493911f, 11.327738f, 7.3505397f, 11.88569f);
        pathInstancePath.lineTo(3.1052747f, 13.957333f);
        pathInstancePath.cubicTo(2.9527628f, 14.031756f, 2.775f, 14.316507f, 2.775f, 14.486597f);
        pathInstancePath.lineTo(2.775f, 14.85f);
        pathInstancePath.lineTo(15.225f, 14.85f);
        pathInstancePath.close();
        pathInstancePath.moveTo(1.875f, 15.0f);
        pathInstancePath.lineTo(1.875f, 14.486597f);
        pathInstancePath.cubicTo(1.875f, 13.972781f, 2.248613f, 13.373931f, 2.7105732f, 13.1484995f);
        pathInstancePath.lineTo(6.955838f, 11.076858f);
        pathInstancePath.cubicTo(7.5715327f, 10.776405f, 7.7146945f, 10.110947f, 7.270084f, 9.58398f);
        pathInstancePath.lineTo(6.9989347f, 9.262604f);
        pathInstancePath.cubicTo(6.4472384f, 8.608714f, 6.0f, 7.387122f, 6.0f, 6.531968f);
        pathInstancePath.lineTo(6.0f, 5.2496853f);
        pathInstancePath.cubicTo(6.0f, 3.593005f, 7.346517f, 2.25f, 9.0f, 2.25f);
        pathInstancePath.cubicTo(10.656855f, 2.25f, 12.0f, 3.5947351f, 12.0f, 5.2501554f);
        pathInstancePath.lineTo(12.0f, 6.532639f);
        pathInstancePath.cubicTo(12.0f, 7.386972f, 11.550699f, 8.612145f, 11.001065f, 9.2636795f);
        pathInstancePath.lineTo(10.729916f, 9.585099f);
        pathInstancePath.cubicTo(10.287774f, 10.109213f, 10.425891f, 10.7762985f, 11.044162f, 11.077883f);
        pathInstancePath.lineTo(15.289427f, 13.148668f);
        pathInstancePath.cubicTo(15.750901f, 13.37377f, 16.125f, 13.968878f, 16.125f, 14.486597f);
        pathInstancePath.lineTo(16.125f, 15.0f);
        pathInstancePath.cubicTo(16.125f, 15.414213f, 15.789213f, 15.75f, 15.375f, 15.75f);
        pathInstancePath.lineTo(2.625f, 15.75f);
        pathInstancePath.cubicTo(2.2107863f, 15.75f, 1.875f, 15.414213f, 1.875f, 15.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(8.25f, 13.5f);
        pathInstancePath2.lineTo(9.0f, 11.25f);
        pathInstancePath2.lineTo(9.75f, 13.5f);
        pathInstancePath2.lineTo(9.0f, 14.25f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
