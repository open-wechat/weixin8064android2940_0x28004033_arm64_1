package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_detail_skin_hb_mask extends c {
    private final int width = 1201;
    private final int height = 444;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 1201;
        }
        if (i16 == 1) {
            return 444;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -96.0f, 0.0f, 1.0f, -71.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 96.0f, 0.0f, 1.0f, 71.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.009927948f, 275.6f);
        pathInstancePath.cubicTo(0.009927948f, 289.88358f, 10.258303f, 306.87317f, 22.900314f, 313.53232f);
        pathInstancePath.cubicTo(22.900314f, 313.53232f, 52.041653f, 329.41473f, 80.79265f, 341.9114f);
        pathInstancePath.cubicTo(220.63646f, 402.69476f, 401.92905f, 439.37936f, 600.00995f, 439.37936f);
        pathInstancePath.cubicTo(798.3458f, 439.37936f, 979.8502f, 402.60025f, 1119.7672f, 341.6765f);
        pathInstancePath.cubicTo(1148.3163f, 329.24542f, 1177.1123f, 313.54172f, 1177.1123f, 313.54172f);
        pathInstancePath.cubicTo(1189.7782f, 306.9105f, 1200.0099f, 289.89032f, 1200.0099f, 275.6f);
        pathInstancePath.lineTo(1200.0099f, 444.0f);
        pathInstancePath.lineTo(0.009927948f, 444.0f);
        pathInstancePath.lineTo(0.009927948f, 275.6f);
        pathInstancePath.close();
        Paint paintInstancePaint4 = c.instancePaint(looper);
        paintInstancePaint4.setFlags(385);
        paintInstancePaint4.setStyle(Paint.Style.FILL);
        Paint paintInstancePaint5 = c.instancePaint(looper);
        paintInstancePaint5.setFlags(385);
        paintInstancePaint5.setStyle(Paint.Style.STROKE);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint5.setStrokeWidth(1.0f);
        paintInstancePaint5.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint5.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint5.setStrokeMiter(4.0f);
        paintInstancePaint5.setPathEffect(null);
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1200.0099f, 0.0f, 0.009927948f, 0.0f, 444.0f, 275.6f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint3, 0.5f, 0.0f, 0.5f, 1.0f, new int[]{-1, -1, -1}, new float[]{0.0f, 0.889228f, 1.0f}, matrixInstanceMatrix, 0);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-995729);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.0f, 275.6f);
        pathInstancePath2.cubicTo(0.0f, 288.51648f, 10.567902f, 304.75446f, 22.845072f, 311.67966f);
        pathInstancePath2.lineTo(27.106369f, 313.9748f);
        pathInstancePath2.lineTo(32.18714f, 316.65604f);
        pathInstancePath2.cubicTo(33.5395f, 317.3637f, 34.95122f, 318.0979f, 36.417206f, 318.85532f);
        pathInstancePath2.cubicTo(46.190487f, 323.9047f, 56.37047f, 328.95404f, 66.43872f, 333.6655f);
        pathInstancePath2.cubicTo(70.24551f, 335.4469f, 73.96943f, 337.14795f, 77.594154f, 338.758f);
        pathInstancePath2.lineTo(81.43045f, 340.44403f);
        pathInstancePath2.cubicTo(225.107f, 402.89328f, 407.27304f, 437.7794f, 600.00995f, 437.7794f);
        pathInstancePath2.cubicTo(791.06323f, 437.7794f, 971.72656f, 403.49966f, 1114.8042f, 342.07907f);
        pathInstancePath2.lineTo(1119.8541f, 339.89285f);
        pathInstancePath2.cubicTo(1124.3289f, 337.9361f, 1128.9657f, 335.83185f, 1133.7327f, 333.60117f);
        pathInstancePath2.cubicTo(1143.7661f, 328.90585f, 1153.9089f, 323.87387f, 1163.6449f, 318.8418f);
        pathInstancePath2.lineTo(1167.8586f, 316.6501f);
        pathInstancePath2.lineTo(1176.3701f, 312.12424f);
        pathInstancePath2.cubicTo(1188.6996f, 305.66922f, 1199.5293f, 289.5502f, 1199.9944f, 276.46753f);
        pathInstancePath2.lineTo(1200.0099f, 275.6f);
        pathInstancePath2.cubicTo(1200.0099f, 282.0f, 1200.0099f, 286.75137f, 1200.0099f, 289.85416f);
        pathInstancePath2.cubicTo(1200.0099f, 289.8798f, 1199.978f, 292.52603f, 1199.9672f, 292.55164f);
        pathInstancePath2.cubicTo(1195.6947f, 302.57938f, 1187.6565f, 312.11f, 1178.7155f, 317.10852f);
        pathInstancePath2.lineTo(1174.4143f, 319.42285f);
        pathInstancePath2.cubicTo(1172.0438f, 320.68573f, 1169.4094f, 322.07208f, 1166.5516f, 323.55548f);
        pathInstancePath2.lineTo(1165.1042f, 324.30518f);
        pathInstancePath2.cubicTo(1155.3334f, 329.35526f, 1145.154f, 334.4054f, 1135.079f, 339.12012f);
        pathInstancePath2.cubicTo(1131.2466f, 340.91354f, 1127.4967f, 342.62607f, 1123.8458f, 344.247f);
        pathInstancePath2.lineTo(1120.396f, 345.7641f);
        pathInstancePath2.cubicTo(976.22284f, 408.5411f, 793.40686f, 443.6f, 600.0f, 443.6f);
        pathInstancePath2.cubicTo(408.7716f, 443.6f, 227.8939f, 409.32687f, 84.479324f, 347.87006f);
        pathInstancePath2.lineTo(79.00112f, 345.50058f);
        pathInstancePath2.cubicTo(74.507774f, 343.53442f, 69.85443f, 341.4222f, 65.0725f, 339.18448f);
        pathInstancePath2.cubicTo(56.647827f, 335.24213f, 48.148964f, 331.06604f, 39.8741f, 326.85104f);
        pathInstancePath2.lineTo(34.938446f, 324.3189f);
        pathInstancePath2.cubicTo(32.48644f, 323.05206f, 30.185429f, 321.8498f, 28.058937f, 320.72742f);
        pathInstancePath2.lineTo(22.144714f, 317.56854f);
        pathInstancePath2.cubicTo(12.846583f, 312.6708f, 4.403824f, 303.53986f, 0.0f, 293.2f);
        pathInstancePath2.cubicTo(0.0f, 293.17496f, 0.0f, 292.45557f, 0.0f, 292.43054f);
        pathInstancePath2.cubicTo(0.0f, 288.2906f, 0.0f, 282.68042f, 0.0f, 275.6f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
