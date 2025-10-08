package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_talk extends c {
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(41.938095f, 43.703377f);
                pathInstancePath.lineTo(36.0f, 45.68274f);
                pathInstancePath.lineTo(34.256554f, 56.14341f);
                pathInstancePath.cubicTo(33.711784f, 59.412033f, 30.620419f, 61.62015f, 27.351797f, 61.07538f);
                pathInstancePath.cubicTo(26.878267f, 60.99646f, 26.415922f, 60.860992f, 25.974676f, 60.671886f);
                pathInstancePath.lineTo(13.818242f, 55.461987f);
                pathInstancePath.cubicTo(12.715191f, 54.98925f, 12.0f, 53.904636f, 12.0f, 52.70455f);
                pathInstancePath.lineTo(12.0f, 17.536842f);
                pathInstancePath.cubicTo(12.0f, 16.400526f, 12.642007f, 15.361736f, 13.65836f, 14.85356f);
                pathInstancePath.lineTo(24.250582f, 9.557449f);
                pathInstancePath.cubicTo(27.214453f, 8.075514f, 30.818491f, 9.27686f, 32.300426f, 12.240731f);
                pathInstancePath.cubicTo(32.36202f, 12.363917f, 32.419353f, 12.489188f, 32.472324f, 12.616321f);
                pathInstancePath.lineTo(43.75864f, 39.70348f);
                pathInstancePath.cubicTo(44.395893f, 41.232883f, 43.67266f, 42.989304f, 42.143257f, 43.626556f);
                pathInstancePath.cubicTo(42.07583f, 43.65465f, 42.007393f, 43.680275f, 41.938095f, 43.703377f);
                pathInstancePath.close();
                pathInstancePath.moveTo(53.000713f, 53.000713f);
                pathInstancePath.cubicTo(56.720272f, 49.28116f, 58.8f, 44.287937f, 58.8f, 39.0f);
                pathInstancePath.cubicTo(58.8f, 33.712063f, 56.720272f, 28.718843f, 53.000713f, 24.999287f);
                pathInstancePath.lineTo(52.57645f, 24.575022f);
                pathInstancePath.lineTo(55.970562f, 21.180908f);
                pathInstancePath.lineTo(56.394825f, 21.605173f);
                pathInstancePath.cubicTo(60.978058f, 26.188404f, 63.6f, 32.38737f, 63.6f, 39.0f);
                pathInstancePath.cubicTo(63.6f, 45.61263f, 60.978058f, 51.811596f, 56.394825f, 56.394825f);
                pathInstancePath.lineTo(55.970562f, 56.81909f);
                pathInstancePath.lineTo(52.57645f, 53.42498f);
                pathInstancePath.lineTo(53.000713f, 53.000713f);
                pathInstancePath.close();
                pathInstancePath.moveTo(47.061016f, 47.061016f);
                pathInstancePath.cubicTo(49.203735f, 44.9183f, 50.4f, 42.046177f, 50.4f, 39.0f);
                pathInstancePath.cubicTo(50.4f, 35.953823f, 49.203735f, 33.0817f, 47.061016f, 30.938982f);
                pathInstancePath.lineTo(46.636753f, 30.514719f);
                pathInstancePath.lineTo(50.030865f, 27.120605f);
                pathInstancePath.lineTo(50.45513f, 27.54487f);
                pathInstancePath.cubicTo(53.47322f, 30.562963f, 55.2f, 34.645523f, 55.2f, 39.0f);
                pathInstancePath.cubicTo(55.2f, 43.354477f, 53.47322f, 47.43704f, 50.45513f, 50.45513f);
                pathInstancePath.lineTo(50.030865f, 50.879395f);
                pathInstancePath.lineTo(46.636753f, 47.485283f);
                pathInstancePath.lineTo(47.061016f, 47.061016f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
