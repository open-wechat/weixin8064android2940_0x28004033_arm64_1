package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class sns_ad_finder_topic_item_rear_flag extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
            if (i16 == 2) {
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
                paintInstancePaint3.setColor(-16268960);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 0.89879405f, -0.43837115f, 6.7182755f, 0.43837115f, 0.89879405f, -2.8844147f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(8.847653f, 21.693031f);
                pathInstancePath.lineTo(1.6535866f, 6.839659f);
                pathInstancePath.cubicTo(1.5393606f, 6.5933547f, 1.6374756f, 6.3007708f, 1.8771449f, 6.1729965f);
                pathInstancePath.cubicTo(1.900391f, 6.1420126f, 1.9298693f, 6.116235f, 1.9636836f, 6.097321f);
                pathInstancePath.cubicTo(2.677745f, 5.5880694f, 3.4674206f, 5.19408f, 4.303834f, 4.92976f);
                pathInstancePath.cubicTo(5.1528125f, 4.660108f, 6.0348926f, 4.508536f, 6.9252353f, 4.4793124f);
                pathInstancePath.lineTo(7.2858133f, 4.4793124f);
                pathInstancePath.cubicTo(8.293078f, 4.481297f, 9.294437f, 4.63311f, 10.256975f, 4.92976f);
                pathInstancePath.cubicTo(11.380366f, 5.3256264f, 12.554385f, 5.5598016f, 13.743763f, 5.625252f);
                pathInstancePath.cubicTo(14.93367f, 5.625252f, 15.456508f, 5.1712003f, 16.116365f, 4.594627f);
                pathInstancePath.lineTo(16.27502f, 4.4576907f);
                pathInstancePath.cubicTo(16.440296f, 4.3022056f, 16.657457f, 4.213596f, 16.884396f, 4.2090435f);
                pathInstancePath.cubicTo(17.011053f, 4.209268f, 17.135416f, 4.242826f, 17.244974f, 4.30634f);
                pathInstancePath.cubicTo(17.638004f, 4.540573f, 17.627188f, 5.0270567f, 17.587523f, 5.354983f);
                pathInstancePath.cubicTo(17.52369f, 5.7695546f, 17.41363f, 6.1756835f, 17.259398f, 6.5657873f);
                pathInstancePath.cubicTo(16.820477f, 7.741183f, 16.139988f, 8.811624f, 15.261796f, 9.708112f);
                pathInstancePath.cubicTo(14.769872f, 10.205898f, 14.190518f, 10.609f, 13.552657f, 10.897294f);
                pathInstancePath.lineTo(13.43006f, 10.947744f);
                pathInstancePath.cubicTo(12.888613f, 11.168726f, 12.309384f, 11.282542f, 11.724527f, 11.282878f);
                pathInstancePath.lineTo(11.345921f, 11.282878f);
                pathInstancePath.cubicTo(10.963708f, 11.250445f, 10.599524f, 11.236032f, 10.264187f, 11.236032f);
                pathInstancePath.cubicTo(7.3795633f, 11.236032f, 6.7161f, 12.389178f, 6.1319637f, 13.398181f);
                pathInstancePath.lineTo(6.1031175f, 13.452235f);
                pathInstancePath.lineTo(9.889724f, 21.267807f);
                pathInstancePath.cubicTo(9.94452f, 21.393011f, 9.94452f, 21.535395f, 9.889724f, 21.660599f);
                pathInstancePath.cubicTo(9.8332815f, 21.802046f, 9.72116f, 21.914099f, 9.579626f, 21.970507f);
                pathInstancePath.cubicTo(9.512542f, 21.99458f, 9.44177f, 22.006773f, 9.370491f, 22.006588f);
                pathInstancePath.cubicTo(9.150907f, 22.00928f, 8.948571f, 21.88795f, 8.847653f, 21.693031f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
