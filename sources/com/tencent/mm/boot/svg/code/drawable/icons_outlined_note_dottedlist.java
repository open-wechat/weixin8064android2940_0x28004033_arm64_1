package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_note_dottedlist extends c {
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(2.0f, 11.818182f);
                pathInstancePath.lineTo(22.0f, 11.818182f);
                pathInstancePath.lineTo(22.0f, 13.181818f);
                pathInstancePath.lineTo(2.0f, 13.181818f);
                pathInstancePath.lineTo(2.0f, 11.818182f);
                pathInstancePath.close();
                pathInstancePath.moveTo(2.0f, 5.0f);
                pathInstancePath.lineTo(4.857143f, 5.0f);
                pathInstancePath.lineTo(4.857143f, 6.3636365f);
                pathInstancePath.lineTo(2.0f, 6.3636365f);
                pathInstancePath.lineTo(2.0f, 5.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(7.714286f, 5.0f);
                pathInstancePath.lineTo(10.571428f, 5.0f);
                pathInstancePath.lineTo(10.571428f, 6.3636365f);
                pathInstancePath.lineTo(7.714286f, 6.3636365f);
                pathInstancePath.lineTo(7.714286f, 5.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(13.428572f, 5.0f);
                pathInstancePath.lineTo(16.285715f, 5.0f);
                pathInstancePath.lineTo(16.285715f, 6.3636365f);
                pathInstancePath.lineTo(13.428572f, 6.3636365f);
                pathInstancePath.lineTo(13.428572f, 5.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(19.142857f, 5.0f);
                pathInstancePath.lineTo(22.0f, 5.0f);
                pathInstancePath.lineTo(22.0f, 6.3636365f);
                pathInstancePath.lineTo(19.142857f, 6.3636365f);
                pathInstancePath.lineTo(19.142857f, 5.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(2.0f, 18.636364f);
                pathInstancePath.lineTo(4.857143f, 18.636364f);
                pathInstancePath.lineTo(4.857143f, 20.0f);
                pathInstancePath.lineTo(2.0f, 20.0f);
                pathInstancePath.lineTo(2.0f, 18.636364f);
                pathInstancePath.close();
                pathInstancePath.moveTo(7.714286f, 18.636364f);
                pathInstancePath.lineTo(10.571428f, 18.636364f);
                pathInstancePath.lineTo(10.571428f, 20.0f);
                pathInstancePath.lineTo(7.714286f, 20.0f);
                pathInstancePath.lineTo(7.714286f, 18.636364f);
                pathInstancePath.close();
                pathInstancePath.moveTo(13.428572f, 18.636364f);
                pathInstancePath.lineTo(16.285715f, 18.636364f);
                pathInstancePath.lineTo(16.285715f, 20.0f);
                pathInstancePath.lineTo(13.428572f, 20.0f);
                pathInstancePath.lineTo(13.428572f, 18.636364f);
                pathInstancePath.close();
                pathInstancePath.moveTo(19.142857f, 18.636364f);
                pathInstancePath.lineTo(22.0f, 18.636364f);
                pathInstancePath.lineTo(22.0f, 20.0f);
                pathInstancePath.lineTo(19.142857f, 20.0f);
                pathInstancePath.lineTo(19.142857f, 18.636364f);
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
