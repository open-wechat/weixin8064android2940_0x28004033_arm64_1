package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class voice_input_heavy extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(9.05523f, 20.2556f);
        pathInstancePath.lineTo(8.47808f, 21.2556f);
        pathInstancePath.lineTo(6.09722f, 22.0368f);
        pathInstancePath.lineTo(5.58355f, 19.5837f);
        pathInstancePath.lineTo(6.1607f, 18.5847f);
        pathInstancePath.lineTo(9.05523f, 20.2556f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(8.46441f, 7.2419f);
        pathInstancePath2.lineTo(7.35699f, 9.15987f);
        pathInstancePath2.cubicTo(5.79839f, 11.8595f, 6.72376f, 15.3122f, 9.4234f, 16.8708f);
        pathInstancePath2.cubicTo(12.123f, 18.4293f, 15.5757f, 17.5039f, 17.1343f, 14.8044f);
        pathInstancePath2.lineTo(18.2418f, 12.8864f);
        pathInstancePath2.lineTo(19.9732f, 13.8864f);
        pathInstancePath2.lineTo(18.8658f, 15.8044f);
        pathInstancePath2.cubicTo(16.7549f, 19.4605f, 12.0796f, 20.7139f, 8.42339f, 18.6032f);
        pathInstancePath2.cubicTo(4.76718f, 16.4923f, 3.51466f, 11.8161f, 5.62554f, 8.15987f);
        pathInstancePath2.lineTo(6.73297f, 6.2419f);
        pathInstancePath2.lineTo(8.46441f, 7.2419f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(12.2105f, 4.28975f);
        pathInstancePath3.cubicTo(13.2808f, 2.43608f, 15.6517f, 1.8007f, 17.5054f, 2.87081f);
        pathInstancePath3.lineTo(17.6753f, 2.9753f);
        pathInstancePath3.cubicTo(19.3969f, 4.08917f, 19.9602f, 6.3699f, 18.9234f, 8.16573f);
        pathInstancePath3.lineTo(15.6011f, 13.9206f);
        pathInstancePath3.lineTo(15.4976f, 14.0905f);
        pathInstancePath3.cubicTo(14.3837f, 15.8118f, 12.1029f, 16.3752f, 10.3072f, 15.3386f);
        pathInstancePath3.lineTo(10.1373f, 15.2341f);
        pathInstancePath3.cubicTo(8.47133f, 14.1563f, 7.88896f, 11.9859f, 8.79254f, 10.2194f);
        pathInstancePath3.lineTo(8.88824f, 10.0446f);
        pathInstancePath3.lineTo(12.2105f, 4.28975f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(16.5054f, 4.60323f);
        pathInstancePath3.cubicTo(15.6083f, 4.08544f, 14.461f, 4.39279f, 13.9429f, 5.28975f);
        pathInstancePath3.lineTo(10.6207f, 11.0446f);
        pathInstancePath3.cubicTo(10.1031f, 11.9417f, 10.4103f, 13.0892f, 11.3072f, 13.6071f);
        pathInstancePath3.cubicTo(12.2041f, 14.1247f, 13.3516f, 13.8172f, 13.8697f, 12.9206f);
        pathInstancePath3.lineTo(17.1919f, 7.16573f);
        pathInstancePath3.cubicTo(17.7098f, 6.26864f, 17.4024f, 5.1213f, 16.5054f, 4.60323f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
