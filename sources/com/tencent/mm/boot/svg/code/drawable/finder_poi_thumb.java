package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_poi_thumb extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(46.9637f, 20.3917f);
                pathInstancePath.lineTo(46.4321f, 28.664f);
                pathInstancePath.lineTo(58.459f, 28.664f);
                pathInstancePath.cubicTo(62.4994f, 28.664f, 65.5369f, 32.82f, 64.9258f, 36.954f);
                pathInstancePath.lineTo(64.8462f, 37.3966f);
                pathInstancePath.lineTo(60.5598f, 57.6285f);
                pathInstancePath.cubicTo(59.9241f, 60.6059f, 57.4993f, 62.7675f, 54.6293f, 62.9762f);
                pathInstancePath.lineTo(54.1726f, 62.9927f);
                pathInstancePath.lineTo(13.0508f, 62.9773f);
                pathInstancePath.cubicTo(11.3944f, 62.9756f, 10.0519f, 61.6326f, 10.0508f, 59.9762f);
                pathInstancePath.lineTo(10.0508f, 34.2355f);
                pathInstancePath.cubicTo(10.0508f, 32.5786f, 11.3939f, 31.2355f, 13.0508f, 31.2355f);
                pathInstancePath.lineTo(20.3744f, 31.2355f);
                pathInstancePath.lineTo(24.1602f, 31.1463f);
                pathInstancePath.lineTo(25.4116f, 31.0911f);
                pathInstancePath.lineTo(25.915f, 31.0478f);
                pathInstancePath.lineTo(25.9999f, 31.033f);
                pathInstancePath.cubicTo(30.0654f, 30.0872f, 33.1702f, 23.8136f, 33.7403f, 18.2037f);
                pathInstancePath.lineTo(33.7713f, 17.7238f);
                pathInstancePath.lineTo(33.8365f, 16.0066f);
                pathInstancePath.lineTo(33.9029f, 15.1814f);
                pathInstancePath.cubicTo(34.1228f, 13.0577f, 34.8002f, 10.5613f, 37.1442f, 9.53244f);
                pathInstancePath.cubicTo(43.3055f, 6.82815f, 47.3019f, 15.037f, 46.9637f, 20.3917f);
                pathInstancePath.close();
                pathInstancePath.moveTo(38.9528f, 13.653f);
                pathInstancePath.cubicTo(38.8007f, 13.7198f, 38.5781f, 14.1547f, 38.4372f, 15.1446f);
                pathInstancePath.lineTo(38.3884f, 15.5423f);
                pathInstancePath.lineTo(38.3333f, 16.1774f);
                pathInstancePath.lineTo(38.2619f, 18.0134f);
                pathInstancePath.lineTo(38.2173f, 18.6587f);
                pathInstancePath.cubicTo(37.425f, 26.4546f, 33.1465f, 33.9906f, 27.0195f, 35.4159f);
                pathInstancePath.lineTo(26.6512f, 35.4852f);
                pathInstancePath.lineTo(26.3012f, 35.5312f);
                pathInstancePath.lineTo(25.5008f, 35.592f);
                pathInstancePath.lineTo(25.5008f, 58.482f);
                pathInstancePath.lineTo(54.0095f, 58.4957f);
                pathInstancePath.lineTo(54.3029f, 58.488f);
                pathInstancePath.cubicTo(55.0633f, 58.4327f, 55.7636f, 57.8732f, 56.0642f, 57.0264f);
                pathInstancePath.lineTo(56.1575f, 56.6959f);
                pathInstancePath.lineTo(60.4172f, 36.6005f);
                pathInstancePath.lineTo(60.4741f, 36.2958f);
                pathInstancePath.cubicTo(60.695f, 34.8017f, 59.7082f, 33.382f, 58.6932f, 33.1868f);
                pathInstancePath.lineTo(58.459f, 33.164f);
                pathInstancePath.lineTo(41.6337f, 33.164f);
                pathInstancePath.lineTo(42.4727f, 20.108f);
                pathInstancePath.cubicTo(42.7116f, 16.3247f, 40.3359f, 13.0459f, 38.9528f, 13.653f);
                pathInstancePath.close();
                pathInstancePath.moveTo(21.0008f, 35.718f);
                pathInstancePath.lineTo(20.3744f, 35.7355f);
                pathInstancePath.lineTo(14.5478f, 35.733f);
                pathInstancePath.lineTo(14.5478f, 58.476f);
                pathInstancePath.lineTo(21.0008f, 58.479f);
                pathInstancePath.lineTo(21.0008f, 35.718f);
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
