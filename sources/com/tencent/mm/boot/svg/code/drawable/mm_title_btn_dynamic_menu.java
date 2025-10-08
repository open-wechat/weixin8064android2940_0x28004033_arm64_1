package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class mm_title_btn_dynamic_menu extends c {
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
        paintInstancePaint3.setColor(-436207616);
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(4.2f, 4.2f);
        pathInstancePath.lineTo(4.2f, 9.8f);
        pathInstancePath.lineTo(9.8f, 9.8f);
        pathInstancePath.lineTo(9.8f, 4.2f);
        pathInstancePath.lineTo(4.2f, 4.2f);
        pathInstancePath.close();
        pathInstancePath.moveTo(4.0f, 3.0f);
        pathInstancePath.cubicTo(3.44772f, 3.0f, 3.0f, 3.44772f, 3.0f, 4.0f);
        pathInstancePath.lineTo(3.0f, 10.0f);
        pathInstancePath.cubicTo(3.0f, 10.5523f, 3.44772f, 11.0f, 4.0f, 11.0f);
        pathInstancePath.lineTo(10.0f, 11.0f);
        pathInstancePath.cubicTo(10.5523f, 11.0f, 11.0f, 10.5523f, 11.0f, 10.0f);
        pathInstancePath.lineTo(11.0f, 4.0f);
        pathInstancePath.cubicTo(11.0f, 3.44772f, 10.5523f, 3.0f, 10.0f, 3.0f);
        pathInstancePath.lineTo(4.0f, 3.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-436207616);
        paintInstancePaint4.setColor(-436207616);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(4.2f, 14.2f);
        pathInstancePath2.lineTo(4.2f, 19.8f);
        pathInstancePath2.lineTo(9.8f, 19.8f);
        pathInstancePath2.lineTo(9.8f, 14.2f);
        pathInstancePath2.lineTo(4.2f, 14.2f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(4.0f, 13.0f);
        pathInstancePath2.cubicTo(3.44772f, 13.0f, 3.0f, 13.4477f, 3.0f, 14.0f);
        pathInstancePath2.lineTo(3.0f, 20.0f);
        pathInstancePath2.cubicTo(3.0f, 20.5523f, 3.44772f, 21.0f, 4.0f, 21.0f);
        pathInstancePath2.lineTo(10.0f, 21.0f);
        pathInstancePath2.cubicTo(10.5523f, 21.0f, 11.0f, 20.5523f, 11.0f, 20.0f);
        pathInstancePath2.lineTo(11.0f, 14.0f);
        pathInstancePath2.cubicTo(11.0f, 13.4477f, 10.5523f, 13.0f, 10.0f, 13.0f);
        pathInstancePath2.lineTo(4.0f, 13.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-436207616);
        paintInstancePaint5.setColor(-436207616);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(14.2f, 4.2f);
        pathInstancePath3.lineTo(14.2f, 9.8f);
        pathInstancePath3.lineTo(19.8f, 9.8f);
        pathInstancePath3.lineTo(19.8f, 4.2f);
        pathInstancePath3.lineTo(14.2f, 4.2f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(14.0f, 3.0f);
        pathInstancePath3.cubicTo(13.4477f, 3.0f, 13.0f, 3.44772f, 13.0f, 4.0f);
        pathInstancePath3.lineTo(13.0f, 10.0f);
        pathInstancePath3.cubicTo(13.0f, 10.5523f, 13.4477f, 11.0f, 14.0f, 11.0f);
        pathInstancePath3.lineTo(20.0f, 11.0f);
        pathInstancePath3.cubicTo(20.5523f, 11.0f, 21.0f, 10.5523f, 21.0f, 10.0f);
        pathInstancePath3.lineTo(21.0f, 4.0f);
        pathInstancePath3.cubicTo(21.0f, 3.44772f, 20.5523f, 3.0f, 20.0f, 3.0f);
        pathInstancePath3.lineTo(14.0f, 3.0f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-436207616);
        paintInstancePaint6.setColor(-436207616);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(14.2f, 14.2f);
        pathInstancePath4.lineTo(14.2f, 19.8f);
        pathInstancePath4.lineTo(19.8f, 19.8f);
        pathInstancePath4.lineTo(19.8f, 14.2f);
        pathInstancePath4.lineTo(14.2f, 14.2f);
        pathInstancePath4.close();
        pathInstancePath4.moveTo(14.0f, 13.0f);
        pathInstancePath4.cubicTo(13.4477f, 13.0f, 13.0f, 13.4477f, 13.0f, 14.0f);
        pathInstancePath4.lineTo(13.0f, 20.0f);
        pathInstancePath4.cubicTo(13.0f, 20.5523f, 13.4477f, 21.0f, 14.0f, 21.0f);
        pathInstancePath4.lineTo(20.0f, 21.0f);
        pathInstancePath4.cubicTo(20.5523f, 21.0f, 21.0f, 20.5523f, 21.0f, 20.0f);
        pathInstancePath4.lineTo(21.0f, 14.0f);
        pathInstancePath4.cubicTo(21.0f, 13.4477f, 20.5523f, 13.0f, 20.0f, 13.0f);
        pathInstancePath4.lineTo(14.0f, 13.0f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 2);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
