package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class game_comment_input extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 32;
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
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(16.0f, 29.3333f);
                pathInstancePath.cubicTo(8.63619f, 29.3333f, 2.66666f, 23.3638f, 2.66666f, 16.0f);
                pathInstancePath.cubicTo(2.66666f, 8.6362f, 8.63619f, 2.66666f, 16.0f, 2.66666f);
                pathInstancePath.cubicTo(23.3638f, 2.66666f, 29.3333f, 8.6362f, 29.3333f, 16.0f);
                pathInstancePath.cubicTo(29.3333f, 23.3638f, 23.3638f, 29.3333f, 16.0f, 29.3333f);
                pathInstancePath.close();
                pathInstancePath.moveTo(16.0f, 27.7333f);
                pathInstancePath.cubicTo(22.4801f, 27.7333f, 27.7333f, 22.4801f, 27.7333f, 16.0f);
                pathInstancePath.cubicTo(27.7333f, 9.51986f, 22.4801f, 4.26666f, 16.0f, 4.26666f);
                pathInstancePath.cubicTo(9.51985f, 4.26666f, 4.26666f, 9.51986f, 4.26666f, 16.0f);
                pathInstancePath.cubicTo(4.26666f, 22.4801f, 9.51985f, 27.7333f, 16.0f, 27.7333f);
                pathInstancePath.close();
                pathInstancePath.moveTo(11.3333f, 10.6667f);
                pathInstancePath.lineTo(8.66666f, 10.6667f);
                pathInstancePath.lineTo(8.66666f, 13.3333f);
                pathInstancePath.lineTo(11.3333f, 13.3333f);
                pathInstancePath.lineTo(11.3333f, 10.6667f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.6667f, 10.6667f);
                pathInstancePath.lineTo(15.3333f, 10.6667f);
                pathInstancePath.lineTo(15.3333f, 13.3333f);
                pathInstancePath.lineTo(12.6667f, 13.3333f);
                pathInstancePath.lineTo(12.6667f, 10.6667f);
                pathInstancePath.close();
                pathInstancePath.moveTo(19.3333f, 10.6667f);
                pathInstancePath.lineTo(16.6667f, 10.6667f);
                pathInstancePath.lineTo(16.6667f, 13.3333f);
                pathInstancePath.lineTo(19.3333f, 13.3333f);
                pathInstancePath.lineTo(19.3333f, 10.6667f);
                pathInstancePath.close();
                pathInstancePath.moveTo(20.6667f, 10.6667f);
                pathInstancePath.lineTo(23.3333f, 10.6667f);
                pathInstancePath.lineTo(23.3333f, 13.3333f);
                pathInstancePath.lineTo(20.6667f, 13.3333f);
                pathInstancePath.lineTo(20.6667f, 10.6667f);
                pathInstancePath.close();
                pathInstancePath.moveTo(11.3333f, 14.6667f);
                pathInstancePath.lineTo(8.66666f, 14.6667f);
                pathInstancePath.lineTo(8.66666f, 17.3333f);
                pathInstancePath.lineTo(11.3333f, 17.3333f);
                pathInstancePath.lineTo(11.3333f, 14.6667f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.6667f, 14.6667f);
                pathInstancePath.lineTo(15.3333f, 14.6667f);
                pathInstancePath.lineTo(15.3333f, 17.3333f);
                pathInstancePath.lineTo(12.6667f, 17.3333f);
                pathInstancePath.lineTo(12.6667f, 14.6667f);
                pathInstancePath.close();
                pathInstancePath.moveTo(20.0f, 22.6667f);
                pathInstancePath.lineTo(20.0f, 20.0f);
                pathInstancePath.lineTo(12.0f, 20.0f);
                pathInstancePath.lineTo(12.0f, 22.6667f);
                pathInstancePath.lineTo(20.0f, 22.6667f);
                pathInstancePath.close();
                pathInstancePath.moveTo(16.6667f, 14.6667f);
                pathInstancePath.lineTo(19.3333f, 14.6667f);
                pathInstancePath.lineTo(19.3333f, 17.3333f);
                pathInstancePath.lineTo(16.6667f, 17.3333f);
                pathInstancePath.lineTo(16.6667f, 14.6667f);
                pathInstancePath.close();
                pathInstancePath.moveTo(23.3333f, 14.6667f);
                pathInstancePath.lineTo(20.6667f, 14.6667f);
                pathInstancePath.lineTo(20.6667f, 17.3333f);
                pathInstancePath.lineTo(23.3333f, 17.3333f);
                pathInstancePath.lineTo(23.3333f, 14.6667f);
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
