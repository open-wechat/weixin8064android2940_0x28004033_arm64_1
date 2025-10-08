package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_mini_game_filled extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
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
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(22.8737f, 4.55576f);
                pathInstancePath.cubicTo(23.3281f, 6.30438f, 22.5181f, 8.03323f, 21.056f, 8.41852f);
                pathInstancePath.cubicTo(19.5939f, 8.80381f, 18.033f, 7.68746f, 17.5786f, 5.93885f);
                pathInstancePath.cubicTo(17.1241f, 4.19023f, 17.9342f, 2.46138f, 19.3963f, 2.07609f);
                pathInstancePath.cubicTo(20.8584f, 1.6908f, 22.4193f, 2.80715f, 22.8737f, 4.55576f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-16777216);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(3.85626f, 7.075f);
                pathInstancePath2.cubicTo(6.81008f, 3.82475f, 12.2336f, 3.95318f, 15.9778f, 7.35162f);
                pathInstancePath2.cubicTo(19.712f, 10.7501f, 20.3541f, 16.1441f, 17.4003f, 19.3943f);
                pathInstancePath2.cubicTo(14.4465f, 22.6446f, 9.02297f, 22.5162f, 5.27884f, 19.1177f);
                pathInstancePath2.cubicTo(1.54459f, 15.7193f, 0.902453f, 10.3252f, 3.85626f, 7.075f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(11.552f, 13.1112f);
                pathInstancePath2.cubicTo(13.1425f, 13.9608f, 15.0195f, 13.5854f, 15.7308f, 12.2517f);
                pathInstancePath2.cubicTo(16.4421f, 10.918f, 15.7308f, 9.14963f, 14.1304f, 8.29014f);
                pathInstancePath2.cubicTo(12.5399f, 7.44053f, 10.6629f, 7.81594f, 9.95159f, 9.14963f);
                pathInstancePath2.cubicTo(9.2403f, 10.4833f, 9.95159f, 12.2517f, 11.552f, 13.1112f);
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
