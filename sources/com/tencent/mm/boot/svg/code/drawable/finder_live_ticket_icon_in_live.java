package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_ticket_icon_in_live extends c {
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
                pathInstancePath.moveTo(18.9333f, 2.0f);
                pathInstancePath.cubicTo(19.5224f, 2.0f, 20.0f, 2.47128f, 20.0f, 3.05263f);
                pathInstancePath.lineTo(20.0f, 20.9474f);
                pathInstancePath.cubicTo(20.0f, 21.5287f, 19.5224f, 22.0f, 18.9333f, 22.0f);
                pathInstancePath.lineTo(5.06667f, 22.0f);
                pathInstancePath.cubicTo(4.47756f, 22.0f, 4.0f, 21.5287f, 4.0f, 20.9474f);
                pathInstancePath.lineTo(4.0f, 3.05263f);
                pathInstancePath.cubicTo(4.0f, 2.47128f, 4.47756f, 2.0f, 5.06667f, 2.0f);
                pathInstancePath.lineTo(18.9333f, 2.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(18.8f, 3.20001f);
                pathInstancePath.lineTo(5.19998f, 3.20001f);
                pathInstancePath.lineTo(5.19998f, 20.8f);
                pathInstancePath.lineTo(18.8f, 20.8f);
                pathInstancePath.lineTo(18.8f, 3.20001f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.8f, 17.9f);
                pathInstancePath.lineTo(12.8f, 14.8f);
                pathInstancePath.lineTo(15.9f, 14.8f);
                pathInstancePath.lineTo(15.9f, 17.9f);
                pathInstancePath.lineTo(12.8f, 17.9f);
                pathInstancePath.close();
                pathInstancePath.moveTo(11.7f, 14.1f);
                pathInstancePath.cubicTo(11.7f, 13.8791f, 11.879f, 13.7f, 12.1f, 13.7f);
                pathInstancePath.lineTo(16.6f, 13.7f);
                pathInstancePath.cubicTo(16.8209f, 13.7f, 17.0f, 13.8791f, 17.0f, 14.1f);
                pathInstancePath.lineTo(17.0f, 18.6f);
                pathInstancePath.cubicTo(17.0f, 18.8209f, 16.8209f, 19.0f, 16.6f, 19.0f);
                pathInstancePath.lineTo(12.1f, 19.0f);
                pathInstancePath.cubicTo(11.879f, 19.0f, 11.7f, 18.8209f, 11.7f, 18.6f);
                pathInstancePath.lineTo(11.7f, 14.1f);
                pathInstancePath.close();
                pathInstancePath.moveTo(16.5f, 6.5f);
                pathInstancePath.lineTo(16.5f, 7.7f);
                pathInstancePath.lineTo(7.5f, 7.7f);
                pathInstancePath.lineTo(7.5f, 6.5f);
                pathInstancePath.lineTo(16.5f, 6.5f);
                pathInstancePath.close();
                pathInstancePath.moveTo(13.5f, 10.7f);
                pathInstancePath.lineTo(13.5f, 9.5f);
                pathInstancePath.lineTo(7.5f, 9.5f);
                pathInstancePath.lineTo(7.5f, 10.7f);
                pathInstancePath.lineTo(13.5f, 10.7f);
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
