package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class float_ball_icon_audio_close extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(21.327534f, 13.902913f);
        pathInstancePath.lineTo(34.937027f, 27.51484f);
        pathInstancePath.cubicTo(35.522747f, 28.100693f, 36.472496f, 28.100779f, 37.058334f, 27.515043f);
        pathInstancePath.cubicTo(37.05834f, 27.51504f, 37.058342f, 27.515034f, 37.058334f, 27.515013f);
        pathInstancePath.lineTo(50.672466f, 13.902913f);
        pathInstancePath.lineTo(50.672466f, 13.902913f);
        pathInstancePath.cubicTo(52.234562f, 12.340816f, 54.33192f, 11.905515f, 55.357048f, 12.930641f);
        pathInstancePath.lineTo(59.06936f, 16.642952f);
        pathInstancePath.cubicTo(60.094486f, 17.668077f, 59.659184f, 19.765436f, 58.097088f, 21.327534f);
        pathInstancePath.lineTo(44.483414f, 34.937096f);
        pathInstancePath.cubicTo(43.897392f, 35.522644f, 43.89725f, 36.472393f, 44.48295f, 37.05827f);
        pathInstancePath.cubicTo(44.482998f, 37.058315f, 44.483044f, 37.058365f, 44.483242f, 37.05827f);
        pathInstancePath.lineTo(58.097088f, 50.672466f);
        pathInstancePath.lineTo(58.097088f, 50.672466f);
        pathInstancePath.cubicTo(59.659184f, 52.234562f, 60.094486f, 54.33192f, 59.06936f, 55.357048f);
        pathInstancePath.lineTo(55.357048f, 59.06936f);
        pathInstancePath.cubicTo(54.33192f, 60.094486f, 52.234562f, 59.659184f, 50.672466f, 58.097088f);
        pathInstancePath.lineTo(37.05827f, 44.483242f);
        pathInstancePath.cubicTo(36.472622f, 43.897316f, 35.522873f, 43.897327f, 34.937096f, 44.48312f);
        pathInstancePath.cubicTo(34.937046f, 44.48317f, 34.936996f, 44.48322f, 34.937096f, 44.483414f);
        pathInstancePath.lineTo(21.327534f, 58.097088f);
        pathInstancePath.lineTo(21.327534f, 58.097088f);
        pathInstancePath.cubicTo(19.765436f, 59.659184f, 17.668077f, 60.094486f, 16.642952f, 59.06936f);
        pathInstancePath.lineTo(12.930641f, 55.357048f);
        pathInstancePath.cubicTo(11.905515f, 54.33192f, 12.340816f, 52.234562f, 13.902913f, 50.672466f);
        pathInstancePath.lineTo(27.515013f, 37.058334f);
        pathInstancePath.cubicTo(28.10077f, 36.47252f, 28.1007f, 35.52277f, 27.51487f, 34.937027f);
        pathInstancePath.cubicTo(27.514866f, 34.937023f, 27.51486f, 34.93702f, 27.51484f, 34.937027f);
        pathInstancePath.lineTo(13.902913f, 21.327534f);
        pathInstancePath.lineTo(13.902913f, 21.327534f);
        pathInstancePath.cubicTo(12.340816f, 19.765436f, 11.905515f, 17.668077f, 12.930641f, 16.642952f);
        pathInstancePath.lineTo(16.642952f, 12.930641f);
        pathInstancePath.cubicTo(17.668077f, 11.905515f, 19.765436f, 12.340816f, 21.327534f, 13.902913f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
