package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class backup_avatar_chatroom extends c {
    private final int width = 40;
    private final int height = 40;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 40;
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
        paintInstancePaint3.setColor(-16268960);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 4.0f);
        pathInstancePath.cubicTo(0.0f, 1.7908609f, 1.7908609f, 0.0f, 4.0f, 0.0f);
        pathInstancePath.lineTo(36.0f, 0.0f);
        pathInstancePath.cubicTo(38.20914f, 0.0f, 40.0f, 1.7908609f, 40.0f, 4.0f);
        pathInstancePath.lineTo(40.0f, 36.0f);
        pathInstancePath.cubicTo(40.0f, 38.20914f, 38.20914f, 40.0f, 36.0f, 40.0f);
        pathInstancePath.lineTo(4.0f, 40.0f);
        pathInstancePath.cubicTo(1.7908609f, 40.0f, 0.0f, 38.20914f, 0.0f, 36.0f);
        pathInstancePath.lineTo(0.0f, 4.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(12.6666f, 15.6124f);
        pathInstancePath2.cubicTo(12.6666f, 17.1327f, 13.4617f, 19.3044f, 14.4425f, 20.4669f);
        pathInstancePath2.lineTo(14.9245f, 21.0382f);
        pathInstancePath2.cubicTo(15.7149f, 21.975f, 15.4604f, 23.1581f, 14.3659f, 23.6922f);
        pathInstancePath2.lineTo(6.81872f, 27.3751f);
        pathInstancePath2.cubicTo(5.99745f, 27.7759f, 5.33325f, 28.8405f, 5.33325f, 29.754f);
        pathInstancePath2.lineTo(5.33325f, 30.6688f);
        pathInstancePath2.cubicTo(5.33325f, 31.4077f, 5.93106f, 32.0f, 6.66849f, 32.0f);
        pathInstancePath2.lineTo(29.3313f, 32.0f);
        pathInstancePath2.cubicTo(30.0653f, 32.0f, 30.6666f, 31.404f, 30.6666f, 30.6688f);
        pathInstancePath2.lineTo(30.6666f, 29.754f);
        pathInstancePath2.cubicTo(30.6666f, 28.8336f, 30.0015f, 27.7756f, 29.1811f, 27.3754f);
        pathInstancePath2.lineTo(21.634f, 23.694f);
        pathInstancePath2.cubicTo(20.5348f, 23.1579f, 20.2893f, 21.9719f, 21.0753f, 21.0402f);
        pathInstancePath2.lineTo(21.5574f, 20.4688f);
        pathInstancePath2.cubicTo(22.5345f, 19.3105f, 23.3333f, 17.1324f, 23.3333f, 15.6136f);
        pathInstancePath2.lineTo(23.3333f, 13.3336f);
        pathInstancePath2.cubicTo(23.3333f, 10.3906f, 20.9454f, 8.0f, 17.9999f, 8.0f);
        pathInstancePath2.cubicTo(15.0604f, 8.0f, 12.6666f, 10.3876f, 12.6666f, 13.3328f);
        pathInstancePath2.lineTo(12.6666f, 15.6124f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-1);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(28.4911f, 13.778f);
        pathInstancePath3.cubicTo(28.4911f, 11.3745f, 26.5599f, 9.41312f, 24.148f, 9.33571f);
        pathInstancePath3.cubicTo(24.8976f, 10.4859f, 25.3333f, 11.8591f, 25.3333f, 13.3336f);
        pathInstancePath3.lineTo(25.3333f, 15.6136f);
        pathInstancePath3.cubicTo(25.3333f, 17.6028f, 24.3686f, 20.2381f, 23.0861f, 21.7584f);
        pathInstancePath3.lineTo(22.8358f, 22.055f);
        pathInstancePath3.lineTo(30.0579f, 25.5779f);
        pathInstancePath3.cubicTo(31.4418f, 26.2529f, 32.481f, 27.7858f, 32.6442f, 29.3333f);
        pathInstancePath3.lineTo(33.5422f, 29.3333f);
        pathInstancePath3.cubicTo(34.1603f, 29.3333f, 34.6666f, 28.8367f, 34.6666f, 28.224f);
        pathInstancePath3.lineTo(34.6666f, 27.4616f);
        pathInstancePath3.cubicTo(34.6666f, 26.6946f, 34.1065f, 25.813f, 33.4157f, 25.4795f);
        pathInstancePath3.lineTo(27.0602f, 22.4117f);
        pathInstancePath3.cubicTo(26.1346f, 21.9649f, 25.9278f, 20.9766f, 26.5897f, 20.2001f);
        pathInstancePath3.lineTo(26.9957f, 19.724f);
        pathInstancePath3.cubicTo(27.8185f, 18.7587f, 28.4911f, 16.9437f, 28.4911f, 15.678f);
        pathInstancePath3.lineTo(28.4911f, 13.778f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
