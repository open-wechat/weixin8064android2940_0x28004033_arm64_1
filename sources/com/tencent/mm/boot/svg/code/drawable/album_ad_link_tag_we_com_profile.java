package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class album_ad_link_tag_we_com_profile extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 16;
        }
        if (i16 != 2) {
            return 0;
        }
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
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.666016f, 13.3333f);
        pathInstancePath.lineTo(0.666016f, 12.877f);
        pathInstancePath.cubicTo(0.666016f, 12.4202f, 0.998116f, 11.8879f, 1.40875f, 11.6876f);
        pathInstancePath.lineTo(5.18232f, 9.8461f);
        pathInstancePath.cubicTo(5.7296f, 9.57903f, 5.85685f, 8.98751f, 5.46165f, 8.51909f);
        pathInstancePath.lineTo(5.22062f, 8.23343f);
        pathInstancePath.cubicTo(4.73023f, 7.65219f, 4.33268f, 6.56633f, 4.33268f, 5.80619f);
        pathInstancePath.lineTo(4.33268f, 4.66639f);
        pathInstancePath.cubicTo(4.33268f, 3.19378f, 5.52959f, 2.0f, 6.99935f, 2.0f);
        pathInstancePath.cubicTo(8.47211f, 2.0f, 9.66601f, 3.19532f, 9.66601f, 4.66681f);
        pathInstancePath.lineTo(9.66601f, 5.80679f);
        pathInstancePath.cubicTo(9.66601f, 6.5662f, 9.26664f, 7.65524f, 8.77807f, 8.23438f);
        pathInstancePath.lineTo(8.53705f, 8.52009f);
        pathInstancePath.cubicTo(8.14404f, 8.98597f, 8.26681f, 9.57893f, 8.81638f, 9.84701f);
        pathInstancePath.lineTo(12.5899f, 11.6877f);
        pathInstancePath.cubicTo(13.0001f, 11.8878f, 13.3327f, 12.4168f, 13.3327f, 12.877f);
        pathInstancePath.lineTo(13.3327f, 13.3333f);
        pathInstancePath.cubicTo(13.3327f, 13.7015f, 13.0342f, 14.0f, 12.666f, 14.0f);
        pathInstancePath.lineTo(1.33268f, 14.0f);
        pathInstancePath.cubicTo(0.964492f, 14.0f, 0.666016f, 13.7015f, 0.666016f, 13.3333f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.3327f, 13.0f);
        pathInstancePath.lineTo(12.3327f, 12.8774f);
        pathInstancePath.cubicTo(12.3327f, 12.8786f, 12.3323f, 12.8625f, 12.3219f, 12.83f);
        pathInstancePath.cubicTo(12.3112f, 12.7964f, 12.2931f, 12.7563f, 12.2674f, 12.7153f);
        pathInstancePath.cubicTo(12.2418f, 12.6742f, 12.2136f, 12.6405f, 12.1882f, 12.6162f);
        pathInstancePath.cubicTo(12.1667f, 12.5957f, 12.1532f, 12.5876f, 12.1512f, 12.5864f);
        pathInstancePath.cubicTo(12.151f, 12.5862f, 12.1512f, 12.5864f, 12.1512f, 12.5864f);
        pathInstancePath.lineTo(8.37797f, 10.7458f);
        pathInstancePath.cubicTo(7.8615f, 10.4939f, 7.46582f, 10.0421f, 7.34448f, 9.46272f);
        pathInstancePath.cubicTo(7.2233f, 8.88413f, 7.40383f, 8.31254f, 7.7727f, 7.87529f);
        pathInstancePath.lineTo(8.01372f, 7.58958f);
        pathInstancePath.cubicTo(8.15995f, 7.41625f, 8.33129f, 7.11297f, 8.4662f, 6.74443f);
        pathInstancePath.cubicTo(8.60113f, 6.37584f, 8.66602f, 6.03374f, 8.66602f, 5.80679f);
        pathInstancePath.lineTo(8.66602f, 4.66681f);
        pathInstancePath.cubicTo(8.66602f, 3.74723f, 7.91944f, 3.0f, 6.99935f, 3.0f);
        pathInstancePath.cubicTo(6.08104f, 3.0f, 5.33268f, 3.7469f, 5.33268f, 4.66639f);
        pathInstancePath.lineTo(5.33268f, 5.80619f);
        pathInstancePath.cubicTo(5.33268f, 6.03403f, 5.39736f, 6.37569f, 5.53186f, 6.74327f);
        pathInstancePath.cubicTo(5.66633f, 7.11077f, 5.83758f, 7.41393f, 5.98493f, 7.58857f);
        pathInstancePath.lineTo(6.22595f, 7.87424f);
        pathInstancePath.cubicTo(6.5963f, 8.31319f, 6.77647f, 8.88607f, 6.65369f, 9.46542f);
        pathInstancePath.cubicTo(6.53105f, 10.0441f, 6.13478f, 10.494f, 5.62087f, 10.7448f);
        pathInstancePath.lineTo(1.84813f, 12.5859f);
        pathInstancePath.cubicTo(1.84604f, 12.5871f, 1.83254f, 12.5954f, 1.81155f, 12.6155f);
        pathInstancePath.cubicTo(1.78603f, 12.64f, 1.75762f, 12.6741f, 1.73167f, 12.7157f);
        pathInstancePath.cubicTo(1.70572f, 12.7573f, 1.6875f, 12.7978f, 1.67668f, 12.8316f);
        pathInstancePath.cubicTo(1.66774f, 12.8595f, 1.66628f, 12.8751f, 1.66605f, 12.8775f);
        pathInstancePath.lineTo(1.66602f, 13.0f);
        pathInstancePath.lineTo(12.3327f, 13.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(12.4993f, 8.16667f);
        pathInstancePath2.lineTo(10.666f, 8.16667f);
        pathInstancePath2.lineTo(10.666f, 7.16667f);
        pathInstancePath2.lineTo(12.4993f, 7.16667f);
        pathInstancePath2.lineTo(12.4993f, 5.33333f);
        pathInstancePath2.lineTo(13.4993f, 5.33333f);
        pathInstancePath2.lineTo(13.4993f, 7.16667f);
        pathInstancePath2.lineTo(15.3327f, 7.16667f);
        pathInstancePath2.lineTo(15.3327f, 8.16667f);
        pathInstancePath2.lineTo(13.4993f, 8.16667f);
        pathInstancePath2.lineTo(13.4993f, 10.0f);
        pathInstancePath2.lineTo(12.4993f, 10.0f);
        pathInstancePath2.lineTo(12.4993f, 8.16667f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
