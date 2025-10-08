package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_wish extends c {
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
        pathInstancePath.moveTo(14.7895f, 7.57559f);
        pathInstancePath.lineTo(18.1459f, 8.72176f);
        pathInstancePath.lineTo(19.2921f, 12.0782f);
        pathInstancePath.cubicTo(19.3167f, 12.1504f, 19.4189f, 12.1504f, 19.4435f, 12.0782f);
        pathInstancePath.lineTo(20.5897f, 8.72176f);
        pathInstancePath.lineTo(23.9461f, 7.57559f);
        pathInstancePath.cubicTo(24.0183f, 7.55093f, 24.0183f, 7.44883f, 23.9461f, 7.42417f);
        pathInstancePath.lineTo(20.5897f, 6.278f);
        pathInstancePath.lineTo(19.4435f, 2.92158f);
        pathInstancePath.cubicTo(19.4189f, 2.84938f, 19.3167f, 2.84938f, 19.2921f, 2.92158f);
        pathInstancePath.lineTo(18.1459f, 6.278f);
        pathInstancePath.lineTo(14.7895f, 7.42417f);
        pathInstancePath.cubicTo(14.7173f, 7.44883f, 14.7173f, 7.55093f, 14.7895f, 7.57559f);
        pathInstancePath.close();
        pathInstancePath.moveTo(16.8677f, 9.91816f);
        pathInstancePath.lineTo(18.3507f, 14.2611f);
        pathInstancePath.lineTo(11.9215f, 20.6689f);
        pathInstancePath.cubicTo(11.4779f, 21.111f, 10.7586f, 21.111f, 10.3149f, 20.6689f);
        pathInstancePath.lineTo(2.22012f, 12.6021f);
        pathInstancePath.cubicTo(0.063854f, 10.3865f, 0.084296f, 6.84844f, 2.28191f, 4.65842f);
        pathInstancePath.cubicTo(4.50016f, 2.44784f, 8.09665f, 2.44784f, 10.3149f, 4.65842f);
        pathInstancePath.lineTo(10.5929f, 4.93098f);
        pathInstancePath.lineTo(11.1182f, 5.43061f);
        pathInstancePath.lineTo(11.6434f, 4.93098f);
        pathInstancePath.lineTo(11.9215f, 4.65842f);
        pathInstancePath.cubicTo(13.433f, 3.15211f, 15.5845f, 2.67222f, 17.5038f, 3.21873f);
        pathInstancePath.lineTo(16.8677f, 5.08154f);
        pathInstancePath.lineTo(12.5572f, 6.5535f);
        pathInstancePath.cubicTo(11.6548f, 6.86168f, 11.6548f, 8.13802f, 12.5572f, 8.44619f);
        pathInstancePath.lineTo(16.8677f, 9.91816f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
