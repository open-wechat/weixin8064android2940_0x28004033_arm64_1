package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_note_item extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(7.4f, 5.2f);
        pathInstancePath.lineTo(20.4f, 5.2f);
        pathInstancePath.lineTo(20.4f, 6.4f);
        pathInstancePath.lineTo(7.4f, 6.4f);
        pathInstancePath.lineTo(7.4f, 5.2f);
        pathInstancePath.close();
        pathInstancePath.moveTo(7.8f, 18.8f);
        pathInstancePath.lineTo(20.8f, 18.8f);
        pathInstancePath.lineTo(20.8f, 20.0f);
        pathInstancePath.lineTo(7.8f, 20.0f);
        pathInstancePath.lineTo(7.8f, 18.8f);
        pathInstancePath.close();
        pathInstancePath.moveTo(7.8f, 12.0f);
        pathInstancePath.lineTo(20.8f, 12.0f);
        pathInstancePath.lineTo(20.8f, 13.2f);
        pathInstancePath.lineTo(7.8f, 13.2f);
        pathInstancePath.lineTo(7.8f, 12.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(3.4f, 11.6f);
        pathInstancePath.lineTo(3.5f, 11.6f);
        pathInstancePath.cubicTo(4.0522847f, 11.6f, 4.5f, 12.047715f, 4.5f, 12.6f);
        pathInstancePath.lineTo(4.5f, 12.7f);
        pathInstancePath.cubicTo(4.5f, 13.252285f, 4.0522847f, 13.7f, 3.5f, 13.7f);
        pathInstancePath.lineTo(3.4f, 13.7f);
        pathInstancePath.cubicTo(2.8477151f, 13.7f, 2.4f, 13.252285f, 2.4f, 12.7f);
        pathInstancePath.lineTo(2.4f, 12.6f);
        pathInstancePath.cubicTo(2.4f, 12.047715f, 2.8477151f, 11.6f, 3.4f, 11.6f);
        pathInstancePath.close();
        pathInstancePath.moveTo(3.4f, 18.3f);
        pathInstancePath.lineTo(3.5f, 18.3f);
        pathInstancePath.cubicTo(4.0522847f, 18.3f, 4.5f, 18.747715f, 4.5f, 19.3f);
        pathInstancePath.lineTo(4.5f, 19.4f);
        pathInstancePath.cubicTo(4.5f, 19.952284f, 4.0522847f, 20.4f, 3.5f, 20.4f);
        pathInstancePath.lineTo(3.4f, 20.4f);
        pathInstancePath.cubicTo(2.8477151f, 20.4f, 2.4f, 19.952284f, 2.4f, 19.4f);
        pathInstancePath.lineTo(2.4f, 19.3f);
        pathInstancePath.cubicTo(2.4f, 18.747715f, 2.8477151f, 18.3f, 3.4f, 18.3f);
        pathInstancePath.close();
        pathInstancePath.moveTo(3.4f, 4.8f);
        pathInstancePath.lineTo(3.5f, 4.8f);
        pathInstancePath.cubicTo(4.0522847f, 4.8f, 4.5f, 5.2477155f, 4.5f, 5.8f);
        pathInstancePath.lineTo(4.5f, 5.9f);
        pathInstancePath.cubicTo(4.5f, 6.452285f, 4.0522847f, 6.9f, 3.5f, 6.9f);
        pathInstancePath.lineTo(3.4f, 6.9f);
        pathInstancePath.cubicTo(2.8477151f, 6.9f, 2.4f, 6.452285f, 2.4f, 5.9f);
        pathInstancePath.lineTo(2.4f, 5.8f);
        pathInstancePath.cubicTo(2.4f, 5.2477155f, 2.8477151f, 4.8f, 3.4f, 4.8f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
