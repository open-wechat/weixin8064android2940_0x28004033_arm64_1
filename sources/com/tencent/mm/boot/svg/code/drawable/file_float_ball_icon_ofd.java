package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class file_float_ball_icon_ofd extends c {
    private final int width = 48;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 48;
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-9132032);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(48.0f, 0.0f);
        pathInstancePath.lineTo(48.0f, 48.0f);
        pathInstancePath.lineTo(0.0f, 48.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(13.305084f, 30.0f);
        pathInstancePath2.cubicTo(16.864407f, 30.0f, 19.101694f, 27.698189f, 19.101694f, 24.004025f);
        pathInstancePath2.cubicTo(19.101694f, 20.309858f, 16.864407f, 18.0f, 13.305084f, 18.0f);
        pathInstancePath2.cubicTo(9.737288f, 18.0f, 7.5f, 20.309858f, 7.5f, 24.004025f);
        pathInstancePath2.cubicTo(7.5f, 27.698189f, 9.737288f, 30.0f, 13.305084f, 30.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(13.305084f, 28.229376f);
        pathInstancePath2.cubicTo(11.118644f, 28.229376f, 9.737288f, 26.587524f, 9.737288f, 24.004025f);
        pathInstancePath2.cubicTo(9.737288f, 21.412476f, 11.118644f, 19.770624f, 13.305084f, 19.770624f);
        pathInstancePath2.cubicTo(15.48305f, 19.770624f, 16.87288f, 21.412476f, 16.87288f, 24.004025f);
        pathInstancePath2.cubicTo(16.87288f, 26.587524f, 15.48305f, 28.229376f, 13.305084f, 28.229376f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(23.025423f, 29.80684f);
        pathInstancePath2.lineTo(23.025423f, 25.066399f);
        pathInstancePath2.lineTo(28.152542f, 25.066399f);
        pathInstancePath2.lineTo(28.152542f, 23.376257f);
        pathInstancePath2.lineTo(23.025423f, 23.376257f);
        pathInstancePath2.lineTo(23.025423f, 19.947685f);
        pathInstancePath2.lineTo(28.635593f, 19.947685f);
        pathInstancePath2.lineTo(28.635593f, 18.19316f);
        pathInstancePath2.lineTo(20.838984f, 18.19316f);
        pathInstancePath2.lineTo(20.838984f, 29.80684f);
        pathInstancePath2.lineTo(23.025423f, 29.80684f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(34.68644f, 29.80684f);
        pathInstancePath2.cubicTo(38.347458f, 29.80684f, 40.5f, 27.649899f, 40.5f, 23.97183f);
        pathInstancePath2.cubicTo(40.5f, 20.293762f, 38.33898f, 18.19316f, 34.68644f, 18.19316f);
        pathInstancePath2.lineTo(30.220339f, 18.19316f);
        pathInstancePath2.lineTo(30.220339f, 29.80684f);
        pathInstancePath2.lineTo(34.68644f, 29.80684f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(34.457626f, 28.052315f);
        pathInstancePath2.lineTo(32.40678f, 28.052315f);
        pathInstancePath2.lineTo(32.40678f, 19.947685f);
        pathInstancePath2.lineTo(34.457626f, 19.947685f);
        pathInstancePath2.cubicTo(36.898304f, 19.947685f, 38.271187f, 21.380281f, 38.271187f, 23.97988f);
        pathInstancePath2.cubicTo(38.271187f, 26.627766f, 36.915253f, 28.052315f, 34.457626f, 28.052315f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
