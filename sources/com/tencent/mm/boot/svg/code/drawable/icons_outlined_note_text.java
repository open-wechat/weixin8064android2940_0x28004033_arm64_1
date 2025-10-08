package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_note_text extends c {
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(4.0f, 3.0f);
        pathInstancePath.lineTo(20.0f, 3.0f);
        pathInstancePath.cubicTo(20.552284f, 3.0f, 21.0f, 3.4477153f, 21.0f, 4.0f);
        pathInstancePath.lineTo(21.0f, 20.0f);
        pathInstancePath.cubicTo(21.0f, 20.552284f, 20.552284f, 21.0f, 20.0f, 21.0f);
        pathInstancePath.lineTo(4.0f, 21.0f);
        pathInstancePath.cubicTo(3.4477153f, 21.0f, 3.0f, 20.552284f, 3.0f, 20.0f);
        pathInstancePath.lineTo(3.0f, 4.0f);
        pathInstancePath.cubicTo(3.0f, 3.4477153f, 3.4477153f, 3.0f, 4.0f, 3.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(4.2f, 4.2f);
        pathInstancePath.lineTo(4.2f, 19.8f);
        pathInstancePath.lineTo(19.8f, 19.8f);
        pathInstancePath.lineTo(19.8f, 4.2f);
        pathInstancePath.lineTo(4.2f, 4.2f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.599994f, 8.7f);
        pathInstancePath.lineTo(12.599994f, 17.5f);
        pathInstancePath.lineTo(11.399994f, 17.5f);
        pathInstancePath.lineTo(11.399994f, 8.7f);
        pathInstancePath.lineTo(7.5f, 8.7f);
        pathInstancePath.lineTo(7.5f, 7.5f);
        pathInstancePath.lineTo(16.5f, 7.5f);
        pathInstancePath.lineTo(16.5f, 8.7f);
        pathInstancePath.lineTo(12.599994f, 8.7f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
