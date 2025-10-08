package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_mic_intercom_icon extends c {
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
                paintInstancePaint3.setColor(-436207616);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(10.7668085f, 4.0802436f);
                pathInstancePath.cubicTo(10.78734f, 4.121306f, 10.806451f, 4.1630626f, 10.824108f, 4.20544f);
                pathInstancePath.lineTo(14.586214f, 13.234493f);
                pathInstancePath.cubicTo(14.798631f, 13.744294f, 14.557553f, 14.329768f, 14.047752f, 14.542186f);
                pathInstancePath.cubicTo(14.025275f, 14.551551f, 14.002464f, 14.560092f, 13.979364f, 14.567792f);
                pathInstancePath.lineTo(12.0f, 15.22758f);
                pathInstancePath.lineTo(11.418852f, 18.71447f);
                pathInstancePath.cubicTo(11.237262f, 19.80401f, 10.206806f, 20.54005f, 9.117266f, 20.35846f);
                pathInstancePath.cubicTo(8.959423f, 20.332153f, 8.805307f, 20.286997f, 8.658225f, 20.223963f);
                pathInstancePath.lineTo(4.6060805f, 18.48733f);
                pathInstancePath.cubicTo(4.2383966f, 18.32975f, 4.0f, 17.968212f, 4.0f, 17.568184f);
                pathInstancePath.lineTo(4.0f, 5.845614f);
                pathInstancePath.cubicTo(4.0f, 5.466842f, 4.2140026f, 5.120579f, 4.5527864f, 4.9511867f);
                pathInstancePath.lineTo(8.083528f, 3.1858165f);
                pathInstancePath.cubicTo(9.071485f, 2.691838f, 10.27283f, 3.0922866f, 10.7668085f, 4.0802436f);
                pathInstancePath.close();
                pathInstancePath.moveTo(18.656855f, 7.060303f);
                pathInstancePath.lineTo(18.798275f, 7.2017245f);
                pathInstancePath.cubicTo(20.32602f, 8.729468f, 21.2f, 10.795791f, 21.2f, 13.0f);
                pathInstancePath.cubicTo(21.2f, 15.204209f, 20.32602f, 17.270533f, 18.798275f, 18.798275f);
                pathInstancePath.lineTo(18.656855f, 18.939697f);
                pathInstancePath.lineTo(17.525484f, 17.808327f);
                pathInstancePath.lineTo(17.666904f, 17.666904f);
                pathInstancePath.cubicTo(18.906757f, 16.427052f, 19.6f, 14.762647f, 19.6f, 13.0f);
                pathInstancePath.cubicTo(19.6f, 11.237353f, 18.906757f, 9.5729475f, 17.666904f, 8.333096f);
                pathInstancePath.lineTo(17.525484f, 8.191674f);
                pathInstancePath.lineTo(18.656855f, 7.060303f);
                pathInstancePath.close();
                pathInstancePath.moveTo(16.676956f, 9.040202f);
                pathInstancePath.lineTo(16.818377f, 9.181623f);
                pathInstancePath.cubicTo(17.824408f, 10.1876545f, 18.4f, 11.548508f, 18.4f, 13.0f);
                pathInstancePath.cubicTo(18.4f, 14.451492f, 17.824408f, 15.8123455f, 16.818377f, 16.818377f);
                pathInstancePath.lineTo(16.676956f, 16.959799f);
                pathInstancePath.lineTo(15.545585f, 15.828427f);
                pathInstancePath.lineTo(15.687006f, 15.687006f);
                pathInstancePath.cubicTo(16.401245f, 14.972767f, 16.8f, 14.015393f, 16.8f, 13.0f);
                pathInstancePath.cubicTo(16.8f, 11.984607f, 16.401245f, 11.027233f, 15.687006f, 10.312994f);
                pathInstancePath.lineTo(15.545585f, 10.171573f);
                pathInstancePath.lineTo(16.676956f, 9.040202f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
