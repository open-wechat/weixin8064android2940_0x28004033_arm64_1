package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_pay_receive_money extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
            paintInstancePaint3.setColor(-16777216);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 9.0f, 0.0f, 1.0f, 4.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(24.291172f, 3.3448083f);
            pathInstancePath.cubicTo(25.055952f, 3.7077637f, 25.514912f, 3.9220836f, 25.99791f, 4.1389756f);
            pathInstancePath.cubicTo(28.293617f, 5.1698737f, 29.901888f, 5.6539063f, 31.273438f, 5.6539063f);
            pathInstancePath.cubicTo(32.783073f, 5.6539063f, 34.063473f, 5.488052f, 35.70194f, 5.1430516f);
            pathInstancePath.cubicTo(40.609493f, 4.109704f, 41.80466f, 4.2029753f, 43.67065f, 7.1570835f);
            pathInstancePath.cubicTo(45.54116f, 10.118341f, 43.905933f, 13.571045f, 39.32485f, 17.689869f);
            pathInstancePath.cubicTo(48.038654f, 23.094059f, 54.0f, 33.474678f, 54.0f, 42.235294f);
            pathInstancePath.cubicTo(54.0f, 54.71043f, 41.91169f, 62.0f, 27.0f, 62.0f);
            pathInstancePath.cubicTo(12.088312f, 62.0f, 0.0f, 54.71043f, 0.0f, 42.235294f);
            pathInstancePath.cubicTo(0.0f, 33.255516f, 6.2633405f, 22.573668f, 15.334585f, 17.292805f);
            pathInstancePath.cubicTo(9.474706f, 11.014716f, 7.958026f, 5.9791284f, 11.667408f, 2.4454f);
            pathInstancePath.cubicTo(14.7416725f, -0.48328567f, 17.464617f, 0.10500235f, 24.291172f, 3.3448083f);
            pathInstancePath.close();
            pathInstancePath.moveTo(27.0f, 17.6f);
            pathInstancePath.cubicTo(15.134592f, 17.6f, 3.6f, 30.582642f, 3.6f, 42.235294f);
            pathInstancePath.cubicTo(3.6f, 51.841244f, 13.07616f, 58.4f, 27.0f, 58.4f);
            pathInstancePath.cubicTo(40.92384f, 58.4f, 50.4f, 51.841244f, 50.4f, 42.235294f);
            pathInstancePath.cubicTo(50.4f, 39.61109f, 49.81501f, 36.919434f, 48.772995f, 34.323795f);
            pathInstancePath.cubicTo(37.51965f, 40.4158f, 23.15119f, 48.193726f, 23.15119f, 48.193726f);
            pathInstancePath.lineTo(22.942083f, 48.307465f);
            pathInstancePath.cubicTo(22.683868f, 48.428635f, 22.393179f, 48.5f, 22.085064f, 48.5f);
            pathInstancePath.cubicTo(21.369825f, 48.5f, 20.74805f, 48.13054f, 20.421717f, 47.5849f);
            pathInstancePath.lineTo(20.297363f, 47.329178f);
            pathInstancePath.lineTo(15.091088f, 36.60815f);
            pathInstancePath.cubicTo(15.034851f, 36.49144f, 15.0f, 36.35912f, 15.0f, 36.230515f);
            pathInstancePath.cubicTo(15.0f, 35.736908f, 15.426926f, 35.33697f, 15.95286f, 35.33697f);
            pathInstancePath.cubicTo(16.168303f, 35.33697f, 16.363945f, 35.403133f, 16.523943f, 35.514637f);
            pathInstancePath.lineTo(22.666443f, 39.61884f);
            pathInstancePath.cubicTo(23.113962f, 39.89389f, 23.651777f, 40.055946f, 24.228405f, 40.055946f);
            pathInstancePath.cubicTo(24.571371f, 40.055946f, 24.90008f, 39.996475f, 25.205027f, 39.89166f);
            pathInstancePath.cubicTo(25.205027f, 39.89166f, 38.0061f, 34.557816f, 47.043728f, 30.79534f);
            pathInstancePath.cubicTo(42.762436f, 23.436346f, 34.955578f, 17.6f, 27.0f, 17.6f);
            pathInstancePath.close();
            pathInstancePath.moveTo(14.150529f, 5.0519514f);
            pathInstancePath.cubicTo(12.271605f, 6.8419013f, 13.466239f, 10.272017f, 18.726133f, 15.633431f);
            pathInstancePath.cubicTo(21.333752f, 14.590338f, 24.113998f, 14.0f, 27.0f, 14.0f);
            pathInstancePath.cubicTo(30.11881f, 14.0f, 33.114117f, 14.689422f, 35.901142f, 15.894016f);
            pathInstancePath.cubicTo(39.95245f, 12.497701f, 41.307995f, 10.157731f, 40.627003f, 9.079636f);
            pathInstancePath.cubicTo(39.901825f, 7.931581f, 39.922867f, 7.933223f, 36.4437f, 8.665805f);
            pathInstancePath.cubicTo(34.58153f, 9.057908f, 33.068424f, 9.253906f, 31.273438f, 9.253906f);
            pathInstancePath.cubicTo(29.266068f, 9.253906f, 27.247272f, 8.64632f, 24.523178f, 7.4230537f);
            pathInstancePath.lineTo(24.183172f, 7.269073f);
            pathInstancePath.cubicTo(23.783712f, 7.086624f, 23.359102f, 6.887309f, 22.74766f, 6.5971255f);
            pathInstancePath.cubicTo(17.399836f, 4.0591087f, 15.600738f, 3.6704164f, 14.150529f, 5.0519514f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
