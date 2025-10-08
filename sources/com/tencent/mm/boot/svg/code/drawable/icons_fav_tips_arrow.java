package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_fav_tips_arrow extends c {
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(40.046875f, 16.890625f);
            pathInstancePath.lineTo(57.546875f, 34.390625f);
            pathInstancePath.cubicTo(57.945312f, 34.789062f, 58.164062f, 35.30078f, 58.19922f, 35.82422f);
            pathInstancePath.lineTo(58.19922f, 36.152344f);
            pathInstancePath.cubicTo(58.164062f, 36.67578f, 57.945312f, 37.1875f, 57.546875f, 37.585938f);
            pathInstancePath.lineTo(40.046875f, 55.085938f);
            pathInstancePath.lineTo(37.5f, 52.54297f);
            pathInstancePath.lineTo(54.05078f, 35.98828f);
            pathInstancePath.lineTo(37.5f, 19.4375f);
            pathInstancePath.close();
            pathInstancePath.moveTo(38.25f, 34.19922f);
            pathInstancePath.lineTo(38.25f, 37.80078f);
            pathInstancePath.lineTo(13.5f, 37.80078f);
            pathInstancePath.lineTo(13.5f, 34.19922f);
            pathInstancePath.close();
            pathInstancePath.moveTo(38.25f, 34.19922f);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
