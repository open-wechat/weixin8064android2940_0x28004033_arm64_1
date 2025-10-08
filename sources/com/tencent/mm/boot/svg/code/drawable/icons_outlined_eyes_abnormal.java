package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_eyes_abnormal extends c {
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
                paintInstancePaint3.setColor(-855638017);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(33.1319f, 53.2802f);
                pathInstancePath.cubicTo(22.1821f, 52.3086f, 12.4687f, 45.8096f, 7.05176f, 36.0068f);
                pathInstancePath.cubicTo(12.9367f, 25.3572f, 23.8924f, 18.6068f, 35.9954f, 18.6068f);
                pathInstancePath.cubicTo(48.0809f, 18.6068f, 59.0226f, 25.3378f, 64.9136f, 35.9609f);
                pathInstancePath.cubicTo(65.8863f, 36.7648f, 66.7798f, 37.6612f, 67.5805f, 38.6367f);
                pathInstancePath.cubicTo(68.0839f, 37.7812f, 68.5557f, 36.9037f, 68.9941f, 36.0059f);
                pathInstancePath.cubicTo(62.9103f, 23.5487f, 50.4175f, 15.0059f, 35.9941f, 15.0059f);
                pathInstancePath.cubicTo(21.5708f, 15.0059f, 9.07795f, 23.5487f, 2.99414f, 36.0059f);
                pathInstancePath.cubicTo(8.78485f, 47.8628f, 20.3819f, 56.1736f, 33.9234f, 56.9469f);
                pathInstancePath.cubicTo(33.5468f, 55.7694f, 33.279f, 54.5432f, 33.1319f, 53.2802f);
                pathInstancePath.close();
                pathInstancePath.moveTo(47.3691f, 32.1821f);
                pathInstancePath.cubicTo(45.7726f, 27.4295f, 41.2817f, 24.0059f, 35.9912f, 24.0059f);
                pathInstancePath.cubicTo(29.3638f, 24.0059f, 23.9912f, 29.3784f, 23.9912f, 36.0059f);
                pathInstancePath.cubicTo(23.9912f, 41.7003f, 27.9576f, 46.4684f, 33.2784f, 47.6979f);
                pathInstancePath.cubicTo(33.4833f, 46.4967f, 33.7981f, 45.3329f, 34.212f, 44.2173f);
                pathInstancePath.cubicTo(30.4291f, 43.3997f, 27.5947f, 40.0343f, 27.5947f, 36.0068f);
                pathInstancePath.cubicTo(27.5947f, 31.3676f, 31.3555f, 27.6068f, 35.9947f, 27.6068f);
                pathInstancePath.cubicTo(39.7411f, 27.6068f, 42.9146f, 30.0593f, 43.9974f, 33.4464f);
                pathInstancePath.cubicTo(45.0701f, 32.9258f, 46.1977f, 32.5007f, 47.3691f, 32.1821f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-372399);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(52.5f, 62.4f);
                pathInstancePath2.cubicTo(46.204f, 62.4f, 41.1f, 57.296f, 41.1f, 51.0f);
                pathInstancePath2.cubicTo(41.1f, 44.704f, 46.204f, 39.6f, 52.5f, 39.6f);
                pathInstancePath2.cubicTo(58.796f, 39.6f, 63.9f, 44.704f, 63.9f, 51.0f);
                pathInstancePath2.cubicTo(63.9f, 57.296f, 58.796f, 62.4f, 52.5f, 62.4f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(52.5f, 66.0f);
                pathInstancePath2.cubicTo(44.2157f, 66.0f, 37.5f, 59.2843f, 37.5f, 51.0f);
                pathInstancePath2.cubicTo(37.5f, 42.7157f, 44.2157f, 36.0f, 52.5f, 36.0f);
                pathInstancePath2.cubicTo(60.7843f, 36.0f, 67.5f, 42.7157f, 67.5f, 51.0f);
                pathInstancePath2.cubicTo(67.5f, 59.2843f, 60.7843f, 66.0f, 52.5f, 66.0f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(50.6953f, 42.0f);
                pathInstancePath2.lineTo(54.2953f, 42.0f);
                pathInstancePath2.lineTo(54.0887f, 52.5f);
                pathInstancePath2.lineTo(50.9019f, 52.5f);
                pathInstancePath2.lineTo(50.6953f, 42.0f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(54.7471f, 56.5499f);
                pathInstancePath2.cubicTo(54.7471f, 57.7926f, 53.7397f, 58.7999f, 52.4971f, 58.7999f);
                pathInstancePath2.cubicTo(51.2544f, 58.7999f, 50.2471f, 57.7926f, 50.2471f, 56.5499f);
                pathInstancePath2.cubicTo(50.2471f, 55.3073f, 51.2544f, 54.2999f, 52.4971f, 54.2999f);
                pathInstancePath2.cubicTo(53.7397f, 54.2999f, 54.7471f, 55.3073f, 54.7471f, 56.5499f);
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
