package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class emoji_panel_set_intro_arrow extends c {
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
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(18.6465f, 11.6465f);
                pathInstancePath.cubicTo(18.8418f, 11.8417f, 18.8418f, 12.1583f, 18.6465f, 12.3536f);
                pathInstancePath.lineTo(17.9394f, 13.0607f);
                pathInstancePath.lineTo(14.7574f, 16.2427f);
                pathInstancePath.lineTo(13.6968f, 15.182f);
                pathInstancePath.lineTo(16.1288f, 12.75f);
                pathInstancePath.lineTo(11.0001f, 12.75f);
                pathInstancePath.lineTo(11.0001f, 11.25f);
                pathInstancePath.lineTo(16.1288f, 11.25f);
                pathInstancePath.lineTo(13.6968f, 8.81806f);
                pathInstancePath.lineTo(14.7574f, 7.7574f);
                pathInstancePath.lineTo(17.9394f, 10.9394f);
                pathInstancePath.lineTo(18.6465f, 11.6465f);
                pathInstancePath.close();
                pathInstancePath.moveTo(9.50008f, 12.75f);
                pathInstancePath.lineTo(8.00008f, 12.75f);
                pathInstancePath.lineTo(8.00007f, 11.25f);
                pathInstancePath.lineTo(9.50007f, 11.25f);
                pathInstancePath.lineTo(9.50008f, 12.75f);
                pathInstancePath.close();
                pathInstancePath.moveTo(5.00008f, 12.75f);
                pathInstancePath.lineTo(6.50008f, 12.75f);
                pathInstancePath.lineTo(6.50007f, 11.25f);
                pathInstancePath.lineTo(5.00007f, 11.25f);
                pathInstancePath.lineTo(5.00008f, 12.75f);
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
