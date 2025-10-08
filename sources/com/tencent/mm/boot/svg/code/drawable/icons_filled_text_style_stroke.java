package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_text_style_stroke extends c {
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(19.5f, 3.0f);
                pathInstancePath.lineTo(4.5f, 3.0f);
                pathInstancePath.cubicTo(3.9477153f, 3.0f, 3.5f, 3.4477153f, 3.5f, 4.0f);
                pathInstancePath.lineTo(3.5f, 8.0f);
                pathInstancePath.cubicTo(3.5f, 8.552285f, 3.9477153f, 9.0f, 4.5f, 9.0f);
                pathInstancePath.lineTo(9.0f, 9.0f);
                pathInstancePath.lineTo(9.0f, 9.0f);
                pathInstancePath.lineTo(9.0f, 20.0f);
                pathInstancePath.cubicTo(9.0f, 20.552284f, 9.447715f, 21.0f, 10.0f, 21.0f);
                pathInstancePath.lineTo(14.0f, 21.0f);
                pathInstancePath.cubicTo(14.552284f, 21.0f, 15.0f, 20.552284f, 15.0f, 20.0f);
                pathInstancePath.lineTo(15.0f, 9.0f);
                pathInstancePath.lineTo(15.0f, 9.0f);
                pathInstancePath.lineTo(19.5f, 9.0f);
                pathInstancePath.cubicTo(20.052284f, 9.0f, 20.5f, 8.552285f, 20.5f, 8.0f);
                pathInstancePath.lineTo(20.5f, 4.0f);
                pathInstancePath.cubicTo(20.5f, 3.4477153f, 20.052284f, 3.0f, 19.5f, 3.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(18.5f, 5.0f);
                pathInstancePath.lineTo(18.5f, 7.0f);
                pathInstancePath.lineTo(13.0f, 7.0f);
                pathInstancePath.lineTo(13.0f, 19.0f);
                pathInstancePath.lineTo(11.0f, 19.0f);
                pathInstancePath.lineTo(11.0f, 7.0f);
                pathInstancePath.lineTo(5.5f, 7.0f);
                pathInstancePath.lineTo(5.5f, 5.0f);
                pathInstancePath.lineTo(18.5f, 5.0f);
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
