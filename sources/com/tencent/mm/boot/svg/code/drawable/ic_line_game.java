package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class ic_line_game extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
        }
        if (i16 != 2) {
            return 0;
        }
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
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(40.2463f, 7.24633f);
        pathInstancePath.cubicTo(37.9166f, 4.91657f, 34.0984f, 4.90099f, 31.7531f, 7.24633f);
        pathInstancePath.lineTo(7.24633f, 31.7531f);
        pathInstancePath.cubicTo(4.91657f, 34.0829f, 4.90099f, 37.901f, 7.24633f, 40.2463f);
        pathInstancePath.lineTo(31.7531f, 64.7531f);
        pathInstancePath.cubicTo(34.0829f, 67.0829f, 37.901f, 67.0984f, 40.2463f, 64.7531f);
        pathInstancePath.lineTo(64.7531f, 40.2463f);
        pathInstancePath.cubicTo(67.0829f, 37.9166f, 67.0984f, 34.0984f, 64.7531f, 31.7531f);
        pathInstancePath.lineTo(40.2463f, 7.24633f);
        pathInstancePath.close();
        pathInstancePath.moveTo(23.527f, 34.2001f);
        pathInstancePath.lineTo(9.89027f, 34.2001f);
        pathInstancePath.lineTo(34.1994f, 9.89103f);
        pathInstancePath.lineTo(34.1994f, 23.5278f);
        pathInstancePath.cubicTo(28.6811f, 24.3171f, 24.3163f, 28.6819f, 23.527f, 34.2001f);
        pathInstancePath.close();
        pathInstancePath.moveTo(37.7994f, 23.5278f);
        pathInstancePath.lineTo(37.7994f, 9.89099f);
        pathInstancePath.lineTo(62.1086f, 34.2001f);
        pathInstancePath.lineTo(48.4718f, 34.2001f);
        pathInstancePath.cubicTo(47.6825f, 28.6819f, 43.3176f, 24.3171f, 37.7994f, 23.5278f);
        pathInstancePath.close();
        pathInstancePath.moveTo(48.4718f, 37.8001f);
        pathInstancePath.lineTo(62.1079f, 37.8001f);
        pathInstancePath.lineTo(37.7994f, 62.1087f);
        pathInstancePath.lineTo(37.7994f, 48.4725f);
        pathInstancePath.cubicTo(43.3176f, 47.6832f, 47.6825f, 43.3184f, 48.4718f, 37.8001f);
        pathInstancePath.close();
        pathInstancePath.moveTo(34.1994f, 48.4725f);
        pathInstancePath.lineTo(34.1994f, 62.1086f);
        pathInstancePath.lineTo(9.89089f, 37.8001f);
        pathInstancePath.lineTo(23.527f, 37.8001f);
        pathInstancePath.cubicTo(24.3163f, 43.3184f, 28.6811f, 47.6832f, 34.1994f, 48.4725f);
        pathInstancePath.close();
        pathInstancePath.moveTo(44.9999f, 36.0f);
        pathInstancePath.cubicTo(44.9999f, 40.9706f, 40.9705f, 45.0f, 35.9999f, 45.0f);
        pathInstancePath.cubicTo(31.0294f, 45.0f, 26.9999f, 40.9706f, 26.9999f, 36.0f);
        pathInstancePath.cubicTo(26.9999f, 31.0294f, 31.0294f, 27.0f, 35.9999f, 27.0f);
        pathInstancePath.cubicTo(40.9705f, 27.0f, 44.9999f, 31.0294f, 44.9999f, 36.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
