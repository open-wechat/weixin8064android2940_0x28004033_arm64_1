package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class new_voice2search_cancel extends c {
    private final int width = 27;
    private final int height = 27;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 27;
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
                paintInstancePaint3.setColor(-1);
                paintInstancePaint3.setColor(-1);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(13.65f, 14.9396f);
                pathInstancePath.lineTo(8.10712f, 21.7832f);
                pathInstancePath.lineTo(6.51625f, 20.4946f);
                pathInstancePath.lineTo(12.0589f, 13.6514f);
                pathInstancePath.lineTo(5.21355f, 8.10916f);
                pathInstancePath.lineTo(6.50176f, 6.51805f);
                pathInstancePath.lineTo(13.3474f, 12.0605f);
                pathInstancePath.lineTo(18.8934f, 5.2131f);
                pathInstancePath.lineTo(20.4843f, 6.50161f);
                pathInstancePath.lineTo(14.9385f, 13.3487f);
                pathInstancePath.lineTo(21.7868f, 18.8933f);
                pathInstancePath.lineTo(20.4986f, 20.4844f);
                pathInstancePath.lineTo(13.65f, 14.9396f);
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
