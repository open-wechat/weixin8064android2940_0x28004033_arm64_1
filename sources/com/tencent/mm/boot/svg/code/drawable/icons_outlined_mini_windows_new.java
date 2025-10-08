package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_mini_windows_new extends c {
    private final int width = 96;
    private final int height = 96;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 96;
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
        pathInstancePath.moveTo(74.7207f, 45.6f);
        pathInstancePath.cubicTo(78.7599f, 45.6f, 82.0708f, 48.7185f, 82.377f, 52.6792f);
        pathInstancePath.lineTo(82.4001f, 53.2794f);
        pathInstancePath.lineTo(82.4001f, 74.0f);
        pathInstancePath.cubicTo(82.4001f, 78.4375f, 78.9592f, 82.0713f, 74.6f, 82.3789f);
        pathInstancePath.lineTo(74.0001f, 82.4f);
        pathInstancePath.lineTo(54.0001f, 82.4f);
        pathInstancePath.cubicTo(49.5626f, 82.4f, 45.9288f, 78.9591f, 45.6212f, 74.5999f);
        pathInstancePath.lineTo(45.6001f, 74.0f);
        pathInstancePath.lineTo(45.6001f, 54.0f);
        pathInstancePath.cubicTo(45.6001f, 49.5625f, 49.041f, 45.9287f, 53.4002f, 45.6211f);
        pathInstancePath.lineTo(54.0001f, 45.6f);
        pathInstancePath.lineTo(74.7207f, 45.6f);
        pathInstancePath.close();
        pathInstancePath.moveTo(74.7207f, 50.4f);
        pathInstancePath.lineTo(54.0001f, 50.4f);
        pathInstancePath.cubicTo(52.1648f, 50.4f, 50.6503f, 51.7733f, 50.4281f, 53.5484f);
        pathInstancePath.lineTo(50.4001f, 54.0f);
        pathInstancePath.lineTo(50.4001f, 74.0f);
        pathInstancePath.cubicTo(50.4001f, 75.8353f, 51.7734f, 77.3498f, 53.5485f, 77.5719f);
        pathInstancePath.lineTo(54.0001f, 77.6f);
        pathInstancePath.lineTo(74.0001f, 77.6f);
        pathInstancePath.cubicTo(75.8354f, 77.6f, 77.3499f, 76.2266f, 77.572f, 74.4515f);
        pathInstancePath.lineTo(77.6001f, 74.0f);
        pathInstancePath.lineTo(77.6001f, 53.2794f);
        pathInstancePath.cubicTo(77.6001f, 51.8216f, 76.5168f, 50.6169f, 75.1114f, 50.4263f);
        pathInstancePath.lineTo(74.7207f, 50.4f);
        pathInstancePath.close();
        pathInstancePath.moveTo(64.0001f, 13.6f);
        pathInstancePath.cubicTo(67.3383f, 13.6f, 70.0797f, 16.1558f, 70.3739f, 19.4174f);
        pathInstancePath.lineTo(70.4001f, 20.0f);
        pathInstancePath.lineTo(70.4001f, 37.6f);
        pathInstancePath.lineTo(65.6001f, 37.6f);
        pathInstancePath.lineTo(65.6001f, 20.0f);
        pathInstancePath.cubicTo(65.6001f, 19.2268f, 65.0516f, 18.5817f, 64.3226f, 18.4325f);
        pathInstancePath.lineTo(64.0001f, 18.4f);
        pathInstancePath.lineTo(20.0001f, 18.4f);
        pathInstancePath.cubicTo(19.2269f, 18.4f, 18.5818f, 18.9484f, 18.4326f, 19.6775f);
        pathInstancePath.lineTo(18.4001f, 20.0f);
        pathInstancePath.lineTo(18.4001f, 64.0f);
        pathInstancePath.cubicTo(18.4001f, 64.7732f, 18.9485f, 65.4183f, 19.6776f, 65.5675f);
        pathInstancePath.lineTo(20.0001f, 65.6f);
        pathInstancePath.lineTo(37.6001f, 65.6f);
        pathInstancePath.lineTo(37.6001f, 70.4f);
        pathInstancePath.lineTo(20.0001f, 70.4f);
        pathInstancePath.cubicTo(16.6618f, 70.4f, 13.9205f, 67.8441f, 13.6263f, 64.5825f);
        pathInstancePath.lineTo(13.6001f, 64.0f);
        pathInstancePath.lineTo(13.6001f, 20.0f);
        pathInstancePath.cubicTo(13.6001f, 16.6617f, 16.1559f, 13.9204f, 19.4176f, 13.6261f);
        pathInstancePath.lineTo(20.0001f, 13.6f);
        pathInstancePath.lineTo(64.0001f, 13.6f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
