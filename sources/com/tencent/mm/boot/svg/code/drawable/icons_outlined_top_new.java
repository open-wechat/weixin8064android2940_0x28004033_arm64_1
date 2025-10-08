package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_top_new extends c {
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
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(31.463224f, 20.921848f);
                pathInstancePath.lineTo(15.078757f, 37.81709f);
                pathInstancePath.cubicTo(14.047418f, 38.88058f, 13.470644f, 40.30383f, 13.470644f, 41.78527f);
                pathInstancePath.lineTo(13.487794f, 42.230724f);
                pathInstancePath.cubicTo(13.715041f, 45.170555f, 16.172527f, 47.48527f, 19.170645f, 47.48527f);
                pathInstancePath.lineTo(23.7f, 47.484f);
                pathInstancePath.lineTo(23.7f, 59.805664f);
                pathInstancePath.cubicTo(23.7f, 62.45663f, 25.849033f, 64.60566f, 28.5f, 64.60566f);
                pathInstancePath.lineTo(43.5f, 64.60566f);
                pathInstancePath.lineTo(43.936897f, 64.586044f);
                pathInstancePath.cubicTo(46.383114f, 64.36533f, 48.3f, 62.309353f, 48.3f, 59.805664f);
                pathInstancePath.lineTo(48.3f, 47.484f);
                pathInstancePath.lineTo(52.823856f, 47.48527f);
                pathInstancePath.cubicTo(54.30667f, 47.48527f, 55.731125f, 46.907433f, 56.794884f, 45.874397f);
                pathInstancePath.cubicTo(59.05324f, 43.68126f, 59.106117f, 40.072605f, 56.91298f, 37.814243f);
                pathInstancePath.lineTo(40.37172f, 20.785122f);
                pathInstancePath.cubicTo(37.87395f, 18.362865f, 33.885483f, 18.42408f, 31.463224f, 20.921848f);
                pathInstancePath.close();
                pathInstancePath.moveTo(35.985f, 25.737f);
                pathInstancePath.lineTo(50.694f, 40.884f);
                pathInstancePath.lineTo(41.7f, 40.885273f);
                pathInstancePath.lineTo(41.7f, 58.005f);
                pathInstancePath.lineTo(30.3f, 58.005f);
                pathInstancePath.lineTo(30.3f, 40.885273f);
                pathInstancePath.lineTo(21.297f, 40.884f);
                pathInstancePath.lineTo(35.985f, 25.737f);
                pathInstancePath.close();
                pathInstancePath.moveTo(60.0f, 9.0f);
                pathInstancePath.lineTo(60.0f, 15.6f);
                pathInstancePath.lineTo(12.0f, 15.6f);
                pathInstancePath.lineTo(12.0f, 9.0f);
                pathInstancePath.lineTo(60.0f, 9.0f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
