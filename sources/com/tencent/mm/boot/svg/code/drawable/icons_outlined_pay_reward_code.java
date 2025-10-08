package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_pay_reward_code extends c {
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
            c.instanceMatrix(looper);
            c.instanceMatrixArray(looper);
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
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(49.184315f, 9.385738f);
            pathInstancePath.cubicTo(51.225117f, 12.370648f, 51.773106f, 15.519779f, 51.773106f, 22.140137f);
            pathInstancePath.cubicTo(51.773106f, 23.946535f, 52.801025f, 25.04956f, 54.20628f, 25.90503f);
            pathInstancePath.cubicTo(55.611534f, 26.760498f, 59.19543f, 26.760498f, 61.74667f, 31.640625f);
            pathInstancePath.cubicTo(62.30402f, 32.706753f, 62.691303f, 34.455326f, 62.876213f, 36.60268f);
            pathInstancePath.cubicTo(62.88293f, 36.613827f, 62.88894f, 36.625725f, 62.894794f, 36.63782f);
            pathInstancePath.cubicTo(63.029655f, 36.916416f, 63.023724f, 37.200054f, 62.939796f, 37.462463f);
            pathInstancePath.cubicTo(63.391655f, 45.20664f, 61.390503f, 57.249084f, 55.611534f, 61.9723f);
            pathInstancePath.cubicTo(53.308975f, 63.85495f, 48.683365f, 65.57956f, 45.109196f, 65.870155f);
            pathInstancePath.cubicTo(42.883102f, 66.0507f, 34.499474f, 66.026665f, 14.13436f, 65.89773f);
            pathInstancePath.cubicTo(11.29751f, 65.88094f, 9.0f, 63.619083f, 9.0f, 60.818344f);
            pathInstancePath.lineTo(9.0f, 36.72004f);
            pathInstancePath.cubicTo(9.0f, 33.9072f, 11.323179f, 31.640625f, 14.172998f, 31.640625f);
            pathInstancePath.lineTo(20.422607f, 31.640625f);
            pathInstancePath.cubicTo(21.97922f, 31.640625f, 23.434954f, 31.495615f, 25.171688f, 31.116135f);
            pathInstancePath.cubicTo(26.397072f, 30.848248f, 27.415157f, 30.366774f, 29.285767f, 29.277763f);
            pathInstancePath.cubicTo(31.382248f, 28.057354f, 32.617676f, 26.672258f, 33.54508f, 24.237465f);
            pathInstancePath.cubicTo(34.069443f, 22.858662f, 34.2475f, 21.506046f, 34.438168f, 17.503815f);
            pathInstancePath.cubicTo(34.46346f, 16.973867f, 34.46978f, 16.807116f, 34.51275f, 15.604125f);
            pathInstancePath.cubicTo(34.707626f, 10.148322f, 35.29028f, 8.20445f, 38.333508f, 6.8012967f);
            pathInstancePath.cubicTo(42.40072f, 4.925765f, 47.259266f, 6.569534f, 49.184315f, 9.385738f);
            pathInstancePath.close();
            pathInstancePath.moveTo(39.840866f, 10.070528f);
            pathInstancePath.cubicTo(38.4799f, 10.698033f, 38.27218f, 11.204983f, 38.110455f, 15.732634f);
            pathInstancePath.cubicTo(38.06592f, 16.979435f, 38.059666f, 17.139208f, 38.034092f, 17.675125f);
            pathInstancePath.cubicTo(37.825615f, 22.051125f, 37.610497f, 23.675095f, 36.909298f, 25.518879f);
            pathInstancePath.cubicTo(35.70751f, 28.674042f, 33.95184f, 30.727074f, 31.097f, 32.388943f);
            pathInstancePath.cubicTo(28.847733f, 33.698395f, 27.566175f, 34.277687f, 25.940165f, 34.633156f);
            pathInstancePath.cubicTo(24.005438f, 35.055897f, 22.293425f, 35.240623f, 20.422607f, 35.240623f);
            pathInstancePath.lineTo(14.172998f, 35.240623f);
            pathInstancePath.cubicTo(13.290148f, 35.240623f, 12.6f, 35.916946f, 12.6f, 36.72004f);
            pathInstancePath.lineTo(12.6f, 60.818344f);
            pathInstancePath.cubicTo(12.6f, 61.620583f, 13.280324f, 62.29261f, 14.157153f, 62.2978f);
            pathInstancePath.cubicTo(36.133488f, 62.43694f, 42.914497f, 62.43633f, 44.817467f, 62.28199f);
            pathInstancePath.cubicTo(47.68496f, 62.048855f, 51.618626f, 60.58687f, 53.333332f, 59.184868f);
            pathInstancePath.cubicTo(57.079796f, 56.122837f, 59.389347f, 46.781715f, 59.529373f, 39.91133f);
            pathInstancePath.cubicTo(49.699345f, 45.231937f, 33.986736f, 53.73748f, 33.986736f, 53.73748f);
            pathInstancePath.lineTo(33.8075f, 53.83497f);
            pathInstancePath.cubicTo(33.586174f, 53.93883f, 33.33701f, 54.0f, 33.07291f, 54.0f);
            pathInstancePath.cubicTo(32.45985f, 54.0f, 31.9269f, 53.68332f, 31.647186f, 53.21563f);
            pathInstancePath.lineTo(31.540596f, 52.996437f);
            pathInstancePath.lineTo(27.078075f, 43.806988f);
            pathInstancePath.cubicTo(27.029873f, 43.706947f, 27.0f, 43.59353f, 27.0f, 43.483295f);
            pathInstancePath.cubicTo(27.0f, 43.060207f, 27.365936f, 42.717403f, 27.816736f, 42.717403f);
            pathInstancePath.cubicTo(28.001402f, 42.717403f, 28.169094f, 42.774113f, 28.306236f, 42.86969f);
            pathInstancePath.lineTo(33.571236f, 46.387577f);
            pathInstancePath.cubicTo(33.954826f, 46.623333f, 34.41581f, 46.76224f, 34.91006f, 46.76224f);
            pathInstancePath.cubicTo(35.204033f, 46.76224f, 35.485783f, 46.711266f, 35.747166f, 46.62142f);
            pathInstancePath.cubicTo(35.747166f, 46.62142f, 52.839283f, 39.499622f, 59.419243f, 36.76335f);
            pathInstancePath.cubicTo(59.273693f, 35.332253f, 58.989628f, 34.13731f, 58.556328f, 33.308475f);
            pathInstancePath.cubicTo(58.020336f, 32.283203f, 57.44089f, 31.567434f, 56.806477f, 31.053751f);
            pathInstancePath.cubicTo(56.082565f, 30.467596f, 56.5163f, 30.651892f, 53.729717f, 29.629421f);
            pathInstancePath.cubicTo(53.19384f, 29.432793f, 52.766697f, 29.243267f, 52.334316f, 28.980051f);
            pathInstancePath.cubicTo(49.735886f, 27.398218f, 48.173107f, 25.200218f, 48.173107f, 22.140137f);
            pathInstancePath.cubicTo(48.173107f, 15.995415f, 47.699017f, 13.591766f, 46.21251f, 11.417578f);
            pathInstancePath.cubicTo(45.143513f, 9.853711f, 42.092087f, 9.032413f, 39.840866f, 10.070528f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
