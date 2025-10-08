package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class chat_room_rule_reject_red extends c {
    private final int width = 10;
    private final int height = 10;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 10;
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
                paintInstancePaint3.setColor(-372399);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(5.0f, 10.0f);
                pathInstancePath.cubicTo(2.23858f, 10.0f, 0.0f, 7.76142f, 0.0f, 5.0f);
                pathInstancePath.cubicTo(0.0f, 2.23858f, 2.23858f, 0.0f, 5.0f, 0.0f);
                pathInstancePath.cubicTo(7.76142f, 0.0f, 10.0f, 2.23858f, 10.0f, 5.0f);
                pathInstancePath.cubicTo(10.0f, 7.76142f, 7.76142f, 10.0f, 5.0f, 10.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(6.50262f, 2.96705f);
                pathInstancePath.lineTo(7.03296f, 3.49738f);
                pathInstancePath.lineTo(5.53033f, 5.0f);
                pathInstancePath.lineTo(7.03291f, 6.50258f);
                pathInstancePath.lineTo(6.50258f, 7.03291f);
                pathInstancePath.lineTo(5.0f, 5.53033f);
                pathInstancePath.lineTo(3.49742f, 7.03291f);
                pathInstancePath.lineTo(2.96709f, 6.50258f);
                pathInstancePath.lineTo(4.46967f, 5.0f);
                pathInstancePath.lineTo(2.96705f, 3.49738f);
                pathInstancePath.lineTo(3.49738f, 2.96705f);
                pathInstancePath.lineTo(5.0f, 4.46967f);
                pathInstancePath.lineTo(6.50262f, 2.96705f);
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
