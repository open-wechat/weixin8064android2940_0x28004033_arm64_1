package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_delete_icon extends c {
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
            pathInstancePath.moveTo(36.0f, 6.0f);
            pathInstancePath.cubicTo(52.570312f, 6.0f, 66.0f, 19.429688f, 66.0f, 36.0f);
            pathInstancePath.cubicTo(66.0f, 52.570312f, 52.570312f, 66.0f, 36.0f, 66.0f);
            pathInstancePath.cubicTo(19.429688f, 66.0f, 6.0f, 52.570312f, 6.0f, 36.0f);
            pathInstancePath.cubicTo(6.0f, 19.429688f, 19.429688f, 6.0f, 36.0f, 6.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(36.0f, 9.601562f);
            pathInstancePath.cubicTo(21.417969f, 9.601562f, 9.601562f, 21.417969f, 9.601562f, 36.0f);
            pathInstancePath.cubicTo(9.601562f, 50.58203f, 21.417969f, 62.398438f, 36.0f, 62.398438f);
            pathInstancePath.cubicTo(50.58203f, 62.398438f, 62.398438f, 50.58203f, 62.398438f, 36.0f);
            pathInstancePath.cubicTo(62.398438f, 21.417969f, 50.58203f, 9.601562f, 36.0f, 9.601562f);
            pathInstancePath.close();
            pathInstancePath.moveTo(51.0f, 34.19922f);
            pathInstancePath.lineTo(51.0f, 37.80078f);
            pathInstancePath.lineTo(21.0f, 37.80078f);
            pathInstancePath.lineTo(21.0f, 34.19922f);
            pathInstancePath.close();
            pathInstancePath.moveTo(51.0f, 34.19922f);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
