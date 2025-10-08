package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_delete extends c {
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(20.320658f, 19.199991f);
        pathInstancePath.lineTo(22.757717f, 60.142605f);
        pathInstancePath.cubicTo(22.833185f, 61.410458f, 23.88338f, 62.4f, 25.153477f, 62.4f);
        pathInstancePath.lineTo(46.846523f, 62.4f);
        pathInstancePath.cubicTo(48.11662f, 62.4f, 49.166817f, 61.410458f, 49.242283f, 60.142605f);
        pathInstancePath.lineTo(51.679344f, 19.199991f);
        pathInstancePath.lineTo(20.320658f, 19.199991f);
        pathInstancePath.close();
        pathInstancePath.moveTo(55.285713f, 19.199991f);
        pathInstancePath.lineTo(52.835922f, 60.35651f);
        pathInstancePath.cubicTo(52.647255f, 63.526142f, 50.021767f, 66.0f, 46.846523f, 66.0f);
        pathInstancePath.lineTo(25.153477f, 66.0f);
        pathInstancePath.cubicTo(21.978235f, 66.0f, 19.352747f, 63.526142f, 19.164078f, 60.35651f);
        pathInstancePath.lineTo(16.714285f, 19.199991f);
        pathInstancePath.lineTo(10.5f, 19.199991f);
        pathInstancePath.lineTo(10.5f, 17.09999f);
        pathInstancePath.cubicTo(10.5f, 16.271564f, 11.171573f, 15.599991f, 12.0f, 15.599991f);
        pathInstancePath.lineTo(60.0f, 15.599991f);
        pathInstancePath.cubicTo(60.828426f, 15.599991f, 61.5f, 16.271564f, 61.5f, 17.09999f);
        pathInstancePath.lineTo(61.5f, 19.199991f);
        pathInstancePath.lineTo(55.285713f, 19.199991f);
        pathInstancePath.close();
        pathInstancePath.moveTo(42.0f, 9.000082f);
        pathInstancePath.cubicTo(42.828426f, 9.000082f, 43.5f, 9.671655f, 43.5f, 10.500082f);
        pathInstancePath.lineTo(43.5f, 12.600073f);
        pathInstancePath.lineTo(28.5f, 12.600073f);
        pathInstancePath.lineTo(28.5f, 10.500082f);
        pathInstancePath.cubicTo(28.5f, 9.671655f, 29.171574f, 9.000082f, 30.0f, 9.000082f);
        pathInstancePath.lineTo(42.0f, 9.000082f);
        pathInstancePath.close();
        pathInstancePath.moveTo(28.5f, 27.0f);
        pathInstancePath.lineTo(32.100037f, 27.0f);
        pathInstancePath.lineTo(33.600037f, 54.0f);
        pathInstancePath.lineTo(30.0f, 54.0f);
        pathInstancePath.lineTo(28.5f, 27.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(39.899963f, 27.0f);
        pathInstancePath.lineTo(43.5f, 27.0f);
        pathInstancePath.lineTo(42.0f, 54.0f);
        pathInstancePath.lineTo(38.399963f, 54.0f);
        pathInstancePath.lineTo(39.899963f, 27.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
