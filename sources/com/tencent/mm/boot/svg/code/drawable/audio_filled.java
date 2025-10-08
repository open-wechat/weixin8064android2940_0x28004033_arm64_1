package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class audio_filled extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
        pathInstancePath.moveTo(14.5f, 7.02649f);
        pathInstancePath.cubicTo(15.272f, 7.02649f, 15.8979f, 6.40063f, 15.8979f, 5.6286f);
        pathInstancePath.cubicTo(15.8979f, 4.85657f, 15.272f, 4.23071f, 14.5f, 4.23071f);
        pathInstancePath.cubicTo(13.728f, 4.23071f, 13.1021f, 4.85657f, 13.1021f, 5.6286f);
        pathInstancePath.cubicTo(13.1021f, 6.40063f, 13.728f, 7.02649f, 14.5f, 7.02649f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(3.5f, 9.30316f);
        pathInstancePath2.cubicTo(3.5f, 8.69564f, 3.99249f, 8.20316f, 4.6f, 8.20316f);
        pathInstancePath2.cubicTo(5.20751f, 8.20316f, 5.7f, 8.69564f, 5.7f, 9.30316f);
        pathInstancePath2.lineTo(5.7f, 13.1032f);
        pathInstancePath2.cubicTo(5.7f, 13.7107f, 5.20751f, 14.2032f, 4.6f, 14.2032f);
        pathInstancePath2.cubicTo(3.99249f, 14.2032f, 3.5f, 13.7107f, 3.5f, 13.1032f);
        pathInstancePath2.lineTo(3.5f, 9.30316f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(8.4389f, 10.6094f);
        pathInstancePath3.cubicTo(8.4389f, 10.0019f, 8.93139f, 9.50937f, 9.5389f, 9.50937f);
        pathInstancePath3.cubicTo(10.1464f, 9.50937f, 10.6389f, 10.0019f, 10.6389f, 10.6094f);
        pathInstancePath3.lineTo(10.6389f, 19.5345f);
        pathInstancePath3.cubicTo(10.6389f, 20.142f, 10.1464f, 20.6345f, 9.5389f, 20.6345f);
        pathInstancePath3.cubicTo(8.93139f, 20.6345f, 8.4389f, 20.142f, 8.4389f, 19.5345f);
        pathInstancePath3.lineTo(8.4389f, 10.6094f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-16777216);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(13.3778f, 9.30316f);
        pathInstancePath4.cubicTo(13.3778f, 8.69564f, 13.8703f, 8.20316f, 14.4778f, 8.20316f);
        pathInstancePath4.cubicTo(15.0853f, 8.20316f, 15.5778f, 8.69564f, 15.5778f, 9.30316f);
        pathInstancePath4.lineTo(15.5778f, 15.7496f);
        pathInstancePath4.cubicTo(15.5778f, 16.3571f, 15.0853f, 16.8496f, 14.4778f, 16.8496f);
        pathInstancePath4.cubicTo(13.8703f, 16.8496f, 13.3778f, 16.3571f, 13.3778f, 15.7496f);
        pathInstancePath4.lineTo(13.3778f, 9.30316f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint7.setColor(-16777216);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(18.3167f, 10.5737f);
        pathInstancePath5.cubicTo(18.3167f, 9.96621f, 18.8092f, 9.47372f, 19.4167f, 9.47372f);
        pathInstancePath5.cubicTo(20.0242f, 9.47372f, 20.5167f, 9.96621f, 20.5167f, 10.5737f);
        pathInstancePath5.lineTo(20.5167f, 13.1032f);
        pathInstancePath5.cubicTo(20.5167f, 13.7107f, 20.0242f, 14.2032f, 19.4167f, 14.2032f);
        pathInstancePath5.cubicTo(18.8092f, 14.2032f, 18.3167f, 13.7107f, 18.3167f, 13.1032f);
        pathInstancePath5.lineTo(18.3167f, 10.5737f);
        pathInstancePath5.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 1);
        canvas.drawPath(pathInstancePath5, paintInstancePaint7);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
