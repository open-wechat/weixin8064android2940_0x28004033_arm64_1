package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class new_voice2txt_trans_en extends c {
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
                paintInstancePaint3.setColor(-436207616);
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(13.01f, 18.138f);
                pathInstancePath.lineTo(13.01f, 16.557f);
                pathInstancePath.lineTo(5.853f, 16.557f);
                pathInstancePath.lineTo(5.853f, 12.698f);
                pathInstancePath.lineTo(12.313f, 12.698f);
                pathInstancePath.lineTo(12.313f, 11.117f);
                pathInstancePath.lineTo(5.853f, 11.117f);
                pathInstancePath.lineTo(5.853f, 7.581f);
                pathInstancePath.lineTo(12.721f, 7.581f);
                pathInstancePath.lineTo(12.721f, 6.0f);
                pathInstancePath.lineTo(4.0f, 6.0f);
                pathInstancePath.lineTo(4.0f, 18.138f);
                pathInstancePath.lineTo(13.01f, 18.138f);
                pathInstancePath.close();
                pathInstancePath.moveTo(15.9f, 18.138f);
                pathInstancePath.lineTo(15.9f, 13.473f);
                pathInstancePath.cubicTo(15.96f, 12.843f, 16.185f, 12.348f, 16.545f, 11.988f);
                pathInstancePath.cubicTo(16.875f, 11.658f, 17.28f, 11.508f, 17.73f, 11.508f);
                pathInstancePath.cubicTo(18.93f, 11.508f, 19.545f, 12.168f, 19.545f, 13.488f);
                pathInstancePath.lineTo(19.545f, 18.138f);
                pathInstancePath.lineTo(21.135f, 18.138f);
                pathInstancePath.lineTo(21.135f, 13.353f);
                pathInstancePath.cubicTo(21.135f, 11.223f, 20.16f, 10.173f, 18.24f, 10.173f);
                pathInstancePath.cubicTo(17.76f, 10.173f, 17.325f, 10.263f, 16.935f, 10.473f);
                pathInstancePath.cubicTo(16.545f, 10.668f, 16.2f, 10.953f, 15.9f, 11.343f);
                pathInstancePath.lineTo(15.9f, 10.383f);
                pathInstancePath.lineTo(14.31f, 10.383f);
                pathInstancePath.lineTo(14.31f, 18.138f);
                pathInstancePath.lineTo(15.9f, 18.138f);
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
