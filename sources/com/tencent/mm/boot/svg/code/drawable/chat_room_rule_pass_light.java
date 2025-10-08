package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class chat_room_rule_pass_light extends c {
    private final int width = 12;
    private final int height = 12;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 12;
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
                paintInstancePaint3.setColor(-1659134);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(1.0f, 6.0f);
                pathInstancePath.cubicTo(1.0f, 8.76142f, 3.23858f, 11.0f, 6.0f, 11.0f);
                pathInstancePath.cubicTo(8.76142f, 11.0f, 11.0f, 8.76142f, 11.0f, 6.0f);
                pathInstancePath.cubicTo(11.0f, 3.23858f, 8.76142f, 1.0f, 6.0f, 1.0f);
                pathInstancePath.cubicTo(3.23858f, 1.0f, 1.0f, 3.23858f, 1.0f, 6.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(8.21137f, 4.27f);
                pathInstancePath.lineTo(5.41171f, 7.06966f);
                pathInstancePath.lineTo(4.02876f, 5.68671f);
                pathInstancePath.lineTo(3.49999f, 6.21548f);
                pathInstancePath.lineTo(4.70586f, 7.42222f);
                pathInstancePath.cubicTo(5.09629f, 7.81293f, 5.72954f, 7.81311f, 6.12019f, 7.42262f);
                pathInstancePath.lineTo(8.74264f, 4.80126f);
                pathInstancePath.lineTo(8.21137f, 4.27f);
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
