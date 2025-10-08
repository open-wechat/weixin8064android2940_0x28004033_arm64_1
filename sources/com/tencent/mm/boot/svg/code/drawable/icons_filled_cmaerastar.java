package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_cmaerastar extends c {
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(20.0278f, 2.27068f);
                pathInstancePath.lineTo(19.4317f, 0.80983f);
                pathInstancePath.lineTo(18.8204f, 2.26441f);
                pathInstancePath.cubicTo(18.4243f, 3.20712f, 18.1039f, 3.75848f, 17.8731f, 4.00902f);
                pathInstancePath.cubicTo(17.6456f, 4.25599f, 17.1453f, 4.59921f, 16.2819f, 5.0267f);
                pathInstancePath.lineTo(15.1035f, 5.61015f);
                pathInstancePath.lineTo(16.2802f, 6.19698f);
                pathInstancePath.cubicTo(17.1511f, 6.63129f, 17.651f, 6.97436f, 17.8731f, 7.21549f);
                pathInstancePath.cubicTo(18.0986f, 7.46024f, 18.4188f, 8.01113f, 18.8211f, 8.96165f);
                pathInstancePath.lineTo(19.4249f, 10.3883f);
                pathInstancePath.lineTo(20.0252f, 8.96015f);
                pathInstancePath.cubicTo(20.4215f, 8.01721f, 20.7419f, 7.46587f, 20.9725f, 7.21549f);
                pathInstancePath.cubicTo(21.1999f, 6.9687f, 21.7002f, 6.62548f, 22.5638f, 6.19779f);
                pathInstancePath.lineTo(23.7637f, 5.60356f);
                pathInstancePath.lineTo(22.557f, 5.02338f);
                pathInstancePath.cubicTo(21.723f, 4.62244f, 21.2211f, 4.27887f, 20.9725f, 4.00902f);
                pathInstancePath.cubicTo(20.7208f, 3.73575f, 20.4f, 3.18277f, 20.0278f, 2.27068f);
                pathInstancePath.close();
                pathInstancePath.moveTo(14.7324f, 4.0f);
                pathInstancePath.cubicTo(14.8579f, 4.0f, 14.9772f, 4.04708f, 15.0681f, 4.12939f);
                pathInstancePath.cubicTo(14.7881f, 4.28472f, 14.4759f, 4.44823f, 14.1297f, 4.61966f);
                pathInstancePath.lineTo(12.1133f, 5.61801f);
                pathInstancePath.lineTo(14.1268f, 6.62212f);
                pathInstancePath.cubicTo(15.617f, 7.36527f, 16.4724f, 7.95229f, 16.8526f, 8.36489f);
                pathInstancePath.cubicTo(17.2384f, 8.78367f, 17.7862f, 9.72631f, 18.4746f, 11.3527f);
                pathInstancePath.lineTo(19.5079f, 13.7938f);
                pathInstancePath.lineTo(20.535f, 11.3502f);
                pathInstancePath.cubicTo(21.1279f, 9.93941f, 21.6215f, 9.04092f, 22.0f, 8.55105f);
                pathInstancePath.lineTo(22.0f, 19.0f);
                pathInstancePath.cubicTo(22.0f, 19.5523f, 21.5523f, 20.0f, 21.0f, 20.0f);
                pathInstancePath.lineTo(3.0f, 20.0f);
                pathInstancePath.cubicTo(2.44772f, 20.0f, 2.0f, 19.5523f, 2.0f, 19.0f);
                pathInstancePath.lineTo(2.0f, 8.0f);
                pathInstancePath.cubicTo(2.0f, 7.44772f, 2.44772f, 7.0f, 3.0f, 7.0f);
                pathInstancePath.lineTo(7.0f, 7.0f);
                pathInstancePath.lineTo(8.85157f, 4.22265f);
                pathInstancePath.cubicTo(8.9443f, 4.08355f, 9.10042f, 4.0f, 9.26759f, 4.0f);
                pathInstancePath.lineTo(14.7324f, 4.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(15.5f, 13.0f);
                pathInstancePath.cubicTo(15.5f, 14.933f, 13.933f, 16.5f, 12.0f, 16.5f);
                pathInstancePath.cubicTo(10.067f, 16.5f, 8.5f, 14.933f, 8.5f, 13.0f);
                pathInstancePath.cubicTo(8.5f, 11.067f, 10.067f, 9.5f, 12.0f, 9.5f);
                pathInstancePath.cubicTo(13.933f, 9.5f, 15.5f, 11.067f, 15.5f, 13.0f);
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
