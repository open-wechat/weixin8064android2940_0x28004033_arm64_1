package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_room_not_entrance extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 16;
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
                paintInstancePaint3.setColor(855638016);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(8.6665f, 2.6665f);
                pathInstancePath.lineTo(7.33317f, 2.6665f);
                pathInstancePath.lineTo(7.33317f, 7.33317f);
                pathInstancePath.lineTo(2.66649f, 7.33317f);
                pathInstancePath.lineTo(2.66649f, 8.6665f);
                pathInstancePath.lineTo(7.33317f, 8.6665f);
                pathInstancePath.lineTo(7.33317f, 13.3332f);
                pathInstancePath.lineTo(8.6665f, 13.3332f);
                pathInstancePath.lineTo(8.6665f, 8.6665f);
                pathInstancePath.lineTo(13.3332f, 8.6665f);
                pathInstancePath.lineTo(13.3332f, 7.33317f);
                pathInstancePath.lineTo(8.6665f, 7.33317f);
                pathInstancePath.lineTo(8.6665f, 2.6665f);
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
