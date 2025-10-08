package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_note_todo extends c {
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
                pathInstancePath.moveTo(17.470392f, 4.0f);
                pathInstancePath.lineTo(16.556477f, 5.133333f);
                pathInstancePath.lineTo(5.144302f, 5.133333f);
                pathInstancePath.lineTo(5.144302f, 18.866667f);
                pathInstancePath.lineTo(18.903f, 18.90515f);
                pathInstancePath.lineTo(18.903f, 11.298965f);
                pathInstancePath.lineTo(20.047302f, 9.890863f);
                pathInstancePath.lineTo(20.047302f, 19.094038f);
                pathInstancePath.cubicTo(20.047302f, 19.61564f, 19.620367f, 20.038483f, 19.093718f, 20.038483f);
                pathInstancePath.lineTo(4.9535847f, 20.0f);
                pathInstancePath.cubicTo(4.4269342f, 20.0f, 4.0f, 19.577158f, 4.0f, 19.055555f);
                pathInstancePath.lineTo(4.0f, 4.9444447f);
                pathInstancePath.cubicTo(4.0f, 4.422842f, 4.4269342f, 4.0f, 4.9535847f, 4.0f);
                pathInstancePath.lineTo(17.470392f, 4.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(19.67767f, 4.0f);
                pathInstancePath.lineTo(20.738329f, 5.0606604f);
                pathInstancePath.lineTo(12.064214f, 15.585379f);
                pathInstancePath.cubicTo(12.043838f, 15.610102f, 12.022285f, 15.633832f, 11.999631f, 15.656486f);
                pathInstancePath.cubicTo(11.609107f, 16.04701f, 10.975942f, 16.04701f, 10.585418f, 15.656486f);
                pathInstancePath.lineTo(10.585418f, 15.656486f);
                pathInstancePath.lineTo(7.0f, 12.071068f);
                pathInstancePath.lineTo(8.06066f, 11.010407f);
                pathInstancePath.lineTo(11.363961f, 14.313708f);
                pathInstancePath.lineTo(19.67767f, 4.0f);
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
