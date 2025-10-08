package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class arrow_down_line extends c {
    private final int width = 20;
    private final int height = 20;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 20;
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
                paintInstancePaint3.setColor(-2130706433);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(9.70538f, 4.46127f);
                pathInstancePath.cubicTo(9.8681f, 4.29855f, 10.1319f, 4.29855f, 10.2946f, 4.46127f);
                pathInstancePath.lineTo(10.8839f, 5.05053f);
                pathInstancePath.lineTo(13.5355f, 7.70218f);
                pathInstancePath.lineTo(12.6517f, 8.58606f);
                pathInstancePath.lineTo(10.625f, 6.55941f);
                pathInstancePath.lineTo(10.625f, 9.97078f);
                pathInstancePath.lineTo(10.6251f, 9.97078f);
                pathInstancePath.lineTo(10.6251f, 15.8334f);
                pathInstancePath.lineTo(9.37506f, 15.8334f);
                pathInstancePath.lineTo(9.37506f, 10.8333f);
                pathInstancePath.lineTo(9.37501f, 10.8333f);
                pathInstancePath.lineTo(9.37501f, 6.55941f);
                pathInstancePath.lineTo(7.34836f, 8.58606f);
                pathInstancePath.lineTo(6.46448f, 7.70218f);
                pathInstancePath.lineTo(9.11613f, 5.05053f);
                pathInstancePath.lineTo(9.70538f, 4.46127f);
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
