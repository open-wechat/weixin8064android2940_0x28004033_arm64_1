package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class panel_icon_aa extends c {
    private final int width = 66;
    private final int height = 80;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 66;
        }
        if (i16 == 1) {
            return 80;
        }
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
            paintInstancePaint3.setColor(-8617594);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -416.0f, 0.0f, 1.0f, -1269.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(482.0f, 1311.7202f);
            pathInstancePath.lineTo(482.0f, 1271.9901f);
            pathInstancePath.cubicTo(482.0f, 1270.3384f, 480.65353f, 1269.0f, 478.9926f, 1269.0f);
            pathInstancePath.lineTo(419.0074f, 1269.0f);
            pathInstancePath.cubicTo(417.3483f, 1269.0f, 416.0f, 1270.3387f, 416.0f, 1271.9901f);
            pathInstancePath.lineTo(416.0f, 1346.0099f);
            pathInstancePath.cubicTo(416.0f, 1347.6616f, 417.34647f, 1349.0f, 419.0074f, 1349.0f);
            pathInstancePath.lineTo(478.9926f, 1349.0f);
            pathInstancePath.cubicTo(480.6517f, 1349.0f, 482.0f, 1347.6613f, 482.0f, 1346.0099f);
            pathInstancePath.lineTo(482.0f, 1316.9371f);
            pathInstancePath.lineTo(449.52548f, 1336.6007f);
            pathInstancePath.lineTo(449.2816f, 1336.748f);
            pathInstancePath.cubicTo(448.97964f, 1336.9077f, 448.63965f, 1337.0f, 448.2788f, 1337.0f);
            pathInstancePath.cubicTo(447.44376f, 1337.0f, 446.71753f, 1336.517f, 446.33582f, 1335.8048f);
            pathInstancePath.lineTo(446.18982f, 1335.4691f);
            pathInstancePath.lineTo(440.107f, 1321.471f);
            pathInstancePath.cubicTo(440.0408f, 1321.3179f, 440.0f, 1321.1458f, 440.0f, 1320.9784f);
            pathInstancePath.cubicTo(440.0f, 1320.3337f, 440.49866f, 1319.8098f, 441.1143f, 1319.8098f);
            pathInstancePath.cubicTo(441.36453f, 1319.8098f, 441.59482f, 1319.8964f, 441.7807f, 1320.0417f);
            pathInstancePath.lineTo(448.9588f, 1325.4017f);
            pathInstancePath.cubicTo(449.48376f, 1325.7621f, 450.11026f, 1325.9731f, 450.78394f, 1325.9731f);
            pathInstancePath.cubicTo(451.18558f, 1325.9731f, 451.5691f, 1325.8942f, 451.92633f, 1325.7583f);
            pathInstancePath.lineTo(482.0f, 1311.7202f);
            pathInstancePath.close();
            pathInstancePath.moveTo(428.0f, 1294.5f);
            pathInstancePath.lineTo(452.0f, 1294.5f);
            pathInstancePath.lineTo(452.0f, 1299.0f);
            pathInstancePath.lineTo(428.0f, 1299.0f);
            pathInstancePath.lineTo(428.0f, 1294.5f);
            pathInstancePath.close();
            pathInstancePath.moveTo(428.0f, 1281.0f);
            pathInstancePath.lineTo(452.0f, 1281.0f);
            pathInstancePath.lineTo(452.0f, 1285.5f);
            pathInstancePath.lineTo(428.0f, 1285.5f);
            pathInstancePath.lineTo(428.0f, 1281.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
