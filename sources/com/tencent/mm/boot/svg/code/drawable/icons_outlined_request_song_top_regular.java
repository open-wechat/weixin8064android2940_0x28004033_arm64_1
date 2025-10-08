package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_request_song_top_regular extends c {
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
        pathInstancePath.moveTo(12.7071f, 6.22183f);
        pathInstancePath.lineTo(18.7782f, 12.2929f);
        pathInstancePath.cubicTo(19.1687f, 12.6834f, 19.1687f, 13.3166f, 18.7782f, 13.7071f);
        pathInstancePath.cubicTo(18.5906f, 13.8946f, 18.3363f, 14.0f, 18.0711f, 14.0f);
        pathInstancePath.lineTo(15.9999f, 13.9999f);
        pathInstancePath.lineTo(16.0f, 21.0f);
        pathInstancePath.cubicTo(16.0f, 21.5523f, 15.5523f, 22.0f, 15.0f, 22.0f);
        pathInstancePath.lineTo(9.0f, 22.0f);
        pathInstancePath.cubicTo(8.44772f, 22.0f, 8.0f, 21.5523f, 8.0f, 21.0f);
        pathInstancePath.lineTo(7.99993f, 13.9999f);
        pathInstancePath.lineTo(5.92893f, 14.0f);
        pathInstancePath.cubicTo(5.37665f, 14.0f, 4.92893f, 13.5523f, 4.92893f, 13.0f);
        pathInstancePath.cubicTo(4.92893f, 12.7348f, 5.03429f, 12.4804f, 5.22183f, 12.2929f);
        pathInstancePath.lineTo(11.2929f, 6.22183f);
        pathInstancePath.cubicTo(11.6834f, 5.8313f, 12.3166f, 5.8313f, 12.7071f, 6.22183f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.0f, 7.212f);
        pathInstancePath.lineTo(6.411f, 12.8f);
        pathInstancePath.lineTo(9.19992f, 12.7999f);
        pathInstancePath.lineTo(9.2f, 20.8f);
        pathInstancePath.lineTo(14.8f, 20.8f);
        pathInstancePath.lineTo(14.7999f, 12.7999f);
        pathInstancePath.lineTo(17.588f, 12.8f);
        pathInstancePath.lineTo(12.0f, 7.212f);
        pathInstancePath.close();
        pathInstancePath.moveTo(20.0f, 3.0f);
        pathInstancePath.lineTo(20.0f, 4.2f);
        pathInstancePath.lineTo(4.0f, 4.2f);
        pathInstancePath.lineTo(4.0f, 3.0f);
        pathInstancePath.lineTo(20.0f, 3.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
