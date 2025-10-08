package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_pay_minifund extends c {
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(52.94049f, 12.0f);
            pathInstancePath.cubicTo(53.41302f, 12.0f, 53.860718f, 12.206798f, 54.160633f, 12.563604f);
            pathInstancePath.lineTo(65.6412f, 26.221878f);
            pathInstancePath.cubicTo(66.10245f, 26.770628f, 66.12082f, 27.556149f, 65.68569f, 28.124908f);
            pathInstancePath.lineTo(37.183323f, 65.38092f);
            pathInstancePath.cubicTo(36.550747f, 66.20777f, 35.281704f, 66.20607f, 34.65145f, 65.37753f);
            pathInstancePath.lineTo(6.311719f, 28.121517f);
            pathInstancePath.cubicTo(5.888169f, 27.564709f, 5.897053f, 26.800133f, 6.333432f, 26.252865f);
            pathInstancePath.lineTo(17.224245f, 12.594592f);
            pathInstancePath.cubicTo(17.523424f, 12.219389f, 17.982986f, 12.0f, 18.46976f, 12.0f);
            pathInstancePath.lineTo(52.94049f, 12.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(46.441f, 28.971f);
            pathInstancePath.lineTo(25.565f, 28.971f);
            pathInstancePath.lineTo(36.0f, 59.577f);
            pathInstancePath.lineTo(46.441f, 28.971f);
            pathInstancePath.close();
            pathInstancePath.moveTo(22.236f, 28.971f);
            pathInstancePath.lineTo(10.893f, 28.971f);
            pathInstancePath.lineTo(31.45f, 55.997f);
            pathInstancePath.lineTo(22.236f, 28.971f);
            pathInstancePath.close();
            pathInstancePath.moveTo(61.095f, 28.971f);
            pathInstancePath.lineTo(49.769f, 28.971f);
            pathInstancePath.lineTo(40.655f, 55.689f);
            pathInstancePath.lineTo(61.095f, 28.971f);
            pathInstancePath.close();
            pathInstancePath.moveTo(27.258f, 15.085f);
            pathInstancePath.lineTo(19.241161f, 15.085714f);
            pathInstancePath.lineTo(10.63f, 25.885f);
            pathInstancePath.lineTo(22.348f, 25.885f);
            pathInstancePath.lineTo(27.258f, 15.085f);
            pathInstancePath.close();
            pathInstancePath.moveTo(41.289f, 15.085f);
            pathInstancePath.lineTo(30.714f, 15.085f);
            pathInstancePath.lineTo(25.804f, 25.885f);
            pathInstancePath.lineTo(46.202f, 25.885f);
            pathInstancePath.lineTo(41.289f, 15.085f);
            pathInstancePath.close();
            pathInstancePath.moveTo(52.194088f, 15.085714f);
            pathInstancePath.lineTo(44.745f, 15.085f);
            pathInstancePath.lineTo(49.657f, 25.885f);
            pathInstancePath.lineTo(61.272f, 25.885f);
            pathInstancePath.lineTo(52.194088f, 15.085714f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
