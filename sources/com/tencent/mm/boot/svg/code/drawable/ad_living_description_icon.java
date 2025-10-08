package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class ad_living_description_icon extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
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
                paintInstancePaint3.setColor(-40634);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(36.0f, 71.0f);
                pathInstancePath.cubicTo(55.33f, 71.0f, 71.0f, 55.33f, 71.0f, 36.0f);
                pathInstancePath.cubicTo(71.0f, 16.67f, 55.33f, 1.0f, 36.0f, 1.0f);
                pathInstancePath.cubicTo(16.67f, 1.0f, 1.0f, 16.67f, 1.0f, 36.0f);
                pathInstancePath.cubicTo(1.0f, 55.33f, 16.67f, 71.0f, 36.0f, 71.0f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-1);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(21.4166f, 27.4931f);
                pathInstancePath2.lineTo(27.493f, 27.4931f);
                pathInstancePath2.lineTo(27.493f, 44.507f);
                pathInstancePath2.lineTo(21.4166f, 44.507f);
                pathInstancePath2.cubicTo(20.0743f, 44.507f, 18.9861f, 43.4188f, 18.9861f, 42.0764f);
                pathInstancePath2.lineTo(18.9861f, 29.9237f);
                pathInstancePath2.cubicTo(18.9861f, 28.5813f, 20.0743f, 27.4931f, 21.4166f, 27.4931f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(29.9236f, 27.4931f);
                pathInstancePath2.lineTo(47.6657f, 19.731f);
                pathInstancePath2.cubicTo(48.2806f, 19.462f, 48.9971f, 19.7424f, 49.2661f, 20.3572f);
                pathInstancePath2.cubicTo(49.3333f, 20.5108f, 49.368f, 20.6767f, 49.368f, 20.8444f);
                pathInstancePath2.lineTo(49.368f, 51.1557f);
                pathInstancePath2.cubicTo(49.368f, 51.827f, 48.824f, 52.371f, 48.1528f, 52.371f);
                pathInstancePath2.cubicTo(47.9851f, 52.371f, 47.8193f, 52.3363f, 47.6657f, 52.2691f);
                pathInstancePath2.lineTo(29.9236f, 44.507f);
                pathInstancePath2.lineTo(29.9236f, 27.4931f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
