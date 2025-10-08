package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class appbrand_menu_header_camera_white extends c {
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
        paintInstancePaint3.setColor(-855638017);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(3.0f, 5.5f);
        pathInstancePath.cubicTo(2.44772f, 5.5f, 2.0f, 5.94772f, 2.0f, 6.5f);
        pathInstancePath.lineTo(2.0f, 17.5f);
        pathInstancePath.cubicTo(2.0f, 18.0523f, 2.44772f, 18.5f, 3.0f, 18.5f);
        pathInstancePath.lineTo(16.5f, 18.5f);
        pathInstancePath.cubicTo(17.0523f, 18.5f, 17.5f, 18.0523f, 17.5f, 17.5f);
        pathInstancePath.lineTo(17.5f, 6.5f);
        pathInstancePath.cubicTo(17.5f, 5.94772f, 17.0523f, 5.5f, 16.5f, 5.5f);
        pathInstancePath.lineTo(3.0f, 5.5f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-855638017);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(23.0f, 8.22684f);
        pathInstancePath2.cubicTo(23.0f, 7.36399f, 21.9805f, 6.90619f, 21.3356f, 7.47943f);
        pathInstancePath2.lineTo(18.5f, 10.0f);
        pathInstancePath2.lineTo(18.5f, 14.0f);
        pathInstancePath2.lineTo(21.3356f, 16.5206f);
        pathInstancePath2.cubicTo(21.9805f, 17.0938f, 23.0f, 16.636f, 23.0f, 15.7732f);
        pathInstancePath2.lineTo(23.0f, 8.22684f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
