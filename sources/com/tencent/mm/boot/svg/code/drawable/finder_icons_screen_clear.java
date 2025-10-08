package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_icons_screen_clear extends c {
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
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(0.0f, 0.0f);
                pathInstancePath.lineTo(24.0f, 0.0f);
                pathInstancePath.lineTo(24.0f, 24.0f);
                pathInstancePath.lineTo(0.0f, 24.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.close();
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(17.0f, 12.0f);
                pathInstancePath2.cubicTo(19.761423f, 12.0f, 22.0f, 14.238576f, 22.0f, 17.0f);
                pathInstancePath2.cubicTo(22.0f, 19.761423f, 19.761423f, 22.0f, 17.0f, 22.0f);
                pathInstancePath2.cubicTo(14.238576f, 22.0f, 12.0f, 19.761423f, 12.0f, 17.0f);
                pathInstancePath2.cubicTo(12.0f, 14.238576f, 14.238576f, 12.0f, 17.0f, 12.0f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(18.5f, 2.5f);
                pathInstancePath2.cubicTo(19.052284f, 2.5f, 19.5f, 2.9477153f, 19.5f, 3.5f);
                pathInstancePath2.lineTo(19.501078f, 11.3251505f);
                pathInstancePath2.cubicTo(19.119453f, 11.156712f, 18.717638f, 11.02564f, 18.300264f, 10.936569f);
                pathInstancePath2.lineTo(18.3f, 3.7f);
                pathInstancePath2.lineTo(5.7f, 3.7f);
                pathInstancePath2.lineTo(5.7f, 20.3f);
                pathInstancePath2.lineTo(11.75086f, 20.300999f);
                pathInstancePath2.cubicTo(12.028432f, 20.741457f, 12.359909f, 21.144535f, 12.736031f, 21.50097f);
                pathInstancePath2.lineTo(5.5f, 21.5f);
                pathInstancePath2.cubicTo(4.9477153f, 21.5f, 4.5f, 21.052284f, 4.5f, 20.5f);
                pathInstancePath2.lineTo(4.5f, 3.5f);
                pathInstancePath2.cubicTo(4.5f, 2.9477153f, 4.9477153f, 2.5f, 5.5f, 2.5f);
                pathInstancePath2.lineTo(18.5f, 2.5f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(13.9221945f, 14.770833f);
                pathInstancePath2.cubicTo(13.467889f, 15.397004f, 13.2f, 16.167217f, 13.2f, 17.0f);
                pathInstancePath2.cubicTo(13.2f, 19.098682f, 14.901318f, 20.8f, 17.0f, 20.8f);
                pathInstancePath2.cubicTo(17.832783f, 20.8f, 18.602997f, 20.53211f, 19.229166f, 20.077806f);
                pathInstancePath2.lineTo(13.9221945f, 14.770833f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(17.0f, 13.2f);
                pathInstancePath2.cubicTo(16.167217f, 13.2f, 15.397004f, 13.467889f, 14.770833f, 13.9221945f);
                pathInstancePath2.lineTo(20.077806f, 19.229166f);
                pathInstancePath2.cubicTo(20.53211f, 18.602997f, 20.8f, 17.832783f, 20.8f, 17.0f);
                pathInstancePath2.cubicTo(20.8f, 14.901318f, 19.098682f, 13.2f, 17.0f, 13.2f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(13.5f, 9.9f);
                pathInstancePath2.lineTo(13.5f, 11.1f);
                pathInstancePath2.lineTo(7.5f, 11.1f);
                pathInstancePath2.lineTo(7.5f, 9.9f);
                pathInstancePath2.lineTo(13.5f, 9.9f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(16.5f, 6.9f);
                pathInstancePath2.lineTo(16.5f, 8.1f);
                pathInstancePath2.lineTo(7.5f, 8.1f);
                pathInstancePath2.lineTo(7.5f, 6.9f);
                pathInstancePath2.lineTo(16.5f, 6.9f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
