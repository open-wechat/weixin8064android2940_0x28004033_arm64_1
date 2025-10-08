package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class backup_avatar_fold_chatroom extends c {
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
        paintInstancePaint3.setColor(-526345);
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
        paintInstancePaint4.setColor(-352965);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(12.6666f, 14.6124f);
        pathInstancePath2.cubicTo(12.6666f, 16.1327f, 13.4617f, 18.3044f, 14.4425f, 19.4669f);
        pathInstancePath2.lineTo(14.9245f, 20.0382f);
        pathInstancePath2.cubicTo(15.7149f, 20.975f, 15.4604f, 22.1581f, 14.3659f, 22.6922f);
        pathInstancePath2.lineTo(6.81872f, 26.3751f);
        pathInstancePath2.cubicTo(5.99745f, 26.7759f, 5.33325f, 27.8405f, 5.33325f, 28.754f);
        pathInstancePath2.lineTo(5.33325f, 29.6688f);
        pathInstancePath2.cubicTo(5.33325f, 30.4077f, 5.93106f, 31.0f, 6.66849f, 31.0f);
        pathInstancePath2.lineTo(22.7123f, 31.0f);
        pathInstancePath2.cubicTo(22.4664f, 30.267f, 22.3333f, 29.4824f, 22.3333f, 28.6667f);
        pathInstancePath2.cubicTo(22.3333f, 26.8448f, 22.9976f, 25.1781f, 24.0973f, 23.8956f);
        pathInstancePath2.lineTo(21.634f, 22.694f);
        pathInstancePath2.cubicTo(20.5348f, 22.1579f, 20.2893f, 20.9719f, 21.0753f, 20.0402f);
        pathInstancePath2.lineTo(21.5574f, 19.4688f);
        pathInstancePath2.cubicTo(22.5345f, 18.3105f, 23.3333f, 16.1324f, 23.3333f, 14.6136f);
        pathInstancePath2.lineTo(23.3333f, 12.3336f);
        pathInstancePath2.cubicTo(23.3333f, 9.39064f, 20.9454f, 7.0f, 17.9999f, 7.0f);
        pathInstancePath2.cubicTo(15.0604f, 7.0f, 12.6666f, 9.38756f, 12.6666f, 12.3328f);
        pathInstancePath2.lineTo(12.6666f, 14.6124f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-352965);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(27.0602f, 21.4117f);
        pathInstancePath3.lineTo(27.544f, 21.6452f);
        pathInstancePath3.cubicTo(26.9011f, 21.8393f, 26.2954f, 22.1193f, 25.7404f, 22.4718f);
        pathInstancePath3.lineTo(22.8358f, 21.055f);
        pathInstancePath3.lineTo(23.0861f, 20.7584f);
        pathInstancePath3.cubicTo(24.3686f, 19.2381f, 25.3333f, 16.6028f, 25.3333f, 14.6136f);
        pathInstancePath3.lineTo(25.3333f, 12.3336f);
        pathInstancePath3.cubicTo(25.3333f, 10.8591f, 24.8976f, 9.48588f, 24.148f, 8.33571f);
        pathInstancePath3.cubicTo(26.5599f, 8.41312f, 28.4911f, 10.3745f, 28.4911f, 12.778f);
        pathInstancePath3.lineTo(28.4911f, 14.678f);
        pathInstancePath3.cubicTo(28.4911f, 15.9437f, 27.8185f, 17.7587f, 26.9957f, 18.724f);
        pathInstancePath3.lineTo(26.5897f, 19.2001f);
        pathInstancePath3.cubicTo(25.9278f, 19.9766f, 26.1346f, 20.9649f, 27.0602f, 21.4117f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-352965);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(35.3333f, 28.6667f);
        pathInstancePath4.cubicTo(35.3333f, 31.7963f, 32.7962f, 34.3333f, 29.6666f, 34.3333f);
        pathInstancePath4.cubicTo(26.537f, 34.3333f, 23.9999f, 31.7963f, 23.9999f, 28.6667f);
        pathInstancePath4.cubicTo(23.9999f, 25.5371f, 26.537f, 23.0f, 29.6666f, 23.0f);
        pathInstancePath4.cubicTo(32.7962f, 23.0f, 35.3333f, 25.5371f, 35.3333f, 28.6667f);
        pathInstancePath4.close();
        pathInstancePath4.moveTo(26.3333f, 27.8667f);
        pathInstancePath4.lineTo(32.9999f, 27.8667f);
        pathInstancePath4.lineTo(32.9999f, 29.4667f);
        pathInstancePath4.lineTo(26.3333f, 29.4667f);
        pathInstancePath4.lineTo(26.3333f, 27.8667f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 2);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
