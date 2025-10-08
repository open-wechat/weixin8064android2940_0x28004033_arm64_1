package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class bullet_screen_filled extends c {
    private final int width = 72;
    private final int height = 73;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 72;
        }
        if (i16 == 1) {
            return 73;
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
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(37.1089f, 9.02557f);
        pathInstancePath.lineTo(42.1354f, 18.1648f);
        pathInstancePath.lineTo(45.1868f, 18.1648f);
        pathInstancePath.lineTo(50.2134f, 9.02557f);
        pathInstancePath.lineTo(55.4707f, 11.9171f);
        pathInstancePath.lineTo(52.0345f, 18.1648f);
        pathInstancePath.lineTo(54.3694f, 18.1648f);
        pathInstancePath.cubicTo(56.7904f, 18.1648f, 58.7531f, 20.1274f, 58.7531f, 22.5485f);
        pathInstancePath.lineTo(58.7531f, 38.599f);
        pathInstancePath.cubicTo(58.7531f, 41.0201f, 56.7904f, 42.9827f, 54.3694f, 42.9827f);
        pathInstancePath.lineTo(46.6641f, 42.9827f);
        pathInstancePath.lineTo(46.6641f, 46.3917f);
        pathInstancePath.lineTo(55.2414f, 46.3917f);
        pathInstancePath.lineTo(50.2068f, 52.3917f);
        pathInstancePath.lineTo(46.6641f, 52.3917f);
        pathInstancePath.lineTo(46.6641f, 60.1423f);
        pathInstancePath.lineTo(40.6641f, 60.1445f);
        pathInstancePath.lineTo(40.6641f, 52.3917f);
        pathInstancePath.lineTo(28.8691f, 52.3917f);
        pathInstancePath.lineTo(28.8691f, 46.3917f);
        pathInstancePath.lineTo(40.6641f, 46.3917f);
        pathInstancePath.lineTo(40.6641f, 42.9827f);
        pathInstancePath.lineTo(32.9423f, 42.9827f);
        pathInstancePath.cubicTo(30.5212f, 42.9827f, 28.5586f, 41.0201f, 28.5586f, 38.599f);
        pathInstancePath.lineTo(28.5586f, 22.5484f);
        pathInstancePath.cubicTo(28.5586f, 20.1274f, 30.5212f, 18.1648f, 32.9423f, 18.1648f);
        pathInstancePath.lineTo(35.2878f, 18.1648f);
        pathInstancePath.lineTo(31.8516f, 11.9171f);
        pathInstancePath.lineTo(37.1089f, 9.02557f);
        pathInstancePath.close();
        pathInstancePath.moveTo(11.3981f, 19.9751f);
        pathInstancePath.lineTo(11.3981f, 13.9751f);
        pathInstancePath.lineTo(20.5204f, 13.9751f);
        pathInstancePath.cubicTo(23.709f, 13.9751f, 26.2853f, 16.5606f, 26.2853f, 19.7424f);
        pathInstancePath.lineTo(26.2853f, 26.1893f);
        pathInstancePath.cubicTo(26.2853f, 29.3745f, 23.7032f, 31.9566f, 20.518f, 31.9566f);
        pathInstancePath.lineTo(16.0078f, 31.9566f);
        pathInstancePath.lineTo(16.0078f, 36.9828f);
        pathInstancePath.lineTo(20.518f, 36.9828f);
        pathInstancePath.cubicTo(23.7032f, 36.9828f, 26.2853f, 39.5649f, 26.2853f, 42.7501f);
        pathInstancePath.lineTo(26.2853f, 49.1545f);
        pathInstancePath.cubicTo(26.2853f, 55.3965f, 21.2252f, 60.4566f, 14.9833f, 60.4566f);
        pathInstancePath.lineTo(11.3981f, 60.4566f);
        pathInstancePath.lineTo(11.3981f, 54.4566f);
        pathInstancePath.lineTo(14.9833f, 54.4566f);
        pathInstancePath.cubicTo(17.9115f, 54.4566f, 20.2853f, 52.0828f, 20.2853f, 49.1545f);
        pathInstancePath.lineTo(20.2853f, 42.9828f);
        pathInstancePath.lineTo(15.7752f, 42.9828f);
        pathInstancePath.cubicTo(12.5899f, 42.9828f, 10.0078f, 40.4006f, 10.0078f, 37.2154f);
        pathInstancePath.lineTo(10.0078f, 31.724f);
        pathInstancePath.cubicTo(10.0078f, 28.5388f, 12.5899f, 25.9566f, 15.7752f, 25.9566f);
        pathInstancePath.lineTo(20.2853f, 25.9566f);
        pathInstancePath.lineTo(20.2853f, 19.9751f);
        pathInstancePath.lineTo(11.3981f, 19.9751f);
        pathInstancePath.close();
        pathInstancePath.moveTo(46.6641f, 36.9827f);
        pathInstancePath.lineTo(52.7531f, 36.9827f);
        pathInstancePath.lineTo(52.7531f, 33.5737f);
        pathInstancePath.lineTo(46.6641f, 33.5737f);
        pathInstancePath.lineTo(46.6641f, 36.9827f);
        pathInstancePath.close();
        pathInstancePath.moveTo(40.6641f, 33.5737f);
        pathInstancePath.lineTo(40.6641f, 36.9827f);
        pathInstancePath.lineTo(34.5586f, 36.9827f);
        pathInstancePath.lineTo(34.5586f, 33.5737f);
        pathInstancePath.lineTo(40.6641f, 33.5737f);
        pathInstancePath.close();
        pathInstancePath.moveTo(46.6641f, 27.5737f);
        pathInstancePath.lineTo(52.7531f, 27.5737f);
        pathInstancePath.lineTo(52.7531f, 24.1648f);
        pathInstancePath.lineTo(46.6641f, 24.1648f);
        pathInstancePath.lineTo(46.6641f, 27.5737f);
        pathInstancePath.close();
        pathInstancePath.moveTo(40.6641f, 24.1648f);
        pathInstancePath.lineTo(40.6641f, 27.5737f);
        pathInstancePath.lineTo(34.5586f, 27.5737f);
        pathInstancePath.lineTo(34.5586f, 24.1648f);
        pathInstancePath.lineTo(40.6641f, 24.1648f);
        pathInstancePath.close();
        pathInstancePath.moveTo(66.2467f, 41.2121f);
        pathInstancePath.cubicTo(65.6121f, 40.6796f, 64.666f, 40.7624f, 64.1335f, 41.397f);
        pathInstancePath.lineTo(50.5277f, 57.6116f);
        pathInstancePath.cubicTo(50.3802f, 57.7875f, 50.3054f, 58.0132f, 50.3187f, 58.2424f);
        pathInstancePath.lineTo(50.5597f, 62.389f);
        pathInstancePath.cubicTo(50.5897f, 62.9058f, 51.0486f, 63.2908f, 51.5628f, 63.2307f);
        pathInstancePath.lineTo(55.6882f, 62.7479f);
        pathInstancePath.cubicTo(55.9163f, 62.7213f, 56.1255f, 62.6084f, 56.2731f, 62.4325f);
        pathInstancePath.lineTo(69.8788f, 46.2179f);
        pathInstancePath.cubicTo(70.4113f, 45.5833f, 70.3285f, 44.6371f, 69.6939f, 44.1046f);
        pathInstancePath.lineTo(66.2467f, 41.2121f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
