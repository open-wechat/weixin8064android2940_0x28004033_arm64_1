package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_ringing extends c {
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
                pathInstancePath.moveTo(12.035257f, 6.0f);
                pathInstancePath.lineTo(15.675531f, 6.3497066f);
                pathInstancePath.cubicTo(15.778631f, 6.3596177f, 15.857142f, 6.4430184f, 15.857142f, 6.542625f);
                pathInstancePath.lineTo(15.857142f, 8.479497f);
                pathInstancePath.cubicTo(15.857142f, 8.571278f, 15.790805f, 8.648163f, 15.701707f, 8.668257f);
                pathInstancePath.lineTo(15.645417f, 8.673137f);
                pathInstancePath.lineTo(13.436975f, 8.460491f);
                pathInstancePath.lineTo(13.436975f, 16.061193f);
                pathInstancePath.lineTo(13.427873f, 16.06182f);
                pathInstancePath.cubicTo(13.325673f, 17.148512f, 12.375519f, 18.0f, 11.218488f, 18.0f);
                pathInstancePath.cubicTo(9.993251f, 18.0f, 9.0f, 17.045164f, 9.0f, 15.867313f);
                pathInstancePath.cubicTo(9.0f, 14.689464f, 9.993251f, 13.734628f, 11.218488f, 13.734628f);
                pathInstancePath.cubicTo(11.428403f, 13.734628f, 11.631509f, 13.762654f, 11.8239765f, 13.815028f);
                pathInstancePath.lineTo(11.823528f, 6.1936398f);
                pathInstancePath.cubicTo(11.823528f, 6.1018596f, 11.88987f, 6.024974f, 11.978968f, 6.00488f);
                pathInstancePath.lineTo(12.035257f, 6.0f);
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
