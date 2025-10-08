package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_email extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
        }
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
            pathInstancePath.moveTo(9.0f, 12.0f);
            pathInstancePath.lineTo(63.0f, 12.0f);
            pathInstancePath.cubicTo(64.65685f, 12.0f, 66.0f, 13.343145f, 66.0f, 15.0f);
            pathInstancePath.lineTo(66.0f, 57.0f);
            pathInstancePath.cubicTo(66.0f, 58.656853f, 64.65685f, 60.0f, 63.0f, 60.0f);
            pathInstancePath.lineTo(9.0f, 60.0f);
            pathInstancePath.cubicTo(7.343146f, 60.0f, 6.0f, 58.656853f, 6.0f, 57.0f);
            pathInstancePath.lineTo(6.0f, 15.0f);
            pathInstancePath.cubicTo(6.0f, 13.343145f, 7.343146f, 12.0f, 9.0f, 12.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(57.094437f, 17.743046f);
            pathInstancePath.lineTo(36.46852f, 34.24378f);
            pathInstancePath.cubicTo(36.194607f, 34.46291f, 35.805393f, 34.46291f, 35.53148f, 34.24378f);
            pathInstancePath.lineTo(14.905564f, 17.743046f);
            pathInstancePath.lineTo(12.094436f, 21.256954f);
            pathInstancePath.lineTo(32.720352f, 37.757687f);
            pathInstancePath.cubicTo(34.63775f, 39.291607f, 37.36225f, 39.291607f, 39.279648f, 37.757687f);
            pathInstancePath.lineTo(59.905563f, 21.256954f);
            pathInstancePath.lineTo(57.094437f, 17.743046f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
