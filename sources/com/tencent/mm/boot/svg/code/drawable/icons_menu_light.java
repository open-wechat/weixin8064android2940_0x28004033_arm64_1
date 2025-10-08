package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_menu_light extends c {
    private final int width = 31;
    private final int height = 30;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 31;
        }
        if (i16 == 1) {
            return 30;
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
            paintInstancePaint3.setColor(-855638017);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(19.25f, 3.50003f);
            pathInstancePath.cubicTo(19.25f, 3.28869f, 19.1171f, 3.10018f, 18.9181f, 3.02913f);
            pathInstancePath.cubicTo(18.7191f, 2.95808f, 18.4969f, 3.01984f, 18.363f, 3.18341f);
            pathInstancePath.lineTo(7.11303f, 16.9334f);
            pathInstancePath.cubicTo(6.99069f, 17.0829f, 6.96544f, 17.2896f, 7.04817f, 17.4641f);
            pathInstancePath.cubicTo(7.1309f, 17.6387f, 7.30681f, 17.75f, 7.50001f, 17.75f);
            pathInstancePath.lineTo(12.0f, 17.75f);
            pathInstancePath.lineTo(12.0f, 26.0f);
            pathInstancePath.cubicTo(12.0f, 26.2114f, 12.1329f, 26.3999f, 12.3319f, 26.4709f);
            pathInstancePath.cubicTo(12.5309f, 26.542f, 12.7532f, 26.4802f, 12.887f, 26.3166f);
            pathInstancePath.lineTo(24.137f, 12.5666f);
            pathInstancePath.cubicTo(24.2593f, 12.4171f, 24.2846f, 12.2105f, 24.2018f, 12.0359f);
            pathInstancePath.cubicTo(24.1191f, 11.8613f, 23.9432f, 11.75f, 23.75f, 11.75f);
            pathInstancePath.lineTo(19.25f, 11.75f);
            pathInstancePath.lineTo(19.25f, 3.50003f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
