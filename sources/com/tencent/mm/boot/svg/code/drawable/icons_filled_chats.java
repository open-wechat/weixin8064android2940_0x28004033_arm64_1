package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_chats extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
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
                paintInstancePaint3.setColor(-16777216);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(36.0f, 60.0f);
                pathInstancePath.cubicTo(52.568542f, 60.0f, 66.0f, 48.58326f, 66.0f, 34.5f);
                pathInstancePath.cubicTo(66.0f, 20.416739f, 52.568542f, 9.0f, 36.0f, 9.0f);
                pathInstancePath.cubicTo(19.431458f, 9.0f, 6.0f, 20.416739f, 6.0f, 34.5f);
                pathInstancePath.cubicTo(6.0f, 42.109215f, 9.920994f, 48.94f, 16.139269f, 53.6122f);
                pathInstancePath.lineTo(15.232977f, 61.40884f);
                pathInstancePath.cubicTo(15.137323f, 62.231728f, 15.726863f, 62.976353f, 16.54975f, 63.072006f);
                pathInstancePath.cubicTo(16.831148f, 63.104713f, 17.116058f, 63.057068f, 17.371504f, 62.934578f);
                pathInstancePath.lineTo(26.320362f, 58.64351f);
                pathInstancePath.cubicTo(29.357191f, 59.52292f, 32.61305f, 60.0f, 36.0f, 60.0f);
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
