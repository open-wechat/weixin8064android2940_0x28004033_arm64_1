package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class chat_room_rule_reject_light extends c {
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
                paintInstancePaint3.setColor(637534208);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(6.0f, 11.0f);
                pathInstancePath.cubicTo(3.23858f, 11.0f, 1.0f, 8.76142f, 1.0f, 6.0f);
                pathInstancePath.cubicTo(1.0f, 3.23858f, 3.23858f, 1.0f, 6.0f, 1.0f);
                pathInstancePath.cubicTo(8.76142f, 1.0f, 11.0f, 3.23858f, 11.0f, 6.0f);
                pathInstancePath.cubicTo(11.0f, 8.76142f, 8.76142f, 11.0f, 6.0f, 11.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(7.50262f, 3.96705f);
                pathInstancePath.lineTo(8.03296f, 4.49738f);
                pathInstancePath.lineTo(6.53033f, 6.0f);
                pathInstancePath.lineTo(8.03291f, 7.50258f);
                pathInstancePath.lineTo(7.50258f, 8.03291f);
                pathInstancePath.lineTo(6.0f, 6.53033f);
                pathInstancePath.lineTo(4.49742f, 8.03291f);
                pathInstancePath.lineTo(3.96709f, 7.50258f);
                pathInstancePath.lineTo(5.46967f, 6.0f);
                pathInstancePath.lineTo(3.96705f, 4.49738f);
                pathInstancePath.lineTo(4.49738f, 3.96705f);
                pathInstancePath.lineTo(6.0f, 5.46967f);
                pathInstancePath.lineTo(7.50262f, 3.96705f);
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
