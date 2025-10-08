package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class note_filled_voice extends c {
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
                pathInstancePath.moveTo(12.0f, 22.0f);
                pathInstancePath.cubicTo(6.4771523f, 22.0f, 2.0f, 17.522848f, 2.0f, 12.0f);
                pathInstancePath.cubicTo(2.0f, 6.4771523f, 6.4771523f, 2.0f, 12.0f, 2.0f);
                pathInstancePath.cubicTo(17.522848f, 2.0f, 22.0f, 6.4771523f, 22.0f, 12.0f);
                pathInstancePath.cubicTo(22.0f, 17.522848f, 17.522848f, 22.0f, 12.0f, 22.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.308326f, 16.808327f);
                pathInstancePath.lineTo(13.156855f, 17.656855f);
                pathInstancePath.cubicTo(14.604569f, 16.209139f, 15.5f, 14.209139f, 15.5f, 12.0f);
                pathInstancePath.cubicTo(15.5f, 9.790861f, 14.604569f, 7.790861f, 13.156855f, 6.343146f);
                pathInstancePath.lineTo(12.308326f, 7.1916738f);
                pathInstancePath.cubicTo(13.576121f, 8.45947f, 14.3f, 10.17091f, 14.3f, 12.0f);
                pathInstancePath.cubicTo(14.3f, 13.82909f, 13.576121f, 15.54053f, 12.308326f, 16.808327f);
                pathInstancePath.close();
                pathInstancePath.moveTo(10.328427f, 14.828427f);
                pathInstancePath.lineTo(11.176955f, 15.676955f);
                pathInstancePath.cubicTo(12.11797f, 14.73594f, 12.7f, 13.435941f, 12.7f, 12.0f);
                pathInstancePath.cubicTo(12.7f, 10.564059f, 12.11797f, 9.26406f, 11.176955f, 8.323045f);
                pathInstancePath.lineTo(10.328427f, 9.171573f);
                pathInstancePath.cubicTo(11.07451f, 9.917656f, 11.5f, 10.923627f, 11.5f, 12.0f);
                pathInstancePath.cubicTo(11.5f, 13.076373f, 11.07451f, 14.082344f, 10.328427f, 14.828427f);
                pathInstancePath.close();
                pathInstancePath.moveTo(9.197056f, 13.697057f);
                pathInstancePath.cubicTo(9.631371f, 13.262742f, 9.9f, 12.662742f, 9.9f, 12.0f);
                pathInstancePath.cubicTo(9.9f, 11.337258f, 9.631371f, 10.737258f, 9.197056f, 10.302943f);
                pathInstancePath.lineTo(7.5f, 12.0f);
                pathInstancePath.lineTo(9.197056f, 13.697057f);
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
