package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_outlined_promote extends c {
    private final int width = 25;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 25;
        }
        if (i16 == 1) {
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
        pathInstancePath.moveTo(11.1036f, 7.11304f);
        pathInstancePath.cubicTo(10.908f, 6.9174f, 10.6963f, 6.74755f, 10.4729f, 6.6035f);
        pathInstancePath.cubicTo(9.00127f, 5.65485f, 7.018f, 5.82472f, 5.72966f, 7.11307f);
        pathInstancePath.cubicTo(4.24567f, 8.59706f, 4.24564f, 11.0031f, 5.72966f, 12.4871f);
        pathInstancePath.lineTo(5.72965f, 12.4871f);
        pathInstancePath.cubicTo(6.84043f, 13.5978f, 8.4688f, 13.878f, 9.84112f, 13.3242f);
        pathInstancePath.cubicTo(10.2999f, 13.139f, 10.7303f, 12.8604f, 11.1036f, 12.487f);
        pathInstancePath.lineTo(12.085f, 11.5057f);
        pathInstancePath.lineTo(10.5656f, 11.5057f);
        pathInstancePath.lineTo(10.5656f, 10.3057f);
        pathInstancePath.lineTo(13.4335f, 10.3057f);
        pathInstancePath.cubicTo(13.8202f, 10.3057f, 14.1336f, 10.6193f, 14.1336f, 11.0058f);
        pathInstancePath.lineTo(14.1336f, 13.9057f);
        pathInstancePath.lineTo(12.9336f, 13.9057f);
        pathInstancePath.lineTo(12.9336f, 12.3541f);
        pathInstancePath.lineTo(11.9522f, 13.3356f);
        pathInstancePath.cubicTo(11.4627f, 13.825f, 10.8958f, 14.1925f, 10.2902f, 14.437f);
        pathInstancePath.cubicTo(8.48735f, 15.1646f, 6.34417f, 14.7987f, 4.88109f, 13.3356f);
        pathInstancePath.cubicTo(2.92847f, 11.383f, 2.92847f, 8.21713f, 4.88109f, 6.26451f);
        pathInstancePath.cubicTo(6.3484f, 4.79721f, 8.50077f, 4.43252f, 10.3086f, 5.17043f);
        pathInstancePath.cubicTo(10.9066f, 5.4145f, 11.4668f, 5.77919f, 11.9522f, 6.26451f);
        pathInstancePath.lineTo(11.9522f, 6.26454f);
        pathInstancePath.lineTo(12.6593f, 6.97165f);
        pathInstancePath.lineTo(13.3664f, 6.26454f);
        pathInstancePath.cubicTo(15.319f, 4.31193f, 18.4849f, 4.31197f, 20.4375f, 6.26454f);
        pathInstancePath.cubicTo(22.3902f, 8.21719f, 22.3901f, 11.383f, 20.4375f, 13.3356f);
        pathInstancePath.lineTo(13.2957f, 20.4774f);
        pathInstancePath.cubicTo(12.9442f, 20.8288f, 12.3744f, 20.8288f, 12.0229f, 20.4774f);
        pathInstancePath.lineTo(8.77024f, 17.2247f);
        pathInstancePath.lineTo(9.61877f, 16.3762f);
        pathInstancePath.lineTo(12.6593f, 19.4167f);
        pathInstancePath.lineTo(19.589f, 12.4871f);
        pathInstancePath.cubicTo(21.073f, 11.0031f, 21.073f, 8.59709f, 19.589f, 7.11307f);
        pathInstancePath.cubicTo(18.105f, 5.62912f, 15.6989f, 5.62909f, 14.215f, 7.11307f);
        pathInstancePath.lineTo(12.6593f, 8.6687f);
        pathInstancePath.lineTo(11.1037f, 7.11307f);
        pathInstancePath.lineTo(11.1036f, 7.11304f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
