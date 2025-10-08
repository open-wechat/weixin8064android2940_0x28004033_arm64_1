package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_next_song_regular extends c {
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
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(13.3733f, 12.0f);
                pathInstancePath.lineTo(6.0f, 6.87078f);
                pathInstancePath.lineTo(6.0f, 17.1293f);
                pathInstancePath.lineTo(13.3733f, 12.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(14.8199f, 12.821f);
                pathInstancePath.lineTo(6.07107f, 18.9071f);
                pathInstancePath.cubicTo(5.40803f, 19.3684f, 4.5f, 18.8939f, 4.5f, 18.0862f);
                pathInstancePath.lineTo(4.5f, 5.91387f);
                pathInstancePath.cubicTo(4.5f, 5.10618f, 5.40803f, 4.63172f, 6.07106f, 5.09296f);
                pathInstancePath.lineTo(14.8199f, 11.1791f);
                pathInstancePath.cubicTo(15.3919f, 11.577f, 15.3919f, 12.4231f, 14.8199f, 12.821f);
                pathInstancePath.close();
                pathInstancePath.moveTo(18.0f, 5.75f);
                pathInstancePath.cubicTo(18.0f, 5.33578f, 18.3358f, 5.0f, 18.75f, 5.0f);
                pathInstancePath.cubicTo(19.1642f, 5.0f, 19.5f, 5.33579f, 19.5f, 5.75f);
                pathInstancePath.lineTo(19.5f, 18.25f);
                pathInstancePath.cubicTo(19.5f, 18.6642f, 19.1642f, 19.0f, 18.75f, 19.0f);
                pathInstancePath.cubicTo(18.3358f, 19.0f, 18.0f, 18.6642f, 18.0f, 18.25f);
                pathInstancePath.lineTo(18.0f, 5.75f);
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
