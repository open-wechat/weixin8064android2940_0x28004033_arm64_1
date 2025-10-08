package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_cut_song extends c {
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
                pathInstancePath.moveTo(14.8199f, 12.821f);
                pathInstancePath.lineTo(6.07107f, 18.9071f);
                pathInstancePath.cubicTo(5.40803f, 19.3684f, 4.5f, 18.8939f, 4.5f, 18.0862f);
                pathInstancePath.lineTo(4.5f, 5.91387f);
                pathInstancePath.cubicTo(4.5f, 5.10618f, 5.40803f, 4.63172f, 6.07106f, 5.09297f);
                pathInstancePath.lineTo(14.8199f, 11.1791f);
                pathInstancePath.cubicTo(15.3919f, 11.577f, 15.3919f, 12.4231f, 14.8199f, 12.821f);
                pathInstancePath.close();
                pathInstancePath.moveTo(18.5f, 19.0001f);
                pathInstancePath.lineTo(17.75f, 19.0001f);
                pathInstancePath.cubicTo(17.3358f, 19.0001f, 17.0f, 18.6643f, 17.0f, 18.2501f);
                pathInstancePath.lineTo(17.0f, 5.75005f);
                pathInstancePath.cubicTo(17.0f, 5.33584f, 17.3358f, 5.00005f, 17.75f, 5.00005f);
                pathInstancePath.lineTo(18.5f, 5.00005f);
                pathInstancePath.cubicTo(18.9142f, 5.00005f, 19.25f, 5.33584f, 19.25f, 5.75005f);
                pathInstancePath.lineTo(19.25f, 18.2501f);
                pathInstancePath.cubicTo(19.25f, 18.6643f, 18.9142f, 19.0001f, 18.5f, 19.0001f);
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
